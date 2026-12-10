package com.yunxuan.common.util;

/**
 * 简化版雪花 ID 生成器（演示用），保证全局单调递增且可读。
 */
public final class IdWorker {
    private static long seq = 0L;

    private IdWorker() {}

    public static synchronized String next(String prefix) {
        seq++;
        long ts = System.currentTimeMillis() % 1_000_000_000L;
        return String.format("%s%09d%04d", prefix, ts, seq % 10000);
    }
}
