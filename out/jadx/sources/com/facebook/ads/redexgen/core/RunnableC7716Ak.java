package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ak */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC7716Ak implements Runnable {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ C7719An A03;

    public RunnableC7716Ak(C7719An c7719An, int i3, long j3, long j4) {
        this.A03 = c7719An;
        this.A00 = i3;
        this.A01 = j3;
        this.A02 = j4;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A03.A01.ABJ(this.A00, this.A01, this.A02);
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
