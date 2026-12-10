package com.facebook.ads.redexgen.core;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ic */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC8177Ic implements Runnable {
    public final /* synthetic */ Format A00;
    public final /* synthetic */ C8182Ih A01;

    public RunnableC8177Ic(C8182Ih c8182Ih, Format format) {
        this.A01 = c8182Ih;
        this.A00 = format;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A01.A01.AE3(this.A00);
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
