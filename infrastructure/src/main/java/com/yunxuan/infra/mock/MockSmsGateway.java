package com.yunxuan.infra.mock;

import org.springframework.stereotype.Component;

/**
 * 模拟短信网关：固定返回演示验证码 1234，不真实发送。
 */
@Component
public class MockSmsGateway implements SmsGateway {
    public static final String DEMO_CODE = "1234";

    @Override
    public String sendCode(String phone) {
        return DEMO_CODE;
    }
}
