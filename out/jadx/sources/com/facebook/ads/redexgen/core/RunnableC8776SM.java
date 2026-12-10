package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.SM */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC8776SM implements Runnable {
    public final /* synthetic */ C8258Jx A00;

    public RunnableC8776SM(C8258Jx c8258Jx) {
        this.A00 = c8258Jx;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            C8258Jx.A03(this.A00);
            throw null;
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
