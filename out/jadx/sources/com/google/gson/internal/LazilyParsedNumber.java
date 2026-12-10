package com.google.gson.internal;

import java.math.BigDecimal;

/* JADX INFO: loaded from: classes10.dex */
public final class LazilyParsedNumber extends Number {

    /* JADX INFO: renamed from: b */
    private final String f92732b;

    public LazilyParsedNumber(String str) {
        this.f92732b = str;
    }

    /* JADX INFO: renamed from: a */
    private BigDecimal m87199a() {
        return NumberLimits.m87217b(this.f92732b);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return Double.parseDouble(this.f92732b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LazilyParsedNumber) {
            return this.f92732b.equals(((LazilyParsedNumber) obj).f92732b);
        }
        return false;
    }

    @Override // java.lang.Number
    public float floatValue() {
        return Float.parseFloat(this.f92732b);
    }

    public int hashCode() {
        return this.f92732b.hashCode();
    }

    @Override // java.lang.Number
    public int intValue() {
        try {
            try {
                return Integer.parseInt(this.f92732b);
            } catch (NumberFormatException unused) {
                return (int) Long.parseLong(this.f92732b);
            }
        } catch (NumberFormatException unused2) {
            return m87199a().intValue();
        }
    }

    @Override // java.lang.Number
    public long longValue() {
        try {
            return Long.parseLong(this.f92732b);
        } catch (NumberFormatException unused) {
            return m87199a().longValue();
        }
    }

    public String toString() {
        return this.f92732b;
    }
}
