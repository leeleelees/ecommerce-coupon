package com.lee.commerce.productdomain.dto;

import com.lee.commerce.productdomain.common.enums.ProductCategory;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProductSearchRequest {

  Long lastProductId;

  Integer limit = 10;

  String name;

  String description;

  ProductCategory productCategory;

  String sortField;

  String sortDirection;

  BigDecimal lastPrice;
  String lastName;
  LocalDateTime lastCreatedAt;

}
