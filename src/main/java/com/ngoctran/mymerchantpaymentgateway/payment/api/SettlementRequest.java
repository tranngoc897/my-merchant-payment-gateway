package com.ngoctran.mymerchantpaymentgateway.payment.api;

import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.UUID;

public record SettlementRequest(
    @NotNull UUID merchantId,
    @NotNull String batchId,
    BigDecimal totalAmount,
    String currency
) {}