package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ZE */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9197ZE implements InterfaceC76669w {
    public static byte[] A0A;
    public int A00;
    public boolean A01;
    public final int A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final long A06;
    public final C9069X7 A07;
    public final C8149I8 A08;
    public final boolean A09;

    static {
        A02();
    }

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0A, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 56);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A0A = new byte[]{-73, -6, -8, 5, 5, 6, Ascii.f52493VT, -73, -7, -4, -73, 3, -4, 10, 10, -73, Ascii.f52493VT, -1, -8, 5, -73, -44, -28, -9, -24, -24, -25, -12, -56, -15, -12, -46, -18, -29, -5, -28, -29, -27, -19, -61, -24, -10, -25, -12, -44, -25, -28, -9, -24, -24, -25, -12, -49, -11, -82, -63, -78, -78, -79, -66, -110, -69, -66, -100, -72, -83, -59, -82, -83, -81, -73, -103, -65, -1, -13, 10, -44, 7, -8, -8, -9, 4, -33, 5, -54, -58, -53, -97, -46, -61, -61, -62, -49, -86, -48};
    }

    public C9197ZE() {
        this(new C9069X7(true, 65536));
    }

    @Deprecated
    public C9197ZE(C9069X7 c9069x7) {
        this(c9069x7, DefaultLoadControl.DEFAULT_MIN_BUFFER_MS, 50000, 2500, 5000, -1, true);
    }

    @Deprecated
    public C9197ZE(C9069X7 c9069x7, int i3, int i4, int i5, int i6, int i7, boolean z2) {
        this(c9069x7, i3, i4, i5, i6, i7, z2, null);
    }

    @Deprecated
    public C9197ZE(C9069X7 c9069x7, int i3, int i4, int i5, int i6, int i7, boolean z2, C8149I8 c8149i8) {
        String strA01 = A01(54, 19, 20);
        String strA02 = A01(21, 1, 108);
        A03(i5, 0, strA01, strA02);
        String strA03 = A01(22, 32, 74);
        A03(i6, 0, strA03, strA02);
        String strA04 = A01(84, 11, 37);
        A03(i3, i5, strA04, strA01);
        A03(i3, i6, strA04, strA03);
        A03(i4, i3, A01(73, 11, 90), strA04);
        this.A07 = c9069x7;
        this.A06 = ((long) i3) * 1000;
        this.A05 = ((long) i4) * 1000;
        this.A04 = ((long) i5) * 1000;
        this.A03 = ((long) i6) * 1000;
        this.A02 = i7;
        this.A09 = z2;
        this.A08 = c8149i8;
    }

    private final int A00(InterfaceC9193ZA[] interfaceC9193ZAArr, C8065Gm c8065Gm) {
        int iA01 = 0;
        for (int i3 = 0; i3 < targetBufferSize; i3++) {
            if (c8065Gm.A00(i3) != null) {
                int targetBufferSize = interfaceC9193ZAArr[i3].A8a();
                iA01 += AbstractC8161IK.A01(targetBufferSize);
            }
        }
        return iA01;
    }

    public static void A03(int i3, int i4, String str, String str2) {
        AbstractC8120Hf.A05(i3 >= i4, str + A01(0, 21, 95) + str2);
    }

    private void A04(boolean z2) {
        this.A00 = 0;
        if (this.A08 != null && this.A01) {
            this.A08.A03(0);
        }
        this.A01 = false;
        if (z2) {
            this.A07.A03();
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC76669w
    public final C9069X7 A6O() {
        return this.A07;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC76669w
    public final long A6T() {
        return 0L;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC76669w
    public final void ADK() {
        A04(true);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC76669w
    public final void ADi() {
        A04(true);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC76669w
    public final void ADq(InterfaceC9193ZA[] interfaceC9193ZAArr, TrackGroupArray trackGroupArray, C8065Gm c8065Gm) {
        int iA00;
        if (this.A02 == -1) {
            iA00 = A00(interfaceC9193ZAArr, c8065Gm);
        } else {
            iA00 = this.A02;
        }
        this.A00 = iA00;
        this.A07.A04(this.A00);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC76669w
    public final boolean AFs() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC76669w
    public final boolean AGi(long j3, float f3) {
        boolean z2 = true;
        boolean z3 = this.A07.A02() >= this.A00;
        boolean z4 = this.A01;
        long jMin = this.A06;
        if (f3 > 1.0f) {
            jMin = Math.min(AbstractC8161IK.A0C(jMin, f3), this.A05);
        }
        if (j3 < jMin) {
            boolean targetBufferSizeReached = this.A09;
            if (!targetBufferSizeReached && z3) {
                z2 = false;
            }
            this.A01 = z2;
        } else if (j3 > this.A05 || z3) {
            this.A01 = false;
        }
        if (this.A08 != null) {
            boolean targetBufferSizeReached2 = this.A01;
            if (targetBufferSizeReached2 != z4) {
                boolean targetBufferSizeReached3 = this.A01;
                if (targetBufferSizeReached3) {
                    this.A08.A00(0);
                } else {
                    this.A08.A03(0);
                }
            }
        }
        boolean targetBufferSizeReached4 = this.A01;
        return targetBufferSizeReached4;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC76669w
    public final boolean AGl(long j3, float f3, boolean z2) {
        long jA0D = AbstractC8161IK.A0D(j3, f3);
        long j4 = z2 ? this.A03 : this.A04;
        return j4 <= 0 || jA0D >= j4 || (!this.A09 && this.A07.A02() >= this.A00);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC76669w
    public final void onPrepared() {
        A04(false);
    }
}
