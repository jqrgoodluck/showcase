package com.yunxuan.domain.event;

import com.yunxuan.common.util.IdWorker;
import lombok.Getter;

import java.time.LocalDateTime;

/**
 * 订单支付成功事件。用于解耦「支付」与「履约/通知/积分」等后续动作。
 */
@Getter
public class OrderPaidEvent implements DomainEvent {
    private final String eventId;
    private final String orderId;
    private final String userId;
    private final LocalDateTime occurredAt;

    public OrderPaidEvent(String orderId, String userId) {
        this.eventId = IdWorker.next("E");
        this.orderId = orderId;
        this.userId = userId;
        this.occurredAt = LocalDateTime.now();
    }

    @Override
    public String eventId() {
        return eventId;
    }

    @Override
    public LocalDateTime occurredAt() {
        return occurredAt;
    }
}
