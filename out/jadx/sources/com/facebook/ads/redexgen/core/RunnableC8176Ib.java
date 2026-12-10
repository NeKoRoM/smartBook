package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ib */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC8176Ib implements Runnable {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C8182Ih A02;
    public final /* synthetic */ String A03;

    public RunnableC8176Ib(C8182Ih c8182Ih, String str, long j3, long j4) {
        this.A02 = c8182Ih;
        this.A03 = str;
        this.A01 = j3;
        this.A00 = j4;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A02.A01.ADx(this.A03, this.A01, this.A00);
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
