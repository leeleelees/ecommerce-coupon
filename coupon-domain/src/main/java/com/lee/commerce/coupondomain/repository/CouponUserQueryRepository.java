package com.lee.commerce.coupondomain.repository;

import com.lee.commerce.coupondomain.common.enums.CouponStatus;
import com.lee.commerce.coupondomain.common.enums.CouponUsageStatus;
import com.lee.commerce.coupondomain.dto.CouponAvailableListResponse;
import com.lee.commerce.coupondomain.dto.CouponAvailableRequest;
import com.lee.commerce.coupondomain.dto.CouponAvailableResponse;
import com.lee.commerce.coupondomain.dto.QCouponAvailableListResponse;
import com.lee.commerce.coupondomain.entity.QCoupon;
import com.lee.commerce.coupondomain.entity.QCouponUser;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Order;
import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.core.types.dsl.ComparableExpressionBase;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.jpa.JPAExpressions;
import com.querydsl.jpa.impl.JPAQueryFactory;
import java.time.LocalDateTime;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.util.StringUtils;

@Repository
@RequiredArgsConstructor
public class CouponUserQueryRepository {

  private final JPAQueryFactory queryFactory;

  public List<CouponAvailableListResponse> getAvailableCoupons(CouponAvailableRequest request, int limit) {
    QCoupon coupon = QCoupon.coupon;
    LocalDateTime now = LocalDateTime.now();

    BooleanBuilder builder = new BooleanBuilder();
    builder.and(coupon.couponStatus.eq(CouponStatus.ACTIVE))
        .and(coupon.startDate.loe(now))
        .and(coupon.endDate.goe(now))
        .and(coupon.totalQuantity.isNull()
            .or(coupon.totalQuantity.gt(coupon.issuedQuantity)));

    if (StringUtils.hasText(request.getName())) {
      builder.and(coupon.name.containsIgnoreCase(request.getName()));
    }

    PaginationCondition pagination = applyPaginationCondition(request, coupon);
    builder.and(pagination.getCursorCondition());

//    int actualLimit = request.getLimit() != null ? request.getLimit() : 10;
//    actualLimit = Math.min(actualLimit, 100);
//
//    List<CouponAvailableListResponse> availableCoupons = queryFactory
//        .select(new QCouponAvailableListResponse(
//            coupon.id,
//            coupon.name,
//            coupon.discountType,
//            coupon.discountValue,
//            coupon.minPurchasePrice,
//            coupon.maxDiscountPrice,
//            coupon.expirationType,
//            coupon.validDays,
//            coupon.startDate,
//            coupon.endDate,
//            Expressions.constant(CouponUsageStatus.ISSUED)
//        ))
//        .from(coupon)
//        .where(builder)
//        .orderBy(paginationCondition.getOrderSpecifier())
//        .limit(actualLimit + 1)
//        .fetch();
//
//    boolean hasNext = availableCoupons.size() > actualLimit;
//    if (hasNext) {
//      availableCoupons.remove(availableCoupons.size() - 1);
//    }
//
//    Long nextCursor = hasNext && !availableCoupons.isEmpty() ?
//        availableCoupons.get(availableCoupons.size() - 1).getId() : null;

    return queryFactory
        .select(new QCouponAvailableListResponse(
            coupon.id,
            coupon.name,
            coupon.discountType,
            coupon.discountValue,
            coupon.minPurchasePrice,
            coupon.maxDiscountPrice,
            coupon.expirationType,
            coupon.validDays,
            coupon.startDate,
            coupon.endDate,
            Expressions.constant(CouponUsageStatus.ISSUED)
        ))
        .from(coupon)
        .where(builder)
        .orderBy(pagination.getOrderSpecifier())
        .limit(limit)
        .fetch();
  }

  public List<Long> findIssuedCouponIds(Long userId, List<Long> couponIds) {
    QCouponUser couponUser = QCouponUser.couponUser;

    return queryFactory
        .select(couponUser.coupon.id)
        .from(couponUser)
        .where(couponUser.userId.eq(userId)
            .and(couponUser.coupon.id.in(couponIds)))
        .fetch();
  }

  private PaginationCondition applyPaginationCondition(CouponAvailableRequest request, QCoupon coupon) {
    BooleanBuilder cursor = new BooleanBuilder();
    String sortField = request.getSortField() != null ? request.getSortField() : "id";
    boolean asc = "asc".equalsIgnoreCase(request.getSortDirection());

    Order order = asc ? Order.ASC : Order.DESC;
    ComparableExpressionBase<?> sortExpression;

    Long lastCouponId = request.getLastCouponId();

    switch (sortField) {
      case "name":
        sortExpression = coupon.name;
        if (request.getLastName() != null && lastCouponId != null) {
          if (asc) {
            cursor.and(coupon.name.gt(request.getLastName())
                .or(coupon.name.eq(request.getLastName())
                .and(coupon.id.lt(lastCouponId))));
          } else {
            cursor.and(coupon.name.lt(request.getLastName())
                .or(coupon.name.eq(request.getLastName())
                    .and(coupon.id.gt(lastCouponId))));
          }
        }
        break;

      case "startDate":
        sortExpression = coupon.startDate;
        if (request.getLastStartDate() != null && lastCouponId != null) {
          if (asc) {
            cursor.and(coupon.startDate.gt(request.getLastStartDate())
                .or(coupon.startDate.eq(request.getLastStartDate())
                    .and(coupon.id.lt(lastCouponId))));
          } else {
            cursor.and(coupon.startDate.lt(request.getLastStartDate())
                .or(coupon.startDate.eq(request.getLastStartDate())
                    .and(coupon.id.gt(lastCouponId))));
          }
        }
        break;

      case "endDate":
        sortExpression = coupon.endDate;
        if (request.getLastEndDate() != null && lastCouponId != null) {
          if (asc) {
            cursor.and(coupon.endDate.gt(request.getLastEndDate())
                .or(coupon.endDate.eq(request.getLastEndDate())
                    .and(coupon.id.lt(lastCouponId))));
          } else {
            cursor.and(coupon.endDate.lt(request.getLastEndDate())
                .or(coupon.endDate.eq(request.getLastEndDate())
                    .and(coupon.id.gt(lastCouponId))));
          }
        }
        break;

      case "createdAt":
        sortExpression = coupon.createdAt;
        if (request.getLastCreatedAt() != null && lastCouponId != null) {
          if (asc) {
            cursor.and(coupon.createdAt.gt(request.getLastCreatedAt())
                .or(coupon.createdAt.eq(request.getLastCreatedAt())
                    .and(coupon.id.lt(lastCouponId))));
          } else {
            cursor.and(coupon.createdAt.lt(request.getLastCreatedAt())
                .or(coupon.createdAt.eq(request.getLastCreatedAt())
                    .and(coupon.id.gt(lastCouponId))));
          }
        }
        break;

      default:
        sortExpression = coupon.id;
        if (lastCouponId != null) {
          cursor.and(asc ? coupon.id.gt(lastCouponId) : coupon.id.lt(lastCouponId));
        }
        break;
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
