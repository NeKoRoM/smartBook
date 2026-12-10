package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.EF */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC7923EF implements Runnable {
    public final /* synthetic */ RunnableC7925EI A00;

    public RunnableC7923EF(RunnableC7925EI runnableC7925EI) {
        this.A00 = runnableC7925EI;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A00.A0H(5, 3);
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
