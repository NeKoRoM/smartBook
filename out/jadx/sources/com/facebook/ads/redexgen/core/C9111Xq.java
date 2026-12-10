package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xq */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9111Xq implements InterfaceC7798C6 {
    public long A00;
    public long A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;

    public C9111Xq(int i3, int i4, int i5, int i6, int i7, int i8) {
        this.A06 = i3;
        this.A07 = i4;
        this.A02 = i5;
        this.A04 = i6;
        this.A03 = i7;
        this.A05 = i8;
    }

    public final int A00() {
        return this.A07 * this.A03 * this.A06;
    }

    public final int A01() {
        return this.A04;
    }

    public final int A02() {
        return this.A05;
    }

    public final int A03() {
        return this.A06;
    }

    public final int A04() {
        return this.A07;
    }

    public final long A05(long j3) {
        long positionOffset = Math.max(0L, j3 - this.A01);
        long j4 = 1000000 * positionOffset;
        long positionOffset2 = this.A02;
        return j4 / positionOffset2;
    }

    public final void A06(long j3, long j4) {
        this.A01 = j3;
        this.A00 = j4;
    }

    public final boolean A07() {
        return (this.A01 == 0 || this.A00 == 0) ? false : true;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7798C6
    public final long A7F() {
        long j3 = 1000000 * (this.A00 / ((long) this.A04));
        long numFrames = this.A07;
        return j3 / numFrames;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7798C6
    public final C7797C5 A8H(long j3) {
        long j4 = (((long) this.A02) * j3) / 1000000;
        long positionOffset = this.A04;
        long j5 = j4 / positionOffset;
        long positionOffset2 = this.A04;
        long jA0E = AbstractC8161IK.A0E(j5 * positionOffset2, 0L, this.A00 - ((long) this.A04));
        long j6 = this.A01 + jA0E;
        long jA05 = A05(j6);
        C7799C7 seekPoint = new C7799C7(jA05, j6);
        if (jA05 >= j3 || jA0E == this.A00 - ((long) this.A04)) {
            return new C7797C5(seekPoint);
        }
        long seekTimeUs = ((long) this.A04) + j6;
        long seekPosition = A05(seekTimeUs);
        return new C7797C5(seekPoint, new C7799C7(seekPosition, seekTimeUs));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7798C6
    public final boolean A9h() {
        return true;
    }
}
