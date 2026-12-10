package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4j */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C73594j {
    public int A00;
    public int A01;
    public int A02;
    public int A03;

    private final C73594j A00(AbstractC738256 abstractC738256, int i3) {
        View view = abstractC738256.A0H;
        this.A01 = view.getLeft();
        this.A03 = view.getTop();
        this.A02 = view.getRight();
        this.A00 = view.getBottom();
        return this;
    }

    public final C73594j A01(AbstractC738256 abstractC738256) {
        return A00(abstractC738256, 0);
    }
}
