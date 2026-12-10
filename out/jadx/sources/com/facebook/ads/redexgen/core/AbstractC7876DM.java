package com.facebook.ads.redexgen.core;

import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.DM */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC7876DM extends AbstractC9178Yv implements InterfaceC8012Ft {
    public long A00;
    public InterfaceC8012Ft A01;

    public abstract void A08();

    @Override // com.facebook.ads.redexgen.core.AbstractC7744BC
    public final void A07() {
        super.A07();
        this.A01 = null;
    }

    public final void A09(long j3, InterfaceC8012Ft interfaceC8012Ft, long j4) {
        super.A01 = j3;
        this.A01 = interfaceC8012Ft;
        if (j4 == Long.MAX_VALUE) {
            j4 = super.A01;
        }
        this.A00 = j4;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8012Ft
    public final List<C8011Fs> A6x(long j3) {
        return this.A01.A6x(j3 - this.A00);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8012Ft
    public final long A7O(int i3) {
        return this.A01.A7O(i3) + this.A00;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8012Ft
    public final int A7P() {
        return this.A01.A7P();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8012Ft
    public final int A7r(long j3) {
        return this.A01.A7r(j3 - this.A00);
    }
}
