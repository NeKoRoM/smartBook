package com.facebook.ads.redexgen.core;

import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.J3 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8204J3 {
    public double A00;
    public EnumC8210J9 A01;
    public EnumC8211JA A02;
    public String A03;
    public String A04;
    public Map<String, String> A05;
    public boolean A06;

    public final C8204J3 A00(double d3) {
        this.A00 = d3;
        return this;
    }

    public final C8204J3 A01(EnumC8210J9 enumC8210J9) {
        this.A01 = enumC8210J9;
        return this;
    }

    public final C8204J3 A02(EnumC8211JA enumC8211JA) {
        this.A02 = enumC8211JA;
        return this;
    }

    public final C8204J3 A03(String str) {
        this.A03 = str;
        return this;
    }

    public final C8204J3 A04(String str) {
        this.A04 = str;
        return this;
    }

    public final C8204J3 A05(Map<String, String> mData) {
        this.A05 = mData;
        return this;
    }

    public final C8204J3 A06(boolean z2) {
        this.A06 = z2;
        return this;
    }

    public final C8205J4 A07(C75317j c75317j) {
        return new C8205J4(c75317j, this.A04, this.A00, this.A03, this.A05, this.A01, this.A02, this.A06);
    }
}
