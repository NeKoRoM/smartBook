package com.facebook.ads.redexgen.core;

import android.os.Handler;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.AD */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7683AD {
    public int A00;
    public int A01;
    public Handler A03;
    public Object A04;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public final InterfaceC7681AB A0A;
    public final InterfaceC7682AC A0B;
    public final AbstractC7692AM A0C;
    public long A02 = C16907C.TIME_UNSET;
    public boolean A05 = true;

    public C7683AD(InterfaceC7681AB interfaceC7681AB, InterfaceC7682AC interfaceC7682AC, AbstractC7692AM abstractC7692AM, int i3, Handler handler) {
        this.A0A = interfaceC7681AB;
        this.A0B = interfaceC7682AC;
        this.A0C = abstractC7692AM;
        this.A03 = handler;
        this.A01 = i3;
    }

    public final int A00() {
        return this.A00;
    }

    public final int A01() {
        return this.A01;
    }

    public final long A02() {
        return this.A02;
    }

    public final Handler A03() {
        return this.A03;
    }

    public final InterfaceC7682AC A04() {
        return this.A0B;
    }

    public final C7683AD A05() {
        AbstractC8120Hf.A04(!this.A09);
        if (this.A02 == C16907C.TIME_UNSET) {
            AbstractC8120Hf.A03(this.A05);
        }
        this.A09 = true;
        this.A0A.AGF(this);
        return this;
    }

    public final C7683AD A06(int i3) {
        AbstractC8120Hf.A04(!this.A09);
        this.A00 = i3;
        return this;
    }

    public final C7683AD A07(Object obj) {
        AbstractC8120Hf.A04(!this.A09);
        this.A04 = obj;
        return this;
    }

    public final AbstractC7692AM A08() {
        return this.A0C;
    }

    public final Object A09() {
        return this.A04;
    }

    public final synchronized void A0A(boolean z2) {
        this.A07 |= z2;
        this.A08 = true;
        notifyAll();
    }

    public final boolean A0B() {
        return this.A05;
    }

    public final synchronized boolean A0C() throws InterruptedException {
        AbstractC8120Hf.A04(this.A09);
        AbstractC8120Hf.A04(this.A03.getLooper().getThread() != Thread.currentThread());
        while (!this.A08) {
            wait();
        }
        return this.A07;
    }

    public final synchronized boolean A0D() {
        return this.A06;
    }
}
