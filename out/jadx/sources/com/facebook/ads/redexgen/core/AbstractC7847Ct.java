package com.facebook.ads.redexgen.core;

import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ct */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC7847Ct {
    public static String[] A0D = {"4sB", "4D1DWBgJZiBViwZnGmt2ByWkRprHhpuN", "gQxDIdQCIY8vfaa60xk6NebO", "KlEKQoHUYHnVYbWdbbrUbqdXanEvwJey", "Vgi", "EjA", "c6RE6lR1BbmyrfXfshORHVWXlBaSCNUD", "Oj5QC3LAwof"};
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public InterfaceC7791Bz A06;
    public InterfaceC7801C9 A07;
    public InterfaceC7844Cq A08;
    public C7846Cs A09;
    public boolean A0A;
    public boolean A0B;
    public final C7842Co A0C = new C7842Co();

    public abstract long A07(C8145I4 c8145i4);

    public abstract boolean A0A(C8145I4 c8145i4, long j3, C7846Cs c7846Cs) throws InterruptedException, IOException;

    private int A00(InterfaceC7790By interfaceC7790By) throws InterruptedException, IOException {
        boolean zA0A = true;
        while (zA0A) {
            boolean readingHeaders = this.A0C.A05(interfaceC7790By);
            if (!readingHeaders) {
                this.A01 = 3;
                return -1;
            }
            this.A03 = interfaceC7790By.A86() - this.A04;
            zA0A = A0A(this.A0C.A02(), this.A04, this.A09);
            if (zA0A) {
                this.A04 = interfaceC7790By.A86();
            }
        }
        this.A00 = this.A09.A00.A0C;
        boolean readingHeaders2 = this.A0A;
        if (!readingHeaders2) {
            this.A07.A69(this.A09.A00);
            this.A0A = true;
        }
        if (this.A09.A01 != null) {
            this.A08 = this.A09.A01;
        } else if (interfaceC7790By.A7g() == -1) {
            this.A08 = new C9139YI();
        } else {
            C7843Cp firstPayloadPageHeader = this.A0C.A01();
            this.A08 = new C9145YO(this.A04, interfaceC7790By.A7g(), this, firstPayloadPageHeader.A01 + firstPayloadPageHeader.A00, firstPayloadPageHeader.A05);
        }
        this.A09 = null;
        this.A01 = 2;
        this.A0C.A04();
        return 0;
    }

    private int A01(InterfaceC7790By interfaceC7790By, C7796C4 c7796c4) throws InterruptedException, IOException {
        long jAEl = this.A08.AEl(interfaceC7790By);
        if (jAEl >= 0) {
            c7796c4.A00 = jAEl;
            return 1;
        }
        if (jAEl < -1) {
            A08(-(2 + jAEl));
        }
        if (!this.A0B) {
            this.A06.AG8(this.A08.A58());
            this.A0B = true;
        }
        if (this.A03 <= 0 && !this.A0C.A05(interfaceC7790By)) {
            this.A01 = 3;
            return -1;
        }
        this.A03 = 0L;
        C8145I4 c8145i4A02 = this.A0C.A02();
        long granulesInPacket = A07(c8145i4A02);
        if (granulesInPacket >= 0) {
            long j3 = this.A02 + granulesInPacket;
            long position = this.A05;
            String[] strArr = A0D;
            if (strArr[7].length() == strArr[4].length()) {
                throw new RuntimeException();
            }
            A0D[2] = "tkdh02BFbCmE16kBlmpbWsReDLdmp4";
            if (j3 >= position) {
                long position2 = this.A02;
                long jA03 = A03(position2);
                this.A07.AFv(c8145i4A02, c8145i4A02.A07());
                this.A07.AFw(jA03, 1, c8145i4A02.A07(), 0, null);
                this.A05 = -1L;
            }
        }
        this.A02 += granulesInPacket;
        return 0;
    }

    public final int A02(InterfaceC7790By interfaceC7790By, C7796C4 c7796c4) throws InterruptedException, IOException {
        switch (this.A01) {
            case 0:
                return A00(interfaceC7790By);
            case 1:
                interfaceC7790By.AGq((int) this.A04);
                this.A01 = 2;
                return 0;
            case 2:
                return A01(interfaceC7790By, c7796c4);
            default:
                throw new IllegalStateException();
        }
    }

    public final long A03(long j3) {
        return (1000000 * j3) / ((long) this.A00);
    }

    public final long A04(long j3) {
        return (((long) this.A00) * j3) / 1000000;
    }

    public final void A05(long j3, long j4) {
        this.A0C.A03();
        if (j3 == 0) {
            A09(!this.A0B);
            return;
        }
        int i3 = this.A01;
        if (A0D[3].charAt(0) == 'b') {
            throw new RuntimeException();
        }
        String[] strArr = A0D;
        strArr[6] = "vHhb77yLnULgrCT5zUPvEHWgwFYyoY87";
        strArr[1] = "aks3HGgyr08vyLjUiSSy9kWjl3bsOMrH";
        if (i3 == 0) {
            return;
        }
        this.A05 = this.A08.AGy(j4);
        this.A01 = 2;
    }

    public final void A06(InterfaceC7791Bz interfaceC7791Bz, InterfaceC7801C9 interfaceC7801C9) {
        this.A06 = interfaceC7791Bz;
        this.A07 = interfaceC7801C9;
        A09(true);
    }

    public void A08(long j3) {
        this.A02 = j3;
    }

    public void A09(boolean z2) {
        if (z2) {
            this.A09 = new C7846Cs();
            this.A04 = 0L;
            this.A01 = 0;
        } else {
            this.A01 = 1;
        }
        this.A05 = -1L;
        this.A02 = 0L;
        String[] strArr = A0D;
        if (strArr[7].length() == strArr[4].length()) {
            throw new RuntimeException();
        }
        A0D[2] = "W7PBNvrcPf";
    }
}
