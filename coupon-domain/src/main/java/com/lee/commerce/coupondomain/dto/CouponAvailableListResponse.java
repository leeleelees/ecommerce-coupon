package com.lee.commerce.coupondomain.dto;

import com.lee.commerce.coupondomain.common.enums.CouponUsageStatus;
import com.lee.commerce.coupondomain.common.enums.DiscountType;
import com.lee.commerce.coupondomain.common.enums.ExpirationType;
import com.querydsl.core.annotations.QueryProjection;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CouponAvailableListResponse {

  Long id;
  String name;
  DiscountType discountType;
  BigDecimal discountValue;
  BigDecimal minPurchasePrice;
  BigDecimal maxDiscountPrice;
  ExpirationType expirationType;
  Integer validDays;
  LocalDateTime startDate;
  LocalDateTime endDate;

  CouponUsageStatus couponUsageStatus;

  List<CouponTargetDto> couponTargets;

  @QueryProjection
  public CouponAvailableListResponse(Long id, String name, DiscountType discountType,
      BigDecimal discountValue, BigDecimal minPurchasePrice, BigDecimal maxDiscountPrice,
      ExpirationType expirationType, Integer validDays, LocalDateTime startDate,
      LocalDateTime endDate, CouponUsageStatus couponUsageStatus) {
    this.id = id;
    this.name = name;
    this.discountType = discountType;
    this.discountValue = discountValue;
    this.minPurchasePrice = minPurchasePrice;
    this.maxDiscountPrice = maxDiscountPrice;
    this.expirationType = expirationType;
    this.validDays = validDays;
    this.startDate = startDate;
    this.endDate = endDate;
    this.couponUsageStatus = couponUsageStatus;
  }

}

