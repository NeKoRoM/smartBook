package com.yandex.metrica.impl.p356ob;

import java.math.BigDecimal;
import java.math.BigInteger;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.tm */
/* JADX INFO: loaded from: classes10.dex */
public final class C21031tm {

    /* JADX INFO: renamed from: a */
    private static final BigInteger f148829a = BigInteger.valueOf(Long.MAX_VALUE);

    /* JADX INFO: renamed from: b */
    private static final BigInteger f148830b = BigInteger.valueOf(Long.MIN_VALUE);

    /* JADX INFO: renamed from: a */
    public static final Pair m133075a(BigDecimal bigDecimal) {
        int i3 = -bigDecimal.scale();
        BigInteger bigIntegerUnscaledValue = bigDecimal.unscaledValue();
        Intrinsics.m151743i(bigIntegerUnscaledValue, "value.unscaledValue()");
        while (true) {
            if (bigIntegerUnscaledValue.compareTo(f148829a) <= 0 && bigIntegerUnscaledValue.compareTo(f148830b) >= 0) {
                return TuplesKt.m150704a(Long.valueOf(bigIntegerUnscaledValue.longValue()), Integer.valueOf(i3));
            }
            bigIntegerUnscaledValue = bigIntegerUnscaledValue.divide(BigInteger.TEN);
            Intrinsics.m151743i(bigIntegerUnscaledValue, "bigIntMantissa.divide(BigInteger.TEN)");
            i3++;
        }
    }
}
