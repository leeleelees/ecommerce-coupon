package com.lee.commerce.productdomain.service;

import com.lee.commerce.productdomain.common.exception.ServiceException;
import com.lee.commerce.productdomain.common.exception.ServiceExceptionCode;
import com.lee.commerce.productdomain.dto.ProductCreateRequest;
import com.lee.commerce.productdomain.dto.ProductCreateResponse;
import com.lee.commerce.productdomain.dto.ProductDetailResponse;
import com.lee.commerce.productdomain.dto.ProductSearchRequest;
import com.lee.commerce.productdomain.dto.ProductSearchResponse;
import com.lee.commerce.productdomain.entity.Product;
import com.lee.commerce.productdomain.mapper.ProductMapper;
import com.lee.commerce.productdomain.repository.ProductQueryRepository;
import com.lee.commerce.productdomain.repository.ProductRepository;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ProductService {

  private final ProductRepository productRepository;
  private final ProductQueryRepository productQueryRepository;
  private final ProductMapper productMapper;

  @Transactional
  public ProductCreateResponse createProduct(ProductCreateRequest request) {

    Optional<Product> checkProductName = productRepository.findByName(request.getName());
    if (checkProductName.isPresent()) {
      throw new ServiceException(ServiceExceptionCode.ALREADY_EXISTS_PRODUCT_NAME);
    }

    boolean isActive = request.getStock() > 0;

    Product product = Product.builder()
        .name(request.getName())
        .description(request.getDescription())
        .price(request.getPrice())
        .productCategory(request.getProductCategory())
        .stock(request.getStock())
        .isActive(isActive)
        .build();

    productRepository.save(product);
    return productMapper.toCreateResponse(product);
  }

  @Transactional(readOnly = true)
  public ProductSearchResponse searchProducts(ProductSearchRequest request) {
    return productQueryRepository.searchProducts(request);
  }

  @Transactional(readOnly = true)
  public ProductDetailResponse detailProduct(Long productId) {
    Product product = productRepository.findById(productId)
        .orElseThrow(() -> new ServiceException(ServiceExceptionCode.NOT_FOUND_PRODUCT));
    return productMapper.toDetailResponse(product);
  }

}
