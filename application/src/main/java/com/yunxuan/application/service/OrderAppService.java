package com.yunxuan.application.service;

import com.yunxuan.common.BizException;
import com.yunxuan.common.ResultCode;
import com.yunxuan.common.util.IdWorker;
import com.yunxuan.domain.entity.*;
import com.yunxuan.domain.event.DomainEventPublisher;
import com.yunxuan.domain.event.OrderPaidEvent;
import com.yunxuan.domain.order.OrderStatus;
import com.yunxuan.domain.repository.*;
import com.yunxuan.domain.service.PricingService;
import com.yunxuan.infra.mock.PaymentGateway;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

/**
 * 订单用例。编排创建、定价、支付、退款等完整交易流程，
 * 并发布领域事件实现后续动作解耦。
 */
@Service
public class OrderAppService {
    private final OrderRepository orders;
    private final ProductRepository products;
    private final CouponRepository coupons;
    private final PricingService pricingService;
    private final PaymentGateway paymentGateway;
    private final DomainEventPublisher eventPublisher;

    public OrderAppService(OrderRepository orders, ProductRepository products,
                           CouponRepository coupons, PricingService pricingService,
                           PaymentGateway paymentGateway, DomainEventPublisher eventPublisher) {
        this.orders = orders;
        this.products = products;
        this.coupons = coupons;
        this.pricingService = pricingService;
        this.paymentGateway = paymentGateway;
        this.eventPublisher = eventPublisher;
    }

    /** 创建订单：校验库存 → 构造聚合 → 定价 → 落库。 */
    public Order create(String userId, List<CartLine> lines, String couponId) {
        List<OrderItem> items = new java.util.ArrayList<>();
        for (CartLine line : lines) {
            Product p = products.findById(line.productId())
                    .orElseThrow(() -> new BizException(ResultCode.PRODUCT_NOT_FOUND));
            if (!p.stockEnough(line.qty())) {
                throw new BizException(ResultCode.STOCK_NOT_ENOUGH);
            }
            items.add(OrderItem.builder()
                    .productId(p.getId()).productName(p.getName()).emoji(p.getEmoji())
                    .price(p.getPrice()).qty(line.qty()).build());
            p.reduceStock(line.qty());
            products.save(p);
        }
        Order order = Order.create(userId, items, couponId);
        Coupon coupon = couponId == null ? null
                : coupons.findById(couponId).orElse(null);
        pricingService.price(order, coupon, BigDecimal.valueOf(12));
        return orders.save(order);
    }

    /** 支付订单：调用网关 → 状态流转 → 发布事件。 */
    public Order pay(String orderId) {
        Order o = orders.findById(orderId)
                .orElseThrow(() -> new BizException(ResultCode.ORDER_NOT_FOUND));
        if (o.getStatus() != OrderStatus.CREATED) {
            throw new BizException(ResultCode.ORDER_STATUS_INVALID, "订单不是待支付状态");
        }
        PaymentGateway.PayResult result = paymentGateway.charge(o.getOrderNo(), o.getTotal());
        if (!result.success()) {
            throw new BizException(ResultCode.PAY_FAILED, result.message());
        }
        o.markPaid(IdWorker.next("QY"));
        orders.save(o);
        eventPublisher.publish(new OrderPaidEvent(o.getId(), o.getUserId()));
        return o;
    }

    public List<Order> listByUser(String userId) {
        return orders.findByUser(userId);
    }

    public List<Order> listAll() {
        return orders.findAll();
    }

    /** _cart 行命令对象_ */
    public record CartLine(String productId, int qty) {}
}
