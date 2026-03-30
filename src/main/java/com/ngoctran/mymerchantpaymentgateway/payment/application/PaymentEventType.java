package com.ngoctran.mymerchantpaymentgateway.payment.application;

public enum PaymentEventType {
  AUTHORIZED,
  CAPTURED,
  REFUNDED,
  REVERSED,
  CHARGEBACK,
  SETTLEMENT
}
