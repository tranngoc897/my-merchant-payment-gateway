package com.ngoctran.mymerchantpaymentgateway.merchant.api;

import com.ngoctran.mymerchantpaymentgateway.merchant.application.MerchantService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/merchants")
public class MerchantController {

  private final MerchantService merchantService;

  public MerchantController(MerchantService merchantService) {
    this.merchantService = merchantService;
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public MerchantResponse create(@Valid @RequestBody CreateMerchantRequest request) {
    return MerchantResponse.from(merchantService.create(request));
  }

  @PutMapping("/{merchantId}/kyc")
  public MerchantResponse updateKyc(
      @PathVariable UUID merchantId,
      @Valid @RequestBody UpdateKycRequest request
  ) {
    return MerchantResponse.from(merchantService.updateKyc(merchantId, request));
  }

  @GetMapping("/{merchantId}")
  public MerchantResponse getById(@PathVariable UUID merchantId) {
    return MerchantResponse.from(merchantService.getById(merchantId));
  }

  @GetMapping
  public List<MerchantResponse> findAll() {
    return merchantService.findAll().stream().map(MerchantResponse::from).toList();
  }
}
