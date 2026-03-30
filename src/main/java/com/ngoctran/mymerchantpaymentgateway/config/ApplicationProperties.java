package com.ngoctran.mymerchantpaymentgateway.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app")
public record ApplicationProperties(
    Routing routing,
    Kafka kafka
) {

  public record Routing(String defaultProvider) {
  }

  public record Kafka(String paymentEventsTopic) {
  }
}
