package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.NC */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8456NC {
    public int A00;
    public EnumC8393MB A01;
    public InterfaceC8460NG A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public final C9237Zs A0C;
    public boolean A0A = true;
    public boolean A0B = true;
    public boolean A09 = true;
    public boolean A07 = true;
    public boolean A08 = true;

    public C8456NC(C9237Zs c9237Zs, InterfaceC8460NG interfaceC8460NG) {
        this.A0C = c9237Zs;
        this.A02 = interfaceC8460NG;
    }

    public final C8456NC A0D(int i3) {
        this.A00 = i3;
        return this;
    }

    public final C8456NC A0E(EnumC8393MB enumC8393MB) {
        this.A01 = enumC8393MB;
        return this;
    }

    public final C8456NC A0F(String str) {
        this.A03 = str;
        return this;
    }

    public final C8456NC A0G(String str) {
        this.A04 = str;
        return this;
    }

    public final C8456NC A0H(String str) {
        this.A05 = str;
        return this;
    }

    public final C8456NC A0I(String str) {
        this.A06 = str;
        return this;
    }

    public final C8456NC A0J(boolean z2) {
        this.A09 = z2;
        return this;
    }

    public final C8456NC A0K(boolean z2) {
        this.A0A = z2;
        return this;
    }

    public final C8456NC A0L(boolean z2) {
        this.A0B = z2;
        return this;
    }

    public final C8457ND A0M() {
        return new C8457ND(this, null);
    }
}
