package com.facebook.ads.redexgen.core;

import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.DJ */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7873DJ {
    public final int A00;
    public final long A01;

    public C7873DJ(int i3, long j3) {
        this.A00 = i3;
        this.A01 = j3;
    }

    public static C7873DJ A00(InterfaceC7790By interfaceC7790By, C8145I4 c8145i4) throws InterruptedException, IOException {
        interfaceC7790By.AEO(c8145i4.A00, 0, 8);
        c8145i4.A0Y(0);
        int iA08 = c8145i4.A08();
        long size = c8145i4.A0K();
        return new C7873DJ(iA08, size);
    }
}
