package com.facebook.ads.redexgen.core;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Y2 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9123Y2 implements InterfaceC7857D3 {
    public static String[] A0C = {"Bbs", "qKP6KHSkWW9KU9paIT6cf", "rU75di5eOLilCbxPpy0GSAGaZrwajqTf", "YuVhXtragfVeFRPbNAekYc6E0B7lda9D", "hXC", "Q2lOeY0ESaZONfZDo5", "kBrVqaC6UGic4BlLAWI19a1g6tHSTPJ5", "2JtfLv4jLMmGEDOdqHeBx3Ka5hQzD6D9"};
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public InterfaceC7801C9 A05;
    public String A06;
    public boolean A07;
    public boolean A08;
    public final C7795C3 A09;
    public final C8145I4 A0A;
    public final String A0B;

    public C9123Y2() {
        this(null);
    }

    public C9123Y2(String str) {
        this.A02 = 0;
        this.A0A = new C8145I4(4);
        this.A0A.A00[0] = -1;
        this.A09 = new C7795C3();
        this.A0B = str;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003e  */
    private void A00(C8145I4 c8145i4) {
        boolean z2;
        byte[] bArr = c8145i4.A00;
        int iA07 = c8145i4.A07();
        for (int iA06 = c8145i4.A06(); iA06 < iA07; iA06++) {
            int startOffset = bArr[iA06];
            boolean z3 = (startOffset & 255) == 255;
            if (this.A08) {
                int startOffset2 = bArr[iA06];
                if ((startOffset2 & 224) == 224) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            this.A08 = z3;
            if (z2) {
                c8145i4.A0Y(iA06 + 1);
                this.A08 = false;
                this.A0A.A00[1] = bArr[iA06];
                this.A00 = 2;
                this.A02 = 1;
                return;
            }
        }
        c8145i4.A0Y(iA07);
    }

    private void A01(C8145I4 c8145i4) {
        int iMin = Math.min(c8145i4.A04(), this.A01 - this.A00);
        this.A05.AFv(c8145i4, iMin);
        int bytesToRead = this.A00;
        this.A00 = bytesToRead + iMin;
        int i3 = this.A00;
        int bytesToRead2 = this.A01;
        if (i3 < bytesToRead2) {
            return;
        }
        this.A05.AFw(this.A04, 1, this.A01, 0, null);
        this.A04 += this.A03;
        this.A00 = 0;
        this.A02 = 0;
    }

    private void A02(C8145I4 c8145i4) {
        int iMin = Math.min(c8145i4.A04(), 4 - this.A00);
        c8145i4.A0c(this.A0A.A00, this.A00, iMin);
        this.A00 += iMin;
        if (this.A00 < 4) {
            return;
        }
        this.A0A.A0Y(0);
        if (C7795C3.A04(this.A0A.A08(), this.A09)) {
            this.A01 = this.A09.A02;
            if (!this.A07) {
                this.A03 = (((long) this.A09.A04) * 1000000) / ((long) this.A09.A03);
                this.A05.A69(Format.A07(this.A06, this.A09.A06, null, -1, 4096, this.A09.A01, this.A09.A03, null, null, 0, this.A0B));
                this.A07 = true;
            }
            this.A0A.A0Y(0);
            this.A05.AFv(this.A0A, 4);
            this.A02 = 2;
            return;
        }
        this.A00 = 0;
        int bytesToRead = A0C[7].charAt(6);
        if (bytesToRead != 52) {
            throw new RuntimeException();
        }
        A0C[2] = "yj03MnPaN3pOKkNVSQZdPFhvu9IxLlvy";
        this.A02 = 1;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7857D3
    public final void A4n(C8145I4 c8145i4) {
        while (c8145i4.A04() > 0) {
            switch (this.A02) {
                case 0:
                    A00(c8145i4);
                    break;
                case 1:
                    A02(c8145i4);
                    break;
                case 2:
                    A01(c8145i4);
                    break;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7857D3
    public final void A5B(InterfaceC7791Bz interfaceC7791Bz, C7871DH c7871dh) {
        c7871dh.A05();
        this.A06 = c7871dh.A04();
        this.A05 = interfaceC7791Bz.AHA(c7871dh.A03(), 1);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7857D3
    public final void AEL() {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7857D3
    public final void AEM(long j3, boolean z2) {
        this.A04 = j3;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7857D3
    public final void AG6() {
        this.A02 = 0;
        this.A00 = 0;
        this.A08 = false;
    }
}
