package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.RT */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC8721RT implements Runnable {
    public final /* synthetic */ C8724RW A00;

    public RunnableC8721RT(C8724RW c8724rw) {
        this.A00 = c8724rw;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A00.A09();
            this.A00.A04.removeCallbacks(this);
            this.A00.A04.postDelayed(this, 250L);
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
