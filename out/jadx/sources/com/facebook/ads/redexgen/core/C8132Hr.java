package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hr */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8132Hr {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final long A07;

    public C8132Hr(byte[] bArr, int i3) {
        C8144I3 c8144i3 = new C8144I3(bArr);
        c8144i3.A07(i3 * 8);
        this.A04 = c8144i3.A04(16);
        this.A02 = c8144i3.A04(16);
        this.A05 = c8144i3.A04(24);
        this.A03 = c8144i3.A04(24);
        this.A06 = c8144i3.A04(20);
        this.A01 = c8144i3.A04(3) + 1;
        this.A00 = c8144i3.A04(5) + 1;
        this.A07 = ((((long) c8144i3.A04(4)) & 15) << 32) | (((long) c8144i3.A04(32)) & 4294967295L);
    }

    public final int A00() {
        return this.A00 * this.A06;
    }

    public final long A01() {
        return (this.A07 * 1000000) / ((long) this.A06);
    }
}
