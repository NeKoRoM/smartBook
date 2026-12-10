package com.facebook.ads.redexgen.core;

import android.util.SparseArray;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.GB */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8030GB {
    public C8024G5 A00;
    public C8026G7 A01;
    public final int A02;
    public final int A03;
    public final SparseArray<C8028G9> A08 = new SparseArray<>();
    public final SparseArray<C8023G4> A06 = new SparseArray<>();
    public final SparseArray<C8025G6> A07 = new SparseArray<>();
    public final SparseArray<C8023G4> A04 = new SparseArray<>();
    public final SparseArray<C8025G6> A05 = new SparseArray<>();

    public C8030GB(int i3, int i4) {
        this.A03 = i3;
        this.A02 = i4;
    }

    public final void A00() {
        this.A08.clear();
        this.A06.clear();
        this.A07.clear();
        this.A04.clear();
        this.A05.clear();
        this.A00 = null;
        this.A01 = null;
    }
}
