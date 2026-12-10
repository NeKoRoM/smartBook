package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Eo */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC7947Eo implements Runnable {
    public final /* synthetic */ C7894Dg A00;

    public RunnableC7947Eo(C7894Dg c7894Dg) {
        this.A00 = c7894Dg;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            if (!this.A00.A0G) {
                this.A00.A08.ABd(this.A00);
            }
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
