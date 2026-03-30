package com.ngoctran.mymerchantpaymentgateway.payment.api;

import com.ngoctran.mymerchantpaymentgateway.payment.domain.PaymentTransaction;

public record ChargebackResponse(
    String transactionId,
    String orderId,
    String status
) {
  public static ChargebackResponse from(PaymentTransaction transaction) {
    return new ChargebackResponse(
        transaction.getId().toString(),
        transaction.getOrderId(),
        transaction.getStatus().name()
    );
  }
}
