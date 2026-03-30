package com.ngoctran.mymerchantpaymentgateway.shared;

import java.time.Instant;

public record ApiErrorResponse(
    String code,
    String message,
    Instant timestamp
) {
}
