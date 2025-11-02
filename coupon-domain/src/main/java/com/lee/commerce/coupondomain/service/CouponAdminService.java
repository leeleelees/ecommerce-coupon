package com.lee.commerce.coupondomain.service;

import com.lee.commerce.coupondomain.common.exception.ServiceException;
import com.lee.commerce.coupondomain.common.exception.ServiceExceptionCode;
import com.lee.commerce.coupondomain.dto.CouponCreateRequest;
import com.lee.commerce.coupondomain.dto.CouponCreateResponse;
import com.lee.commerce.coupondomain.dto.CouponSearchRequest;
import com.lee.commerce.coupondomain.dto.CouponSearchResponse;
import com.lee.commerce.coupondomain.dto.CouponUpdateRequest;
import com.lee.commerce.coupondomain.dto.CouponUpdateResponse;
import com.lee.commerce.coupondomain.entity.Coupon;
import com.lee.commerce.coupondomain.entity.CouponTarget;
import com.lee.commerce.coupondomain.mapper.CouponMapper;
import com.lee.commerce.coupondomain.repository.CouponQueryRepository;
import com.lee.commerce.coupondomain.repository.CouponRepository;
import com.lee.commerce.coupondomain.repository.CouponTargetRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CouponAdminService {

  private final CouponRepository couponRepository;
  private final CouponQueryRepository couponQueryRepository;
  private final CouponTargetRepository couponTargetRepository;
  private final CouponMapper couponMapper;

  @Transactional
  public CouponCreateResponse createCoupon(CouponCreateRequest request) {
    Coupon coupon = couponMapper.toCreateEntity(request);
    Coupon savedCoupon = couponRepository.save(coupon);

    List<CouponTarget> targets = request.getCouponTargets().stream()
            .map(targetDto -> new CouponTarget(savedCoupon, targetDto.getTargetType(), targetDto.getTargetValue()))
            .toList();
    couponTargetRepository.saveAll(targets);

    return couponMapper.toCreateResponse(savedCoupon, request.getCouponTargets());
  }

  @Transactional
  public CouponUpdateResponse updateCoupon(Long couponId, CouponUpdateRequest request) {
      Coupon coupon = couponRepository.findById(couponId)
              .orElseThrow(() -> new ServiceException(ServiceExceptionCode.NOT_FOUND_COUPON));

      couponMapper.toUpdateEntity(request, coupon);
      Coupon updatedCoupon = couponRepository.save(coupon);

      couponTargetRepository.deleteByCouponId(couponId);

      if (request.getCouponTargets() != null && !request.getCouponTargets().isEmpty()) {
          List<CouponTarget> targets = request.getCouponTargets().stream()
                  .map(targetDto -> new CouponTarget(
                          updatedCoupon,
                          targetDto.getTargetType(),
                          targetDto.getTargetValue()))
                  .toList();
          couponTargetRepository.saveAll(targets);
      }

      return couponMapper.toUpdateResponse(updatedCoupon, request.getCouponTargets());
  }

  @Transactional
  public void deleteCoupon(Long couponId) {
      if (!couponRepository.existsById(couponId)) {
          throw new ServiceException(ServiceExceptionCode.NOT_FOUND_COUPON);
      }

      couponTargetRepository.deleteByCouponId(couponId);

      couponRepository.deleteById(couponId);
  }

  @Transactional
  public Page<CouponSearchResponse> searchCoupons(CouponSearchRequest request, Pageable pageable) {
    return couponQueryRepository.searchCoupons(request, pageable);
  }
}
