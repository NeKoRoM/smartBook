package com.facebook.ads.redexgen.core;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Aj */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC7715Aj implements Runnable {
    public final /* synthetic */ Format A00;
    public final /* synthetic */ C7719An A01;

    public RunnableC7715Aj(C7719An c7719An, Format format) {
        this.A01 = c7719An;
        this.A00 = format;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A01.A01.ABH(this.A00);
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
