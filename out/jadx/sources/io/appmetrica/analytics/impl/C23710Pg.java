package io.appmetrica.analytics.impl;

import java.util.HashMap;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Pg */
/* JADX INFO: loaded from: classes10.dex */
public final class C23710Pg {

    /* JADX INFO: renamed from: a */
    public final C23794T5 f163717a;

    /* JADX INFO: renamed from: b */
    public final boolean f163718b;

    /* JADX INFO: renamed from: c */
    public final int f163719c;

    /* JADX INFO: renamed from: d */
    public final HashMap f163720d;

    /* JADX INFO: renamed from: e */
    public final C23925Yg f163721e;

    public C23710Pg(C23794T5 c23794t5, boolean z2, int i3, HashMap map, C23925Yg c23925Yg) {
        this.f163717a = c23794t5;
        this.f163718b = z2;
        this.f163719c = i3;
        this.f163720d = map;
        this.f163721e = c23925Yg;
    }

    public final String toString() {
        return "ReportToSend(report=" + this.f163717a + ", serviceDataReporterType=" + this.f163719c + ", environment=" + this.f163721e + ", isCrashReport=" + this.f163718b + ", trimmedFields=" + this.f163720d + ')';
    }
}
