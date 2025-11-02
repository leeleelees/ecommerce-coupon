package com.lee.commerce.coupondomain.repository;

import static com.lee.commerce.coupondomain.entity.QCoupon.coupon;

import com.lee.commerce.coupondomain.dto.CouponSearchRequest;
import com.lee.commerce.coupondomain.dto.CouponSearchResponse;
import com.lee.commerce.coupondomain.dto.QCouponSearchResponse;
import com.lee.commerce.coupondomain.entity.QCoupon;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Order;
import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.jpa.impl.JPAQueryFactory;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;
import org.springframework.util.StringUtils;

@Repository
@RequiredArgsConstructor
public class CouponQueryRepository {

  private final JPAQueryFactory queryFactory;

  public Page<CouponSearchResponse> searchCoupons(CouponSearchRequest request, Pageable pageable) {
    QCoupon coupon = QCoupon.coupon;
    BooleanBuilder builder = new BooleanBuilder();
    
    if (StringUtils.hasText(request.getName())) {
        builder.and(coupon.name.containsIgnoreCase(request.getName()));
    }

    if (request.getDiscountType() != null) {
      builder.and(coupon.discountType.eq(request.getDiscountType()));
    }

    if (request.getDiscountValue() != null) {
      builder.and(coupon.discountValue.eq(request.getDiscountValue()));
    }

    if (request.getMinPurchasePrice() != null) {
      builder.and(coupon.minPurchasePrice.loe(request.getMinPurchasePrice()));
    }

    if (request.getMaxDiscountPrice() != null) {
      builder.and(coupon.maxDiscountPrice.eq(request.getMaxDiscountPrice()));
    }

    if (request.getExpirationType() != null) {
      builder.and(coupon.expirationType.eq(request.getExpirationType()));
    }

    if (request.getStartDate() != null && request.getEndDate() != null) {
      builder.and(coupon.startDate.loe(request.getEndDate())
          .and(coupon.endDate.goe(request.getStartDate())));
    } else if (request.getStartDate() != null) {
      builder.and(coupon.endDate.goe(request.getStartDate()));
    } else if (request.getEndDate() != null) {
      builder.and(coupon.startDate.loe(request.getEndDate()));
    }

    if (request.getTotalQuantity() != null) {
      builder.and(coupon.totalQuantity.eq(request.getTotalQuantity()));
    }

    if (request.getCouponStatus() != null) {
      builder.and(coupon.couponStatus.eq(request.getCouponStatus()));
    }

    OrderSpecifier<?>[] orderSpecifier = getOrderSpecifier(request);

    List<CouponSearchResponse> coupons = queryFactory
        .select(new QCouponSearchResponse(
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
            coupon.perUserLimit,
            coupon.totalQuantity,
            coupon.issuedQuantity,
            coupon.usedQuantity,
            coupon.couponStatus,
            coupon.createdAt,
            coupon.updatedAt
        ))
        .from(coupon)
        .where(builder)
        .orderBy(orderSpecifier)
        .offset(pageable.getOffset())
        .limit(pageable.getPageSize())
        .fetch();

    long total = queryFactory
        .select(coupon.count())
        .from(coupon)
        .where(builder)
        .fetchOne();

    return new PageImpl<>(coupons, pageable, total);
  }

  private OrderSpecifier<?>[] getOrderSpecifier(CouponSearchRequest request) {
    String sortField = request.getSortField() != null ? request.getSortField() : "createdAt";
    String sortDirection = request.getSortDirection() != null ? request.getSortDirection() : "desc";

    Order order = "asc".equalsIgnoreCase(sortDirection) ? Order.ASC : Order.DESC;
    OrderSpecifier<?> idDesc = new OrderSpecifier<>(Order.DESC, coupon.id);

    switch (sortField) {
      case "name":
        return new OrderSpecifier[]{new OrderSpecifier<>(order, coupon.name), idDesc};
      case "discountType":
        return new OrderSpecifier[]{new OrderSpecifier<>(order, coupon.discountType), idDesc};
      case "discountValue":
        return new OrderSpecifier[]{new OrderSpecifier<>(order, coupon.discountValue), idDesc};
      case "minPurchasePrice":
        return new OrderSpecifier[]{new OrderSpecifier<>(order, coupon.minPurchasePrice), idDesc};
      case "maxDiscountPrice":
        return new OrderSpecifier[]{new OrderSpecifier<>(order, coupon.maxDiscountPrice), idDesc};
      case "expirationType":
        return new OrderSpecifier[]{new OrderSpecifier<>(order, coupon.expirationType), idDesc};
      case "startDate":
        return new OrderSpecifier[]{new OrderSpecifier<>(order, coupon.startDate), idDesc};
      case "endDate":
        return new OrderSpecifier[]{new OrderSpecifier<>(order, coupon.endDate), idDesc};
      case "totalQuantity":
        return new OrderSpecifier[]{new OrderSpecifier<>(order, coupon.totalQuantity), idDesc};
      case "couponStatus":
        return new OrderSpecifier[]{new OrderSpecifier<>(order, coupon.couponStatus), idDesc};
      default:
        return new OrderSpecifier[]{new OrderSpecifier<>(order, coupon.createdAt), idDesc};
    }

  }

}
