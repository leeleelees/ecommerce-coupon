package com.lee.commerce.coupondomain.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.lee.commerce.coupondomain.common.enums.CouponStatus;
import com.lee.commerce.coupondomain.common.enums.DiscountType;
import com.lee.commerce.coupondomain.common.enums.ExpirationType;
import jakarta.validation.Valid;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.experimental.FieldDefaults;

@Getter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CouponUpdateRequest {

  @NotBlank(message = "이름은 필수입니다")
  String name;

  @NotNull(message = "할인 유형은 필수입니다")
  DiscountType discountType;

  @NotNull(message = "할인값은 필수입니다")
  @Positive(message = "할인값은 0보다 커야 합니다")
  BigDecimal discountValue;

  @DecimalMin(value = "0.0", message = "최소 구매 금액은 0 이상이어야 합니다")
  BigDecimal minPurchasePrice;

  @DecimalMin(value = "0.0", message = "최대 할인 금액은 0 이상이어야 합니다")
  BigDecimal maxDiscountPrice;

  @NotNull(message = "만료 타입은 필수입니다")
  ExpirationType expirationType;

  @Min(value = 1, message = "유효일수는 1일 이상이어야 합니다")
  Integer validDays;

  @Future(message = "시작일은 현재보다 미래여야 합니다")
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  LocalDateTime startDate;

  @Future(message = "종료일은 현재보다 미래여야 합니다")
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  LocalDateTime endDate;

  @Min(value = 1, message = "사용자별 제한은 1개 이상이어야 합니다")
  Integer perUserLimit;

  @NotNull(message = "쿠폰 총 수량은 필수입니다")
  @Min(value = 1, message = "쿠폰 총 수량은 1개 이상이어야 합니다")
  Integer totalQuantity;

  @NotNull(message = "쿠폰 상태는 필수입니다")
  CouponStatus couponStatus;

  @Valid
  @NotNull(message = "타겟은 필수입니다")
  List<CouponTargetDto> couponTargets;

  @AssertTrue(message = "종료일은 시작일보다 뒤여야 합니다")
  public boolean isValidDateRange() {
    if (startDate == null || endDate == null) {
      return true;
    }
    return endDate.isAfter(startDate);
  }

  @AssertTrue(message = "만료 타입이 고정 일시일 경우에는 시작일과 종료일이 필요합니다")
  public boolean isValidFixedPeriodType() {
    if (expirationType == ExpirationType.FIXED_PERIOD) {
      return startDate != null && endDate != null;
    }
    return true;
  }

  @AssertTrue(message = "만료 타입이 일수일 경우에는 유효 일수가 필요합니다")
  public boolean isValidValidDaysType() {
    if (expirationType == ExpirationType.FROM_CREATE || expirationType == ExpirationType.FROM_ISSUE) {
      return validDays != null && validDays > 0;
    }
    return true;
  }

  @AssertTrue(message = "퍼센티지 할인은 100% 이하여야 합니다")
  public boolean isValidPercentageDiscountType() {
    if (discountType == DiscountType.PERCENTAGE && discountValue != null) {
      return discountValue.compareTo(BigDecimal.valueOf(100)) <= 0;
    }
    return true;
  }

}
