package com.lee.commerce.coupondomain.mapper;

import com.lee.commerce.coupondomain.dto.CouponCreateRequest;
import com.lee.commerce.coupondomain.dto.CouponCreateResponse;
import com.lee.commerce.coupondomain.dto.CouponTargetDto;
import com.lee.commerce.coupondomain.dto.CouponUpdateRequest;
import com.lee.commerce.coupondomain.dto.CouponUpdateResponse;
import com.lee.commerce.coupondomain.entity.Coupon;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface CouponMapper {

  Coupon toCreateEntity(CouponCreateRequest request);

  @Mapping(target = "couponTargets", source = "targets")
  CouponCreateResponse toCreateResponse(Coupon coupon, List<CouponTargetDto> targets);

  void toUpdateEntity(CouponUpdateRequest request, @MappingTarget Coupon coupon);

  @Mapping(target = "couponTargets", source = "targets")
  CouponUpdateResponse toUpdateResponse(Coupon coupon, List<CouponTargetDto> targets);

}
