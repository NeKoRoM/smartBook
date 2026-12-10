package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ia */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC8175Ia implements Runnable {
    public final /* synthetic */ C7749BH A00;
    public final /* synthetic */ C8182Ih A01;

    public RunnableC8175Ia(C8182Ih c8182Ih, C7749BH c7749bh) {
        this.A01 = c8182Ih;
        this.A00 = c7749bh;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A01.A01.ADz(this.A00);
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
