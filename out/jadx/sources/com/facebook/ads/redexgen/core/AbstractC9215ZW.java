package com.facebook.ads.redexgen.core;

import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ZW */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC9215ZW implements InterfaceC75347m {
    public final C75317j A00;

    public AbstractC9215ZW(C75317j c75317j) {
        this.A00 = c75317j;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC75347m
    public final Map<String, String> A59() {
        return C75918i.A01(this.A00);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC75347m
    public final Map<String, String> A6P() {
        return C75718N.A02();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC75347m
    public final String A7d() {
        return C75718N.A00();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC75347m
    public final String A7f() {
        return AbstractC74556H.A00().A03();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC75347m
    public final boolean A9T() {
        return C8316Kw.A00().A03();
    }
}
