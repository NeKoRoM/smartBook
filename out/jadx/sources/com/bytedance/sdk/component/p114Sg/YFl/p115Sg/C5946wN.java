package com.bytedance.sdk.component.p114Sg.YFl.p115Sg;

import okio.Segment;

/* JADX INFO: renamed from: com.bytedance.sdk.component.Sg.YFl.Sg.wN */
/* JADX INFO: loaded from: classes10.dex */
final class C5946wN {
    boolean AlY;
    C5946wN DSW;

    /* JADX INFO: renamed from: Sg */
    int f63983Sg;
    final byte[] YFl;

    /* JADX INFO: renamed from: tN */
    int f63984tN;

    /* JADX INFO: renamed from: vc */
    C5946wN f63985vc;

    /* JADX INFO: renamed from: wN */
    boolean f63986wN;

    C5946wN() {
        this.YFl = new byte[Segment.SIZE];
        this.f63986wN = true;
        this.AlY = false;
    }

    C5946wN(byte[] bArr, int i3, int i4, boolean z2, boolean z3) {
        this.YFl = bArr;
        this.f63983Sg = i3;
        this.f63984tN = i4;
        this.AlY = z2;
        this.f63986wN = z3;
    }

    /* JADX INFO: renamed from: Sg */
    public final C5946wN m56848Sg() {
        C5946wN c5946wN = this.f63985vc;
        C5946wN c5946wN2 = c5946wN != this ? c5946wN : null;
        C5946wN c5946wN3 = this.DSW;
        if (c5946wN3 != null) {
            c5946wN3.f63985vc = c5946wN;
        }
        C5946wN c5946wN4 = this.f63985vc;
        if (c5946wN4 != null) {
            c5946wN4.DSW = c5946wN3;
        }
        this.f63985vc = null;
        this.DSW = null;
        return c5946wN2;
    }

    final C5946wN YFl() {
        this.AlY = true;
        return new C5946wN(this.YFl, this.f63983Sg, this.f63984tN, true, false);
    }

    public final C5946wN YFl(C5946wN c5946wN) {
        c5946wN.DSW = this;
        c5946wN.f63985vc = this.f63985vc;
        this.f63985vc.DSW = c5946wN;
        this.f63985vc = c5946wN;
        return c5946wN;
    }
}
