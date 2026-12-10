package com.yunxuan.domain.repository;

import com.yunxuan.domain.entity.Coupon;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface CouponRepository {
    List<Coupon> findUsable(BigDecimal orderAmount);
    Optional<Coupon> findById(String id);
    List<Coupon> findAll();
    Coupon save(Coupon coupon);
}
