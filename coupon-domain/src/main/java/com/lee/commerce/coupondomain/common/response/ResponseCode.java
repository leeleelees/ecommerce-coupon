package com.lee.commerce.coupondomain.common.response;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.FieldDefaults;

@Getter
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public enum ResponseCode {

  DELETE_SUCCESS("삭제 완료."),
  ;

  final String message;

}
