package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Al */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC7717Al implements Runnable {
    public final /* synthetic */ C7719An A00;
    public final /* synthetic */ C7749BH A01;

    public RunnableC7717Al(C7719An c7719An, C7749BH c7749bh) {
        this.A00 = c7719An;
        this.A01 = c7749bh;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A01.A00();
            this.A00.A01.ABF(this.A01);
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
