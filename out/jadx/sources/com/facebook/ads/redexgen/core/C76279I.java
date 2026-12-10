package com.facebook.ads.redexgen.core;

import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9I */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C76279I {
    public final int A00;
    public final C76249F A01;

    public C76279I(int i3, C76249F c76249f) {
        this.A00 = i3;
        this.A01 = c76249f;
    }

    public final int A00() {
        return this.A00;
    }

    public final int A01() throws IOException {
        return this.A01.A05();
    }

    public final C761596 A02(int i3, byte[] bArr, int i4, int[] iArr, int i5) throws IOException {
        return this.A01.A06(i3, bArr, i4, iArr, i5);
    }

    public final void A03() throws IOException {
        this.A01.A07();
    }

    public final void A04() throws IOException {
        this.A01.A08();
    }

    public final boolean A05(byte[] bArr) throws IOException {
        return this.A01.A09(bArr);
    }
}
