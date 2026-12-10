package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nz */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC8505Nz implements Runnable {
    public final /* synthetic */ C8506O0 A00;
    public final /* synthetic */ InterfaceC8507O1 A01;

    public RunnableC8505Nz(C8506O0 c8506o0, InterfaceC8507O1 interfaceC8507O1) {
        this.A00 = c8506o0;
        this.A01 = interfaceC8507O1;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A01.ABD();
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
