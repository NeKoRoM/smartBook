package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.CB */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC7803CB {
    public final InterfaceC7801C9 A00;

    public abstract void A0B(C8145I4 c8145i4, long j3) throws C7670A0;

    public abstract boolean A0C(C8145I4 c8145i4) throws C7670A0;

    public AbstractC7803CB(InterfaceC7801C9 interfaceC7801C9) {
        this.A00 = interfaceC7801C9;
    }

    public final void A00(C8145I4 c8145i4, long j3) throws C7670A0 {
        if (A0C(c8145i4)) {
            A0B(c8145i4, j3);
        }
    }
}
