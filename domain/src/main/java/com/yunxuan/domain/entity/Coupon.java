package com.yunxuan.domain.entity;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 优惠券实体。支持满减与折扣两种类型。
 */
@Data
@Builder
public class Coupon {
    private String id;
    private String name;
    private String type;          // FULL_REDUCTION / DISCOUNT
    private BigDecimal threshold; // 使用门槛
    private BigDecimal value;     // 满减金额或折扣率
    private LocalDateTime expireTime;

    /** 计算该券在给定订单金额下可抵扣的金额。 */
    public BigDecimal discountFor(BigDecimal amount) {
        if (amount.compareTo(threshold) < 0) {
            return BigDecimal.ZERO;
        }
        if ("DISCOUNT".equalsIgnoreCase(type)) {
            return amount.multiply(BigDecimal.ONE.subtract(value));
        }
        return value;
    }
}
