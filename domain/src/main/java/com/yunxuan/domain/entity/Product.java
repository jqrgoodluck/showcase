package com.yunxuan.domain.entity;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * 商品聚合根。包含基础 SKU 信息与销售属性。
 */
@Data
@Builder
public class Product {
    private String id;
    private String name;
    private String categoryId;
    private BigDecimal price;
    private BigDecimal originPrice;
    private String emoji;
    private String description;
    private String notice;
    private List<String> specs;
    private String tag;
    private int stock;
    private int sales;
    private int status;

    public boolean onSale() {
        return status == 1 && stock > 0;
    }

    public boolean stockEnough(int qty) {
        return stock >= qty;
    }

    public void reduceStock(int qty) {
        if (!stockEnough(qty)) {
            throw new IllegalStateException("库存不足");
        }
        this.stock -= qty;
        this.sales += qty;
    }
}
