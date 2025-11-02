package com.lee.commerce.coupondomain.dto;

import com.lee.commerce.coupondomain.common.enums.CouponStatus;
import com.lee.commerce.coupondomain.common.enums.DiscountType;
import com.lee.commerce.coupondomain.common.enums.ExpirationType;
import com.querydsl.core.annotations.QueryProjection;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.experimental.FieldDefaults;
import org.springframework.format.annotation.DateTimeFormat;

@Getter
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CouponSearchResponse {

  Long id;

  String name;

  DiscountType discountType;

  BigDecimal discountValue;

  BigDecimal minPurchasePrice;

  BigDecimal maxDiscountPrice;

  ExpirationType expirationType;

  Integer validDays;

  @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  LocalDateTime startDate;

  @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  LocalDateTime endDate;

  Integer perUserLimit;

  Integer totalQuantity;

  Integer issuedQuantity;

  Integer usedQuantity;

  CouponStatus couponStatus;

  @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  LocalDateTime createdAt;

  @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  LocalDateTime updatedAt;

  @QueryProjection
  public CouponSearchResponse(Long id, String name, DiscountType discountType,
      BigDecimal discountValue, BigDecimal minPurchasePrice, BigDecimal maxDiscountPrice,
      ExpirationType expirationType, Integer validDays, LocalDateTime startDate,
      LocalDateTime endDate, Integer perUserLimit, Integer totalQuantity, Integer issuedQuantity,
      Integer usedQuantity, CouponStatus couponStatus, LocalDateTime createdAt, LocalDateTime updatedAt) {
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
    this.perUserLimit = perUserLimit;
    this.totalQuantity = totalQuantity;
    this.issuedQuantity = issuedQuantity;
    this.usedQuantity = usedQuantity;
    this.couponStatus = couponStatus;
    this.createdAt = createdAt;
    this.updatedAt = updatedAt;
      }

}
