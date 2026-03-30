package com.ngoctran.mymerchantpaymentgateway.payment.api;

import com.ngoctran.mymerchantpaymentgateway.payment.api.ChargebackRequest;
import com.ngoctran.mymerchantpaymentgateway.payment.api.ChargebackResponse;
import com.ngoctran.mymerchantpaymentgateway.payment.api.ReconciliationRequest;
import com.ngoctran.mymerchantpaymentgateway.payment.api.ReconciliationResponse;
import com.ngoctran.mymerchantpaymentgateway.payment.api.SettlementRequest;
import com.ngoctran.mymerchantpaymentgateway.payment.api.SettlementResponse;
import com.ngoctran.mymerchantpaymentgateway.payment.application.PaymentService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/v1/payments")
public class PaymentController {

  private final PaymentService paymentService;

  public PaymentController(PaymentService paymentService) {
    this.paymentService = paymentService;
  }

  @PostMapping("/authorize")
  @ResponseStatus(HttpStatus.CREATED)
  public PaymentResponse authorize(@Valid @RequestBody AuthorizePaymentRequest request) {
    return PaymentResponse.from(paymentService.authorize(request));
  }

  @PostMapping("/{paymentId}/capture")
  public PaymentResponse capture(@PathVariable UUID paymentId) {
    return PaymentResponse.from(paymentService.capture(paymentId));
  }

  @PostMapping("/{paymentId}/refund")
  public PaymentResponse refund(
      @PathVariable UUID paymentId,
      @Valid @RequestBody RefundPaymentRequest request
  ) {
    return PaymentResponse.from(paymentService.refund(paymentId, request));
  }

  @PostMapping("/{paymentId}/reverse")
  public PaymentResponse reverse(@PathVariable UUID paymentId) {
    return PaymentResponse.from(paymentService.reverse(paymentId));
  }

  @GetMapping("/{paymentId}")
  public PaymentResponse getById(@PathVariable UUID paymentId) {
    return PaymentResponse.from(paymentService.getRequired(paymentId));
  }

  @GetMapping
  public List<PaymentResponse> findAll() {
    return paymentService.findAll().stream().map(PaymentResponse::from).toList();
  }

  @PostMapping("/chargeback")
  @ResponseStatus(HttpStatus.CREATED)
  public ChargebackResponse chargeback(@Valid @RequestBody ChargebackRequest request) {
    return paymentService.processChargeback(request);
  }

  @PostMapping("/settlement")
  public SettlementResponse settlement(@Valid @RequestBody SettlementRequest request) {
    return paymentService.processSettlement(request);
  }

  @PostMapping("/reconciliation")
  public ReconciliationResponse reconciliation(@Valid @RequestBody ReconciliationRequest request) {
    return paymentService.processReconciliation(request);
  }
}
