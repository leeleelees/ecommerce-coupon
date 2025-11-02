package com.lee.commerce.coupondomain.controller;

import com.lee.commerce.coupondomain.common.response.ApiResponse;
import com.lee.commerce.coupondomain.common.response.ResponseCode;
import com.lee.commerce.coupondomain.dto.CouponCreateRequest;
import com.lee.commerce.coupondomain.dto.CouponCreateResponse;
import com.lee.commerce.coupondomain.dto.CouponSearchRequest;
import com.lee.commerce.coupondomain.dto.CouponSearchResponse;
import com.lee.commerce.coupondomain.dto.CouponUpdateRequest;
import com.lee.commerce.coupondomain.dto.CouponUpdateResponse;
import com.lee.commerce.coupondomain.service.CouponAdminService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/admin/coupons")
public class CouponAdminController {

  private final CouponAdminService couponAdminService;

  @PostMapping
  public ApiResponse<CouponCreateResponse> createCoupon(@Valid @RequestBody CouponCreateRequest request) {
    CouponCreateResponse response = couponAdminService.createCoupon(request);
    return ApiResponse.success(response);
  }

  @PutMapping("/{id}")
  public ApiResponse<CouponUpdateResponse> updateCoupon(@PathVariable Long id, @Valid @RequestBody CouponUpdateRequest request) {
    CouponUpdateResponse response = couponAdminService.updateCoupon(id, request);
    return ApiResponse.success(response);
  }

  @DeleteMapping("/{id}")
  public ApiResponse<String> deleteCoupon(@PathVariable Long id) {
    couponAdminService.deleteCoupon(id);
    return ApiResponse.success(ResponseCode.DELETE_SUCCESS);
  }

  @GetMapping
  public ApiResponse<Page<CouponSearchResponse>> searchCoupons(@ModelAttribute CouponSearchRequest request, Pageable pageable) {
    Page<CouponSearchResponse> response = couponAdminService.searchCoupons(request, pageable);
    return ApiResponse.success(response);
  }
}