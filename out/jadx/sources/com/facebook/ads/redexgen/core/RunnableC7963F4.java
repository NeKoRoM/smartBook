package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.F4 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC7963F4 implements Runnable {
    public final /* synthetic */ C7965F6 A00;
    public final /* synthetic */ C7967F8 A01;
    public final /* synthetic */ InterfaceC7968F9 A02;

    public RunnableC7963F4(C7965F6 c7965f6, InterfaceC7968F9 interfaceC7968F9, C7967F8 c7967f8) {
        this.A00 = c7965f6;
        this.A02 = interfaceC7968F9;
        this.A01 = c7967f8;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A02.ABn(this.A00.A00, this.A00.A01, this.A01);
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
