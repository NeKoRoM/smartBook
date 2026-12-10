package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.En */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC7946En implements Runnable {
    public final /* synthetic */ C7894Dg A00;

    public RunnableC7946En(C7894Dg c7894Dg) {
        this.A00 = c7894Dg;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A00.A09();
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
