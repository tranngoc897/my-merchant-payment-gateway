package com.ngoctran.mymerchantpaymentgateway.provider.api;

import com.ngoctran.mymerchantpaymentgateway.provider.application.ProviderRegistry;
import com.ngoctran.mymerchantpaymentgateway.provider.domain.ProviderDescriptor;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/providers")
public class ProviderController {

  private final ProviderRegistry providerRegistry;

  public ProviderController(ProviderRegistry providerRegistry) {
    this.providerRegistry = providerRegistry;
  }

  @GetMapping
  public List<ProviderDescriptor> listProviders() {
    return providerRegistry.getAll();
  }
}
