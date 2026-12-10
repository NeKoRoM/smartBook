package com.facebook.ads.redexgen.core;

import android.util.SparseArray;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.QD */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8643QD {
    public final SparseArray<int[]> A00 = new SparseArray<>();

    public final void A00(int i3, int[] iArr) {
        this.A00.put(i3, iArr);
    }

    public final boolean A01(int i3) {
        return this.A00.indexOfKey(i3) >= 0;
    }

    public final int[] A02(int i3) {
        return this.A00.get(i3);
    }
}
