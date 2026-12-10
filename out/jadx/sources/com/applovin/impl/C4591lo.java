package com.applovin.impl;

/* JADX INFO: renamed from: com.applovin.impl.lo */
/* JADX INFO: loaded from: classes6.dex */
public final class C4591lo {

    /* JADX INFO: renamed from: a */
    public final int f56126a;

    /* JADX INFO: renamed from: b */
    public final int f56127b;

    /* JADX INFO: renamed from: c */
    public final long f56128c;

    /* JADX INFO: renamed from: d */
    public final long f56129d;

    /* JADX INFO: renamed from: e */
    public final long f56130e;

    /* JADX INFO: renamed from: f */
    public final C4318e9 f56131f;

    /* JADX INFO: renamed from: g */
    public final int f56132g;

    /* JADX INFO: renamed from: h */
    public final long[] f56133h;

    /* JADX INFO: renamed from: i */
    public final long[] f56134i;

    /* JADX INFO: renamed from: j */
    public final int f56135j;

    /* JADX INFO: renamed from: k */
    private final C4729mo[] f56136k;

    public C4591lo(int i3, int i4, long j3, long j4, long j5, C4318e9 c4318e9, int i5, C4729mo[] c4729moArr, int i6, long[] jArr, long[] jArr2) {
        this.f56126a = i3;
        this.f56127b = i4;
        this.f56128c = j3;
        this.f56129d = j4;
        this.f56130e = j5;
        this.f56131f = c4318e9;
        this.f56132g = i5;
        this.f56136k = c4729moArr;
        this.f56135j = i6;
        this.f56133h = jArr;
        this.f56134i = jArr2;
    }

    /* JADX INFO: renamed from: a */
    public C4729mo m49599a(int i3) {
        C4729mo[] c4729moArr = this.f56136k;
        if (c4729moArr == null) {
            return null;
        }
        return c4729moArr[i3];
    }
}
