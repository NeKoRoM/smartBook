package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.FE */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7973FE {
    public C7973FE A00;
    public C8069Gq A01;
    public boolean A02;
    public final long A03;
    public final long A04;

    public C7973FE(long j3, int i3) {
        this.A04 = j3;
        this.A03 = ((long) i3) + j3;
    }

    public final int A00(long j3) {
        return ((int) (j3 - this.A04)) + this.A01.A00;
    }

    public final C7973FE A01() {
        this.A01 = null;
        C7973FE c7973fe = this.A00;
        this.A00 = null;
        return c7973fe;
    }

    public final void A02(C8069Gq c8069Gq, C7973FE c7973fe) {
        this.A01 = c8069Gq;
        this.A00 = c7973fe;
        this.A02 = true;
    }
}
