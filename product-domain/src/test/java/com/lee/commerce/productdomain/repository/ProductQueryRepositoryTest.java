package com.lee.commerce.productdomain.repository;

import static org.assertj.core.api.Assertions.assertThat;

import com.lee.commerce.productdomain.common.enums.ProductCategory;
import com.lee.commerce.productdomain.dto.ProductResponse;
import com.lee.commerce.productdomain.dto.ProductSearchRequest;
import com.lee.commerce.productdomain.dto.ProductSearchResponse;
import com.querydsl.jpa.impl.JPAQueryFactory;
import jakarta.persistence.EntityManager;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
class ProductQueryRepositoryTest {

  private static final Logger logger = LoggerFactory.getLogger(ProductQueryRepositoryTest.class);

  @Autowired
  private EntityManager entityManager;

  private ProductQueryRepository productQueryRepository;

  @BeforeEach
  void setUp() {
    this.productQueryRepository = new ProductQueryRepository(new JPAQueryFactory(entityManager));
  }

  @Test
  @Transactional(readOnly = true)
  void shouldSortByDefaultIdDesc() {
    ProductSearchRequest request = new ProductSearchRequest();
    request.setLimit(10);

    ProductSearchResponse response = productQueryRepository.searchProducts(request);

    System.out.println("=== id 내림차순 정렬 ===");
    response.getProducts().forEach(product -> {
      System.out.printf("ID: %d, Name: %s, Price: %.2f, CreatedAt: %s%n",
          product.getId(), product.getName(), product.getPrice(), product.getCreatedAt());
    });

    assertThat(response.getProducts())
        .isNotEmpty()
        .isSortedAccordingTo((p1, p2) -> p2.getId().compareTo(p1.getId()));
  }

  @Test
  @Transactional(readOnly = true)
  void shouldFilterByCategoryWithDescSorting() {
    ProductSearchRequest request = new ProductSearchRequest();
    request.setSortField("createdAt");
    request.setSortDirection("desc");
    request.setProductCategory(ProductCategory.SMARTPHONES);
    request.setLimit(5);

    ProductSearchResponse response = productQueryRepository.searchProducts(request);

    logger.info("Response: {}", response);
    List<ProductResponse> products = response.getProducts();
    products.forEach(product -> logger.info("Product: {}", product));

    assertThat(products)
        .hasSize(5)
        .allMatch(product -> product.getProductCategory().equals("SMARTPHONES"));
  }

  @Test
  @Transactional(readOnly = true)
  void shouldFilterByCategoryWithPriceDescSorting() {
    ProductSearchRequest request = new ProductSearchRequest();
    request.setSortField("price");
    request.setSortDirection("desc");
    request.setProductCategory(ProductCategory.SMARTPHONES);
    request.setLimit(5);

    ProductSearchResponse response = productQueryRepository.searchProducts(request);

    System.out.println("=== 스마트폰 카테고리 가격 내림차순 정렬 ===");
    response.getProducts().forEach(product -> {
      System.out.printf("ID: %d, Name: %s, Price: %.2f, Category: %s, CreatedAt: %s%n",
          product.getId(),
          product.getName(),
          product.getPrice(),
          product.getProductCategory(),
          product.getCreatedAt()
      );
    });

    assertThat(response.getProducts())
        .hasSize(5)
        .allMatch(product -> product.getProductCategory().equals("SMARTPHONES"));

    assertThat(response.getProducts())
        .isSortedAccordingTo((p1, p2) -> p2.getPrice().compareTo(p1.getPrice()));
  }

  @Test
  @Transactional(readOnly = true)
  void shouldPaginateByPriceDesc() {
    // 첫 번째 페이지 요청
    ProductSearchRequest firstRequest = new ProductSearchRequest();
    firstRequest.setSortField("price");
    firstRequest.setSortDirection("desc"); // 가격 내림차순
    firstRequest.setProductCategory(ProductCategory.SMARTPHONES);
    firstRequest.setLimit(5); // 페이지 크기

    ProductSearchResponse firstResponse = productQueryRepository.searchProducts(firstRequest);

    System.out.println("=== 첫 번째 페이지 (가격 내림차순) 결과 ===");
    firstResponse.getProducts().forEach(product -> {
      System.out.printf("ID: %d, Name: %s, Price: %.2f%n",
          product.getId(), product.getName(), product.getPrice());
    });

    // 첫 페이지 검증
    assertThat(firstResponse.getProducts())
        .hasSize(5) // 요청한 limit 확인
        .isSortedAccordingTo((p1, p2) -> p2.getPrice().compareTo(p1.getPrice())); // 가격 내림차순
    assertThat(firstResponse.getProducts())
        .allMatch(product -> product.getProductCategory().equals("SMARTPHONES")); // 카테고리 확인

    // 두 번째 페이지 요청 (커서 기반)
    ProductResponse lastProductInFirstPage = firstResponse.getProducts().get(4); // 마지막 제품
    ProductSearchRequest secondRequest = new ProductSearchRequest();
    secondRequest.setSortField("price");
    secondRequest.setSortDirection("desc");
    secondRequest.setProductCategory(ProductCategory.SMARTPHONES);
    secondRequest.setLimit(5);
    secondRequest.setLastPrice(lastProductInFirstPage.getPrice());
    secondRequest.setLastProductId(lastProductInFirstPage.getId());

    ProductSearchResponse secondResponse = productQueryRepository.searchProducts(secondRequest);

    System.out.println("=== 두 번째 페이지 (가격 내림차순) 결과 ===");
    secondResponse.getProducts().forEach(product -> {
      System.out.printf("ID: %d, Name: %s, Price: %.2f%n",
          product.getId(), product.getName(), product.getPrice());
    });

    // 두 번째 페이지 검증
    assertThat(secondResponse.getProducts())
        .isNotEmpty()
        .isSortedAccordingTo((p1, p2) -> p2.getPrice().compareTo(p1.getPrice())); // 가격 내림차순
    assertThat(secondResponse.getProducts())
        .allMatch(product -> product.getProductCategory().equals("SMARTPHONES")); // 카테고리 확인

    // 첫 번째 페이지와 두 번째 페이지의 데이터 중복 검증
    assertThat(secondResponse.getProducts())
        .noneMatch(product -> firstResponse.getProducts().contains(product));
  }

  @Test
  @Transactional(readOnly = true)
  void shouldPaginateByNameAsc() {
    // 첫 번째 페이지 요청
    ProductSearchRequest firstRequest = new ProductSearchRequest();
    firstRequest.setSortField("name");
    firstRequest.setSortDirection("asc"); // 이름 오름차순
    firstRequest.setProductCategory(ProductCategory.SMARTPHONES);
    firstRequest.setLimit(5); // 페이지 크기

    ProductSearchResponse firstResponse = productQueryRepository.searchProducts(firstRequest);

    System.out.println("=== 첫 번째 페이지 (이름 오름차순) 결과 ===");
    firstResponse.getProducts().forEach(product -> {
      System.out.printf("ID: %d, Name: %s, Price: %.2f%n",
          product.getId(), product.getName(), product.getPrice());
    });

    // 첫 페이지 검증
    assertThat(firstResponse.getProducts())
        .hasSize(5) // 요청한 limit 확인
        .isSortedAccordingTo((p1, p2) -> p1.getName().compareTo(p2.getName())); // 이름 오름차순
    assertThat(firstResponse.getProducts())
        .allMatch(product -> product.getProductCategory().equals("SMARTPHONES")); // 카테고리 확인

    // 두 번째 페이지 요청 (커서 기반)
    ProductResponse lastProductInFirstPage = firstResponse.getProducts().get(4); // 마지막 제품
    ProductSearchRequest secondRequest = new ProductSearchRequest();
    secondRequest.setSortField("name");
    secondRequest.setSortDirection("asc");
    secondRequest.setProductCategory(ProductCategory.SMARTPHONES);
    secondRequest.setLimit(5);
    secondRequest.setLastName(lastProductInFirstPage.getName());
    secondRequest.setLastProductId(lastProductInFirstPage.getId());

    ProductSearchResponse secondResponse = productQueryRepository.searchProducts(secondRequest);

    System.out.println("=== 두 번째 페이지 (이름 오름차순) 결과 ===");
    secondResponse.getProducts().forEach(product -> {
      System.out.printf("ID: %d, Name: %s, Price: %.2f%n",
          product.getId(), product.getName(), product.getPrice());
    });

    // 두 번째 페이지 검증
    assertThat(secondResponse.getProducts())
        .isNotEmpty()
        .isSortedAccordingTo((p1, p2) -> p1.getName().compareTo(p2.getName())); // 이름 오름차순
    assertThat(secondResponse.getProducts())
        .allMatch(product -> product.getProductCategory().equals("SMARTPHONES")); // 카테고리 확인

    // 첫 번째 페이지와 두 번째 페이지의 데이터 중복 검증
    assertThat(secondResponse.getProducts())
        .noneMatch(product -> firstResponse.getProducts().contains(product));
  }
}