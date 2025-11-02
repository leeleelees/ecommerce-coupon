package com.lee.commerce.productdomain.repository;

import com.lee.commerce.productdomain.dto.ProductResponse;
import com.lee.commerce.productdomain.dto.ProductSearchRequest;
import com.lee.commerce.productdomain.dto.ProductSearchResponse;
import com.lee.commerce.productdomain.dto.QProductResponse;
import com.lee.commerce.productdomain.entity.QProduct;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Order;
import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.core.types.dsl.ComparableExpressionBase;
import com.querydsl.jpa.impl.JPAQueryFactory;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.util.StringUtils;

@Repository
@RequiredArgsConstructor
public class ProductQueryRepository {

  private final JPAQueryFactory queryFactory;

  public ProductSearchResponse searchProducts(ProductSearchRequest request) {

    QProduct product = QProduct.product;

    BooleanBuilder builder = new BooleanBuilder();
    builder.and(product.isActive.isTrue());

    if (StringUtils.hasText(request.getName())) {
      builder.and(product.name.containsIgnoreCase(request.getName()));
    }

    if (StringUtils.hasText(request.getDescription())) {
      builder.and(product.description.containsIgnoreCase(request.getDescription()));
    }

    if (request.getProductCategory() != null) {
      builder.and(product.productCategory.stringValue().eq(request.getProductCategory().name()));
    }

    PaginationCondition paginationCondition = applyPaginationCondition(request, product);
    builder.and(paginationCondition.getCursorCondition());

    int actualLimit = request.getLimit() != null ? request.getLimit() : 10;
    actualLimit = Math.min(actualLimit, 100);

    List<ProductResponse> products = queryFactory
        .select(new QProductResponse(
            product.id,
            product.name,
            product.description,
            product.price,
            product.stock,
            product.productCategory.stringValue(),
            product.isActive,
            product.createdAt,
            product.updatedAt
        ))
        .from(product)
        .where(builder)
        .orderBy(paginationCondition.getOrderSpecifier())
        .limit(actualLimit + 1)
        .fetch();

    boolean hasNext = products.size() > actualLimit;
    if (hasNext) {
      products = products.subList(0, actualLimit);
    }

    Long nextCursor = hasNext ? products.get(products.size() - 1).getId() : null;

    return ProductSearchResponse.builder()
        .products(products)
        .nextCursor(nextCursor)
        .hasNext(hasNext)
        .build();
  }

  private PaginationCondition applyPaginationCondition(ProductSearchRequest request, QProduct product) {
    BooleanBuilder cursor = new BooleanBuilder();
    String sortField = request.getSortField() != null ? request.getSortField() : "id";
    boolean asc = "asc".equalsIgnoreCase(request.getSortDirection());

    Order order = asc ? Order.ASC : Order.DESC;
    ComparableExpressionBase<?> sortExpression;

    Long lastProductId = request.getLastProductId();

    switch (sortField) {
      case "price":
        sortExpression = product.price;
        if (request.getLastPrice() != null && lastProductId != null) {
          if (asc) {
            cursor.and(product.price.gt(request.getLastPrice())
                .or(product.price.eq(request.getLastPrice())
                .and(product.id.lt(lastProductId))));
          } else {
            cursor.and(product.price.lt(request.getLastPrice())
                .or(product.price.eq(request.getLastPrice())
                .and(product.id.lt(lastProductId))));
          }
        }
        break;
      case "name":
        sortExpression = product.name;
        if (request.getLastName() != null && lastProductId != null) {
          if (asc) {
            cursor.and(product.name.gt(request.getLastName())
                .or(product.name.eq(request.getLastName())
                .and(product.id.lt(lastProductId))));
          } else {
            cursor.and(product.name.lt(request.getLastName())
                .or(product.name.eq(request.getLastName())
                .and(product.id.lt(lastProductId))));
          }
        }
        break;
      case "createdAt":
        sortExpression = product.createdAt;
        if (request.getLastCreatedAt() != null && lastProductId != null) {
          if (asc) {
            cursor.and(product.createdAt.gt(request.getLastCreatedAt())
                .or(product.createdAt.eq(request.getLastCreatedAt())
                .and(product.id.lt(lastProductId))));
          } else {
            cursor.and(product.createdAt.lt(request.getLastCreatedAt())
                .or(product.createdAt.eq(request.getLastCreatedAt())
                .and(product.id.lt(lastProductId))));
          }
        }
        break;

      default:
        sortExpression = product.id;
        if (lastProductId != null) {
          cursor.and(asc ? product.id.gt(lastProductId) : product.id.lt(lastProductId));
        }
    }
    return new PaginationCondition(cursor, new OrderSpecifier<>(order, sortExpression));
  }



  @lombok.Getter
  @lombok.AllArgsConstructor
  private static class PaginationCondition {
    private final BooleanBuilder cursorCondition;
    private final OrderSpecifier<?> orderSpecifier;
  }

}
