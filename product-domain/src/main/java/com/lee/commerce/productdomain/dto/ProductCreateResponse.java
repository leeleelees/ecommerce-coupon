package com.lee.commerce.productdomain.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.lee.commerce.productdomain.common.enums.ProductCategory;
import java.time.LocalDateTime;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.experimental.FieldDefaults;

@Getter
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProductCreateResponse {

  Long id;
  String name;
  ProductCategory productCategory;
  Boolean isActive;

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
  LocalDateTime createdAt;

}
