package com.lee.commerce.userdomain.common.response;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.FieldDefaults;

@Getter
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public enum ResponseCode {

  LOGIN_SUCCESS("로그인되었습니다."),
  LOGOUT_SUCCESS("로그아웃되었습니다. 토큰을 삭제해주세요.");

  final String message;

}
