package com.ngoctran.mymerchantpaymentgateway.payment.application;

public interface PaymentEventPublisher {

  void publish(PaymentEvent event);
}
