package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.HF */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class RunnableC8094HF implements Runnable {
    public final InterfaceC8093HE A00;

    public RunnableC8094HF(InterfaceC8093HE interfaceC8093HE) {
        this.A00 = interfaceC8093HE;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A00.ACX();
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
