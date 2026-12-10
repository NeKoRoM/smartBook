package com.facebook.ads.redexgen.core;

import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bB */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9315bB<K, V> extends AbstractC72532y<K, V> {
    public final /* synthetic */ C9314bA A00;

    public C9315bB(C9314bA c9314bA) {
        this.A00 = c9314bA;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC72532y
    public final int A04() {
        return ((C725631) this.A00).A00;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC72532y
    public final int A05(Object obj) {
        return this.A00.A08(obj);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC72532y
    public final int A06(Object obj) {
        return this.A00.A07(obj);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC72532y
    public final Map<K, V> A07() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC72532y
    public final Object A0B(int i3, int i4) {
        return this.A00.A02[(i3 << 1) + i4];
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC72532y
    public final V A0C(int i3, V value) {
        return this.A00.A0C(i3, value);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC72532y
    public final void A0D() {
        this.A00.clear();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC72532y
    public final void A0E(int i3) {
        this.A00.A0A(i3);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC72532y
    public final void A0F(K key, V value) {
        this.A00.put(key, value);
    }
}
