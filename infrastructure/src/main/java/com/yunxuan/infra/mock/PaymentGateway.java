package com.yunxuan.infra.mock;

/**
 * 支付网关端口。演示版提供 Mock 实现，
 * 生产环境可替换为微信支付/支付宝适配器。
 */
public interface PaymentGateway {
    PayResult charge(String orderNo, java.math.BigDecimal amount);

    record PayResult(boolean success, String transactionId, String message) {}
}
