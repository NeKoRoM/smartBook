package com.facebook.ads.redexgen.core;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.MH */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8399MH {
    public static C8399MH A02;
    public final C8977Vd A00;
    public final C8401MJ A01;

    public C8399MH(C9237Zs c9237Zs, Executor executor, C75808W c75808w) {
        this.A01 = new C8401MJ(c9237Zs);
        this.A00 = new C8977Vd(executor, c75808w, c9237Zs);
    }

    private void A00() {
        this.A01.A03(this.A00);
    }

    public static void A01(C9237Zs c9237Zs, Executor executor, C75808W c75808w) {
        if (!C8187Im.A1S(c9237Zs)) {
            return;
        }
        if (A02 == null) {
            A02 = new C8399MH(c9237Zs, executor, c75808w);
            A02.A00();
        } else {
            A02.A02(c75808w);
        }
    }

    private void A02(C75808W c75808w) {
        this.A00.A07(c75808w);
    }
}
