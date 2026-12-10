package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashSource;
import kotlin.jvm.internal.Intrinsics;
import p012b.AbstractC3742q;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.w0 */
/* JADX INFO: loaded from: classes11.dex */
public final class C24537w0 {

    /* JADX INFO: renamed from: a */
    public final NativeCrashSource f165885a;

    /* JADX INFO: renamed from: b */
    public final String f165886b;

    /* JADX INFO: renamed from: c */
    public final String f165887c;

    /* JADX INFO: renamed from: d */
    public final String f165888d;

    /* JADX INFO: renamed from: e */
    public final long f165889e;

    /* JADX INFO: renamed from: f */
    public final C24563x0 f165890f;

    public C24537w0(NativeCrashSource nativeCrashSource, String str, String str2, String str3, long j3, C24563x0 c24563x0) {
        this.f165885a = nativeCrashSource;
        this.f165886b = str;
        this.f165887c = str2;
        this.f165888d = str3;
        this.f165889e = j3;
        this.f165890f = c24563x0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C24537w0)) {
            return false;
        }
        C24537w0 c24537w0 = (C24537w0) obj;
        return this.f165885a == c24537w0.f165885a && Intrinsics.m151739e(this.f165886b, c24537w0.f165886b) && Intrinsics.m151739e(this.f165887c, c24537w0.f165887c) && Intrinsics.m151739e(this.f165888d, c24537w0.f165888d) && this.f165889e == c24537w0.f165889e && Intrinsics.m151739e(this.f165890f, c24537w0.f165890f);
    }

    public final int hashCode() {
        return this.f165890f.hashCode() + ((AbstractC3742q.m42684a(this.f165889e) + ((this.f165888d.hashCode() + ((this.f165887c.hashCode() + ((this.f165886b.hashCode() + (this.f165885a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AppMetricaNativeCrash(source=" + this.f165885a + ", handlerVersion=" + this.f165886b + ", uuid=" + this.f165887c + ", dumpFile=" + this.f165888d + ", creationTime=" + this.f165889e + ", metadata=" + this.f165890f + ')';
    }
}
