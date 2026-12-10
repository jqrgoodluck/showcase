package com.yunxuan.common.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * 金额值对象（演示版）。以「分」为单位存储，规避浮点误差。
 */
public final class Money {
    private final long cents;

    private Money(long cents) {
        this.cents = cents;
    }

    public static Money ofYuan(BigDecimal yuan) {
        return new Money(yuan.multiply(BigDecimal.valueOf(100))
                .setScale(0, RoundingMode.HALF_UP).longValue());
    }

    public static Money ofCents(long cents) {
        return new Money(cents);
    }

    public Money add(Money other) {
        return new Money(this.cents + other.cents);
    }

    public Money subtract(Money other) {
        return new Money(this.cents - other.cents);
    }

    public Money multiply(int times) {
        return new Money(this.cents * times);
    }

    public BigDecimal toYuan() {
        return BigDecimal.valueOf(cents).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
    }

    public long getCents() {
        return cents;
    }

    @Override
    public String toString() {
        return toYuan().toPlainString();
    }
}
