package com.ngoctran.mymerchantpaymentgateway.provider.domain;

import com.ngoctran.mymerchantpaymentgateway.payment.domain.PaymentTransaction;
import java.math.BigDecimal;

public interface PaymentProvider {

  ProviderDescriptor descriptor();

  void authorize(PaymentTransaction transaction);

  void capture(PaymentTransaction transaction);

  void refund(PaymentTransaction transaction, BigDecimal amount);

  void reverse(PaymentTransaction transaction);

  void chargeback(PaymentTransaction transaction, String reasonCode);

  void settlement(String batchId, java.math.BigDecimal amount);

  void reconciliation(java.time.LocalDate dateFrom, java.time.LocalDate dateTo);
}
