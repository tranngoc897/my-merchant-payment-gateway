package com.ngoctran.mymerchantpaymentgateway.payment.application;

import com.ngoctran.mymerchantpaymentgateway.merchant.application.MerchantService;
import com.ngoctran.mymerchantpaymentgateway.payment.api.AuthorizePaymentRequest;
import com.ngoctran.mymerchantpaymentgateway.payment.api.RefundPaymentRequest;
import com.ngoctran.mymerchantpaymentgateway.payment.domain.PaymentTransaction;
import com.ngoctran.mymerchantpaymentgateway.payment.domain.PaymentTransactionRepository;
import com.ngoctran.mymerchantpaymentgateway.provider.application.ProviderRegistry;
import com.ngoctran.mymerchantpaymentgateway.provider.domain.PaymentProvider;
import com.ngoctran.mymerchantpaymentgateway.routing.application.RoutingService;
import com.ngoctran.mymerchantpaymentgateway.payment.api.ChargebackRequest;
import com.ngoctran.mymerchantpaymentgateway.payment.api.ChargebackResponse;
import com.ngoctran.mymerchantpaymentgateway.payment.api.ReconciliationRequest;
import com.ngoctran.mymerchantpaymentgateway.payment.api.ReconciliationResponse;
import com.ngoctran.mymerchantpaymentgateway.payment.api.SettlementRequest;
import com.ngoctran.mymerchantpaymentgateway.payment.api.SettlementResponse;
import com.ngoctran.mymerchantpaymentgateway.shared.NotFoundException;
import jakarta.transaction.Transactional;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

  private final PaymentTransactionRepository paymentTransactionRepository;
  private final MerchantService merchantService;
  private final RoutingService routingService;
  private final ProviderRegistry providerRegistry;
  private final List<PaymentEventPublisher> paymentEventPublishers;

  public PaymentService(
      PaymentTransactionRepository paymentTransactionRepository,
      MerchantService merchantService,
      RoutingService routingService,
      ProviderRegistry providerRegistry,
      List<PaymentEventPublisher> paymentEventPublishers
  ) {
    this.paymentTransactionRepository = paymentTransactionRepository;
    this.merchantService = merchantService;
    this.routingService = routingService;
    this.providerRegistry = providerRegistry;
    this.paymentEventPublishers = paymentEventPublishers;
  }

  @Transactional
  public PaymentTransaction authorize(AuthorizePaymentRequest request) {
    merchantService.getById(request.merchantId());
    String providerCode = routingService.resolveProvider(request.merchantId(), request.paymentMethod());
    PaymentProvider provider = providerRegistry.getRequired(providerCode);

    PaymentTransaction transaction = new PaymentTransaction(
        request.merchantId(),
        request.orderId(),
        request.amount(),
        request.currency(),
        request.paymentMethod(),
        providerCode
    );

    provider.authorize(transaction);
    PaymentTransaction saved = paymentTransactionRepository.save(transaction);
    publishEvent(saved, PaymentEventType.AUTHORIZED, saved.getAmount());
    return saved;
  }

  @Transactional
  public PaymentTransaction capture(UUID paymentId) {
    PaymentTransaction transaction = getRequired(paymentId);
    providerRegistry.getRequired(transaction.getProviderCode()).capture(transaction);
    transaction.capture();
    PaymentTransaction saved = paymentTransactionRepository.save(transaction);
    publishEvent(saved, PaymentEventType.CAPTURED, saved.getAmount());
    return saved;
  }

  @Transactional
  public PaymentTransaction refund(UUID paymentId, RefundPaymentRequest request) {
    PaymentTransaction transaction = getRequired(paymentId);
    providerRegistry.getRequired(transaction.getProviderCode()).refund(transaction, request.amount());
    transaction.refund(request.amount());
    PaymentTransaction saved = paymentTransactionRepository.save(transaction);
    publishEvent(saved, PaymentEventType.REFUNDED, request.amount());
    return saved;
  }

  @Transactional
  public PaymentTransaction reverse(UUID paymentId) {
    PaymentTransaction transaction = getRequired(paymentId);
    providerRegistry.getRequired(transaction.getProviderCode()).reverse(transaction);
    transaction.reverse();
    PaymentTransaction saved = paymentTransactionRepository.save(transaction);
    publishEvent(saved, PaymentEventType.REVERSED, saved.getAmount());
    return saved;
  }

  public PaymentTransaction getRequired(UUID paymentId) {
    return paymentTransactionRepository.findById(paymentId)
        .orElseThrow(() -> new NotFoundException("Payment not found: " + paymentId));
  }

  public List<PaymentTransaction> findAll() {
    return paymentTransactionRepository.findAll();
  }

  @Transactional
  public ChargebackResponse processChargeback(ChargebackRequest request) {
    merchantService.getById(request.merchantId());
    PaymentTransaction transaction = paymentTransactionRepository.findByMerchantIdAndOrderId(request.merchantId(), request.orderId())
        .orElseThrow(() -> new NotFoundException("Transaction not found for order: " + request.orderId()));

    String providerCode = transaction.getProviderCode();
    PaymentProvider provider = providerRegistry.getRequired(providerCode);
    provider.chargeback(transaction, request.reasonCode());
    transaction.chargeback(request.reasonCode());
    PaymentTransaction saved = paymentTransactionRepository.save(transaction);
    publishEvent(saved, PaymentEventType.CHARGEBACK, saved.getAmount());
    return ChargebackResponse.from(saved);
  }

  @Transactional
  public SettlementResponse processSettlement(SettlementRequest request) {
    merchantService.getById(request.merchantId());
    String providerCode = routingService.resolveProvider(request.merchantId(), "settlement"); // or specific logic
    PaymentProvider provider = providerRegistry.getRequired(providerCode);
    provider.settlement(request.batchId(), request.totalAmount());
    // Update transactions or create settlement record if needed
    return new SettlementResponse(request.batchId(), "PROCESSED", java.time.Instant.now().toString());
  }

  @Transactional
  public ReconciliationResponse processReconciliation(ReconciliationRequest request) {
    merchantService.getById(request.merchantId());
    String providerCode = routingService.resolveProvider(request.merchantId(), "reconciliation");
    PaymentProvider provider = providerRegistry.getRequired(providerCode);
    provider.reconciliation(request.dateFrom(), request.dateTo());
    return new ReconciliationResponse("report-" + java.util.UUID.randomUUID(), "GENERATED", "/reports/recon-" + request.merchantId());
  }

  private void publishEvent(PaymentTransaction transaction, PaymentEventType type, java.math.BigDecimal amount) {
    PaymentEvent event = new PaymentEvent(
        transaction.getId(),
        transaction.getMerchantId(),
        transaction.getOrderId(),
        transaction.getProviderCode(),
        type,
        amount,
        transaction.getCurrency(),
        Instant.now()
    );
    paymentEventPublishers.forEach(publisher -> publisher.publish(event));
  }
}
