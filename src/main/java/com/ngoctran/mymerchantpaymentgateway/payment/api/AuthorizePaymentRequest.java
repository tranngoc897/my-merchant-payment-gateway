package com.ngoctran.mymerchantpaymentgateway.payment.api;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import java.math.BigDecimal;
import java.util.UUID;

public record AuthorizePaymentRequest(
    @NotNull UUID merchantId,
    @NotBlank String orderId,
    @NotNull @DecimalMin("0.01") BigDecimal amount,
    @Pattern(regexp = "^[A-Z]{3}$") String currency,
    @NotBlank String paymentMethod
) {
}
