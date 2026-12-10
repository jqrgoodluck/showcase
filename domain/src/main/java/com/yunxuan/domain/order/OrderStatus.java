package com.yunxuan.domain.order;

import com.yunxuan.common.BizException;
import com.yunxuan.common.ResultCode;

/**
 * 订单状态机。用枚举内聚状态流转规则，
 * 避免状态判断散落在各个 Service 中。
 */
public enum OrderStatus {
    CREATED("已创建"),
    PAID("已支付"),
    SHIPPED("已发货"),
    RECEIVED("已收货"),
    AFTER_SALE("售后中"),
    CLOSED("已关闭");

    private final String desc;

    OrderStatus(String desc) {
        this.desc = desc;
    }

    public String getDesc() {
        return desc;
    }

    /** 状态流转规则：返回该状态允许迁移到的下一个状态集合。 */
    public boolean canTransitionTo(OrderStatus next) {
        switch (this) {
            case CREATED:
                return next == PAID || next == CLOSED;
            case PAID:
                return next == SHIPPED || next == AFTER_SALE;
            case SHIPPED:
                return next == RECEIVED;
            case RECEIVED:
                return next == CLOSED;
            case AFTER_SALE:
                return next == CLOSED;
            case CLOSED:
            default:
                return false;
        }
    }

    public void assertCanTransitionTo(OrderStatus next) {
        if (!canTransitionTo(next)) {
            throw new BizException(ResultCode.ORDER_STATUS_INVALID,
                    "订单状态 " + this + " 不允许流转为 " + next);
        }
    }
}
