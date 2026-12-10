package com.facebook.ads.redexgen.core;

import android.util.SparseArray;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.G9 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8028G9 {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final SparseArray<C8029GA> A09;
    public final boolean A0A;

    public C8028G9(int i3, boolean z2, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, SparseArray<C8029GA> sparseArray) {
        this.A03 = i3;
        this.A0A = z2;
        this.A08 = i4;
        this.A02 = i5;
        this.A04 = i6;
        this.A01 = i7;
        this.A00 = i8;
        this.A07 = i9;
        this.A06 = i10;
        this.A05 = i11;
        this.A09 = sparseArray;
    }

    public final void A00(C8028G9 c8028g9) {
        if (c8028g9 == null) {
            return;
        }
        SparseArray<C8029GA> sparseArray = c8028g9.A09;
        for (int i3 = 0; i3 < sparseArray.size(); i3++) {
            SparseArray<C8029GA> sparseArray2 = this.A09;
            int i4 = sparseArray.keyAt(i3);
            sparseArray2.put(i4, sparseArray.valueAt(i3));
        }
    }
}
