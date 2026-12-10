package com.facebook.ads.redexgen.core;

import java.io.Serializable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1H */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C71481H implements Serializable {
    public static final long serialVersionUID = -5352540727250859603L;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public C71681b A06;
    public String A07;
    public String A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;

    public final C71481H A0C(int i3) {
        this.A02 = i3;
        return this;
    }

    public final C71481H A0D(int i3) {
        this.A03 = i3;
        return this;
    }

    public final C71481H A0E(int i3) {
        this.A04 = i3;
        return this;
    }

    public final C71481H A0F(int i3) {
        this.A00 = i3;
        return this;
    }

    public final C71481H A0G(int i3) {
        this.A01 = i3;
        return this;
    }

    public final C71481H A0H(long j3) {
        this.A05 = j3;
        return this;
    }

    public final C71481H A0I(C71681b c71681b) {
        this.A06 = c71681b;
        return this;
    }

    public final C71481H A0J(String str) {
        this.A08 = str;
        return this;
    }

    public final C71481H A0K(String str) {
        this.A07 = str;
        return this;
    }

    public final C71481H A0L(boolean z2) {
        this.A09 = z2;
        return this;
    }

    public final C71481H A0M(boolean z2) {
        this.A0A = z2;
        return this;
    }

    public final C71481H A0N(boolean z2) {
        this.A0B = z2;
        return this;
    }

    public final C71491I A0O() {
        return new C71491I(this);
    }
}
