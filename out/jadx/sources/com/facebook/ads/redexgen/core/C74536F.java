package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6F */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C74536F {
    public final long A00;
    public final EnumC74526E A01;
    public final String A02;
    public final boolean A03;

    public C74536F(String str, boolean z2, EnumC74526E enumC74526E) {
        this(str, z2, enumC74526E, System.currentTimeMillis());
    }

    public C74536F(String str, boolean z2, EnumC74526E enumC74526E, long j3) {
        this.A02 = str;
        this.A03 = z2;
        this.A01 = enumC74526E;
        this.A00 = j3;
    }

    public static C74536F A00() {
        return new C74536F("", true, EnumC74526E.A05, -1L);
    }

    public final long A01() {
        return this.A00;
    }

    public final EnumC74526E A02() {
        return this.A01;
    }

    public final String A03() {
        return this.A02;
    }

    public final boolean A04() {
        return this.A03;
    }
}
