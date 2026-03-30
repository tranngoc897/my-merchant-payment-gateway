package com.ngoctran.mymerchantpaymentgateway.provider.infrastructure;

import com.ngoctran.mymerchantpaymentgateway.payment.domain.PaymentTransaction;
import com.ngoctran.mymerchantpaymentgateway.provider.domain.PaymentProvider;
import com.ngoctran.mymerchantpaymentgateway.provider.domain.ProviderDescriptor;
import com.ngoctran.mymerchantpaymentgateway.provider.domain.ProviderType;
import java.math.BigDecimal;
import org.springframework.stereotype.Component;

@Component
public class MockAcquirerProvider implements PaymentProvider {

  private static final ProviderDescriptor DESCRIPTOR = new ProviderDescriptor(
      "MOCK_ACQUIRER",
      "Mock Acquirer",
      ProviderType.CARD_SCHEME,
      true
  );

  @Override
  public ProviderDescriptor descriptor() {
    return DESCRIPTOR;
  }

  @Override
  public void authorize(PaymentTransaction transaction) {
  }

  @Override
  public void capture(PaymentTransaction transaction) {
  }

  @Override
  public void refund(PaymentTransaction transaction, BigDecimal amount) {
  }

  @Override
  public void reverse(PaymentTransaction transaction) {
  }

  @Override
  public void chargeback(PaymentTransaction transaction, String reasonCode) {
    // Mock implementation
  }

  @Override
  public void settlement(String batchId, java.math.BigDecimal amount) {
    // Mock implementation
  }

  @Override
  public void reconciliation(java.time.LocalDate dateFrom, java.time.LocalDate dateTo) {
    // Mock implementation
  }
}
