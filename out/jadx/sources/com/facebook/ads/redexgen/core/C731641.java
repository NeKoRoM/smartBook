package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.41 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C731641 extends AbstractC7830Cc {
    public final int A00;
    public final int A01;
    public final InterfaceC8100HL<? super InterfaceC8078Gz> A02;
    public final String A03;
    public final boolean A04;

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.HL != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.DataSource> */
    public C731641(String str, InterfaceC8100HL<? super InterfaceC8078Gz> interfaceC8100HL) {
        this(str, interfaceC8100HL, 8000, 8000, false);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.HL != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.DataSource> */
    public C731641(String str, InterfaceC8100HL<? super InterfaceC8078Gz> interfaceC8100HL, int i3, int i4, boolean z2) {
        this.A03 = str;
        this.A02 = interfaceC8100HL;
        this.A00 = i3;
        this.A01 = i4;
        this.A04 = z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.AbstractC7830Cc
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final C7832Ce A01(C8089HA c8089ha) {
        return new C7832Ce(this.A03, null, this.A02, this.A00, this.A01, this.A04, c8089ha);
    }
}
