package com.lee.commerce.coupondomain.dto;

import java.util.List;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.experimental.FieldDefaults;

@Getter
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CouponAvailableResponse {

  List<CouponAvailableListResponse> coupons;
  Long nextCursor;
  Boolean hasNext;

}
