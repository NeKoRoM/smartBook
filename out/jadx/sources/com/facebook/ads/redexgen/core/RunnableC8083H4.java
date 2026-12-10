package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.H4 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC8083H4 implements Runnable {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ C9068X6 A03;

    public RunnableC8083H4(C9068X6 c9068x6, int i3, long j3, long j4) {
        this.A03 = c9068x6;
        this.A00 = i3;
        this.A02 = j3;
        this.A01 = j4;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A03.A07.ABM(this.A00, this.A02, this.A01);
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
