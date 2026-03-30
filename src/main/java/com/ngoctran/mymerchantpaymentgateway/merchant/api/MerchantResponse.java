package com.ngoctran.mymerchantpaymentgateway.merchant.api;

import com.ngoctran.mymerchantpaymentgateway.merchant.domain.KycStatus;
import com.ngoctran.mymerchantpaymentgateway.merchant.domain.Merchant;
import com.ngoctran.mymerchantpaymentgateway.merchant.domain.MerchantStatus;
import java.time.Instant;
import java.util.UUID;

public record MerchantResponse(
    UUID id,
    String merchantCode,
    String legalName,
    String email,
    String countryCode,
    MerchantStatus status,
    KycStatus kycStatus,
    Instant createdAt,
    Instant updatedAt
) {

  public static MerchantResponse from(Merchant merchant) {
    return new MerchantResponse(
        merchant.getId(),
        merchant.getMerchantCode(),
        merchant.getLegalName(),
        merchant.getEmail(),
        merchant.getCountryCode(),
        merchant.getStatus(),
        merchant.getKycStatus(),
        merchant.getCreatedAt(),
        merchant.getUpdatedAt()
    );
  }
}
