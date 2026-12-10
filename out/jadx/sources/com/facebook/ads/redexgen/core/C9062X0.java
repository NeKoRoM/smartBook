package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.X0 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9062X0 implements InterfaceC8077Gy {
    public final InterfaceC8100HL<? super C9063X1> A00;

    public C9062X0() {
        this(null);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.HL != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.FileDataSource> */
    public C9062X0(InterfaceC8100HL<? super C9063X1> interfaceC8100HL) {
        this.A00 = interfaceC8100HL;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8077Gy
    public final InterfaceC8078Gz A4t() {
        return new C9063X1(this.A00);
    }
}
