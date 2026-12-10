package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.YE */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9135YE implements InterfaceC7857D3 {
    public static String[] A0C = {"UR", "FY5Q8wkMzwGgA7CHszR", "oo", "rr9Xmu114t4y3gs6khcCbH1NFDvtdjMs", "UjrPFe3d7TQjPi7HMFQy8aGwM8eNaoDN", "xcuQi76y2EBejEkhYDRMU4MF2hp8ggad", "ib8jr0kQKGvv5", "3vBuLU5L6MxmfiHBCqMCSpz7UqqXldTw"};
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public Format A05;
    public InterfaceC7801C9 A06;
    public String A07;
    public boolean A08;
    public final C8144I3 A09;
    public final C8145I4 A0A;
    public final String A0B;

    public C9135YE() {
        this(null);
    }

    public C9135YE(String str) {
        this.A09 = new C8144I3(new byte[128]);
        this.A0A = new C8145I4(this.A09.A00);
        this.A02 = 0;
        this.A0B = str;
    }

    private void A00() {
        this.A09.A07(0);
        C7700AU c7700auA09 = AbstractC7701AV.A09(this.A09);
        if (this.A05 == null || c7700auA09.A00 != this.A05.A05 || c7700auA09.A03 != this.A05.A0C || c7700auA09.A05 != this.A05.A0O) {
            this.A05 = Format.A07(this.A07, c7700auA09.A05, null, -1, -1, c7700auA09.A00, c7700auA09.A03, null, null, 0, this.A0B);
            this.A06.A69(this.A05);
        }
        this.A01 = c7700auA09.A01;
        this.A03 = (((long) c7700auA09.A02) * 1000000) / ((long) this.A05.A0C);
    }

    private boolean A01(C8145I4 c8145i4) {
        while (true) {
            if (c8145i4.A04() <= 0) {
                return false;
            }
            if (!this.A08) {
                this.A08 = c8145i4.A0E() == 11;
            } else {
                int iA0E = c8145i4.A0E();
                if (iA0E == 119) {
                    this.A08 = false;
                    return true;
                }
                this.A08 = iA0E == 11;
            }
        }
    }

    private boolean A02(C8145I4 c8145i4, byte[] bArr, int i3) {
        int iMin = Math.min(c8145i4.A04(), i3 - this.A00);
        int bytesToRead = this.A00;
        c8145i4.A0c(bArr, bytesToRead, iMin);
        int bytesToRead2 = this.A00;
        this.A00 = bytesToRead2 + iMin;
        int bytesToRead3 = this.A00;
        return bytesToRead3 == i3;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7857D3
    public final void A4n(C8145I4 c8145i4) {
        while (c8145i4.A04() > 0) {
            switch (this.A02) {
                case 0:
                    if (A01(c8145i4)) {
                        this.A02 = 1;
                        this.A0A.A00[0] = Ascii.f52493VT;
                        this.A0A.A00[1] = 119;
                        this.A00 = 2;
                    }
                    break;
                case 1:
                    byte[] bArr = this.A0A.A00;
                    String[] strArr = A0C;
                    if (strArr[0].length() == strArr[2].length()) {
                        String[] strArr2 = A0C;
                        strArr2[7] = "0SbbrZbiygrnA8KIjiYAllo3xZVtG9CY";
                        strArr2[6] = "3iWCKJ6X5JwOa";
                        if (A02(c8145i4, bArr, 128)) {
                            A00();
                            this.A0A.A0Y(0);
                            this.A06.AFv(this.A0A, 128);
                            this.A02 = 2;
                        }
                    } else if (A02(c8145i4, bArr, 128)) {
                        A00();
                        this.A0A.A0Y(0);
                        this.A06.AFv(this.A0A, 128);
                        this.A02 = 2;
                    }
                    break;
                case 2:
                    int iMin = Math.min(c8145i4.A04(), this.A01 - this.A00);
                    this.A06.AFv(c8145i4, iMin);
                    int bytesToRead = this.A00;
                    this.A00 = bytesToRead + iMin;
                    String[] strArr3 = A0C;
                    String str = strArr3[5];
                    String str2 = strArr3[4];
                    int iCharAt = str.charAt(30);
                    int bytesToRead2 = str2.charAt(30);
                    if (iCharAt != bytesToRead2) {
                        A0C[3] = "zjnaxiSB7LOeccAdxYsFw2TSMtFsjVwI";
                        int i3 = this.A00;
                        int bytesToRead3 = this.A01;
                        if (i3 == bytesToRead3) {
                            this.A06.AFw(this.A04, 1, this.A01, 0, null);
                            this.A04 += this.A03;
                            this.A02 = 0;
                        }
                    } else {
                        throw new RuntimeException();
                    }
                    break;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7857D3
    public final void A5B(InterfaceC7791Bz interfaceC7791Bz, C7871DH c7871dh) {
        c7871dh.A05();
        this.A07 = c7871dh.A04();
        this.A06 = interfaceC7791Bz.AHA(c7871dh.A03(), 1);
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
