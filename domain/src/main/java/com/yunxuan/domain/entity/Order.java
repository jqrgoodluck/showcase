package com.yunxuan.domain.entity;

import com.yunxuan.common.BizException;
import com.yunxuan.common.ResultCode;
import com.yunxuan.common.util.IdWorker;
import com.yunxuan.domain.order.OrderStatus;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * 订单聚合根。封装状态流转与金额计算等核心业务规则，
 * 不依赖任何框架与基础设施，体现 DDD 领域驱动设计。
 */
@Data
public class Order {
    private String id;
    private String orderNo;
    private String userId;
    private OrderStatus status;
    private List<OrderItem> items = new ArrayList<>();
    private BigDecimal goodsAmount = BigDecimal.ZERO;
    private BigDecimal discount = BigDecimal.ZERO;
    private BigDecimal freight = BigDecimal.ZERO;
    private BigDecimal total = BigDecimal.ZERO;
    private String couponId;
    private String receiverName;
    private String receiverPhone;
    private String receiverAddress;
    private LocalDateTime createTime;
    private LocalDateTime payTime;
    private String fulfillmentCode;

    public static Order create(String userId, List<OrderItem> items, String couponId) {
        Order o = new Order();
        o.id = IdWorker.next("O");
        o.orderNo = "EC" + IdWorker.next("");
        o.userId = userId;
        o.items = new ArrayList<>(items);
        o.status = OrderStatus.CREATED;
        o.couponId = couponId;
        o.createTime = LocalDateTime.now();
        o.goodsAmount = o.items.stream()
                .map(OrderItem::subtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        o.total = o.goodsAmount;
        return o;
    }

    /** 应用优惠与运费后重算应付金额。 */
    public void applyPricing(BigDecimal discountAmount, BigDecimal freightFee) {
        this.discount = discountAmount == null ? BigDecimal.ZERO : discountAmount;
        this.freight = freightFee == null ? BigDecimal.ZERO : freightFee;
        this.total = this.goodsAmount.subtract(this.discount).add(this.freight);
        if (this.total.signum() < 0) {
            throw new BizException(ResultCode.REFUND_AMOUNT_INVALID, "订单金额计算异常");
        }
    }

    /** 支付：状态机校验 + 生成履约码。 */
    public void markPaid(String fulfillCode) {
        this.status.assertCanTransitionTo(OrderStatus.PAID);
        this.status = OrderStatus.PAID;
        this.payTime = LocalDateTime.now();
        this.fulfillmentCode = fulfillCode;
    }

    public void markClosed() {
        this.status.assertCanTransitionTo(OrderStatus.CLOSED);
        this.status = OrderStatus.CLOSED;
    }

    public boolean canRefund() {
        return status == OrderStatus.PAID || status == OrderStatus.SHIPPED || status == OrderStatus.RECEIVED;
    }
}
