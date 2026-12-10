package com.yandex.mobile.ads.impl;

import kotlin.jvm.JvmField;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* JADX INFO: loaded from: classes5.dex */
public final class wd0 {

    /* JADX INFO: renamed from: a */
    @JvmField
    public static final int f160488a;

    static {
        Duration.Companion companion = Duration.INSTANCE;
        DurationUnit durationUnit = DurationUnit.SECONDS;
        long jM158179s = DurationKt.m158179s(10, durationUnit);
        DurationUnit durationUnit2 = DurationUnit.MILLISECONDS;
        Duration.m158127N(jM158179s, durationUnit2);
        f160488a = Duration.m158127N(DurationKt.m158179s(30, durationUnit), durationUnit2);
        Duration.m158127N(DurationKt.m158179s(3, durationUnit), durationUnit2);
    }
}
