package com.ngoctran.mymerchantpaymentgateway.routing.application;

import com.ngoctran.mymerchantpaymentgateway.config.ApplicationProperties;
import java.util.UUID;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class RoutingService {

  private final ApplicationProperties applicationProperties;

  public RoutingService(ApplicationProperties applicationProperties) {
    this.applicationProperties = applicationProperties;
  }

  @Cacheable(cacheNames = "provider-routing", key = "#merchantId.toString().concat(':').concat(#paymentMethod)")
  public String resolveProvider(UUID merchantId, String paymentMethod) {
    return applicationProperties.routing().defaultProvider();
  }
}
