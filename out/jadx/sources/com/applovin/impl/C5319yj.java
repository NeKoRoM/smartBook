package com.applovin.impl;

import com.applovin.impl.mediation.C4680g;
import com.applovin.mediation.MaxError;

/* JADX INFO: renamed from: com.applovin.impl.yj */
/* JADX INFO: loaded from: classes7.dex */
public class C5319yj {

    /* JADX INFO: renamed from: a */
    private final C5356zj f60683a;

    /* JADX INFO: renamed from: b */
    private final String f60684b;

    /* JADX INFO: renamed from: c */
    private final String f60685c;

    /* JADX INFO: renamed from: d */
    private final String f60686d;

    /* JADX INFO: renamed from: e */
    private final MaxError f60687e;

    /* JADX INFO: renamed from: f */
    private final long f60688f;

    /* JADX INFO: renamed from: g */
    private final long f60689g;

    /* JADX INFO: renamed from: h */
    private final boolean f60690h;

    /* JADX INFO: renamed from: com.applovin.impl.yj$a */
    /* JADX INFO: loaded from: classes14.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo48060a(C5319yj c5319yj);
    }

    private C5319yj(C5356zj c5356zj, C4680g c4680g, String str, MaxError maxError, long j3, long j4) {
        this(c5356zj, str, maxError, j3, j4, c4680g != null ? c4680g.m50083i() : null, c4680g != null ? c4680g.m50075b() : null, false);
    }

    private C5319yj(C5356zj c5356zj, String str, MaxError maxError, long j3, long j4, String str2, String str3, boolean z2) {
        this.f60683a = c5356zj;
        this.f60686d = str;
        this.f60687e = maxError;
        this.f60688f = j3;
        this.f60689g = j4;
        this.f60684b = str2;
        this.f60685c = str3;
        this.f60690h = z2;
    }

    /* JADX INFO: renamed from: a */
    public static C5319yj m54169a(C5319yj c5319yj) {
        return new C5319yj(c5319yj.m54178f(), c5319yj.m54177e(), c5319yj.m54175c(), c5319yj.f60688f, c5319yj.f60689g, c5319yj.m54176d(), c5319yj.m54173a(), true);
    }

    /* JADX INFO: renamed from: a */
    public static C5319yj m54170a(C5356zj c5356zj, C4680g c4680g, MaxError maxError, long j3, long j4) {
        if (c5356zj != null) {
            return new C5319yj(c5356zj, c4680g, null, maxError, j3, j4);
        }
        throw new IllegalArgumentException("No spec specified");
    }

    /* JADX INFO: renamed from: a */
    public static C5319yj m54171a(C5356zj c5356zj, C4680g c4680g, String str, long j3, long j4) {
        if (c5356zj == null) {
            throw new IllegalArgumentException("No spec specified");
        }
        if (c4680g != null) {
            return new C5319yj(c5356zj, c4680g, str, null, j3, j4);
        }
        throw new IllegalArgumentException("No adapterWrapper specified");
    }

    /* JADX INFO: renamed from: a */
    public static C5319yj m54172a(C5356zj c5356zj, MaxError maxError) {
        return m54170a(c5356zj, (C4680g) null, maxError, -1L, -1L);
    }

    /* JADX INFO: renamed from: a */
    public String m54173a() {
        return this.f60685c;
    }

    /* JADX INFO: renamed from: b */
    public long m54174b() {
        return this.f60689g;
    }

    /* JADX INFO: renamed from: c */
    public MaxError m54175c() {
        return this.f60687e;
    }

    /* JADX INFO: renamed from: d */
    public String m54176d() {
        return this.f60684b;
    }

    /* JADX INFO: renamed from: e */
    public String m54177e() {
        return this.f60686d;
    }

    /* JADX INFO: renamed from: f */
    public C5356zj m54178f() {
        return this.f60683a;
    }

    /* JADX INFO: renamed from: g */
    public boolean m54179g() {
        return this.f60690h;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SignalCollectionResult{mSignalProviderSpec=");
        sb.append(this.f60683a);
        sb.append(", mSdkVersion='");
        sb.append(this.f60684b);
        sb.append('\'');
        sb.append(", mAdapterVersion='");
        sb.append(this.f60685c);
        sb.append('\'');
        sb.append(", mSignalDataLength='");
        String str = this.f60686d;
        sb.append(str != null ? str.length() : 0);
        sb.append('\'');
        sb.append(", mErrorMessage=");
        MaxError maxError = this.f60687e;
        sb.append(maxError != null ? maxError.getMessage() : "");
        sb.append('}');
        return sb.toString();
    }
}
