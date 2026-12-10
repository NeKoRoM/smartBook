package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Id */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC8178Id implements Runnable {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C8182Ih A02;

    public RunnableC8178Id(C8182Ih c8182Ih, int i3, long j3) {
        this.A02 = c8182Ih;
        this.A00 = i3;
        this.A01 = j3;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A02.A01.ABo(this.A00, this.A01);
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
