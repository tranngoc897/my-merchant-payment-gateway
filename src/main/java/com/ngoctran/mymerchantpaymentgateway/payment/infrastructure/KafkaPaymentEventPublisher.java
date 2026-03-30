package com.ngoctran.mymerchantpaymentgateway.payment.infrastructure;

import com.ngoctran.mymerchantpaymentgateway.config.ApplicationProperties;
import com.ngoctran.mymerchantpaymentgateway.payment.application.PaymentEvent;
import com.ngoctran.mymerchantpaymentgateway.payment.application.PaymentEventPublisher;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnBean(KafkaTemplate.class)
public class KafkaPaymentEventPublisher implements PaymentEventPublisher {

  private final KafkaTemplate<Object, Object> kafkaTemplate;
  private final ApplicationProperties applicationProperties;

  public KafkaPaymentEventPublisher(
      KafkaTemplate<Object, Object> kafkaTemplate,
      ApplicationProperties applicationProperties
  ) {
    this.kafkaTemplate = kafkaTemplate;
    this.applicationProperties = applicationProperties;
  }

  @Override
  public void publish(PaymentEvent event) {
    kafkaTemplate.send(
        applicationProperties.kafka().paymentEventsTopic(),
        event.paymentId().toString(),
        event
    );
  }
}
