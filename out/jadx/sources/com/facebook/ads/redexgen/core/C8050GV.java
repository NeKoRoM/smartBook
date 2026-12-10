package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.GV */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8050GV implements Comparable<C8050GV> {
    public final int A00;
    public final C8046GR A01;

    public C8050GV(int i3, C8046GR c8046gr) {
        this.A00 = i3;
        this.A01 = c8046gr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C8050GV c8050gv) {
        return this.A00 - c8050gv.A00;
    }
}
