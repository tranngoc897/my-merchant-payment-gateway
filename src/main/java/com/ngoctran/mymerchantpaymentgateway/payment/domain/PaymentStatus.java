package com.ngoctran.mymerchantpaymentgateway.payment.domain;

public enum PaymentStatus {
  AUTHORIZED,
  CAPTURED,
  PARTIALLY_REFUNDED,
  REFUNDED,
  REVERSED,
  CHARGEBACK,
  SETTLED,
  FAILED
}
