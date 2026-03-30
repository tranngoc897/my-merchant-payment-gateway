package com.ngoctran.mymerchantpaymentgateway.config;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.concurrent.ConcurrentMapCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableCaching
@EnableConfigurationProperties(ApplicationProperties.class)
public class AppConfig {

  @Bean
  CacheManager cacheManager() {
    return new ConcurrentMapCacheManager("provider-routing");
  }
}
