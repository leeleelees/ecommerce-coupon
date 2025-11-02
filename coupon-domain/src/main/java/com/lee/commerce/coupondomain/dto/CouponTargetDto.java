package com.lee.commerce.coupondomain.dto;

import com.lee.commerce.coupondomain.common.enums.TargetType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Setter
@Getter
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CouponTargetDto {

  @NotNull(message = "타겟 타입은 필수입니다")
  TargetType targetType;

  @NotBlank(message = "타겟 값은 필수입니다")
  String targetValue;

  @Builder
  public CouponTargetDto(TargetType targetType, String targetValue) {
    this.targetType = targetType;
    this.targetValue = targetValue;
  }

}
