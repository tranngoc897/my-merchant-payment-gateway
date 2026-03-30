package com.ngoctran.mymerchantpaymentgateway.provider.application;

import com.ngoctran.mymerchantpaymentgateway.provider.domain.PaymentProvider;
import com.ngoctran.mymerchantpaymentgateway.provider.domain.ProviderDescriptor;
import com.ngoctran.mymerchantpaymentgateway.shared.NotFoundException;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import org.springframework.stereotype.Component;

@Component
public class ProviderRegistry {

  private final Map<String, PaymentProvider> providersByCode;

  public ProviderRegistry(List<PaymentProvider> providers) {
    this.providersByCode = providers.stream()
        .collect(java.util.stream.Collectors.toMap(
            provider -> provider.descriptor().code(),
            Function.identity()
        ));
  }

  public PaymentProvider getRequired(String providerCode) {
    PaymentProvider provider = providersByCode.get(providerCode);
    if (provider == null) {
      throw new NotFoundException("Provider not found: " + providerCode);
    }
    return provider;
  }

  public List<ProviderDescriptor> getAll() {
    return providersByCode.values().stream()
        .map(PaymentProvider::descriptor)
        .sorted(java.util.Comparator.comparing(ProviderDescriptor::code))
        .toList();
  }
}
