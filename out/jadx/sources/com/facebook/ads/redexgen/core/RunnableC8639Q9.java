package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Q9 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC8639Q9 implements Runnable {
    public final /* synthetic */ C76459a A00;

    public RunnableC8639Q9(C76459a c76459a) {
        this.A00 = c76459a;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            ((AbstractC8867Tq) this.A00).A08.A4P(((AbstractC8867Tq) this.A00).A09.A7I());
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
