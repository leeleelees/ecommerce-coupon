package com.lee.commerce.coupondomain.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.lee.commerce.coupondomain.common.enums.CouponStatus;
import com.lee.commerce.coupondomain.common.enums.DiscountType;
import com.lee.commerce.coupondomain.common.enums.ExpirationType;
import com.lee.commerce.coupondomain.common.enums.TargetType;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CouponCreateResponse {

  Long id;

  String name;

  DiscountType discountType;

  BigDecimal discountValue;

  BigDecimal minPurchasePrice;

  BigDecimal maxDiscountPrice;

  ExpirationType expirationType;

  Integer validDays;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
  LocalDateTime startDate;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
  LocalDateTime endDate;

  Integer perUserLimit;

  Integer totalQuantity;

  CouponStatus couponStatus;

  List<CouponTargetDto> couponTargets;

}
