package com.yunxuan.application.event;

import com.yunxuan.domain.event.OrderPaidEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

/**
 * 订单支付事件处理器。演示「履约 / 积分 / 通知」等后续动作
 * 如何通过事件解耦，与主流程无强依赖。
 */
@Component
public class OrderPaidHandler {
    private static final Logger log = LoggerFactory.getLogger(OrderPaidHandler.class);

    @EventListener
    public void on(OrderPaidEvent event) {
        log.info("[Handler] 订单 {} 支付成功，触发履约/积分/通知", event.getOrderId());
        // 生产环境可在此调用履约系统、积分服务、消息推送
    }
}
