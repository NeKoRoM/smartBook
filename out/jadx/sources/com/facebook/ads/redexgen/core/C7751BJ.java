package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.BJ */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C7751BJ extends Thread {
    public final /* synthetic */ AbstractC9177Yu A00;

    public C7751BJ(AbstractC9177Yu abstractC9177Yu) {
        this.A00 = abstractC9177Yu;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A00.A0M();
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
