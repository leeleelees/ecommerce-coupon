package com.lee.commerce.coupondomain.repository;

import com.lee.commerce.coupondomain.entity.CouponTarget;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CouponTargetRepository extends JpaRepository<CouponTarget, Long> {

  void deleteByCouponId(Long couponId);

  List<CouponTarget> findByCouponIdIn(List<Long> couponId);

}
