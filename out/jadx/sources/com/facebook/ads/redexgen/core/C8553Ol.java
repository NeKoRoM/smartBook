package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ol */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8553Ol {
    public boolean A00;
    public View A03;
    public C9007W7 A04;
    public InterfaceC8355LZ A05;
    public AbstractC8408MQ A06;
    public C8449N5 A07;
    public final View A08;
    public final AbstractC9379cD A09;
    public final C9237Zs A0A;
    public final InterfaceC8208J7 A0B;
    public final C8377Lv A0C;
    public final InterfaceC8409MR A0D;
    public final C8738Rk A0E;
    public int A02 = 0;
    public int A01 = 1;

    public C8553Ol(C9237Zs c9237Zs, InterfaceC8208J7 interfaceC8208J7, InterfaceC8409MR interfaceC8409MR, AbstractC9379cD abstractC9379cD, View view, C8738Rk c8738Rk, C8377Lv c8377Lv) {
        this.A0A = c9237Zs;
        this.A0B = interfaceC8208J7;
        this.A0D = interfaceC8409MR;
        this.A09 = abstractC9379cD;
        this.A08 = view;
        this.A0E = c8738Rk;
        this.A0C = c8377Lv;
    }

    public final C8553Ol A0E(int i3) {
        this.A01 = i3;
        return this;
    }

    public final C8553Ol A0F(int i3) {
        this.A02 = i3;
        return this;
    }

    public final C8553Ol A0G(View view) {
        this.A03 = view;
        return this;
    }

    public final C8553Ol A0H(C9007W7 c9007w7) {
        this.A04 = c9007w7;
        return this;
    }

    public final C8553Ol A0I(InterfaceC8355LZ interfaceC8355LZ) {
        this.A05 = interfaceC8355LZ;
        return this;
    }

    public final C8553Ol A0J(AbstractC8408MQ abstractC8408MQ) {
        this.A06 = abstractC8408MQ;
        return this;
    }

    public final C8553Ol A0K(C8449N5 c8449n5) {
        this.A07 = c8449n5;
        return this;
    }

    public final C8553Ol A0L(boolean z2) {
        this.A00 = z2;
        return this;
    }

    public final C8554Om A0M() {
        return new C8554Om(this);
    }
}
