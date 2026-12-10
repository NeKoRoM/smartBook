package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ie */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC8179Ie implements Runnable {
    public final /* synthetic */ float A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ int A03;
    public final /* synthetic */ C8182Ih A04;

    public RunnableC8179Ie(C8182Ih c8182Ih, int i3, int i4, int i5, float f3) {
        this.A04 = c8182Ih;
        this.A03 = i3;
        this.A01 = i4;
        this.A02 = i5;
        this.A00 = f3;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A04.A01.AE8(this.A03, this.A01, this.A02, this.A00);
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
