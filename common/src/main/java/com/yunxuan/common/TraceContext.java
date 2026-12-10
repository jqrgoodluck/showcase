package com.yunxuan.common;

/**
 * 轻量链路追踪上下文。演示用 ThreadLocal 实现，
 * 生产环境可无缝替换为 SkyWalking / Zipkin 的 MDC 实现。
 */
public final class TraceContext {
    private static final ThreadLocal<String> TRACE = new ThreadLocal<>();

    private TraceContext() {}

    public static void set(String id) {
        TRACE.set(id);
    }

    public static String get() {
        String id = TRACE.get();
        return id == null ? "" : id;
    }

    public static void clear() {
        TRACE.remove();
    }
}
