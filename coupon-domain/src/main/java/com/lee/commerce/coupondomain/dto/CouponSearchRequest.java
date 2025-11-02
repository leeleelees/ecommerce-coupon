package com.lee.commerce.coupondomain.dto;

import com.lee.commerce.coupondomain.common.enums.CouponStatus;
import com.lee.commerce.coupondomain.common.enums.DiscountType;
import com.lee.commerce.coupondomain.common.enums.ExpirationType;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import org.springframework.format.annotation.DateTimeFormat;

@Setter
@Getter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CouponSearchRequest {

  String name;

  DiscountType discountType;

  BigDecimal discountValue;

  BigDecimal minPurchasePrice;

  BigDecimal maxDiscountPrice;

  ExpirationType expirationType;

  @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  LocalDateTime startDate;

  @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  LocalDateTime endDate;

  Integer totalQuantity;

  CouponStatus couponStatus;

  List<CouponTargetDto> couponTargets;

  Integer page;
  Integer size;

  String sortField;
  String sortDirection;

}
