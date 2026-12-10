package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Q5 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8635Q5 {
    public String A02;
    public String A03;
    public String A04;
    public final C71531M A06;
    public final C71661Z A07;
    public final C9237Zs A08;
    public C71551O A01 = C71551O.A01(null);
    public int A00 = 1000;
    public boolean A05 = false;

    public C8635Q5(C9237Zs c9237Zs, C71531M c71531m, C71661Z c71661z) {
        this.A08 = c9237Zs;
        this.A06 = c71531m;
        this.A07 = c71661z;
    }

    public final C8635Q5 A09(int i3) {
        this.A00 = i3;
        return this;
    }

    public final C8635Q5 A0A(C71551O c71551o) {
        this.A01 = c71551o;
        return this;
    }

    public final C8635Q5 A0B(String str) {
        this.A04 = str;
        return this;
    }

    public final C8635Q5 A0C(String str) {
        this.A02 = str;
        return this;
    }

    public final C8635Q5 A0D(String str) {
        this.A03 = str;
        return this;
    }

    public final C8635Q5 A0E(boolean z2) {
        this.A05 = z2;
        return this;
    }

    public final C8637Q7 A0F() {
        return new C8637Q7(this, null);
    }
}
