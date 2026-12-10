package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.internal.CounterConfigurationReporterType;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Bi */
/* JADX INFO: loaded from: classes5.dex */
public final class C23373Bi {

    /* JADX INFO: renamed from: a */
    public final String f163005a;

    /* JADX INFO: renamed from: b */
    public final Context f163006b;

    /* JADX INFO: renamed from: c */
    public final CounterConfigurationReporterType f163007c;

    /* JADX INFO: renamed from: d */
    public final C23448Ei f163008d;

    public C23373Bi(String str, Context context, CounterConfigurationReporterType counterConfigurationReporterType, C23448Ei c23448Ei) {
        this.f163005a = str;
        this.f163006b = context;
        int i3 = AbstractC23348Ai.f162961a[counterConfigurationReporterType.ordinal()];
        if (i3 == 1) {
            this.f163007c = CounterConfigurationReporterType.SELF_DIAGNOSTIC_MAIN;
        } else if (i3 != 2) {
            this.f163007c = null;
        } else {
            this.f163007c = CounterConfigurationReporterType.SELF_DIAGNOSTIC_MANUAL;
        }
        this.f163008d = c23448Ei;
    }
}
