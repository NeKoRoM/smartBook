package com.facebook.ads.redexgen.core;

import com.facebook.ads.NativeAdBase;
import com.facebook.ads.NativeAdListener;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.CN */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7815CN implements InterfaceC9006W6 {
    public NativeAdBase A00;
    public NativeAdListener A01;

    public C7815CN(NativeAdListener nativeAdListener, NativeAdBase nativeAdBase) {
        this.A01 = nativeAdListener;
        this.A00 = nativeAdBase;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8223JM
    public final void AB2() {
        AbstractC8285KP.A00(new C9002W2(this));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8223JM
    public final void AB6() {
        AbstractC8285KP.A00(new C9003W3(this));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8223JM
    public final void ABs(C8242Jg c8242Jg) {
        AbstractC8285KP.A00(new C9005W5(this, c8242Jg));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8223JM
    public final void ACb() {
        AbstractC8285KP.A00(new C9001W1(this));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9006W6
    public final void ACg() {
        AbstractC8285KP.A00(new C9004W4(this));
    }
}
