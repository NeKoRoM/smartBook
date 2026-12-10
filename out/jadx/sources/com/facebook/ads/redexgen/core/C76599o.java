package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9o */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C76599o implements Comparable<C76599o> {
    public int A00;
    public long A01;
    public Object A02;
    public final C7683AD A03;

    public C76599o(C7683AD c7683ad) {
        this.A03 = c7683ad;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C76599o c76599o) {
        if ((this.A02 == null) != (c76599o.A02 == null)) {
            return this.A02 != null ? -1 : 1;
        }
        if (this.A02 == null) {
            return 0;
        }
        int i3 = this.A00 - c76599o.A00;
        if (i3 != 0) {
            return i3;
        }
        int comparePeriodIndex = AbstractC8161IK.A07(this.A01, c76599o.A01);
        return comparePeriodIndex;
    }

    public final void A01(int i3, long j3, Object obj) {
        this.A00 = i3;
        this.A01 = j3;
        this.A02 = obj;
    }
}
