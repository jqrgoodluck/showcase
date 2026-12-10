package com.yunxuan.domain.service;

import com.yunxuan.domain.entity.Coupon;
import com.yunxuan.domain.entity.Order;

import java.math.BigDecimal;

/**
 * 定价领域服务。采用策略模式计算不同优惠，
 * 领域规则集中管理，不散落在应用服务中。
 */
public class PricingService {

    /** 计算订单最终价格：商品金额 - 优惠 + 运费。 */
    public void price(Order order, Coupon coupon, BigDecimal freight) {
        BigDecimal discount = coupon == null
                ? BigDecimal.ZERO
                : coupon.discountFor(order.getGoodsAmount());
        order.applyPricing(discount, freight);
    }
}
