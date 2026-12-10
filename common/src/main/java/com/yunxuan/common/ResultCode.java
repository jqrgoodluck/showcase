package com.yunxuan.common;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 全局错误码。
 * 约定：0 成功；1xxx 参数/鉴权；2xxx 商品；3xxx 订单；4xxx 支付；5xxx 系统。
 */
@Getter
@AllArgsConstructor
public enum ResultCode {
    SUCCESS(0, "success"),

    BAD_REQUEST(1001, "请求参数错误"),
    UNAUTHORIZED(1002, "未登录或登录已失效"),
    FORBIDDEN(1003, "无权限访问"),
    NOT_FOUND(1004, "资源不存在"),

    PRODUCT_NOT_FOUND(2001, "商品不存在"),
    STOCK_NOT_ENOUGH(2002, "库存不足"),

    ORDER_NOT_FOUND(3001, "订单不存在"),
    ORDER_STATUS_INVALID(3002, "订单状态不允许该操作"),

    PAY_FAILED(4001, "支付失败"),
    REFUND_AMOUNT_INVALID(4002, "退款金额不合法"),

    SYSTEM_ERROR(5000, "系统繁忙，请稍后重试");

    private final int code;
    private final String message;
}
