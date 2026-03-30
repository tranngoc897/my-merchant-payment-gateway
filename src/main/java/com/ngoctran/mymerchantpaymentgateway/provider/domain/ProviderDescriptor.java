package com.ngoctran.mymerchantpaymentgateway.provider.domain;

public record ProviderDescriptor(
    String code,
    String displayName,
    ProviderType type,
    boolean supportsRefunds
) {
}
