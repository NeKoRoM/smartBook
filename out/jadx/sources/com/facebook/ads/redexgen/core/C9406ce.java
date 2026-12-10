package com.facebook.ads.redexgen.core;

import com.facebook.ads.internal.protocol.AdErrorType;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ce */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9406ce implements InterfaceC744264 {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C8040GL A01;
    public final /* synthetic */ C8040GL A02;
    public final /* synthetic */ C75818X A03;

    public C9406ce(C8040GL c8040gl, int i3, C75818X c75818x, C8040GL c8040gl2) {
        this.A01 = c8040gl;
        this.A00 = i3;
        this.A03 = c75818x;
        this.A02 = c8040gl2;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC744264
    public final void ABB() {
        this.A01.A0C(this.A00, this.A03);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC744264
    public final void ABC() {
        this.A01.A00.ACN(this.A02, C8242Jg.A00(AdErrorType.NO_FILL));
    }
}
