package com.facebook.ads.redexgen.core;

import android.os.Handler;
import android.view.Surface;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ih */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8182Ih {
    public final Handler A00;
    public final InterfaceC8183Ii A01;

    public C8182Ih(Handler handler, InterfaceC8183Ii interfaceC8183Ii) {
        this.A00 = interfaceC8183Ii != null ? (Handler) AbstractC8120Hf.A01(handler) : null;
        this.A01 = interfaceC8183Ii;
    }

    public final void A01(int i3, int i4, int i5, float f3) {
        if (this.A01 != null) {
            this.A00.post(new RunnableC8179Ie(this, i3, i4, i5, f3));
        }
    }

    public final void A02(int i3, long j3) {
        if (this.A01 != null) {
            this.A00.post(new RunnableC8178Id(this, i3, j3));
        }
    }

    public final void A03(Surface surface) {
        if (this.A01 != null) {
            this.A00.post(new RunnableC8180If(this, surface));
        }
    }

    public final void A04(Format format) {
        if (this.A01 != null) {
            this.A00.post(new RunnableC8177Ic(this, format));
        }
    }

    public final void A05(C7749BH c7749bh) {
        if (this.A01 != null) {
            this.A00.post(new RunnableC8181Ig(this, c7749bh));
        }
    }

    public final void A06(C7749BH c7749bh) {
        if (this.A01 != null) {
            this.A00.post(new RunnableC8175Ia(this, c7749bh));
        }
    }

    public final void A07(String str, long j3, long j4) {
        if (this.A01 != null) {
            this.A00.post(new RunnableC8176Ib(this, str, j3, j4));
        }
    }
}
