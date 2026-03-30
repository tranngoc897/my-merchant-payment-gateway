package com.ngoctran.mymerchantpaymentgateway.payment.api;

import com.ngoctran.mymerchantpaymentgateway.payment.domain.PaymentStatus;
import com.ngoctran.mymerchantpaymentgateway.payment.domain.PaymentTransaction;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record PaymentResponse(
    UUID id,
    UUID merchantId,
    String orderId,
    BigDecimal amount,
    BigDecimal refundedAmount,
    String currency,
    String paymentMethod,
    String providerCode,
    PaymentStatus status,
    Instant createdAt,
    Instant updatedAt
) {

  public static PaymentResponse from(PaymentTransaction transaction) {
    return new PaymentResponse(
        transaction.getId(),
        transaction.getMerchantId(),
        transaction.getOrderId(),
        transaction.getAmount(),
        transaction.getRefundedAmount(),
        transaction.getCurrency(),
        transaction.getPaymentMethod(),
        transaction.getProviderCode(),
        transaction.getStatus(),
        transaction.getCreatedAt(),
        transaction.getUpdatedAt()
    );
  }
}
