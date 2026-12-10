package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Am */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC7718Am implements Runnable {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C7719An A01;

    public RunnableC7718Am(C7719An c7719An, int i3) {
        this.A01 = c7719An;
        this.A00 = i3;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A01.A01.ABI(this.A00);
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
