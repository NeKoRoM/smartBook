package com.facebook.ads.redexgen.core;

import android.util.SparseArray;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4v */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C73714v {
    public SparseArray<C73704u> A00 = new SparseArray<>();
    public int A01 = 0;

    private final long A00(long j3, long j4) {
        if (j3 == 0) {
            return j4;
        }
        return ((j3 / 4) * 3) + (j4 / 4);
    }

    private C73704u A01(int i3) {
        C73704u c73704u = this.A00.get(i3);
        if (c73704u == null) {
            C73704u c73704u2 = new C73704u();
            this.A00.put(i3, c73704u2);
            return c73704u2;
        }
        return c73704u;
    }

    private final void A02() {
        for (int i3 = 0; i3 < i; i3++) {
            this.A00.valueAt(i3).A03.clear();
        }
    }

    public final AbstractC738256 A03(int i3) {
        C73704u c73704u = this.A00.get(i3);
        if (c73704u != null && !c73704u.A03.isEmpty()) {
            ArrayList<AbstractC738256> arrayList = c73704u.A03;
            return arrayList.remove(arrayList.size() - 1);
        }
        return null;
    }

    public final void A04() {
        this.A01--;
    }

    public final void A05(int i3, long j3) {
        C73704u c73704uA01 = A01(i3);
        c73704uA01.A01 = A00(c73704uA01.A01, j3);
    }

    public final void A06(int i3, long j3) {
        C73704u c73704uA01 = A01(i3);
        c73704uA01.A02 = A00(c73704uA01.A02, j3);
    }

    public final void A07(AbstractC73524c abstractC73524c) {
        this.A01++;
    }

    public final void A08(AbstractC73524c abstractC73524c, AbstractC73524c abstractC73524c2, boolean z2) {
        if (abstractC73524c != null) {
            A04();
        }
        if (!z2 && this.A01 == 0) {
            A02();
        }
        if (abstractC73524c2 != null) {
            A07(abstractC73524c2);
        }
    }

    public final void A09(AbstractC738256 abstractC738256) {
        int iA0H = abstractC738256.A0H();
        ArrayList<AbstractC738256> arrayList = A01(iA0H).A03;
        int i3 = this.A00.get(iA0H).A00;
        int viewType = arrayList.size();
        if (i3 <= viewType) {
            return;
        }
        abstractC738256.A0Q();
        arrayList.add(abstractC738256);
    }

    public final boolean A0A(int i3, long j3, long j4) {
        long j5 = A01(i3).A01;
        return j5 == 0 || j3 + j5 < j4;
    }

    public final boolean A0B(int i3, long j3, long j4) {
        long j5 = A01(i3).A02;
        return j5 == 0 || j3 + j5 < j4;
    }
}
