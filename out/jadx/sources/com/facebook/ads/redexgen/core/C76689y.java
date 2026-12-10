package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9y */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C76689y {
    public final long A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final C7952Et A04;
    public final boolean A05;
    public final boolean A06;

    public C76689y(C7952Et c7952Et, long j3, long j4, long j5, long j6, boolean z2, boolean z3) {
        this.A04 = c7952Et;
        this.A03 = j3;
        this.A02 = j4;
        this.A00 = j5;
        this.A01 = j6;
        this.A06 = z2;
        this.A05 = z3;
    }

    public final C76689y A00(int i3) {
        return new C76689y(this.A04.A00(i3), this.A03, this.A02, this.A00, this.A01, this.A06, this.A05);
    }

    public final C76689y A01(long j3) {
        return new C76689y(this.A04, j3, this.A02, this.A00, this.A01, this.A06, this.A05);
    }
}
