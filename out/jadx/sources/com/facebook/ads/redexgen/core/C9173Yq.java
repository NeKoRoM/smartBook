package com.facebook.ads.redexgen.core;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yq */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9173Yq implements InterfaceC7801C9 {
    @Override // com.facebook.ads.redexgen.core.InterfaceC7801C9
    public final void A69(Format format) {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7801C9
    public final int AFu(InterfaceC7790By interfaceC7790By, int i3, boolean z2) throws InterruptedException, IOException {
        int iAGn = interfaceC7790By.AGn(i3);
        if (iAGn == -1) {
            if (z2) {
                return -1;
            }
            throw new EOFException();
        }
        return iAGn;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7801C9
    public final void AFv(C8145I4 c8145i4, int i3) {
        c8145i4.A0Z(i3);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7801C9
    public final void AFw(long j3, int i3, int i4, int i5, C7800C8 c7800c8) {
    }
}
