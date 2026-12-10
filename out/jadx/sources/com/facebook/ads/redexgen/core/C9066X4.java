package com.facebook.ads.redexgen.core;

import android.content.Context;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.X4 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9066X4 implements InterfaceC8077Gy {
    public final Context A00;
    public final InterfaceC8077Gy A01;
    public final InterfaceC8100HL<? super InterfaceC8078Gz> A02;

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.HL != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.DataSource> */
    public C9066X4(Context context, InterfaceC8100HL<? super InterfaceC8078Gz> interfaceC8100HL, InterfaceC8077Gy interfaceC8077Gy) {
        this.A00 = context.getApplicationContext();
        this.A02 = interfaceC8100HL;
        this.A01 = interfaceC8077Gy;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.HL != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.DataSource> */
    public C9066X4(Context context, String str, InterfaceC8100HL<? super InterfaceC8078Gz> interfaceC8100HL) {
        this(context, interfaceC8100HL, new C731641(str, interfaceC8100HL));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.InterfaceC8077Gy
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final C9067X5 A4t() {
        return new C9067X5(this.A00, this.A02, this.A01.A4t());
    }
}
