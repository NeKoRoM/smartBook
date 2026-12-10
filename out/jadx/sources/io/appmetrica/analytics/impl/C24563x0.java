package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.internal.CounterConfigurationReporterType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.x0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C24563x0 {

    /* JADX INFO: renamed from: a */
    public final String f165926a;

    /* JADX INFO: renamed from: b */
    public final String f165927b;

    /* JADX INFO: renamed from: c */
    public final CounterConfigurationReporterType f165928c;

    /* JADX INFO: renamed from: d */
    public final int f165929d;

    /* JADX INFO: renamed from: e */
    public final String f165930e;

    /* JADX INFO: renamed from: f */
    public final String f165931f;

    public C24563x0(String str, String str2, CounterConfigurationReporterType counterConfigurationReporterType, int i3, String str3, String str4) {
        this.f165926a = str;
        this.f165927b = str2;
        this.f165928c = counterConfigurationReporterType;
        this.f165929d = i3;
        this.f165930e = str3;
        this.f165931f = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C24563x0)) {
            return false;
        }
        C24563x0 c24563x0 = (C24563x0) obj;
        return Intrinsics.m151739e(this.f165926a, c24563x0.f165926a) && Intrinsics.m151739e(this.f165927b, c24563x0.f165927b) && this.f165928c == c24563x0.f165928c && this.f165929d == c24563x0.f165929d && Intrinsics.m151739e(this.f165930e, c24563x0.f165930e) && Intrinsics.m151739e(this.f165931f, c24563x0.f165931f);
    }

    public final int hashCode() {
        int iHashCode = (this.f165930e.hashCode() + ((this.f165929d + ((this.f165928c.hashCode() + ((this.f165927b.hashCode() + (this.f165926a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31;
        String str = this.f165931f;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "AppMetricaNativeCrashMetadata(apiKey=" + this.f165926a + ", packageName=" + this.f165927b + ", reporterType=" + this.f165928c + ", processID=" + this.f165929d + ", processSessionID=" + this.f165930e + ", errorEnvironment=" + this.f165931f + ')';
    }
}
