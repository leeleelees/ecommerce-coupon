package com.lee.commerce.productdomain.common.exception;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.FieldDefaults;

@Getter
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public enum ServiceExceptionCode {

  NOT_FOUND_DATA("데이터를 찾을 수 없습니다"),
  NOT_FOUND_USER("사용자가 존재하지 않습니다"),
  NOT_FOUND_CATEGORY("카테고리가 존재하지 않습니다"),
  NOT_FOUND_PRODUCT("상품이 존재하지 않습니다"),
  ALREADY_EXISTS_PRODUCT_NAME("상품명이 존재합니다"),

  INVALID_CREDENTIALS("로그인 정보가 일치하지 않습니다");

  final String message;

}
