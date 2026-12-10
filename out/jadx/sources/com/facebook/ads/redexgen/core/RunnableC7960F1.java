package com.facebook.ads.redexgen.core;

import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.F1 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC7960F1 implements Runnable {
    public final /* synthetic */ C7965F6 A00;
    public final /* synthetic */ C7966F7 A01;
    public final /* synthetic */ C7967F8 A02;
    public final /* synthetic */ InterfaceC7968F9 A03;
    public final /* synthetic */ IOException A04;
    public final /* synthetic */ boolean A05;

    public RunnableC7960F1(C7965F6 c7965f6, InterfaceC7968F9 interfaceC7968F9, C7966F7 c7966f7, C7967F8 c7967f8, IOException iOException, boolean z2) {
        this.A00 = c7965f6;
        this.A03 = interfaceC7968F9;
        this.A01 = c7966f7;
        this.A02 = c7967f8;
        this.A04 = iOException;
        this.A05 = z2;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A03.ACU(this.A00.A00, this.A00.A01, this.A01, this.A02, this.A04, this.A05);
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
