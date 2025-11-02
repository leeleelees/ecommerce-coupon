package com.lee.commerce.coupondomain.dto;

import java.time.LocalDateTime;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Setter
@Getter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CouponAvailableRequest {

  Long userId;

  String name;

  Integer limit;

  String sortField;

  String sortDirection;

  Long lastCouponId;
  String lastName;
  LocalDateTime lastStartDate;
  LocalDateTime lastEndDate;
  LocalDateTime lastCreatedAt;

}
