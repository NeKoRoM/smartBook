package com.facebook.ads.redexgen.core;

import android.os.Handler;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.An */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7719An {
    public final Handler A00;
    public final InterfaceC7720Ao A01;

    public C7719An(Handler handler, InterfaceC7720Ao interfaceC7720Ao) {
        this.A00 = interfaceC7720Ao != null ? (Handler) AbstractC8120Hf.A01(handler) : null;
        this.A01 = interfaceC7720Ao;
    }

    public final void A01(int i3) {
        if (this.A01 != null) {
            this.A00.post(new RunnableC7718Am(this, i3));
        }
    }

    public final void A02(int i3, long j3, long j4) {
        if (this.A01 != null) {
            this.A00.post(new RunnableC7716Ak(this, i3, j3, j4));
        }
    }

    public final void A03(Format format) {
        if (this.A01 != null) {
            this.A00.post(new RunnableC7715Aj(this, format));
        }
    }

    public final void A04(C7749BH c7749bh) {
        if (this.A01 != null) {
            this.A00.post(new RunnableC7717Al(this, c7749bh));
        }
    }

    public final void A05(C7749BH c7749bh) {
        if (this.A01 != null) {
            this.A00.post(new RunnableC7713Ah(this, c7749bh));
        }
    }

    public final void A06(String str, long j3, long j4) {
        if (this.A01 != null) {
            this.A00.post(new RunnableC7714Ai(this, str, j3, j4));
        }
    }
}
