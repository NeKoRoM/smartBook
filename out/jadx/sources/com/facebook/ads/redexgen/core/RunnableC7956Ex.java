package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ex */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC7956Ex implements Runnable {
    public final /* synthetic */ C7965F6 A00;
    public final /* synthetic */ InterfaceC7968F9 A01;

    public RunnableC7956Ex(C7965F6 c7965f6, InterfaceC7968F9 interfaceC7968F9) {
        this.A00 = c7965f6;
        this.A01 = interfaceC7968F9;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A01.ACi(this.A00.A00, this.A00.A01);
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
