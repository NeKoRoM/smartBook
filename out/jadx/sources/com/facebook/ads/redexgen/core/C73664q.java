package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4q */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C73664q extends C7878DO implements Comparable<C73664q> {
    public long A00;

    public C73664q() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C73664q c73664q) {
        if (A04() != c73664q.A04()) {
            return A04() ? 1 : -1;
        }
        long j3 = ((C9179Yw) this).A00 - ((C9179Yw) c73664q).A00;
        if (j3 == 0) {
            long j4 = this.A00;
            long delta = c73664q.A00;
            j3 = j4 - delta;
            if (j3 == 0) {
                return 0;
            }
        }
        return j3 > 0 ? 1 : -1;
    }
}
