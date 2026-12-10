package com.facebook.ads.redexgen.core;

import android.util.Log;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Y5 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9126Y5 implements InterfaceC7857D3 {
    public static byte[] A0E;
    public static String[] A0F = {"MuM37mvTkzlYg2EyoGZNQeCtoH5o0amC", "mBjEqUiK3L9cxidSIeTlZKdFAvm", "XHnnymrKKOAQEyDjuW6Oc54SHnyt4GQm", "pkS5", "Uhg1", "yxzae7OE9DkPBU2323XK9iAPH766hQxt", "Bopy6Xk2MIHKC3K2u75K6Kfh", "uzVvOj5dUDYWkx4CAcwiCIxvqEsnaeE6"};
    public long A00;
    public long A01;
    public InterfaceC7801C9 A02;
    public C7862D8 A03;
    public String A04;
    public boolean A05;
    public final C7866DC A0B;
    public final boolean[] A0D = new boolean[3];
    public final C7863D9 A0A = new C7863D9(32, 128);
    public final C7863D9 A08 = new C7863D9(33, 128);
    public final C7863D9 A06 = new C7863D9(34, 128);
    public final C7863D9 A07 = new C7863D9(39, 128);
    public final C7863D9 A09 = new C7863D9(40, 128);
    public final C8145I4 A0C = new C8145I4();

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0E, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 21);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A0E = new byte[]{119, 97, 101, 100, -127, -108, -112, -109, -108, -95, 114, -117, -126, -107, -115, -126, -128, -111, -126, -127, 61, 126, -112, -115, -126, -128, -111, 124, -113, 126, -111, -122, -116, 124, -122, -127, -128, 61, -109, 126, -119, -110, -126, 87, 61, -79, -92, -97, -96, -86, 106, -93, -96, -79, -98};
    }

    static {
        A02();
    }

    public C9126Y5(C7866DC c7866dc) {
        this.A0B = c7866dc;
    }

    public static Format A00(String str, C7863D9 c7863d9, C7863D9 c7863d10, C7863D9 c7863d11) {
        byte[] csd = new byte[c7863d9.A00 + c7863d10.A00 + c7863d11.A00];
        System.arraycopy(c7863d9.A01, 0, csd, 0, c7863d9.A00);
        System.arraycopy(c7863d10.A01, 0, csd, c7863d9.A00, c7863d10.A00);
        System.arraycopy(c7863d11.A01, 0, csd, c7863d9.A00 + c7863d10.A00, c7863d11.A00);
        C8146I5 c8146i5 = new C8146I5(c7863d10.A01, 0, c7863d10.A00);
        c8146i5.A07(44);
        int i3 = c8146i5.A05(3);
        c8146i5.A06();
        c8146i5.A07(88);
        c8146i5.A07(8);
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            if (c8146i5.A0A()) {
                i4 += 89;
            }
            if (c8146i5.A0A()) {
                i4 += 8;
            }
        }
        c8146i5.A07(i4);
        if (i3 > 0) {
            c8146i5.A07((8 - i3) * 2);
        }
        c8146i5.A04();
        int chromaFormatIdc = c8146i5.A04();
        if (chromaFormatIdc == 3) {
            c8146i5.A06();
        }
        int picHeightInLumaSamples = c8146i5.A04();
        int confWinLeftOffset = c8146i5.A04();
        if (c8146i5.A0A()) {
            int toSkip = c8146i5.A04();
            int iA04 = c8146i5.A04();
            int subHeightC = c8146i5.A04();
            int iA05 = c8146i5.A04();
            picHeightInLumaSamples -= (toSkip + iA04) * ((chromaFormatIdc == 1 || chromaFormatIdc == 2) ? 2 : 1);
            confWinLeftOffset -= (subHeightC + iA05) * (chromaFormatIdc == 1 ? 2 : 1);
        }
        c8146i5.A04();
        c8146i5.A04();
        int iA06 = c8146i5.A04();
        for (int i6 = c8146i5.A0A() ? 0 : i3; i6 <= i3; i6++) {
            c8146i5.A04();
            c8146i5.A04();
            c8146i5.A04();
        }
        c8146i5.A04();
        c8146i5.A04();
        c8146i5.A04();
        c8146i5.A04();
        c8146i5.A04();
        c8146i5.A04();
        if (c8146i5.A0A() && c8146i5.A0A()) {
            A05(c8146i5);
        }
        c8146i5.A07(2);
        if (c8146i5.A0A()) {
            c8146i5.A07(8);
            c8146i5.A04();
            c8146i5.A04();
            String[] strArr = A0F;
            if (strArr[3].length() != strArr[4].length()) {
                throw new RuntimeException();
            }
            A0F[5] = "beliyUp3I";
            c8146i5.A06();
        }
        A06(c8146i5);
        if (c8146i5.A0A()) {
            int log2MaxPicOrderCntLsbMinus4 = 0;
            while (true) {
                int maxSubLayersMinus1 = c8146i5.A04();
                if (A0F[6].length() == 30) {
                    A0F[2] = "DqswfFoquAR3l8kr9ImxEhUsB68HngNw";
                    if (log2MaxPicOrderCntLsbMinus4 >= maxSubLayersMinus1) {
                        break;
                    }
                    c8146i5.A07(iA06 + 4 + 1);
                    log2MaxPicOrderCntLsbMinus4++;
                } else {
                    A0F[5] = "eP05A5uOer10TfC46mqSQX";
                    if (log2MaxPicOrderCntLsbMinus4 >= maxSubLayersMinus1) {
                        break;
                    }
                    c8146i5.A07(iA06 + 4 + 1);
                    log2MaxPicOrderCntLsbMinus4++;
                }
            }
        }
        c8146i5.A07(2);
        float f3 = 1.0f;
        if (c8146i5.A0A() && c8146i5.A0A()) {
            int log2MaxPicOrderCntLsbMinus5 = c8146i5.A05(8);
            if (log2MaxPicOrderCntLsbMinus5 == 255) {
                int iA07 = c8146i5.A05(16);
                int iA08 = c8146i5.A05(16);
                if (iA07 != 0 && iA08 != 0) {
                    f3 = iA07 / iA08;
                }
            } else {
                float[] fArr = AbstractC8141I0.A04;
                if (A0F[5].length() == 23) {
                    throw new RuntimeException();
                }
                A0F[5] = "lNxPCo9oIuhji7Gv";
                if (log2MaxPicOrderCntLsbMinus5 < fArr.length) {
                    f3 = AbstractC8141I0.A04[log2MaxPicOrderCntLsbMinus5];
                } else {
                    Log.w(A01(0, 10, 26), A01(10, 35, 8) + log2MaxPicOrderCntLsbMinus5);
                }
            }
        }
        return Format.A03(str, A01(45, 10, 38), null, -1, -1, picHeightInLumaSamples, confWinLeftOffset, -1.0f, Collections.singletonList(csd), -1, f3, null);
    }

    private void A03(long j3, int i3, int i4, long j4) {
        if (this.A05) {
            this.A03.A02(j3, i3);
        } else {
            C7863D9 c7863d9 = this.A0A;
            String[] strArr = A0F;
            if (strArr[3].length() != strArr[4].length()) {
                throw new RuntimeException();
            }
            A0F[5] = "T4Iekhb";
            c7863d9.A04(i4);
            this.A08.A04(i4);
            this.A06.A04(i4);
            if (this.A0A.A03() && this.A08.A03() && this.A06.A03()) {
                this.A02.A69(A00(this.A04, this.A0A, this.A08, this.A06));
                this.A05 = true;
            }
        }
        boolean zA04 = this.A07.A04(i4);
        if (A0F[2].charAt(9) == '6') {
            throw new RuntimeException();
        }
        A0F[5] = "5wZyobeJENeWPOGTXoMwsZ";
        if (zA04) {
            this.A0C.A0b(this.A07.A01, AbstractC8141I0.A02(this.A07.A01, this.A07.A00));
            this.A0C.A0Z(5);
            this.A0B.A02(j4, this.A0C);
        }
        if (this.A09.A04(i4)) {
            this.A0C.A0b(this.A09.A01, AbstractC8141I0.A02(this.A09.A01, this.A09.A00));
            this.A0C.A0Z(5);
            this.A0B.A02(j4, this.A0C);
        }
    }

    private void A04(long j3, int i3, int i4, long j4) {
        if (this.A05) {
            this.A03.A03(j3, i3, i4, j4);
        } else {
            this.A0A.A01(i4);
            this.A08.A01(i4);
            C7863D9 c7863d9 = this.A06;
            if (A0F[2].charAt(9) == '6') {
                throw new RuntimeException();
            }
            A0F[2] = "afSaij9DosEsjnR5OQlOdYTC4yKMsCpR";
            c7863d9.A01(i4);
        }
        this.A07.A01(i4);
        this.A09.A01(i4);
    }

    public static void A05(C8146I5 c8146i5) {
        for (int i3 = 0; i3 < 4; i3++) {
            int i4 = 0;
            while (i4 < 6) {
                int i5 = 1;
                if (!c8146i5.A0A()) {
                    c8146i5.A04();
                } else {
                    int i6 = i3 << 1;
                    if (A0F[5].length() == 23) {
                        throw new RuntimeException();
                    }
                    String[] strArr = A0F;
                    strArr[7] = "Trv63JQRohtZ2guXV2KCLZkCXYmgTsG4";
                    strArr[0] = "BkNV2uBmbZiRokG0PRq1Sv9g32SKHwb9";
                    int sizeId = Math.min(64, 1 << (i6 + 4));
                    if (i3 > 1) {
                        c8146i5.A03();
                    }
                    for (int i7 = 0; i7 < sizeId; i7++) {
                        c8146i5.A03();
                    }
                }
                if (i3 == 3) {
                    i5 = 3;
                }
                i4 += i5;
            }
        }
    }

    public static void A06(C8146I5 c8146i5) {
        int iA04 = c8146i5.A04();
        boolean zA0A = false;
        int numNegativePics = 0;
        for (int stRpsIdx = 0; stRpsIdx < iA04; stRpsIdx++) {
            if (stRpsIdx != 0) {
                zA0A = c8146i5.A0A();
            }
            if (zA0A) {
                c8146i5.A06();
                c8146i5.A04();
                for (int i3 = 0; i3 <= numNegativePics; i3++) {
                    if (c8146i5.A0A()) {
                        c8146i5.A06();
                    }
                }
            } else {
                int previousNumDeltaPocs = c8146i5.A04();
                int iA05 = c8146i5.A04();
                numNegativePics = previousNumDeltaPocs + iA05;
                for (int numShortTermRefPicSets = 0; numShortTermRefPicSets < previousNumDeltaPocs; numShortTermRefPicSets++) {
                    c8146i5.A04();
                    c8146i5.A06();
                }
                for (int numShortTermRefPicSets2 = 0; numShortTermRefPicSets2 < iA05; numShortTermRefPicSets2++) {
                    c8146i5.A04();
                    c8146i5.A06();
                }
            }
        }
    }

    private void A07(byte[] bArr, int i3, int i4) {
        if (this.A05) {
            this.A03.A04(bArr, i3, i4);
        } else {
            this.A0A.A02(bArr, i3, i4);
            this.A08.A02(bArr, i3, i4);
            this.A06.A02(bArr, i3, i4);
        }
        this.A07.A02(bArr, i3, i4);
        this.A09.A02(bArr, i3, i4);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7857D3
    public final void A4n(C8145I4 c8145i4) {
        while (c8145i4.A04() > 0) {
            int iA06 = c8145i4.A06();
            int iA07 = c8145i4.A07();
            byte[] bArr = c8145i4.A00;
            long j3 = this.A01;
            int offset = c8145i4.A04();
            this.A01 = j3 + ((long) offset);
            InterfaceC7801C9 interfaceC7801C9 = this.A02;
            int offset2 = c8145i4.A04();
            interfaceC7801C9.AFv(c8145i4, offset2);
            while (iA06 < iA07) {
                int iA04 = AbstractC8141I0.A04(bArr, iA06, iA07, this.A0D);
                if (iA04 == iA07) {
                    A07(bArr, iA06, iA07);
                    return;
                }
                int bytesWrittenPastPosition = AbstractC8141I0.A00(bArr, iA04);
                int i3 = iA04 - iA06;
                if (i3 > 0) {
                    A07(bArr, iA06, iA04);
                }
                int i4 = iA07 - iA04;
                long j4 = this.A01 - ((long) i4);
                int offset3 = i3 < 0 ? -i3 : 0;
                A03(j4, i4, offset3, this.A00);
                long absolutePosition = this.A00;
                A04(j4, i4, bytesWrittenPastPosition, absolutePosition);
                iA06 = iA04 + 3;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7857D3
    public final void A5B(InterfaceC7791Bz interfaceC7791Bz, C7871DH c7871dh) {
        c7871dh.A05();
        this.A04 = c7871dh.A04();
        this.A02 = interfaceC7791Bz.AHA(c7871dh.A03(), 2);
        this.A03 = new C7862D8(this.A02);
        this.A0B.A03(interfaceC7791Bz, c7871dh);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7857D3
    public final void AEL() {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7857D3
    public final void AEM(long j3, boolean z2) {
        this.A00 = j3;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7857D3
    public final void AG6() {
        AbstractC8141I0.A0B(this.A0D);
        this.A0A.A00();
        this.A08.A00();
        this.A06.A00();
        this.A07.A00();
        this.A09.A00();
        this.A03.A01();
        this.A01 = 0L;
    }
}
