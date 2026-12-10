package com.facebook.ads.redexgen.core;

import android.os.Handler;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.LH */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8337LH {
    public float A00;
    public float A01;
    public long A02;
    public boolean A03;
    public boolean A04;
    public final Handler A05;
    public final InterfaceC8336LG A06;

    public C8337LH(int i3, float f3, long j3, Handler handler, InterfaceC8336LG interfaceC8336LG) {
        this(i3, interfaceC8336LG, handler);
        this.A02 = j3;
        this.A01 = f3;
    }

    public C8337LH(int i3, InterfaceC8336LG interfaceC8336LG) {
        this(i3, interfaceC8336LG, new Handler());
    }

    public C8337LH(int i3, InterfaceC8336LG interfaceC8336LG, Handler handler) {
        this.A04 = false;
        this.A00 = i3;
        this.A06 = interfaceC8336LG;
        this.A05 = handler;
        this.A02 = 250L;
        this.A01 = 0.25f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A02() {
        this.A00 -= this.A01;
        this.A06.ADF(this.A00);
        if (this.A00 <= 0.0f && !this.A03) {
            this.A03 = true;
            this.A06.ABb();
            this.A04 = false;
        }
    }

    public final boolean A04() {
        return this.A00 <= 0.0f;
    }

    public final boolean A05() {
        return this.A04;
    }

    public final boolean A06() {
        if (!A05()) {
            return false;
        }
        this.A04 = false;
        return true;
    }

    public final boolean A07() {
        if (A04() && !this.A03) {
            this.A03 = true;
            this.A06.ABb();
        }
        if (A04() || A05()) {
            return false;
        }
        this.A04 = true;
        this.A06.ADF(this.A00);
        this.A05.postDelayed(new C8988Vo(this), this.A02);
        return true;
    }
}
