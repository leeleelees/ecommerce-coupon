package com.lee.commerce.productdomain.dto;

import java.math.BigDecimal;
import java.util.List;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.experimental.FieldDefaults;

@Getter
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProductSearchResponse {

  List<ProductResponse> products;

  Long nextCursor;

  Boolean hasNext;

}
