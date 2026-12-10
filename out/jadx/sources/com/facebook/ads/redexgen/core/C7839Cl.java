package com.facebook.ads.redexgen.core;

import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Cl */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7839Cl {
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public C7822CU A07;
    public C7838Ck A08;
    public C8145I4 A09;
    public boolean A0A;
    public boolean A0B;
    public int[] A0C;
    public int[] A0D;
    public int[] A0E;
    public long[] A0F;
    public long[] A0G;
    public boolean[] A0H;
    public boolean[] A0I;

    public final long A00(int i3) {
        return this.A0F[i3] + ((long) this.A0C[i3]);
    }

    public final void A01() {
        this.A02 = 0;
        this.A06 = 0L;
        this.A0A = false;
        this.A0B = false;
        this.A08 = null;
    }

    public final void A02(int i3) {
        if (this.A09 == null || this.A09.A07() < i3) {
            this.A09 = new C8145I4(i3);
        }
        this.A01 = i3;
        this.A0A = true;
        this.A0B = true;
    }

    public final void A03(int i3, int i4) {
        this.A02 = i3;
        this.A00 = i4;
        if (this.A0E == null || this.A0E.length < i3) {
            this.A0G = new long[i3];
            this.A0E = new int[i3];
        }
        if (this.A0D == null || this.A0D.length < i4) {
            int i5 = (i4 * 125) / 100;
            this.A0D = new int[i5];
            this.A0C = new int[i5];
            this.A0F = new long[i5];
            this.A0I = new boolean[i5];
            this.A0H = new boolean[i5];
        }
    }

    public final void A04(InterfaceC7790By interfaceC7790By) throws InterruptedException, IOException {
        interfaceC7790By.readFully(this.A09.A00, 0, this.A01);
        this.A09.A0Y(0);
        this.A0B = false;
    }

    public final void A05(C8145I4 c8145i4) {
        c8145i4.A0c(this.A09.A00, 0, this.A01);
        this.A09.A0Y(0);
        this.A0B = false;
    }
}
