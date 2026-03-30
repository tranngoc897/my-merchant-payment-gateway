package com.ngoctran.mymerchantpaymentgateway.payment.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "payment_transactions")
public class PaymentTransaction {

  @Id
  private UUID id;

  @Column(nullable = false)
  private UUID merchantId;

  @Column(nullable = false, unique = true)
  private String orderId;

  @Column(nullable = false, precision = 19, scale = 4)
  private BigDecimal amount;

  @Column(nullable = false, precision = 19, scale = 4)
  private BigDecimal refundedAmount;

  @Column(nullable = false, length = 3)
  private String currency;

  @Column(nullable = false)
  private String paymentMethod;

  @Column(nullable = false)
  private String providerCode;

  @Column(nullable = false)
  @Enumerated(EnumType.STRING)
  private PaymentStatus status;

  @Column(nullable = false)
  private Instant createdAt;

  @Column(nullable = false)
  private Instant updatedAt;

  protected PaymentTransaction() {
  }

  public PaymentTransaction(
      UUID merchantId,
      String orderId,
      BigDecimal amount,
      String currency,
      String paymentMethod,
      String providerCode
  ) {
    this.id = UUID.randomUUID();
    this.merchantId = merchantId;
    this.orderId = orderId;
    this.amount = amount;
    this.refundedAmount = BigDecimal.ZERO;
    this.currency = currency;
    this.paymentMethod = paymentMethod;
    this.providerCode = providerCode;
    this.status = PaymentStatus.AUTHORIZED;
    this.createdAt = Instant.now();
    this.updatedAt = this.createdAt;
  }

  public void capture() {
    if (this.status != PaymentStatus.AUTHORIZED) {
      throw new IllegalStateException("Only authorized payments can be captured");
    }
    this.status = PaymentStatus.CAPTURED;
    this.updatedAt = Instant.now();
  }

  public void refund(BigDecimal amountToRefund) {
    if (this.status != PaymentStatus.CAPTURED && this.status != PaymentStatus.PARTIALLY_REFUNDED) {
      throw new IllegalStateException("Only captured payments can be refunded");
    }
    if (amountToRefund.compareTo(BigDecimal.ZERO) <= 0) {
      throw new IllegalArgumentException("Refund amount must be greater than zero");
    }
    if (this.refundedAmount.add(amountToRefund).compareTo(this.amount) > 0) {
      throw new IllegalArgumentException("Refund amount exceeds captured amount");
    }
    this.refundedAmount = this.refundedAmount.add(amountToRefund);
    this.status = this.refundedAmount.compareTo(this.amount) >= 0
        ? PaymentStatus.REFUNDED
        : PaymentStatus.PARTIALLY_REFUNDED;
    this.updatedAt = Instant.now();
  }

  public void reverse() {
    if (this.status != PaymentStatus.AUTHORIZED) {
      throw new IllegalStateException("Only authorized payments can be reversed");
    }
    this.status = PaymentStatus.REVERSED;
    this.updatedAt = Instant.now();
  }

  public void chargeback(String reasonCode) {
    if (this.status != PaymentStatus.CAPTURED && this.status != PaymentStatus.SETTLED) {
      throw new IllegalStateException("Only captured or settled payments can be charged back");
    }
    this.status = PaymentStatus.CHARGEBACK;
    this.updatedAt = Instant.now();
  }

  public UUID getId() {
    return id;
  }

  public UUID getMerchantId() {
    return merchantId;
  }

  public String getOrderId() {
    return orderId;
  }

  public BigDecimal getAmount() {
    return amount;
  }

  public BigDecimal getRefundedAmount() {
    return refundedAmount;
  }

  public String getCurrency() {
    return currency;
  }

  public String getPaymentMethod() {
    return paymentMethod;
  }

  public String getProviderCode() {
    return providerCode;
  }

  public PaymentStatus getStatus() {
    return status;
  }

  public Instant getCreatedAt() {
    return createdAt;
  }

  public Instant getUpdatedAt() {
    return updatedAt;
  }
}
