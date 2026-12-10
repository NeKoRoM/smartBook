package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yo */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9171Yo implements InterfaceC7798C6 {
    public final long A00;
    public final C7797C5 A01;

    public C9171Yo(long j3) {
        this(j3, 0L);
    }

    public C9171Yo(long j3, long j4) {
        this.A00 = j3;
        this.A01 = new C7797C5(j4 == 0 ? C7799C7.A04 : new C7799C7(0L, j4));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7798C6
    public final long A7F() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7798C6
    public final C7797C5 A8H(long j3) {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7798C6
    public final boolean A9h() {
        return false;
    }
}
