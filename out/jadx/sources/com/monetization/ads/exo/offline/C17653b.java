package com.monetization.ads.exo.offline;

import com.yandex.mobile.ads.impl.C21988le;
import com.yandex.mobile.ads.impl.x00;

/* JADX INFO: renamed from: com.monetization.ads.exo.offline.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C17653b {

    /* JADX INFO: renamed from: a */
    public final DownloadRequest f127637a;

    /* JADX INFO: renamed from: b */
    public final int f127638b;

    /* JADX INFO: renamed from: c */
    public final long f127639c;

    /* JADX INFO: renamed from: d */
    public final long f127640d;

    /* JADX INFO: renamed from: e */
    public final long f127641e;

    /* JADX INFO: renamed from: f */
    public final int f127642f;

    /* JADX INFO: renamed from: g */
    public final int f127643g;

    /* JADX INFO: renamed from: h */
    final x00 f127644h;

    public C17653b(DownloadRequest downloadRequest, int i3, long j3, long j4, long j5, int i4, int i5, x00 x00Var) {
        C21988le.m138527a(x00Var);
        boolean z2 = false;
        C21988le.m138531a((i5 == 0) == (i3 != 4));
        if (i4 != 0) {
            if (i3 != 2 && i3 != 0) {
                z2 = true;
            }
            C21988le.m138531a(z2);
        }
        this.f127637a = downloadRequest;
        this.f127638b = i3;
        this.f127639c = j3;
        this.f127640d = j4;
        this.f127641e = j5;
        this.f127642f = i4;
        this.f127643g = i5;
        this.f127644h = x00Var;
    }
}
