package com.ngoctran.mymerchantpaymentgateway.payment.api;

import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.UUID;

public record ChargebackRequest(
    @NotNull UUID merchantId,
    @NotNull String orderId,
    @NotNull String reasonCode,
    BigDecimal amount
) {}