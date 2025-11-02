package com.lee.commerce.productdomain.controller;

import com.lee.commerce.productdomain.common.response.ApiResponse;
import com.lee.commerce.productdomain.dto.ProductCreateRequest;
import com.lee.commerce.productdomain.dto.ProductCreateResponse;
import com.lee.commerce.productdomain.dto.ProductDetailResponse;
import com.lee.commerce.productdomain.dto.ProductSearchRequest;
import com.lee.commerce.productdomain.dto.ProductSearchResponse;
import com.lee.commerce.productdomain.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/products")
public class ProductController {

  private final ProductService productService;

  @PostMapping
  public ApiResponse<ProductCreateResponse> createProduct(@Valid @RequestBody ProductCreateRequest request) {
    ProductCreateResponse response = productService.createProduct(request);
    return ApiResponse.success(response);
  }

  @GetMapping
  public ApiResponse<ProductSearchResponse> searchProducts(@ModelAttribute ProductSearchRequest request) {
    ProductSearchResponse response = productService.searchProducts(request);
    return ApiResponse.success(response);
  }

  @GetMapping("/{id}")
  public ApiResponse<ProductDetailResponse> detailProduct(@PathVariable Long id) {
    ProductDetailResponse response = productService.detailProduct(id);
    return ApiResponse.success(response);
  }


}
