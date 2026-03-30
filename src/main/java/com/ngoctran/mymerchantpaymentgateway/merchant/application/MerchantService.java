package com.ngoctran.mymerchantpaymentgateway.merchant.application;

import com.ngoctran.mymerchantpaymentgateway.merchant.api.CreateMerchantRequest;
import com.ngoctran.mymerchantpaymentgateway.merchant.api.UpdateKycRequest;
import com.ngoctran.mymerchantpaymentgateway.merchant.domain.Merchant;
import com.ngoctran.mymerchantpaymentgateway.merchant.domain.MerchantRepository;
import com.ngoctran.mymerchantpaymentgateway.shared.NotFoundException;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class MerchantService {

  private final MerchantRepository merchantRepository;

  public MerchantService(MerchantRepository merchantRepository) {
    this.merchantRepository = merchantRepository;
  }

  @Transactional
  public Merchant create(CreateMerchantRequest request) {
    Merchant merchant = new Merchant(
        request.merchantCode(),
        request.legalName(),
        request.email(),
        request.countryCode()
    );
    return merchantRepository.save(merchant);
  }

  @Transactional
  public Merchant updateKyc(UUID merchantId, UpdateKycRequest request) {
    Merchant merchant = merchantRepository.findById(merchantId)
        .orElseThrow(() -> new NotFoundException("Merchant not found: " + merchantId));
    merchant.updateKyc(request.status());
    return merchantRepository.save(merchant);
  }

  public Merchant getById(UUID merchantId) {
    return merchantRepository.findById(merchantId)
        .orElseThrow(() -> new NotFoundException("Merchant not found: " + merchantId));
  }

  public List<Merchant> findAll() {
    return merchantRepository.findAll();
  }
}
