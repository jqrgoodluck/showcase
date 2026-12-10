package com.yunxuan.infra.mock;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * 模拟支付网关：永远成功，返回虚构交易号。
 */
@Component
public class MockPaymentGateway implements PaymentGateway {
    @Override
    public PayResult charge(String orderNo, BigDecimal amount) {
        String txn = "MOCK" + UUID.randomUUID().toString().replace("-", "").substring(0, 16);
        return new PayResult(true, txn, "模拟支付成功");
    }
}
