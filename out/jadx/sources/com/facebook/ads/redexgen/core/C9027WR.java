package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.WR */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9027WR extends AbstractRunnableC8294KY {
    public static byte[] A07;
    public final /* synthetic */ long A00;
    public final /* synthetic */ C9026WQ A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ boolean A05;
    public final /* synthetic */ boolean A06;

    static {
        A02();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 82);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A07 = new byte[]{Ascii.NAK, 33, Ascii.f52492US, -32, Ascii.CAN, 19, Ascii.NAK, Ascii.ETB, Ascii.DC4, 33, 33, Ascii.f52484GS, -32, Ascii.f52484GS, 19, 38, 19, 32, 19, -32, 34, 36, 33, 40, Ascii.ESC, Ascii.SYN, Ascii.ETB, 36, -32, -5, 32, 37, 38, 19, Ascii.f52488RS, Ascii.f52488RS, 4, Ascii.ETB, Ascii.CAN, Ascii.ETB, 36, 36, Ascii.ETB, 36, 2, 36, 33, 40, Ascii.ESC, Ascii.SYN, Ascii.ETB, 36, -74, -62, -64, -127, -68, -63, -58, -57, -76, -70, -59, -76, -64, -127, -74, -62, -63, -57, -72, -63, -57, -61, -59, -62, -55, -68, -73, -72, -59, -127, -100, -63, -58, -57, -76, -65, -65, -91, -72, -71, -72, -59, -59, -72, -59, -93, -59, -62, -55, -68, -73, -72, -59};
    }

    public C9027WR(C9026WQ c9026wq, boolean z2, String str, String str2, String str3, long j3, boolean z3) {
        this.A01 = c9026wq;
        this.A06 = z2;
        this.A02 = str;
        this.A04 = str2;
        this.A03 = str3;
        this.A00 = j3;
        this.A05 = z3;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        boolean fb4aResult = this.A01.A03(A00(0, 52, 96), this.A06, this.A02, this.A04, this.A03, this.A00);
        if (fb4aResult) {
            return;
        }
        boolean fb4aResult2 = this.A05;
        if (fb4aResult2) {
            this.A01.A03(A00(52, 53, 1), this.A06, this.A02, this.A04, this.A03, this.A00);
        }
    }
}
