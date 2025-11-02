package com.lee.commerce.coupondomain.service;

import com.lee.commerce.coupondomain.dto.CouponAvailableListResponse;
import com.lee.commerce.coupondomain.dto.CouponAvailableRequest;
import com.lee.commerce.coupondomain.dto.CouponAvailableResponse;
import com.lee.commerce.coupondomain.dto.CouponTargetDto;
import com.lee.commerce.coupondomain.repository.CouponTargetRepository;
import com.lee.commerce.coupondomain.repository.CouponUserQueryRepository;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CouponIssueService {

  private final CouponUserQueryRepository couponUserQueryRepository;
  private final CouponTargetRepository couponTargetRepository;

  @Transactional(readOnly = true)
  public CouponAvailableResponse getAvailableCoupons(CouponAvailableRequest request) {
    int actualLimit = Math.min(request.getLimit() != null ? request.getLimit() : 10, 100);
    int fetchSize = calculateFetchSize(actualLimit, request.getUserId() != null);

    List<CouponAvailableListResponse> coupons =
        couponUserQueryRepository.getAvailableCoupons(request, fetchSize);

    if (coupons.isEmpty()) {
      return buildEmptyResponse();
    }

    loadAndSetCouponTargets(coupons);

    if (request.getUserId() != null) {
      coupons = filterByUser(coupons, request.getUserId());
    }

    return buildPaginateResponse(coupons, actualLimit);
  }

  private int calculateFetchSize(int actualLimit, boolean hasUserId) {
    if (hasUserId) {
      return Math.min((actualLimit + 1) * 3, 300);
    }
    return actualLimit + 1;
  }

  private void loadAndSetCouponTargets(List<CouponAvailableListResponse> coupons) {
    List<Long> couponIds = coupons.stream()
        .map(CouponAvailableListResponse::getId)
        .toList();

    Map<Long, List<CouponTargetDto>> targetMap = couponTargetRepository
        .findByCouponIdIn(couponIds)
        .stream()
        .collect(Collectors.groupingBy(
            target -> target.getCoupon().getId(),
            Collectors.mapping(
                target -> CouponTargetDto.builder()
                        .targetType(target.getTargetType())
                        .targetValue(target.getTargetValue())
                        .build(),
                Collectors.toList())
        ));

    coupons.forEach(coupon ->
      coupon.setCouponTargets(targetMap.getOrDefault(coupon.getId(), List.of()))
    );
  }

  private List<CouponAvailableListResponse> filterByUser(
      List<CouponAvailableListResponse> coupons, Long userId) {
    List<Long> couponIds = coupons.stream()
        .map(CouponAvailableListResponse::getId)
        .toList();

    List<Long> issuedIds = couponUserQueryRepository.findIssuedCouponIds(userId, couponIds);

    return coupons.stream()
        .filter(coupon -> !issuedIds.contains(coupon.getId()))
        .filter(coupon -> isCouponApplicableToUser(coupon, userId))
        .toList();
  }

  private boolean isCouponApplicableToUser(CouponAvailableListResponse coupon, Long userId) {
    List<CouponTargetDto> targets = coupon.getCouponTargets();

    if (targets == null || targets.isEmpty()) {
      return true;
    }

    return targets.stream().anyMatch(target -> {
      switch (target.getTargetType()) {
        case ALL:
          return true;
        case FIRST_PURCHASE:
          return checkFirstPurchase(userId);
        case USER_LEVEL:
          return checkUserLevel(userId, target.getTargetValue());
        default:
          return false;
      }
    });
  }

  private boolean checkFirstPurchase(Long userId) {
    // TODO: Call User Service Api or Check Event
    return true;
  }

  private boolean checkUserLevel(Long userId, String requiredLevel) {
    // TODO: Call User Service Api or Check Event
    return true;
  }

  private CouponAvailableResponse buildEmptyResponse() {
    return CouponAvailableResponse.builder()
        .coupons(List.of())
        .hasNext(false)
        .nextCursor(null)
        .build();
  }

  private CouponAvailableResponse buildPaginateResponse(
      List<CouponAvailableListResponse> coupons, int actualLimit) {
    boolean hasNext = coupons.size() > actualLimit;

    if (hasNext) {
      coupons = coupons.subList(0, actualLimit);
    }

    Long nextCursor = hasNext && !coupons.isEmpty()
        ? coupons.get(coupons.size() - 1).getId()
        : null;

    return CouponAvailableResponse.builder()
        .coupons(coupons)
        .hasNext(hasNext)
        .nextCursor(nextCursor)
        .build();
  }

}
