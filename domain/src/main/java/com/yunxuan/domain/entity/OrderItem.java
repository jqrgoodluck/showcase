package com.yunxuan.domain.entity;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 订单行。属于 Order 聚合内部的实体。
 */
@Data
@Builder
public class OrderItem {
    private String productId;
    private String productName;
    private String emoji;
    private BigDecimal price;
    private int qty;

    public BigDecimal subtotal() {
        return price.multiply(BigDecimal.valueOf(qty));
    }
}
