package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.TN */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8838TN implements InterfaceC74085W {
    public final /* synthetic */ C74025Q A00;
    public final /* synthetic */ C76449Z A01;

    public C8838TN(C76449Z c76449z, C74025Q c74025q) {
        this.A01 = c76449z;
        this.A00 = c74025q;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC74085W
    public final boolean A9J() {
        if (!this.A01.A0Y()) {
            if (this.A01.A0Z()) {
                return true;
            }
            return this.A01.A0a();
        }
        this.A01.A0X(this.A00);
        return true;
    }
}
