package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.P3 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC8571P3 implements Runnable {
    public final /* synthetic */ C8903UQ A00;

    public RunnableC8571P3(C8903UQ c8903uq) {
        this.A00 = c8903uq;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            if (!this.A00.A0O) {
                return;
            }
            this.A00.A0N();
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
