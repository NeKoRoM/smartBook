package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Q8 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC8638Q8 implements Runnable {
    public final /* synthetic */ C8855Te A00;

    public RunnableC8638Q8(C8855Te c8855Te) {
        this.A00 = c8855Te;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A00.A00.A0D(EnumC8215JE.A0Z);
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
