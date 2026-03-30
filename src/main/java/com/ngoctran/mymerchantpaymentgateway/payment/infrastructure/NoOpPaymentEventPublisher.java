package com.ngoctran.mymerchantpaymentgateway.payment.infrastructure;

import com.ngoctran.mymerchantpaymentgateway.payment.application.PaymentEvent;
import com.ngoctran.mymerchantpaymentgateway.payment.application.PaymentEventPublisher;
import org.springframework.stereotype.Component;

@Component
public class NoOpPaymentEventPublisher implements PaymentEventPublisher {

  @Override
  public void publish(PaymentEvent event) {
  }
}
