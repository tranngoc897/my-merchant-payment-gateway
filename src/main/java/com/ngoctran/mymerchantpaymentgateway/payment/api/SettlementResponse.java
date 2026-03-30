package com.ngoctran.mymerchantpaymentgateway.payment.api;

public record SettlementResponse(
    String batchId,
    String status,
    String processedAt
) {}