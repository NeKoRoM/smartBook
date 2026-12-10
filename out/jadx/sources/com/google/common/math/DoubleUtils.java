package com.google.common.math;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
final class DoubleUtils {
    /* JADX INFO: renamed from: a */
    static double m81571a(double d3) {
        Preconditions.m79290d(!Double.isNaN(d3));
        return Math.max(d3, 0.0d);
    }

    /* JADX INFO: renamed from: b */
    static long m81572b(double d3) {
        Preconditions.m79291e(m81573c(d3), "not a normal value");
        int exponent = Math.getExponent(d3);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d3) & 4503599627370495L;
        return exponent == -1023 ? jDoubleToRawLongBits << 1 : jDoubleToRawLongBits | 4503599627370496L;
    }

    /* JADX INFO: renamed from: c */
    static boolean m81573c(double d3) {
        return Math.getExponent(d3) <= 1023;
    }
}
