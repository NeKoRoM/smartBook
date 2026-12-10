package com.facebook.ads.redexgen.core;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yg */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9163Yg extends AbstractC7803CB {
    public static byte[] A05;
    public static String[] A06 = {"lGyDkwtSGWnyBDNx8VCH6YS5wU7hPdWQ", "PgowCxsSC8EJKJT6apDR", "LPWWnTonb9RlyYc30tl", "RtHeIiqAKzH58z", "0jwO409h5d63SGevyEOv", "LIh4yarHvfESg0ILrv8Z9A7hNJPgMM", "W4YWO", "dzZdewsfodUdBsfR1Ihh4NImnUsz5jl1"};
    public int A00;
    public int A01;
    public boolean A02;
    public final C8145I4 A03;
    public final C8145I4 A04;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 84);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        String[] strArr = A06;
        if (strArr[0].charAt(5) != strArr[7].charAt(5)) {
            throw new RuntimeException();
        }
        A06[5] = "sxdlVolwhrQkkfqceIwrm1GozpbCc1";
        A05 = new byte[]{-34, -15, -20, -19, -9, -88, -18, -9, -6, -11, -23, -4, -88, -10, -9, -4, -88, -5, -3, -8, -8, -9, -6, -4, -19, -20, -62, -88, 71, 58, 53, 54, 64, 0, 50, 71, 52};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.core.AbstractC7803CB
    public final void A0B(C8145I4 c8145i4, long j3) throws C7670A0 {
        int iA0E = c8145i4.A0E();
        long jA09 = j3 + (((long) c8145i4.A09()) * 1000);
        if (iA0E == 0 && !this.A02) {
            C8145I4 c8145i5 = new C8145I4(new byte[c8145i4.A04()]);
            c8145i4.A0c(c8145i5.A00, 0, c8145i4.A04());
            C8163IM c8163imA00 = C8163IM.A00(c8145i5);
            this.A01 = c8163imA00.A02;
            super.A00.A69(Format.A03(null, A00(28, 9, 125), null, -1, -1, c8163imA00.A03, c8163imA00.A01, -1.0f, c8163imA00.A04, -1, c8163imA00.A00, null));
            this.A02 = true;
            return;
        }
        if (iA0E == 1 && this.A02) {
            byte[] bArr = this.A03.A00;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int i3 = 4 - this.A01;
            int i4 = 0;
            while (c8145i4.A04() > 0) {
                c8145i4.A0c(this.A03.A00, i3, this.A01);
                this.A03.A0Y(0);
                int iA0H = this.A03.A0H();
                this.A04.A0Y(0);
                super.A00.AFv(this.A04, 4);
                super.A00.AFv(c8145i4, iA0H);
                i4 = i4 + 4 + iA0H;
            }
            super.A00.AFw(jA09, this.A00 == 1 ? 1 : 0, i4, 0, null);
        }
    }

    static {
        A01();
    }

    public C9163Yg(InterfaceC7801C9 interfaceC7801C9) {
        super(interfaceC7801C9);
        this.A04 = new C8145I4(AbstractC8141I0.A03);
        this.A03 = new C8145I4(4);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC7803CB
    public final boolean A0C(C8145I4 c8145i4) throws C9164Yh {
        int iA0E = c8145i4.A0E();
        int header = iA0E >> 4;
        int frameType = header & 15;
        int i3 = iA0E & 15;
        if (i3 == 7) {
            this.A00 = frameType;
            return frameType != 5;
        }
        throw new C9164Yh(A00(0, 28, 52) + i3);
    }
}
