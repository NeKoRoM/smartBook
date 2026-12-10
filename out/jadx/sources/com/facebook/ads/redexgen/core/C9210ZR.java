package com.facebook.ads.redexgen.core;

import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ZR */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9210ZR implements InterfaceC8784SU {
    public final /* synthetic */ C9236Zr A00;
    public final /* synthetic */ C8267K6 A01;

    public C9210ZR(C8267K6 c8267k6, C9236Zr c9236Zr) {
        this.A01 = c8267k6;
        this.A00 = c9236Zr;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8784SU
    public final Map<String, String> A7L() {
        return this.A01.A0A(C75998q.A00().A01(this.A00, true).A05());
    }
}
