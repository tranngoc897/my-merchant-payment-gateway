package com.ngoctran.mymerchantpaymentgateway.merchant.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "merchants")
public class Merchant {

  @Id
  private UUID id;

  @Column(nullable = false, unique = true)
  private String merchantCode;

  @Column(nullable = false)
  private String legalName;

  @Column(nullable = false)
  private String email;

  @Column(nullable = false)
  private String countryCode;

  @Column(nullable = false)
  @Enumerated(EnumType.STRING)
  private MerchantStatus status;

  @Column(nullable = false)
  @Enumerated(EnumType.STRING)
  private KycStatus kycStatus;

  @Column(nullable = false)
  private Instant createdAt;

  @Column(nullable = false)
  private Instant updatedAt;

  protected Merchant() {
  }

  public Merchant(String merchantCode, String legalName, String email, String countryCode) {
    this.id = UUID.randomUUID();
    this.merchantCode = merchantCode;
    this.legalName = legalName;
    this.email = email;
    this.countryCode = countryCode;
    this.status = MerchantStatus.PENDING_KYC;
    this.kycStatus = KycStatus.PENDING;
    this.createdAt = Instant.now();
    this.updatedAt = this.createdAt;
  }

  public void updateKyc(KycStatus kycStatus) {
    this.kycStatus = kycStatus;
    this.status = (kycStatus == KycStatus.APPROVED) ? MerchantStatus.ACTIVE : MerchantStatus.PENDING_KYC;
    this.updatedAt = Instant.now();
  }

  public UUID getId() {
    return id;
  }

  public String getMerchantCode() {
    return merchantCode;
  }

  public String getLegalName() {
    return legalName;
  }

  public String getEmail() {
    return email;
  }

  public String getCountryCode() {
    return countryCode;
  }

  public MerchantStatus getStatus() {
    return status;
  }

  public KycStatus getKycStatus() {
    return kycStatus;
  }

  public Instant getCreatedAt() {
    return createdAt;
  }

  public Instant getUpdatedAt() {
    return updatedAt;
  }
}
