package com.facebook.ads.redexgen.core;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.AK */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7690AK {
    public int A00;
    public long A01;
    public Object A02;
    public Object A03;
    public long A04;
    public C7987FU A05;

    public final int A00() {
        return this.A05.A00;
    }

    public final int A01(int i3) {
        return this.A05.A04[i3].A00;
    }

    public final int A02(int i3) {
        return this.A05.A04[i3].A00();
    }

    public final int A03(int i3, int i4) {
        return this.A05.A04[i3].A01(i4);
    }

    public final int A04(long j3) {
        return this.A05.A00(j3);
    }

    public final int A05(long j3) {
        return this.A05.A01(j3);
    }

    public final long A06() {
        return this.A05.A01;
    }

    public final long A07() {
        return this.A01;
    }

    public final long A08() {
        return AbstractC76469b.A01(this.A04);
    }

    public final long A09(int i3) {
        return this.A05.A03[i3];
    }

    public final long A0A(int i3, int i4) {
        C7985FS c7985fs = this.A05.A04[i3];
        return c7985fs.A00 != -1 ? c7985fs.A02[i4] : C16907C.TIME_UNSET;
    }

    public final C7690AK A0B(Object obj, Object obj2, int i3, long j3, long j4) {
        return A0C(obj, obj2, i3, j3, j4, C7987FU.A06);
    }

    public final C7690AK A0C(Object obj, Object obj2, int i3, long j3, long j4, C7987FU c7987fu) {
        this.A02 = obj;
        this.A03 = obj2;
        this.A00 = i3;
        this.A01 = j3;
        this.A04 = j4;
        this.A05 = c7987fu;
        return this;
    }

    public final boolean A0D(int i3) {
        return !this.A05.A04[i3].A02();
    }

    public final boolean A0E(int i3, int i4) {
        C7985FS c7985fs = this.A05.A04[i3];
        return (c7985fs.A00 == -1 || c7985fs.A01[i4] == 0) ? false : true;
    }
}
