package com.lee.commerce.coupondomain.repository;

import com.lee.commerce.coupondomain.common.enums.*;
import com.lee.commerce.coupondomain.dto.CouponSearchRequest;
import com.lee.commerce.coupondomain.dto.CouponSearchResponse;
import com.lee.commerce.coupondomain.entity.Coupon;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.IntStream;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
class CouponQueryRepositoryTest {

    @Autowired
    private CouponRepository couponRepository;

    @Autowired
    private CouponQueryRepository couponQueryRepository;

    @BeforeEach
    void setUp() {
        couponRepository.deleteAll();

        List<Coupon> coupons = IntStream.rangeClosed(1, 30)
            .mapToObj(i -> Coupon.builder()
                .name("Coupon Name " + i)
                .discountType(i % 2 == 0 ? DiscountType.PERCENTAGE : DiscountType.FIXED_AMOUNT)
                .discountValue(BigDecimal.valueOf(10.00 + i))
                .minPurchasePrice(BigDecimal.valueOf(50.00 + i * 5))
                .maxDiscountPrice(BigDecimal.valueOf(200.00))
                .expirationType(ExpirationType.FIXED_PERIOD)
                .validDays(30)
                .startDate(LocalDateTime.now().minusDays(i))
                .endDate(LocalDateTime.now().plusDays(30))
                .perUserLimit(1)
                .totalQuantity(100 + i)
                .issuedQuantity(0)
                .usedQuantity(0)
                .couponStatus(i % 3 == 0 ? CouponStatus.EXPIRED : CouponStatus.ACTIVE)
                .build()
            )
            .peek(coupon -> {
                System.out.println("Generated Coupon --> Name: " + coupon.getName() +
                        ", DiscountType: " + coupon.getDiscountType() +
                        ", Status: " + coupon.getCouponStatus());
            })
            .toList();

        couponRepository.saveAll(coupons);
        couponRepository.flush();

        long count = couponRepository.count();
        System.out.println("=== Database Initialized with Total Coupons: " + count + " ===");
        assertThat(count).isEqualTo(30);
    }

    @Test
    @DisplayName("CouponStatus와 DiscountType 조건에 따른 페이징 테스트")
    void testSearchByStatusAndDiscountTypeWithPagination() {
        // Given
        CouponSearchRequest request = new CouponSearchRequest();
        request.setSortField("name");
        request.setSortDirection("asc");
        request.setCouponStatus(CouponStatus.ACTIVE);
        request.setDiscountType(DiscountType.FIXED_AMOUNT);
        request.setPage(0);
        request.setSize(3);

        IntStream.range(0, 3).forEach(page -> {
            request.setPage(page);

            // When
            Page<CouponSearchResponse> response = couponQueryRepository.searchCoupons(
                request,
                PageRequest.of(request.getPage(), request.getSize(), Sort.by(Sort.Direction.ASC, "name"))
            );

            System.out.println("==================================================================");
            System.out.println("현재 페이지(Page): " + page);
            System.out.println("데이터 크기(Size): " + response.getContent().size());
            response.getContent().forEach(coupon -> {
                System.out.println("Coupon --> Name: " + coupon.getName()
                        + ", DiscountType: " + coupon.getDiscountType()
                        + ", Status: " + coupon.getCouponStatus());
            });
            System.out.println("==================================================================");

            // Then
            assertThat(response).isNotNull();
            assertThat(response.getContent().size()).isLessThanOrEqualTo(3);
            assertThat(response.getContent().stream()
                .allMatch(coupon -> CouponStatus.ACTIVE.toString().equals(coupon.getCouponStatus().toString()) &&
                        DiscountType.FIXED_AMOUNT.toString().equals(coupon.getDiscountType().toString())))
                .isTrue();
        });
    }
}