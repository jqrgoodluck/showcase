package com.yunxuan.common;

import lombok.Data;

import java.io.Serializable;
import java.time.Instant;

/**
 * 统一响应包装。所有 Controller 返回值均使用本对象，
 * 保证前后端对成功/失败的解析方式一致。
 *
 * @param <T> 业务数据类型
 */
@Data
public class R<T> implements Serializable {

    private int code;
    private String message;
    private T data;
    private long timestamp;
    private String traceId;

    public static <T> R<T> ok(T data) {
        R<T> r = new R<>();
        r.code = ResultCode.SUCCESS.getCode();
        r.message = ResultCode.SUCCESS.getMessage();
        r.data = data;
        r.timestamp = Instant.now().toEpochMilli();
        r.traceId = TraceContext.get();
        return r;
    }

    public static <T> R<T> ok() {
        return ok(null);
    }

    public static <T> R<T> fail(int code, String message) {
        R<T> r = new R<>();
        r.code = code;
        r.message = message;
        r.timestamp = Instant.now().toEpochMilli();
        r.traceId = TraceContext.get();
        return r;
    }

    public static <T> R<T> fail(ResultCode rc) {
        return fail(rc.getCode(), rc.getMessage());
    }

    public boolean isSuccess() {
        return this.code == ResultCode.SUCCESS.getCode();
    }
}
