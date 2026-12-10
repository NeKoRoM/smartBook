package com.google.gson.internal;

import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes3.dex */
public class NumberLimits {
    /* JADX INFO: renamed from: a */
    private static void m87216a(String str) {
        if (str.length() <= 10000) {
            return;
        }
        throw new NumberFormatException("Number string too large: " + str.substring(0, 30) + "...");
    }

    /* JADX INFO: renamed from: b */
    public static BigDecimal m87217b(String str) {
        m87216a(str);
        BigDecimal bigDecimal = new BigDecimal(str);
        if (Math.abs(bigDecimal.scale()) < 10000) {
            return bigDecimal;
        }
        throw new NumberFormatException("Number has unsupported scale: " + str);
    }

    /* JADX INFO: renamed from: c */
    public static BigInteger m87218c(String str) {
        m87216a(str);
        return new BigInteger(str);
    }
}
