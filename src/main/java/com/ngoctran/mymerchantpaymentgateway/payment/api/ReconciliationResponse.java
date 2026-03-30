package com.ngoctran.mymerchantpaymentgateway.payment.api;

public record ReconciliationResponse(
    String reportId,
    String status,
    String downloadUrl
) {}