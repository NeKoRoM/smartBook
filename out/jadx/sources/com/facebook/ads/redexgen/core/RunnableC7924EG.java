package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.EG */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC7924EG implements Runnable {
    public final /* synthetic */ RunnableC7925EI A00;
    public final /* synthetic */ Throwable A01;

    public RunnableC7924EG(RunnableC7925EI runnableC7925EI, Throwable th) {
        this.A00 = runnableC7925EI;
        this.A01 = th;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            if (!this.A00.A0I(1, this.A01 != null ? 4 : 2, this.A01) && !this.A00.A0H(6, 3) && !this.A00.A0H(7, 0)) {
                throw new IllegalStateException();
            }
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
