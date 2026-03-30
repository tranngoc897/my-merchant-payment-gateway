package com.ngoctran.mymerchantpaymentgateway.merchant.api;

import com.ngoctran.mymerchantpaymentgateway.merchant.domain.KycStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateKycRequest(@NotNull KycStatus status) {
}
