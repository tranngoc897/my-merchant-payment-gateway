package com.ngoctran.mymerchantpaymentgateway.merchant.api;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record CreateMerchantRequest(
    @NotBlank String merchantCode,
    @NotBlank String legalName,
    @Email @NotBlank String email,
    @Pattern(regexp = "^[A-Z]{2}$") String countryCode
) {
}
