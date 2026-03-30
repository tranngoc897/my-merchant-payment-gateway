package com.ngoctran.mymerchantpaymentgateway.payment.application;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record PaymentEvent(
    UUID paymentId,
    UUID merchantId,
    String orderId,
    String providerCode,
    PaymentEventType eventType,
    BigDecimal amount,
    String currency,
    Instant occurredAt
) {
}
