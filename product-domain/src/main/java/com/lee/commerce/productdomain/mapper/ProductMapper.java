package com.lee.commerce.productdomain.mapper;

import com.lee.commerce.productdomain.dto.ProductCreateResponse;
import com.lee.commerce.productdomain.dto.ProductDetailResponse;
import com.lee.commerce.productdomain.dto.ProductResponse;
import com.lee.commerce.productdomain.dto.ProductSearchResponse;
import com.lee.commerce.productdomain.entity.Product;
import java.util.List;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {

  ProductCreateResponse toCreateResponse(Product product);

  ProductSearchResponse toSearchResponse(List<ProductResponse> products, Long nextCursor, Boolean hasNext);

  ProductDetailResponse toDetailResponse(Product product);

}
