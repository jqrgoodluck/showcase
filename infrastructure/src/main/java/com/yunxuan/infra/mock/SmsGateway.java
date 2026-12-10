package com.yunxuan.infra.mock;

/**
 * 短信网关端口。
 */
public interface SmsGateway {
    String sendCode(String phone);
}
