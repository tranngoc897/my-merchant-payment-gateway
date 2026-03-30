package com.ngoctran.mymerchantpaymentgateway.payment.api;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.UUID;

public record ReconciliationRequest(
    @NotNull UUID merchantId,
    @NotNull LocalDate dateFrom,
    LocalDate dateTo
) {}