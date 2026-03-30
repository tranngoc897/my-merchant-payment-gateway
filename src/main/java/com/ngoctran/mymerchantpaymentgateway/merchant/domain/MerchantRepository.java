package com.ngoctran.mymerchantpaymentgateway.merchant.domain;

import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MerchantRepository extends JpaRepository<Merchant, UUID> {

  Optional<Merchant> findByMerchantCode(String merchantCode);
}
