package com.lee.commerce.coupondomain.entity;

import com.lee.commerce.coupondomain.common.enums.CouponStatus;
import com.lee.commerce.coupondomain.common.enums.DiscountType;
import com.lee.commerce.coupondomain.common.enums.ExpirationType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.UpdateTimestamp;

@Table
@Entity
@Getter
@DynamicInsert
@DynamicUpdate
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Coupon {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  Long id;

  @Column(nullable = false)
  String name;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 20)
  DiscountType discountType;

  @Column(nullable = false)
  BigDecimal discountValue;

  @Column
  BigDecimal minPurchasePrice;

  @Column
  BigDecimal maxDiscountPrice;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 20)
  ExpirationType expirationType;

  @Column
  Integer validDays;

  @Column
  LocalDateTime startDate;

  @Column
  LocalDateTime endDate;

  @Column(nullable = false)
  Integer perUserLimit = 1;

  @Column
  Integer totalQuantity;

  @Column(nullable = false)
  Integer issuedQuantity = 0;

  @Column(nullable = false)
  Integer usedQuantity = 0;

  @Enumerated(EnumType.STRING)
  @Column(name = "status", nullable = false, length = 10)
  CouponStatus couponStatus;

  @CreationTimestamp
  @Column(nullable = false, updatable = false)
  LocalDateTime createdAt;

  @UpdateTimestamp
  @Column(nullable = false)
  LocalDateTime updatedAt;

  @Builder
  public Coupon(String name, DiscountType discountType, BigDecimal discountValue,
      BigDecimal minPurchasePrice, BigDecimal maxDiscountPrice, ExpirationType expirationType,
      Integer validDays, LocalDateTime startDate, LocalDateTime endDate, Integer perUserLimit,
      Integer totalQuantity, Integer issuedQuantity, Integer usedQuantity, CouponStatus couponStatus) {
    this.name = name;
    this.discountType = discountType;
    this.discountValue = discountValue;
    this.minPurchasePrice = minPurchasePrice;
    this.maxDiscountPrice = maxDiscountPrice;
    this.expirationType = expirationType;
    this.validDays = validDays;
    this.startDate = startDate;
    this.endDate = endDate;
    this.perUserLimit = perUserLimit;
    this.totalQuantity = totalQuantity;
    this.issuedQuantity = issuedQuantity;
    this.usedQuantity = usedQuantity;
    this.couponStatus = couponStatus;
      }

  public void setName(String name) {
    this.name = name;
  }

  public void setDiscountType(DiscountType discountType) {
    this.discountType = discountType;
  }

  public void setDiscountValue(BigDecimal discountValue) {
    this.discountValue = discountValue;
  }

  public void setMinPurchasePrice(BigDecimal minPurchasePrice) {
    this.minPurchasePrice = minPurchasePrice;
  }

  public void setMaxDiscountPrice(BigDecimal maxDiscountPrice) {
    this.maxDiscountPrice = maxDiscountPrice;
  }

  public void setExpirationType(ExpirationType expirationType) {
    this.expirationType = expirationType;
  }

  public void setValidDays(Integer validDays) {
    this.validDays = validDays;
  }

  public void setStartDate(LocalDateTime startDate) {
    this.startDate = startDate;
  }

  public void setEndDate(LocalDateTime endDate) {
    this.endDate = endDate;
  }

  public void setPerUserLimit(Integer perUserLimit) {
    this.perUserLimit = perUserLimit;
  }

  public void setTotalQuantity(Integer totalQuantity) {
    this.totalQuantity = totalQuantity;
  }

  public void setCouponStatus(CouponStatus couponStatus) {
    this.couponStatus = couponStatus;
  }

}
