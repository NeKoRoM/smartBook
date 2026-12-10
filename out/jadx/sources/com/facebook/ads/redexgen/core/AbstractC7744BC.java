package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.BC */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC7744BC {
    public int A00;

    public final void A00(int i3) {
        this.A00 |= i3;
    }

    public final void A01(int i3) {
        this.A00 &= i3 ^ (-1);
    }

    public final void A02(int i3) {
        this.A00 = i3;
    }

    public final boolean A03() {
        return A06(Integer.MIN_VALUE);
    }

    public final boolean A04() {
        return A06(4);
    }

    public final boolean A05() {
        return A06(1);
    }

    public final boolean A06(int i3) {
        return (this.A00 & i3) == i3;
    }

    public void A07() {
        this.A00 = 0;
    }
}
