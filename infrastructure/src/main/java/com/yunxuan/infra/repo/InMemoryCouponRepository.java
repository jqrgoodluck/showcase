package com.yunxuan.infra.repo;

import com.yunxuan.domain.entity.Coupon;
import com.yunxuan.domain.repository.CouponRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public class InMemoryCouponRepository
        extends InMemoryRepository<Coupon, String>
        implements CouponRepository {

    public InMemoryCouponRepository() {
        super(Coupon::getId);
    }

    @Override
    public List<Coupon> findUsable(BigDecimal orderAmount) {
        return findAll().stream()
                .filter(c -> orderAmount.compareTo(c.getThreshold()) >= 0)
                .toList();
    }
}
