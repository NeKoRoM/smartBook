package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.internal.CounterConfigurationReporterType;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Ai */
/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class AbstractC23348Ai {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f162961a;

    static {
        int[] iArr = new int[CounterConfigurationReporterType.values().length];
        f162961a = iArr;
        try {
            iArr[CounterConfigurationReporterType.MAIN.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f162961a[CounterConfigurationReporterType.MANUAL.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
