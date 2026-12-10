package com.facebook.ads.redexgen.core;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Cj */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7837Cj {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final long A04;
    public final long A05;
    public final long A06;
    public final Format A07;
    public final long[] A08;
    public final long[] A09;
    public final C7838Ck[] A0A;

    public C7837Cj(int i3, int i4, long j3, long j4, long j5, Format format, int i5, C7838Ck[] c7838CkArr, int i6, long[] jArr, long[] jArr2) {
        this.A00 = i3;
        this.A03 = i4;
        this.A06 = j3;
        this.A05 = j4;
        this.A04 = j5;
        this.A07 = format;
        this.A02 = i5;
        this.A0A = c7838CkArr;
        this.A01 = i6;
        this.A08 = jArr;
        this.A09 = jArr2;
    }

    public final C7838Ck A00(int i3) {
        if (this.A0A == null) {
            return null;
        }
        return this.A0A[i3];
    }
}
