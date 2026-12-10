package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.YP */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9146YP implements InterfaceC7798C6 {
    public final /* synthetic */ C9145YO A00;

    public C9146YP(C9145YO c9145yo) {
        this.A00 = c9145yo;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7798C6
    public final long A7F() {
        return this.A00.A0B.A03(this.A00.A07);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7798C6
    public final C7797C5 A8H(long j3) {
        if (j3 != 0) {
            return new C7797C5(new C7799C7(j3, this.A00.A00(this.A00.A09, this.A00.A0B.A04(j3), 30000L)));
        }
        return new C7797C5(new C7799C7(0L, this.A00.A09));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7798C6
    public final boolean A9h() {
        return true;
    }
}
