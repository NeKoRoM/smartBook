package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.KN */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8283KN implements InterfaceC8780SQ {
    @Override // com.facebook.ads.redexgen.core.InterfaceC8780SQ
    public final long A5L() {
        return System.nanoTime();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8780SQ
    public final void AGr(Object obj, long j3) throws InterruptedException {
        obj.wait(j3);
    }
}
