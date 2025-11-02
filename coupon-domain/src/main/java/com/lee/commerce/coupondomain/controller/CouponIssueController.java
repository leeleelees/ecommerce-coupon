package com.lee.commerce.coupondomain.controller;

import com.lee.commerce.coupondomain.common.response.ApiResponse;
import com.lee.commerce.coupondomain.dto.CouponAvailableRequest;
import com.lee.commerce.coupondomain.dto.CouponAvailableResponse;
import com.lee.commerce.coupondomain.service.CouponIssueService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/coupons")
public class CouponIssueController {

  private final CouponIssueService couponIssueService;

  @GetMapping("/available")
  public ApiResponse<CouponAvailableResponse> getAvailableCoupons(CouponAvailableRequest request, Authentication authentication) {
    Long userId = (Long) authentication.getPrincipal();
    request.setUserId(userId);

    CouponAvailableResponse response = couponIssueService.getAvailableCoupons(request);
    return ApiResponse.success(response);
  }

}