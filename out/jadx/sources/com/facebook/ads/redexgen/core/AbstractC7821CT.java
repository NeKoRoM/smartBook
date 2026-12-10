package com.facebook.ads.redexgen.core;

import android.util.Log;
import android.util.Pair;
import com.applovin.exoplayer2.common.base.Ascii;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.Id3Frame;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.CT */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC7821CT {
    public static byte[] A00;
    public static String[] A01 = {"wKfvjnTfcOCKDMPJJwrDJ", "BiqBrO9zznhho2tL5UciatPP4bSmOs", "cZYy1M68RFqrdQwlSPY78RcvokmRJ", "tju6iARchYraidMuKGJ5uPvGKVeMW6gD", "Y97vgpZfbX6TvfdF2pMOeBFL", "2mehisQ4WAFPRb0II6r5g", "hLX37fwLOdV4BXkBL9GY87j8KNIyc", "u9IItuxuS7Hs6eOanDo40tgXJH3Fx3"};
    public static final int A02;
    public static final int A03;
    public static final int A04;
    public static final int A05;
    public static final int A06;
    public static final int A07;
    public static final int A08;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static Pair<long[], long[]> A05(C9155YY c9155yy) {
        if (c9155yy != null) {
            C9154YX c9154yxA07 = c9155yy.A07(AbstractC7816CO.A0O);
            String[] strArr = A01;
            if (strArr[1].length() != strArr[7].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[1] = "SB39xNBo9M6iPaB1lJN3UDY5qWf8gr";
            strArr2[7] = "2q10ZFvNKxj4J1CiL420MMAJAxUxvK";
            if (c9154yxA07 != null) {
                C8145I4 c8145i4 = c9154yxA07.A00;
                c8145i4.A0Y(8);
                int iA01 = AbstractC7816CO.A01(c8145i4.A08());
                int iA0H = c8145i4.A0H();
                long[] jArr = new long[iA0H];
                long[] jArr2 = new long[iA0H];
                for (int i3 = 0; i3 < iA0H; i3++) {
                    jArr[i3] = iA01 == 1 ? c8145i4.A0N() : c8145i4.A0M();
                    jArr2[i3] = iA01 == 1 ? c8145i4.A0L() : c8145i4.A08();
                    if (c8145i4.A0U() != 1) {
                        throw new IllegalArgumentException(A0I(272, 23, 57));
                    }
                    c8145i4.A0Z(2);
                }
                return Pair.create(jArr, jArr2);
            }
        }
        return Pair.create(null, null);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0091  */
    /* JADX WARN: Code duplicated, block: B:41:0x009e  */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C7820CS A0B(C8145I4 c8145i4) {
        long jA0M;
        int i3;
        c8145i4.A0Y(8);
        int iA01 = AbstractC7816CO.A01(c8145i4.A08());
        c8145i4.A0Z(iA01 == 0 ? 8 : 16);
        int iA08 = c8145i4.A08();
        c8145i4.A0Z(4);
        boolean z2 = true;
        int iA06 = c8145i4.A06();
        int i4 = iA01 == 0 ? 4 : 8;
        for (int i5 = 0; i5 < i4; i5++) {
            if (c8145i4.A00[iA06 + i5] != -1) {
                z2 = false;
                break;
            }
        }
        if (z2) {
            c8145i4.A0Z(i4);
            jA0M = C16907C.TIME_UNSET;
        } else {
            jA0M = iA01 == 0 ? c8145i4.A0M() : c8145i4.A0N();
            if (jA0M == 0) {
                jA0M = C16907C.TIME_UNSET;
            }
        }
        c8145i4.A0Z(16);
        int iA09 = c8145i4.A08();
        int iA010 = c8145i4.A08();
        c8145i4.A0Z(4);
        int iA011 = c8145i4.A08();
        int iA012 = c8145i4.A08();
        if (iA09 == 0 && iA010 == 65536 && iA011 == (-65536) && iA012 == 0) {
            i3 = 90;
        } else if (iA09 == 0) {
            int i6 = -65536;
            if (A01[4].length() != 24) {
                throw new RuntimeException();
            }
            String[] strArr = A01;
            strArr[0] = "DRv0rQs5Tea6yP10dxVxA";
            strArr[5] = "0Obd8siLUSB8su0UFYouw";
            if (iA010 == i6 && iA011 == 65536 && iA012 == 0) {
                i3 = 270;
            } else if (iA09 != (-65536) && iA010 == 0 && iA011 == 0 && iA012 == (-65536)) {
                i3 = 180;
            } else {
                i3 = 0;
            }
        } else if (iA09 != (-65536)) {
            i3 = 0;
        } else {
            i3 = 0;
        }
        return new C7820CS(iA08, jA0M, i3);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C7837Cj A0C(C9155YY c9155yy, C9154YX c9154yx, long j3, DrmInitData drmInitData, boolean z2, boolean z3) throws C7670A0 {
        long j4 = j3;
        C9155YY c9155yyA06 = c9155yy.A06(AbstractC7816CO.A0d);
        int iA02 = A02(c9155yyA06.A07(AbstractC7816CO.A0V).A00);
        if (iA02 == -1) {
            return null;
        }
        C7820CS c7820csA0B = A0B(c9155yy.A07(AbstractC7816CO.A1J).A00);
        if (j4 == C16907C.TIME_UNSET) {
            j4 = c7820csA0B.A02;
        }
        long jA04 = A04(c9154yx.A00);
        long jA0F = j4 == C16907C.TIME_UNSET ? C16907C.TIME_UNSET : AbstractC8161IK.A0F(j4, 1000000L, jA04);
        C9155YY c9155yyA07 = c9155yyA06.A06(AbstractC7816CO.A0h).A06(AbstractC7816CO.A16);
        Pair<Long, String> pairA06 = A06(c9155yyA06.A07(AbstractC7816CO.A0c).A00);
        C7819CR c7819crA0A = A0A(c9155yyA07.A07(AbstractC7816CO.A1A).A00, c7820csA0B.A00, c7820csA0B.A01, (String) pairA06.second, drmInitData, z3);
        long[] jArr = null;
        long[] jArr2 = null;
        if (!z2) {
            Pair<long[], long[]> pairA05 = A05(c9155yy.A06(AbstractC7816CO.A0N));
            jArr = (long[]) pairA05.first;
            jArr2 = (long[]) pairA05.second;
        }
        if (c7819crA0A.A02 == null) {
            return null;
        }
        return new C7837Cj(c7820csA0B.A00, iA02, ((Long) pairA06.first).longValue(), jA04, jA0F, c7819crA0A.A02, c7819crA0A.A01, c7819crA0A.A03, c7819crA0A.A00, jArr, jArr2);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C7838Ck A0D(C8145I4 c8145i4, int i3, int i4, String str) {
        int i5 = i3 + 8;
        while (i5 - i3 < i4) {
            c8145i4.A0Y(i5);
            int iA08 = c8145i4.A08();
            if (c8145i4.A08() == AbstractC7816CO.A1G) {
                int iA01 = AbstractC7816CO.A01(c8145i4.A08());
                c8145i4.A0Z(1);
                int i6 = 0;
                int i7 = 0;
                if (iA01 != 0) {
                    int iA0E = c8145i4.A0E();
                    String[] strArr = A01;
                    if (strArr[1].length() == strArr[7].length()) {
                        String[] strArr2 = A01;
                        strArr2[6] = "qu8ijNmmTbbg3oNQNlJL6MLizRZ8y";
                        strArr2[2] = "aYTRmwnSMEmjoN0pr4C9D2r3oJTUQ";
                        i6 = (iA0E & PsExtractor.VIDEO_STREAM_MASK) >> 4;
                        i7 = iA0E & 15;
                    }
                    throw new RuntimeException();
                }
                c8145i4.A0Z(1);
                boolean z2 = c8145i4.A0E() == 1;
                int iA0E2 = c8145i4.A0E();
                byte[] bArr = new byte[16];
                c8145i4.A0c(bArr, 0, bArr.length);
                byte[] bArr2 = null;
                if (z2 && iA0E2 == 0) {
                    int iA0E3 = c8145i4.A0E();
                    bArr2 = new byte[iA0E3];
                    c8145i4.A0c(bArr2, 0, iA0E3);
                    if (A01[3].charAt(25) != 'q') {
                        A01[4] = "FzDJD7GxRHP6LR8w8noFgrhr";
                    }
                    throw new RuntimeException();
                }
                return new C7838Ck(z2, str, iA0E2, bArr, i6, i7, bArr2);
            }
            i5 += iA08;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x033e  */
    /* JADX WARN: Code duplicated, block: B:121:0x0344  */
    /* JADX WARN: Code duplicated, block: B:123:0x0369  */
    /* JADX WARN: Code duplicated, block: B:125:0x0373  */
    /* JADX WARN: Code duplicated, block: B:127:0x039c  */
    /* JADX WARN: Code duplicated, block: B:129:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:135:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:175:0x0496  */
    /* JADX WARN: Code duplicated, block: B:214:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:68:0x019b  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c7 A[PHI: r0
      0x01c7: PHI (r0v101 long) = (r0v98 long), (r0v102 long) binds: [B:86:0x01e8, B:76:0x01c5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:88:0x01eb A[PHI: r0
      0x01eb: PHI (r0v99 long) = (r0v98 long), (r0v102 long) binds: [B:86:0x01e8, B:76:0x01c5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C7840Cm A0E(C7837Cj c7837Cj, C9155YY c9155yy, C7793C1 c7793c1) throws C7670A0 {
        InterfaceC7818CQ c9152yv;
        boolean z2;
        long[] jArr;
        int[] iArr;
        long[] jArr2;
        int[] iArr2;
        long j3;
        int[] iArr3;
        long j4;
        long jA0F;
        String[] strArr;
        long jA0F2;
        long jA0F3;
        boolean z3;
        C9154YX c9154yxA07 = c9155yy.A07(AbstractC7816CO.A1C);
        if (c9154yxA07 != null) {
            c9152yv = new C9153YW(c9154yxA07);
        } else {
            C9154YX c9154yxA08 = c9155yy.A07(AbstractC7816CO.A1E);
            if (c9154yxA08 == null) {
                throw new C7670A0(A0I(230, 42, 27));
            }
            c9152yv = new C9152YV(c9154yxA08);
        }
        int iA8C = c9152yv.A8C();
        if (iA8C == 0) {
            return new C7840Cm(c7837Cj, new long[0], new int[0], 0, new long[0], new int[0], C16907C.TIME_UNSET);
        }
        boolean z4 = false;
        C9154YX c9154yxA09 = c9155yy.A07(AbstractC7816CO.A17);
        if (c9154yxA09 == null) {
            z4 = true;
            c9154yxA09 = c9155yy.A07(AbstractC7816CO.A0B);
        }
        C8145I4 c8145i4 = c9154yxA09.A00;
        C8145I4 c8145i5 = c9155yy.A07(AbstractC7816CO.A19).A00;
        C8145I4 c8145i6 = c9155yy.A07(AbstractC7816CO.A1D).A00;
        C9154YX c9154yxA010 = c9155yy.A07(AbstractC7816CO.A1B);
        C8145I4 c8145i7 = c9154yxA010 != null ? c9154yxA010.A00 : null;
        C9154YX c9154yxA011 = c9155yy.A07(AbstractC7816CO.A0C);
        C8145I4 c8145i8 = c9154yxA011 != null ? c9154yxA011.A00 : null;
        C7817CP c7817cp = new C7817CP(c8145i5, c8145i4, z4);
        c8145i6.A0Y(12);
        int iA0H = c8145i6.A0H() - 1;
        int iA0H2 = c8145i6.A0H();
        int iA0H3 = c8145i6.A0H();
        int iA0H4 = 0;
        int iA0H5 = 0;
        int iA08 = 0;
        if (c8145i8 != null) {
            c8145i8.A0Y(12);
            iA0H5 = c8145i8.A0H();
        }
        int iA0H6 = -1;
        int iA0H7 = 0;
        if (c8145i7 != null) {
            c8145i7.A0Y(12);
            iA0H7 = c8145i7.A0H();
            if (iA0H7 > 0) {
                iA0H6 = c8145i7.A0H() - 1;
            } else {
                c8145i7 = null;
            }
        }
        if (!c9152yv.A9S()) {
            z2 = false;
        } else if (A0I(492, 9, 99).equals(c7837Cj.A07.A0O) && iA0H == 0 && iA0H5 == 0 && iA0H7 == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = 0;
        long j5 = 0;
        String strA0I = A0I(128, 11, 82);
        if (z2) {
            long[] jArr3 = new long[c7817cp.A05];
            int[] iArr4 = new int[c7817cp.A05];
            while (c7817cp.A02()) {
                jArr3[c7817cp.A00] = c7817cp.A02;
                iArr4[c7817cp.A00] = c7817cp.A01;
            }
            C7824CW c7824cwA00 = AbstractC7825CX.A00(AbstractC8161IK.A05(c7837Cj.A07.A0A, c7837Cj.A07.A05), jArr3, iArr4, iA0H3);
            jArr = c7824cwA00.A04;
            iArr = c7824cwA00.A03;
            i3 = c7824cwA00.A00;
            jArr2 = c7824cwA00.A05;
            iArr2 = c7824cwA00.A02;
            j3 = c7824cwA00.A01;
        } else {
            jArr = new long[iA8C];
            iArr = new int[iA8C];
            jArr2 = new long[iA8C];
            iArr2 = new int[iA8C];
            long j6 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < iA8C; i5++) {
                while (i4 == 0) {
                    AbstractC8120Hf.A04(c7817cp.A02());
                    j6 = c7817cp.A02;
                    i4 = c7817cp.A01;
                }
                if (c8145i8 != null) {
                    while (iA0H4 == 0 && iA0H5 > 0) {
                        iA0H4 = c8145i8.A0H();
                        iA08 = c8145i8.A08();
                        if (A01[3].charAt(25) == 'q') {
                            throw new RuntimeException();
                        }
                        A01[4] = "T7MS70AgvrSYLWkO1L15UrY6";
                        iA0H5--;
                    }
                    iA0H4--;
                }
                jArr[i5] = j6;
                iArr[i5] = c9152yv.AEq();
                if (iArr[i5] > i3) {
                    i3 = iArr[i5];
                }
                jArr2[i5] = j5 + ((long) iA08);
                iArr2[i5] = c8145i7 == null ? 1 : 0;
                if (i5 == iA0H6) {
                    iArr2[i5] = 1;
                    iA0H7--;
                    if (iA0H7 > 0) {
                        iA0H6 = c8145i7.A0H() - 1;
                    }
                }
                j5 += (long) iA0H3;
                iA0H2--;
                if (iA0H2 == 0 && iA0H > 0) {
                    iA0H2 = c8145i6.A0H();
                    iA0H3 = c8145i6.A08();
                    iA0H--;
                }
                j6 += (long) iArr[i5];
                i4--;
            }
            if (A01[4].length() != 24) {
                String[] strArr2 = A01;
                strArr2[6] = "1x4r3QDhXS8glXG5t4wNB39AR7uuM";
                strArr2[2] = "5j8IEQQYzKn3TpoBKrvmtIcpvFXFY";
                j3 = j5 + ((long) iA08);
                if (iA0H4 == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            } else {
                A01[3] = "J25iE7lToAoHyJubBWfm6kDf3pcJ5bYZ";
                j3 = j5 + ((long) iA08);
                if (iA0H4 == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            }
            AbstractC8120Hf.A03(z3);
            while (iA0H5 > 0) {
                AbstractC8120Hf.A03(c8145i8.A0H() == 0);
                c8145i8.A08();
                iA0H5--;
            }
            if (iA0H7 == 0 && iA0H2 == 0 && i4 == 0 && iA0H == 0) {
                String[] strArr3 = A01;
                if (strArr3[0].length() == strArr3[5].length()) {
                    String[] strArr4 = A01;
                    strArr4[0] = "VsKp6eoYBAwv0r8izw51M";
                    strArr4[5] = "dOPgIEAug0Ialy3H1BUHx";
                }
            } else {
                Log.w(strA0I, A0I(198, 32, 66) + c7837Cj.A00 + A0I(94, 34, 107) + iA0H7 + A0I(0, 35, 91) + iA0H2 + A0I(35, 26, 10) + i4 + A0I(61, 33, 92) + iA0H);
            }
        }
        long jA0F4 = AbstractC8161IK.A0F(j3, 1000000L, c7837Cj.A06);
        if (c7837Cj.A08 != null) {
            boolean zA03 = c7793c1.A03();
            String[] strArr5 = A01;
            if (strArr5[1].length() != strArr5[7].length()) {
                throw new RuntimeException();
            }
            A01[3] = "jVrpzpD1joJQABonj7NJjNbCdWJy5EdT";
            if (!zA03) {
                if (c7837Cj.A08.length == 1) {
                    int i6 = c7837Cj.A03;
                    String[] strArr6 = A01;
                    if (strArr6[6].length() != strArr6[2].length()) {
                        String[] strArr7 = A01;
                        strArr7[6] = "WthGMIXdWOz8Ua0OooxNnGjRurSTX";
                        strArr7[2] = "8iQ8dtTSUAyRJALmcBZVJU5NaK75t";
                        if (i6 == 1) {
                            if (jArr2.length >= 2) {
                                j4 = c7837Cj.A09[0];
                                jA0F = j4 + AbstractC8161IK.A0F(c7837Cj.A08[0], c7837Cj.A06, c7837Cj.A05);
                                strArr = A01;
                                if (strArr[1].length() != strArr[7].length()) {
                                    A01[4] = "rX3C7Ywl9vX0ZnhkJJoFAv9K";
                                    if (A0N(jArr2, j3, j4, jA0F)) {
                                        jA0F2 = AbstractC8161IK.A0F(j4 - jArr2[0], c7837Cj.A07.A0C, c7837Cj.A06);
                                        jA0F3 = AbstractC8161IK.A0F(j3 - jA0F, c7837Cj.A07.A0C, c7837Cj.A06);
                                        if (jA0F2 == 0) {
                                            c7793c1.A00 = (int) jA0F2;
                                            c7793c1.A01 = (int) jA0F3;
                                            AbstractC8161IK.A0a(jArr2, 1000000L, c7837Cj.A06);
                                            return new C7840Cm(c7837Cj, jArr, iArr, i3, jArr2, iArr2, jA0F4);
                                        }
                                        c7793c1.A00 = (int) jA0F2;
                                        c7793c1.A01 = (int) jA0F3;
                                        AbstractC8161IK.A0a(jArr2, 1000000L, c7837Cj.A06);
                                        return new C7840Cm(c7837Cj, jArr, iArr, i3, jArr2, iArr2, jA0F4);
                                    }
                                } else if (A0N(jArr2, j3, j4, jA0F)) {
                                    jA0F2 = AbstractC8161IK.A0F(j4 - jArr2[0], c7837Cj.A07.A0C, c7837Cj.A06);
                                    jA0F3 = AbstractC8161IK.A0F(j3 - jA0F, c7837Cj.A07.A0C, c7837Cj.A06);
                                    if ((jA0F2 == 0 || jA0F3 != 0) && jA0F2 <= 2147483647L && jA0F3 <= 2147483647L) {
                                        c7793c1.A00 = (int) jA0F2;
                                        c7793c1.A01 = (int) jA0F3;
                                        AbstractC8161IK.A0a(jArr2, 1000000L, c7837Cj.A06);
                                        return new C7840Cm(c7837Cj, jArr, iArr, i3, jArr2, iArr2, jA0F4);
                                    }
                                }
                            }
                        }
                    } else {
                        String[] strArr8 = A01;
                        strArr8[1] = "niaOhVyF9zijLlBeQnQS92PK7EH1dL";
                        strArr8[7] = "UB8uQ6YloO9Kj57UpEBRfKbQwbRLnU";
                        if (i6 == 1) {
                            if (jArr2.length >= 2) {
                                j4 = c7837Cj.A09[0];
                                jA0F = j4 + AbstractC8161IK.A0F(c7837Cj.A08[0], c7837Cj.A06, c7837Cj.A05);
                                strArr = A01;
                                if (strArr[1].length() != strArr[7].length()) {
                                    A01[4] = "rX3C7Ywl9vX0ZnhkJJoFAv9K";
                                    if (A0N(jArr2, j3, j4, jA0F)) {
                                        jA0F2 = AbstractC8161IK.A0F(j4 - jArr2[0], c7837Cj.A07.A0C, c7837Cj.A06);
                                        jA0F3 = AbstractC8161IK.A0F(j3 - jA0F, c7837Cj.A07.A0C, c7837Cj.A06);
                                        if (jA0F2 == 0) {
                                            c7793c1.A00 = (int) jA0F2;
                                            c7793c1.A01 = (int) jA0F3;
                                            AbstractC8161IK.A0a(jArr2, 1000000L, c7837Cj.A06);
                                            return new C7840Cm(c7837Cj, jArr, iArr, i3, jArr2, iArr2, jA0F4);
                                        }
                                        c7793c1.A00 = (int) jA0F2;
                                        c7793c1.A01 = (int) jA0F3;
                                        AbstractC8161IK.A0a(jArr2, 1000000L, c7837Cj.A06);
                                        return new C7840Cm(c7837Cj, jArr, iArr, i3, jArr2, iArr2, jA0F4);
                                    }
                                } else if (A0N(jArr2, j3, j4, jA0F)) {
                                    jA0F2 = AbstractC8161IK.A0F(j4 - jArr2[0], c7837Cj.A07.A0C, c7837Cj.A06);
                                    jA0F3 = AbstractC8161IK.A0F(j3 - jA0F, c7837Cj.A07.A0C, c7837Cj.A06);
                                    if (jA0F2 == 0) {
                                        c7793c1.A00 = (int) jA0F2;
                                        c7793c1.A01 = (int) jA0F3;
                                        AbstractC8161IK.A0a(jArr2, 1000000L, c7837Cj.A06);
                                        return new C7840Cm(c7837Cj, jArr, iArr, i3, jArr2, iArr2, jA0F4);
                                    }
                                    c7793c1.A00 = (int) jA0F2;
                                    c7793c1.A01 = (int) jA0F3;
                                    AbstractC8161IK.A0a(jArr2, 1000000L, c7837Cj.A06);
                                    return new C7840Cm(c7837Cj, jArr, iArr, i3, jArr2, iArr2, jA0F4);
                                }
                            }
                        }
                    }
                }
                if (c7837Cj.A08.length == 1 && c7837Cj.A08[0] == 0) {
                    long j7 = c7837Cj.A09[0];
                    for (int i7 = 0; i7 < jArr2.length; i7++) {
                        jArr2[i7] = AbstractC8161IK.A0F(jArr2[i7] - j7, 1000000L, c7837Cj.A06);
                    }
                    return new C7840Cm(c7837Cj, jArr, iArr, i3, jArr2, iArr2, AbstractC8161IK.A0F(j3 - j7, 1000000L, c7837Cj.A06));
                }
                boolean z5 = c7837Cj.A03 == 1;
                int i8 = 0;
                int i9 = 0;
                boolean z6 = false;
                for (int i10 = 0; i10 < c7837Cj.A08.length; i10++) {
                    long j8 = c7837Cj.A09[i10];
                    if (j8 != -1) {
                        long jA0F5 = AbstractC8161IK.A0F(c7837Cj.A08[i10], c7837Cj.A06, c7837Cj.A05);
                        int iA0A = AbstractC8161IK.A0A(jArr2, j8, true, true);
                        int iA0A2 = AbstractC8161IK.A0A(jArr2, j8 + jA0F5, z5, false);
                        i8 += iA0A2 - iA0A;
                        z6 |= i9 != iA0A;
                        i9 = iA0A2;
                    }
                }
                boolean z7 = z6 | (i8 != iA8C);
                long[] jArr4 = z7 ? new long[i8] : jArr;
                if (A01[4].length() == 24) {
                    A01[3] = "HX38PpSpJdKJVnralw4JeP7WhnL3Yt36";
                    if (z7) {
                        iArr3 = new int[i8];
                    } else {
                        iArr3 = iArr;
                    }
                } else if (z7) {
                    iArr3 = new int[i8];
                } else {
                    iArr3 = iArr;
                }
                if (z7) {
                    i3 = 0;
                }
                int[] iArr5 = z7 ? new int[i8] : iArr2;
                long[] jArr5 = new long[i8];
                long j9 = 0;
                int i11 = 0;
                int i12 = 0;
                while (i12 < c7837Cj.A08.length) {
                    long j10 = c7837Cj.A09[i12];
                    long j11 = c7837Cj.A08[i12];
                    if (j10 != -1) {
                        long jA0F6 = AbstractC8161IK.A0F(j11, c7837Cj.A06, c7837Cj.A05) + j10;
                        int iA0A3 = AbstractC8161IK.A0A(jArr2, j10, true, true);
                        int iA0A4 = AbstractC8161IK.A0A(jArr2, jA0F6, z5, false);
                        if (z7) {
                            int i13 = iA0A4 - iA0A3;
                            String[] strArr9 = A01;
                            if (strArr9[0].length() != strArr9[5].length()) {
                                throw new RuntimeException();
                            }
                            String[] strArr10 = A01;
                            strArr10[6] = "8xc2WX4GXe9BUi9sicQW3M3nkEbYD";
                            strArr10[2] = "iLkGavMjd9hnsoPn7ianFz22ioWov";
                            System.arraycopy(jArr, iA0A3, jArr4, i11, i13);
                            System.arraycopy(iArr, iA0A3, iArr3, i11, i13);
                            System.arraycopy(iArr2, iA0A3, iArr5, i11, i13);
                        }
                        if (iA0A3 < iA0A4 && (iArr5[i11] & 1) == 0) {
                            Log.w(strA0I, A0I(139, 59, 60));
                            throw new C9151YU();
                        }
                        while (iA0A3 < iA0A4) {
                            jArr5[i11] = AbstractC8161IK.A0F(j9, 1000000L, c7837Cj.A05) + AbstractC8161IK.A0F(jArr2[iA0A3] - j10, 1000000L, c7837Cj.A06);
                            if (z7 && iArr3[i11] > i3) {
                                i3 = iArr[iA0A3];
                            }
                            i11++;
                            iA0A3++;
                        }
                    } else {
                        String[] strArr11 = A01;
                        if (strArr11[1].length() != strArr11[7].length()) {
                            String[] strArr12 = A01;
                            strArr12[6] = "AsAVvem5NMhWIybfEXO67YivXGRhJ";
                            strArr12[2] = "w3z0UenH5hv2GBLFucIqZRSJgTZ5n";
                        } else {
                            String[] strArr13 = A01;
                            strArr13[1] = "FqUet2Edp63uvuYFixWWLVfsIcw5ss";
                            strArr13[7] = "0Phl3rkV9F7T5BEuWD41D0LyczkgXJ";
                        }
                    }
                    j9 += j11;
                    String[] strArr14 = A01;
                    if (strArr14[0].length() != strArr14[5].length()) {
                        String[] strArr15 = A01;
                        strArr15[1] = "rX1q8KDYISuui1UpUJDl9yaJUetve8";
                        strArr15[7] = "UO8dIb2HXniEFtq1NmRGmusPRyIKNO";
                        i12 += 0;
                    } else {
                        A01[3] = "zEF3wbvGOcT6k47GmAiaT8QyjmuvCsOG";
                        i12++;
                    }
                }
                return new C7840Cm(c7837Cj, jArr4, iArr3, i3, jArr5, iArr5, AbstractC8161IK.A0F(j9, 1000000L, c7837Cj.A06));
            }
        }
        AbstractC8161IK.A0a(jArr2, 1000000L, c7837Cj.A06);
        return new C7840Cm(c7837Cj, jArr, iArr, i3, jArr2, iArr2, jA0F4);
    }

    public static String A0I(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 19);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0J() {
        A00 = new byte[]{-102, -114, -32, -45, -37, -49, -41, -36, -41, -36, -43, -63, -49, -37, -34, -38, -45, -31, -81, -30, -62, -41, -37, -45, -31, -30, -49, -37, -34, -78, -45, -38, -30, -49, -114, 73, 61, -113, -126, -118, 126, -122, -117, -122, -117, -124, 112, 126, -118, -115, -119, -126, -112, 102, -117, 96, -123, -110, -117, -120, 61, -101, -113, -31, -44, -36, -48, -40, -35, -40, -35, -42, -61, -40, -36, -44, -30, -29, -48, -36, -33, -77, -44, -37, -29, -48, -78, -41, -48, -35, -42, -44, -30, -113, -72, -98, -16, -29, -21, -33, -25, -20, -25, -20, -27, -47, -9, -20, -31, -26, -16, -19, -20, -25, -8, -33, -14, -25, -19, -20, -47, -33, -21, -18, -22, -29, -15, -98, -90, -39, -44, -46, -75, -58, -41, -40, -54, -41, -40, -104, -74, -67, -66, -63, -72, -67, -74, 111, -76, -77, -72, -61, 111, -69, -72, -62, -61, -119, 111, -76, -77, -72, -61, 111, -77, -66, -76, -62, 111, -67, -66, -61, 111, -62, -61, -80, -63, -61, 111, -58, -72, -61, -73, 111, -80, 111, -62, -56, -67, -78, 111, -62, -80, -68, -65, -69, -76, 125, -98, -61, -72, -60, -61, -56, -66, -56, -55, -70, -61, -55, 117, -56, -55, -73, -63, 117, -73, -60, -51, 117, -69, -60, -57, 117, -55, -57, -74, -72, -64, 117, -126, -96, -113, -111, -103, 78, -106, -113, -95, 78, -100, -99, 78, -95, -113, -101, -98, -102, -109, 78, -94, -113, -112, -102, -109, 78, -95, -105, -88, -109, 78, -105, -100, -108, -99, -96, -101, -113, -94, -105, -99, -100, -95, -70, -65, -63, -68, -68, -69, -66, -64, -79, -80, 108, -71, -79, -80, -75, -83, 108, -66, -83, -64, -79, 122, -24, -9, -9, -13, -16, -22, -24, -5, -16, -10, -11, -74, -5, -5, -12, -13, -78, -1, -12, -13, -103, -88, -88, -92, -95, -101, -103, -84, -95, -89, -90, 103, -80, 101, -101, -103, -91, -99, -86, -103, 101, -91, -89, -84, -95, -89, -90, -80, -65, -65, -69, -72, -78, -80, -61, -72, -66, -67, 126, -57, 124, -68, -65, -125, 124, -78, -76, -80, 124, -123, Ascii.DEL, -121, -92, -77, -77, -81, -84, -90, -92, -73, -84, -78, -79, 114, -69, 112, -80, -77, 119, 112, -71, -73, -73, -110, -95, -95, -99, -102, -108, -110, -91, -102, -96, -97, 96, -87, 94, -94, -90, -102, -108, -100, -91, -102, -98, -106, 94, -91, -87, 100, -104, -24, -4, -21, -16, -10, -74, -70, -18, -9, -9, -60, -40, -57, -52, -46, -110, -60, -58, -106, -52, -32, -49, -44, -38, -102, -52, -41, -52, -50, -101, -81, -98, -93, -87, 105, -101, -89, -84, 103, -79, -100, -32, -12, -29, -24, -18, -82, -28, -32, -30, -78, -37, -17, -34, -29, -23, -87, -25, -22, -82, -37, -89, -26, -37, -18, -25, -119, -99, -116, -111, -105, 87, -107, -104, -115, -113, -41, -21, -38, -33, -27, -91, -24, -41, -19, 116, -120, 119, 124, -126, 66, -119, -127, 119, 65, 119, -121, -122, -13, 7, -10, -5, 1, -63, 8, 0, -10, -64, -10, 6, 5, -64, -6, -10, -111, -91, -108, -103, -97, 95, -90, -98, -108, 94, -108, -92, -93, 94, -104, -108, 107, -96, -94, -97, -106, -103, -100, -107, 109, -100, -110, -94, -19, -20, -19, -69, -93, -94, -93, -77, -82, -80, -71, -82, 124, 126, -121, -116, -11, -6, -5, -2, -10, -45, 6, 1, -1, -27, -5, Ascii.f52482FF, -9, -78, 5, -6, 1, 7, -2, -10, -78, -12, -9, -78, 2, 1, 5, -5, 6, -5, 8, -9, -94, -85, -94, -81, -125, -113, -118, 126, 61, 126, -111, -116, -118, 61, -122, -112, 61, -118, 126, -117, -127, 126, -111, -116, -113, -106, -37, -45, -30, -49, -20, -37, -19, -27, -79, -95, -90, -89, 94, -97, -78, -83, -85, 94, -89, -79, 94, -85, -97, -84, -94, -97, -78, -83, -80, -73, -88, -92, -86, -93, -69, -67, -86, -68, -85, -100, -91, -102, 87, -104, -85, -90, -92, 87, -96, -86, 87, -92, -104, -91, -101, -104, -85, -90, -87, -80, -13, -28, -9, -13, -80, -93, -98, -97, -97, -110, -115, -114, -104, 88, 92, -112, -103, -103, 1, -12, -17, -16, -6, -70, -20, 1, -18, -35, -48, -53, -52, -42, -106, -49, -52, -35, -54, -39, -52, -57, -56, -46, -110, -37, -112, -39, -47, -57, -111, -46, -47, -107, -111, -39, -45, -101, -100, -113, -118, -117, -107, 85, -98, 83, -100, -108, -118, 84, -107, -108, 88, 84, -100, -106, 95};
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:77:0x019b  */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static void A0K(C8145I4 c8145i4, int i3, int i4, int i5, int i6, int i7, DrmInitData drmInitData, C7819CR c7819cr, int i8) throws C7670A0 {
        DrmInitData drmInitDataA02 = drmInitData;
        int iIntValue = i3;
        c8145i4.A0Y(i4 + 8 + 8);
        c8145i4.A0Z(16);
        int iA0I = c8145i4.A0I();
        int iA0I2 = c8145i4.A0I();
        boolean z2 = false;
        float fA00 = 1.0f;
        c8145i4.A0Z(50);
        int iA06 = c8145i4.A06();
        if (iIntValue == AbstractC7816CO.A0R) {
            Pair<Integer, C7838Ck> pairA09 = A09(c8145i4, i4, i5);
            if (pairA09 != null) {
                iIntValue = ((Integer) pairA09.first).intValue();
                drmInitDataA02 = drmInitDataA02 == null ? null : drmInitDataA02.A02(((C7838Ck) pairA09.second).A02);
                c7819cr.A03[i8] = (C7838Ck) pairA09.second;
            }
            c8145i4.A0Y(iA06);
        }
        List<byte[]> listSingletonList = null;
        String strA0I = null;
        byte[] bArrA0O = null;
        int i9 = -1;
        while (iA06 - i4 < i5) {
            c8145i4.A0Y(iA06);
            int iA07 = c8145i4.A06();
            int iA08 = c8145i4.A08();
            if (iA08 == 0 && c8145i4.A06() - i4 == i5) {
                if (strA0I == null) {
                    return;
                }
                c7819cr.A02 = Format.A04(Integer.toString(i6), strA0I, null, -1, -1, iA0I, iA0I2, -1.0f, listSingletonList, i7, fA00, bArrA0O, i9, null, drmInitDataA02);
            }
            AbstractC8120Hf.A05(iA08 > 0, A0I(574, 32, 127));
            int iA09 = c8145i4.A08();
            if (iA09 == AbstractC7816CO.A08) {
                AbstractC8120Hf.A04(strA0I == null);
                strA0I = A0I(710, 9, 120);
                c8145i4.A0Y(iA07 + 8);
                C8163IM c8163imA00 = C8163IM.A00(c8145i4);
                listSingletonList = c8163imA00.A04;
                c7819cr.A00 = c8163imA00.A02;
                if (!z2) {
                    fA00 = c8163imA00.A00;
                }
            } else if (iA09 == AbstractC7816CO.A0Y) {
                AbstractC8120Hf.A04(strA0I == null);
                strA0I = A0I(719, 10, 84);
                c8145i4.A0Y(iA07 + 8);
                C8167IS c8167isA00 = C8167IS.A00(c8145i4);
                listSingletonList = c8167isA00.A01;
                c7819cr.A00 = c8167isA00.A00;
            } else if (iA09 == AbstractC7816CO.A1U) {
                AbstractC8120Hf.A04(strA0I == null);
                strA0I = iIntValue == AbstractC7816CO.A1S ? A0I(729, 19, 80) : A0I(748, 19, 19);
            } else if (iA09 == AbstractC7816CO.A0D) {
                AbstractC8120Hf.A04(strA0I == null);
                strA0I = A0I(IronSourceError.ERROR_NT_LOAD_AFTER_INIT_FAILED, 10, 22);
            } else if (iA09 == AbstractC7816CO.A0S) {
                AbstractC8120Hf.A04(strA0I == null);
                Pair<String, byte[]> pairA07 = A07(c8145i4, iA07);
                strA0I = (String) pairA07.first;
                listSingletonList = Collections.singletonList((byte[]) pairA07.second);
            } else if (iA09 == AbstractC7816CO.A0p) {
                fA00 = A00(c8145i4, iA07);
                z2 = true;
            } else {
                int i10 = AbstractC7816CO.A1F;
                if (A01[4].length() != 24) {
                    throw new RuntimeException();
                }
                String[] strArr = A01;
                strArr[0] = "iYmWMA5MLL1Wi0FqlWhWy";
                strArr[5] = "xHQBUoymKE76LzHx1pe9u";
                if (iA09 == i10) {
                    bArrA0O = A0O(c8145i4, iA07, iA08);
                } else if (iA09 == AbstractC7816CO.A15) {
                    int iA0E = c8145i4.A0E();
                    c8145i4.A0Z(3);
                    if (iA0E == 0) {
                        switch (c8145i4.A0E()) {
                            case 0:
                                i9 = 0;
                                break;
                            case 1:
                                i9 = 1;
                                break;
                            case 2:
                                i9 = 2;
                                break;
                            case 3:
                                i9 = 3;
                                break;
                        }
                    }
                }
            }
            iA06 += iA08;
        }
        if (strA0I == null) {
            return;
        }
        c7819cr.A02 = Format.A04(Integer.toString(i6), strA0I, null, -1, -1, iA0I, iA0I2, -1.0f, listSingletonList, i7, fA00, bArrA0O, i9, null, drmInitDataA02);
    }

    static {
        A0J();
        A08 = AbstractC8161IK.A08(A0I(696, 4, 39));
        A05 = AbstractC8161IK.A08(A0I(662, 4, 34));
        A07 = AbstractC8161IK.A08(A0I(692, 4, 108));
        A04 = AbstractC8161IK.A08(A0I(636, 4, 102));
        A06 = AbstractC8161IK.A08(A0I(TTAdConstant.STYLE_SIZE_RADIO_2_3, 4, 53));
        A02 = AbstractC8161IK.A08(A0I(606, 4, 44));
        A03 = AbstractC8161IK.A08(A0I(632, 4, 91));
    }

    public static float A00(C8145I4 c8145i4, int i3) {
        c8145i4.A0Y(i3 + 8);
        int vSpacing = c8145i4.A0H();
        int hSpacing = c8145i4.A0H();
        return vSpacing / hSpacing;
    }

    public static int A01(C8145I4 c8145i4) {
        int iA0E = c8145i4.A0E();
        int size = iA0E & 127;
        while ((iA0E & 128) == 128) {
            iA0E = c8145i4.A0E();
            int currentByte = iA0E & 127;
            size = (size << 7) | currentByte;
        }
        return size;
    }

    public static int A02(C8145I4 c8145i4) {
        c8145i4.A0Y(16);
        int iA08 = c8145i4.A08();
        int trackType = A05;
        if (iA08 == trackType) {
            return 1;
        }
        int trackType2 = A08;
        if (iA08 == trackType2) {
            return 2;
        }
        int trackType3 = A07;
        if (iA08 == trackType3) {
            return 3;
        }
        int trackType4 = A04;
        if (iA08 == trackType4) {
            return 3;
        }
        int trackType5 = A06;
        if (iA08 == trackType5) {
            return 3;
        }
        int trackType6 = A02;
        if (iA08 == trackType6) {
            return 3;
        }
        int i3 = A03;
        String[] strArr = A01;
        String str = strArr[0];
        String str2 = strArr[5];
        int length = str.length();
        int trackType7 = str2.length();
        if (length != trackType7) {
            throw new RuntimeException();
        }
        A01[4] = "ptSvWaLuPQhFEfQVJrBGw099";
        if (iA08 == i3) {
            return 4;
        }
        return -1;
    }

    public static int A03(C8145I4 c8145i4, int i3, int i4) {
        int iA06 = c8145i4.A06();
        while (childAtomPosition < i4) {
            c8145i4.A0Y(iA06);
            int iA08 = c8145i4.A08();
            AbstractC8120Hf.A05(iA08 > 0, A0I(574, 32, 127));
            int childAtomSize = c8145i4.A08();
            int childAtomPosition = AbstractC7816CO.A0S;
            if (childAtomSize == childAtomPosition) {
                return iA06;
            }
            iA06 += iA08;
        }
        return -1;
    }

    public static long A04(C8145I4 c8145i4) {
        int fullAtom = 8;
        c8145i4.A0Y(8);
        if (AbstractC7816CO.A01(c8145i4.A08()) != 0) {
            fullAtom = 16;
        }
        c8145i4.A0Z(fullAtom);
        return c8145i4.A0M();
    }

    public static Pair<Long, String> A06(C8145I4 c8145i4) {
        c8145i4.A0Y(8);
        int fullAtom = AbstractC7816CO.A01(c8145i4.A08());
        int languageCode = fullAtom == 0 ? 8 : 16;
        c8145i4.A0Z(languageCode);
        long jA0M = c8145i4.A0M();
        int version = fullAtom == 0 ? 4 : 8;
        c8145i4.A0Z(version);
        int iA0I = c8145i4.A0I();
        int languageCode2 = iA0I >> 10;
        StringBuilder sbAppend = new StringBuilder().append(A0I(0, 0, 85)).append((char) ((languageCode2 & 31) + 96));
        int languageCode3 = iA0I >> 5;
        StringBuilder sbAppend2 = sbAppend.append((char) ((languageCode3 & 31) + 96));
        int languageCode4 = iA0I & 31;
        return Pair.create(Long.valueOf(jA0M), sbAppend2.append((char) (languageCode4 + 96)).toString());
    }

    public static Pair<String, byte[]> A07(C8145I4 c8145i4, int i3) {
        c8145i4.A0Y(i3 + 8 + 4);
        c8145i4.A0Z(1);
        A01(c8145i4);
        c8145i4.A0Z(2);
        int iA0E = c8145i4.A0E();
        if ((iA0E & 128) != 0) {
            c8145i4.A0Z(2);
        }
        if ((iA0E & 64) != 0) {
            c8145i4.A0Z(c8145i4.A0I());
        }
        int i4 = iA0E & 32;
        if (A01[3].charAt(25) != 'q') {
            A01[4] = "9zjbq8A01Hky9x2uEvc360p9";
            if (i4 != 0) {
                c8145i4.A0Z(2);
            }
            c8145i4.A0Z(1);
            A01(c8145i4);
            String mimeType = AbstractC8138Hx.A03(c8145i4.A0E());
            if (!A0I(482, 10, 21).equals(mimeType) && !A0I(501, 13, 0).equals(mimeType)) {
                boolean zEquals = A0I(IronSourceConstants.INIT_COMPLETE, 16, 127).equals(mimeType);
                int objectTypeIndication = A01[4].length();
                if (objectTypeIndication != 24) {
                    throw new RuntimeException();
                }
                String[] strArr = A01;
                strArr[6] = "EPCMbb5M2ndyYlrS8sZelweUVDWhj";
                strArr[2] = "RxyG9YUmCwxkJjXIkU0O3vs0xICJ2";
                if (!zEquals) {
                    c8145i4.A0Z(12);
                    c8145i4.A0Z(1);
                    int flags = A01(c8145i4);
                    byte[] bArr = new byte[flags];
                    c8145i4.A0c(bArr, 0, flags);
                    return Pair.create(mimeType, bArr);
                }
            }
            return Pair.create(mimeType, null);
        }
        throw new RuntimeException();
    }

    public static Pair<Integer, C7838Ck> A08(C8145I4 c8145i4, int i3, int i4) {
        int i5 = i3 + 8;
        int childAtomType = -1;
        int childAtomSize = 0;
        String schemeType = null;
        Integer dataFormat = null;
        while (true) {
            int i6 = i5 - i3;
            String[] strArr = A01;
            String str = strArr[6];
            String str2 = strArr[2];
            int schemeInformationBoxPosition = str.length();
            int childPosition = str2.length();
            if (schemeInformationBoxPosition != childPosition) {
                break;
            }
            String[] strArr2 = A01;
            strArr2[1] = "u8GxPqM0qiVjecpGcAI22AXxAkx5XE";
            strArr2[7] = "6HZRT7kxjkFFZpA9NZx363WBPs3Huj";
            if (i6 < i4) {
                c8145i4.A0Y(i5);
                int schemeInformationBoxSize = c8145i4.A08();
                int schemeInformationBoxPosition2 = c8145i4.A08();
                int childPosition2 = AbstractC7816CO.A0T;
                if (schemeInformationBoxPosition2 == childPosition2) {
                    int childPosition3 = c8145i4.A08();
                    dataFormat = Integer.valueOf(childPosition3);
                } else {
                    int childPosition4 = AbstractC7816CO.A0z;
                    if (schemeInformationBoxPosition2 == childPosition4) {
                        c8145i4.A0Z(4);
                        schemeType = c8145i4.A0S(4);
                    } else {
                        int childPosition5 = AbstractC7816CO.A0y;
                        if (schemeInformationBoxPosition2 == childPosition5) {
                            childAtomType = i5;
                            childAtomSize = schemeInformationBoxSize;
                        }
                    }
                }
                i5 += schemeInformationBoxSize;
            } else {
                if (A0I(566, 4, 56).equals(schemeType) || A0I(558, 4, 119).equals(schemeType) || A0I(570, 4, 6).equals(schemeType) || A0I(TTAdConstant.STYLE_SIZE_RADIO_9_16, 4, 45).equals(schemeType)) {
                    boolean z2 = true;
                    AbstractC8120Hf.A05(dataFormat != null, A0I(610, 22, 10));
                    AbstractC8120Hf.A05(childAtomType != -1, A0I(640, 22, 43));
                    C7838Ck c7838CkA0D = A0D(c8145i4, childAtomType, childAtomSize, schemeType);
                    if (c7838CkA0D == null) {
                        z2 = false;
                    }
                    AbstractC8120Hf.A05(z2, A0I(670, 22, 36));
                    Pair<Integer, C7838Ck> pairCreate = Pair.create(dataFormat, c7838CkA0D);
                    String[] strArr3 = A01;
                    String str3 = strArr3[1];
                    String str4 = strArr3[7];
                    int schemeInformationBoxPosition3 = str3.length();
                    int childPosition6 = str4.length();
                    if (schemeInformationBoxPosition3 != childPosition6) {
                        break;
                    }
                    A01[4] = "BomvvRogxkATO5u6fLPcNSRZ";
                    return pairCreate;
                }
                return null;
            }
        }
        throw new RuntimeException();
    }

    public static Pair<Integer, C7838Ck> A09(C8145I4 c8145i4, int i3, int i4) {
        Pair<Integer, C7838Ck> pairA08;
        int iA06 = c8145i4.A06();
        while (childPosition < i4) {
            c8145i4.A0Y(iA06);
            int iA08 = c8145i4.A08();
            if (A01[3].charAt(25) == 'q') {
                throw new RuntimeException();
            }
            String[] strArr = A01;
            strArr[0] = "z9X14U2xyaoBmPkEGCOx1";
            strArr[5] = "DsriTKfNXeqdZCjpQL7vy";
            AbstractC8120Hf.A05(iA08 > 0, A0I(574, 32, 127));
            int childAtomSize = c8145i4.A08();
            int childPosition = AbstractC7816CO.A13;
            if (childAtomSize == childPosition && (pairA08 = A08(c8145i4, iA06, iA08)) != null) {
                return pairA08;
            }
            iA06 += iA08;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0076  */
    /* JADX WARN: Code duplicated, block: B:71:0x0132  */
    /* JADX WARN: Code duplicated, block: B:76:0x0157  */
    public static C7819CR A0A(C8145I4 c8145i4, int i3, int i4, String str, DrmInitData drmInitData, boolean z2) throws C7670A0 {
        c8145i4.A0Y(12);
        int iA08 = c8145i4.A08();
        C7819CR c7819cr = new C7819CR(iA08);
        int childStartPosition = 0;
        while (childStartPosition < iA08) {
            int iA06 = c8145i4.A06();
            int iA09 = c8145i4.A08();
            AbstractC8120Hf.A05(iA09 > 0, A0I(574, 32, 127));
            int iA010 = c8145i4.A08();
            if (iA010 != AbstractC7816CO.A06 && iA010 != AbstractC7816CO.A07) {
                int i5 = AbstractC7816CO.A0R;
                String[] strArr = A01;
                if (strArr[0].length() == strArr[5].length()) {
                    A01[3] = "lyak74LYl3NueiVoRRMM3bxQDe0CQS4M";
                    if (iA010 == i5 || iA010 == AbstractC7816CO.A0l || iA010 == AbstractC7816CO.A0X || iA010 == AbstractC7816CO.A0W || iA010 == AbstractC7816CO.A0s || iA010 == AbstractC7816CO.A1S || iA010 == AbstractC7816CO.A1T) {
                        A0K(c8145i4, iA010, iA06, iA09, i3, i4, drmInitData, c7819cr, childStartPosition);
                    } else {
                        int i6 = AbstractC7816CO.A0k;
                        String[] strArr2 = A01;
                        if (strArr2[1].length() == strArr2[7].length()) {
                            String[] strArr3 = A01;
                            strArr3[0] = "duDThokwZavf6bDuXF1CS";
                            strArr3[5] = "LUlnqMDpQMMHRYGBb5pBn";
                            if (iA010 == i6 || iA010 == AbstractC7816CO.A0Q || iA010 == AbstractC7816CO.A04 || iA010 == AbstractC7816CO.A0M || iA010 == AbstractC7816CO.A0I) {
                                A0M(c8145i4, iA010, iA06, iA09, i3, str, z2, drmInitData, c7819cr, childStartPosition);
                            } else {
                                int i7 = AbstractC7816CO.A0J;
                                String[] strArr4 = A01;
                                if (strArr4[1].length() != strArr4[7].length()) {
                                    throw new RuntimeException();
                                }
                                String[] strArr5 = A01;
                                strArr5[0] = "GdLGfzxxpEi9vrD3hnmsY";
                                strArr5[5] = "OWzGgAJv4ZQFnapET40NY";
                                if (iA010 == i7 || iA010 == AbstractC7816CO.A0K) {
                                    A0M(c8145i4, iA010, iA06, iA09, i3, str, z2, drmInitData, c7819cr, childStartPosition);
                                } else {
                                    int i8 = AbstractC7816CO.A0L;
                                    if (A01[4].length() == 24) {
                                        A01[3] = "cKQ0nFMbJLdtJPhFqMdBZLcbkFt494U8";
                                        if (iA010 == i8 || iA010 == AbstractC7816CO.A0v || iA010 == AbstractC7816CO.A0w || iA010 == AbstractC7816CO.A0a || iA010 == AbstractC7816CO.A14 || iA010 == AbstractC7816CO.A03 || iA010 == AbstractC7816CO.A05) {
                                            A0M(c8145i4, iA010, iA06, iA09, i3, str, z2, drmInitData, c7819cr, childStartPosition);
                                        } else {
                                            int i9 = AbstractC7816CO.A02;
                                            String[] strArr6 = A01;
                                            if (strArr6[1].length() != strArr6[7].length()) {
                                                A01[3] = "itS1mJNkVsEBjcww7x1AKGi7qQvt6gSt";
                                                if (iA010 != i9) {
                                                    if (iA010 == AbstractC7816CO.A1O && iA010 != AbstractC7816CO.A1W && iA010 != AbstractC7816CO.A18 && iA010 != AbstractC7816CO.A09) {
                                                        if (iA010 == AbstractC7816CO.A0A) {
                                                            c7819cr.A02 = Format.A0B(Integer.toString(i3), A0I(315, 27, 37), null, -1, null);
                                                        }
                                                    }
                                                }
                                            } else {
                                                String[] strArr7 = A01;
                                                strArr7[0] = "XUFCcR3hltcr5N58b41PL";
                                                strArr7[5] = "7kFGsklD5wbfNJVuHwSqq";
                                                if (iA010 != i9) {
                                                    if (iA010 == AbstractC7816CO.A1O) {
                                                    }
                                                }
                                            }
                                            iA06 = iA06;
                                            iA09 = iA09;
                                            A0L(c8145i4, iA010, iA06, iA09, i3, str, c7819cr);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                throw new RuntimeException();
            }
            A0K(c8145i4, iA010, iA06, iA09, i3, i4, drmInitData, c7819cr, childStartPosition);
            c8145i4.A0Y(iA06 + iA09);
            if (A01[4].length() != 24) {
                childStartPosition++;
            } else {
                A01[4] = "gRpHBrURdW9WOHTyJ9LvjA1x";
                childStartPosition++;
            }
        }
        return c7819cr;
    }

    public static Metadata A0F(C9154YX c9154yx, boolean z2) {
        if (z2) {
            return null;
        }
        C8145I4 c8145i4 = c9154yx.A00;
        c8145i4.A0Y(8);
        while (c8145i4.A04() >= 8) {
            int atomPosition = c8145i4.A06();
            int iA08 = c8145i4.A08();
            if (c8145i4.A08() == AbstractC7816CO.A0g) {
                c8145i4.A0Y(atomPosition);
                return A0H(c8145i4, atomPosition + iA08);
            }
            c8145i4.A0Z(iA08 - 8);
        }
        return null;
    }

    public static Metadata A0G(C8145I4 c8145i4, int i3) {
        c8145i4.A0Z(8);
        ArrayList arrayList = new ArrayList();
        while (c8145i4.A06() < i3) {
            Id3Frame id3FrameA04 = AbstractC7829Cb.A04(c8145i4);
            if (id3FrameA04 != null) {
                arrayList.add(id3FrameA04);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    public static Metadata A0H(C8145I4 c8145i4, int i3) {
        c8145i4.A0Z(12);
        while (c8145i4.A06() < i3) {
            int iA06 = c8145i4.A06();
            int atomType = c8145i4.A08();
            int atomSize = c8145i4.A08();
            int atomPosition = AbstractC7816CO.A0Z;
            if (atomSize == atomPosition) {
                c8145i4.A0Y(iA06);
                return A0G(c8145i4, iA06 + atomType);
            }
            int atomPosition2 = atomType - 8;
            c8145i4.A0Z(atomPosition2);
        }
        if (A01[3].charAt(25) == 'q') {
            throw new RuntimeException();
        }
        A01[3] = "eZNVatTIYyd9KfmF8OttG16Me3cbZREr";
        return null;
    }

    public static void A0L(C8145I4 c8145i4, int i3, int i4, int i5, int i6, String str, C7819CR c7819cr) throws C7670A0 {
        String strA0I;
        c8145i4.A0Y(i4 + 8 + 8);
        List listSingletonList = null;
        long j3 = Long.MAX_VALUE;
        if (i3 == AbstractC7816CO.A02) {
            strA0I = A0I(295, 20, 116);
        } else if (i3 == AbstractC7816CO.A1O) {
            strA0I = A0I(388, 28, 30);
            int i7 = (i5 - 8) - 8;
            byte[] bArr = new byte[i7];
            if (A01[4].length() != 24) {
                c8145i4.A0c(bArr, 0, i7);
                listSingletonList = Collections.singletonList(bArr);
            } else {
                String[] strArr = A01;
                strArr[1] = "KykxXqtA4hxsgCSu10LzWv14ucl7xu";
                strArr[7] = "BGtgEZ2LrbQo2YAkZ53sLCFYW54s0h";
                c8145i4.A0c(bArr, 0, i7);
                listSingletonList = Collections.singletonList(bArr);
            }
        } else if (i3 == AbstractC7816CO.A1W) {
            strA0I = A0I(367, 21, 48);
        } else if (i3 == AbstractC7816CO.A18) {
            strA0I = A0I(295, 20, 116);
            j3 = 0;
        } else if (i3 == AbstractC7816CO.A09) {
            strA0I = A0I(342, 25, 60);
            c7819cr.A01 = 1;
        } else {
            throw new IllegalStateException();
        }
        String mimeType = Integer.toString(i6);
        String[] strArr2 = A01;
        if (strArr2[6].length() != strArr2[2].length()) {
            throw new RuntimeException();
        }
        A01[3] = "qNRFp5z8cylDu7M8uboDkb8OElCQgoCr";
        c7819cr.A02 = Format.A09(mimeType, strA0I, null, -1, 0, str, -1, null, j3, listSingletonList);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x027c  */
    /* JADX WARN: Code duplicated, block: B:103:0x0286  */
    /* JADX WARN: Code duplicated, block: B:104:0x029c  */
    /* JADX WARN: Code duplicated, block: B:106:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:107:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:109:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:111:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:113:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:115:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:116:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:118:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:119:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:121:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:128:0x0332 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:146:0x01b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:0x01b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:149:0x01b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:150:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x0084  */
    /* JADX WARN: Code duplicated, block: B:26:0x0092  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:32:0x00be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:46:0x0106  */
    /* JADX WARN: Code duplicated, block: B:48:0x010a  */
    /* JADX WARN: Code duplicated, block: B:49:0x011d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0121  */
    /* JADX WARN: Code duplicated, block: B:53:0x0143  */
    /* JADX WARN: Code duplicated, block: B:54:0x0152  */
    /* JADX WARN: Code duplicated, block: B:55:0x0168  */
    /* JADX WARN: Code duplicated, block: B:57:0x016c  */
    /* JADX WARN: Code duplicated, block: B:59:0x0181  */
    /* JADX WARN: Code duplicated, block: B:61:0x0185  */
    /* JADX WARN: Code duplicated, block: B:63:0x0188  */
    /* JADX WARN: Code duplicated, block: B:65:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:67:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:71:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:75:0x01de  */
    /* JADX WARN: Code duplicated, block: B:77:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:82:0x0208  */
    /* JADX WARN: Code duplicated, block: B:84:0x0216  */
    /* JADX WARN: Code duplicated, block: B:85:0x0221  */
    /* JADX WARN: Code duplicated, block: B:87:0x0225  */
    /* JADX WARN: Code duplicated, block: B:89:0x0229  */
    /* JADX WARN: Code duplicated, block: B:90:0x0235  */
    /* JADX WARN: Code duplicated, block: B:92:0x0239  */
    /* JADX WARN: Code duplicated, block: B:93:0x0245  */
    /* JADX WARN: Code duplicated, block: B:95:0x0259  */
    /* JADX WARN: Code duplicated, block: B:97:0x0267  */
    public static void A0M(C8145I4 c8145i4, int i3, int childPosition, int i4, int i5, String mimeType, boolean z2, DrmInitData drmInitData, C7819CR c7819cr, int i6) throws C7670A0 {
        int iA0I;
        int iA0F;
        String strA0I;
        int i7;
        int atomType;
        int esdsAtomPosition;
        int i8;
        int length;
        int esdsAtomPosition2;
        int esdsAtomPosition3;
        int esdsAtomPosition4;
        int esdsAtomPosition5;
        int i9;
        int length2;
        int esdsAtomPosition6;
        int esdsAtomPosition7;
        int esdsAtomPosition8;
        String str;
        int esdsAtomPosition9;
        int esdsAtomPosition10;
        int esdsAtomPosition11;
        int esdsAtomPosition12;
        String str2;
        int esdsAtomPosition13;
        byte[] bArr;
        int childAtomSize;
        String[] strArr;
        boolean z3;
        int iA08;
        int iA03;
        String string;
        String str3;
        String[] strArr2;
        DrmInitData drmInitDataA02 = drmInitData;
        int childPosition2 = i3;
        c8145i4.A0Y(childPosition + 8 + 8);
        int quickTimeSoundDescriptionVersion = 0;
        if (z2) {
            quickTimeSoundDescriptionVersion = c8145i4.A0I();
            c8145i4.A0Z(6);
        } else {
            c8145i4.A0Z(8);
        }
        if (quickTimeSoundDescriptionVersion == 0 || quickTimeSoundDescriptionVersion == 1) {
            iA0I = c8145i4.A0I();
            c8145i4.A0Z(6);
            iA0F = c8145i4.A0F();
            if (quickTimeSoundDescriptionVersion == 1) {
                c8145i4.A0Z(16);
            }
        } else if (quickTimeSoundDescriptionVersion == 2) {
            c8145i4.A0Z(16);
            iA0F = (int) Math.round(c8145i4.A03());
            iA0I = c8145i4.A0H();
            c8145i4.A0Z(20);
        } else {
            return;
        }
        int quickTimeSoundDescriptionVersion2 = c8145i4.A06();
        if (childPosition2 == AbstractC7816CO.A0Q) {
            Pair<Integer, C7838Ck> pairA09 = A09(c8145i4, childPosition, i4);
            if (pairA09 != null) {
                childPosition2 = ((Integer) pairA09.first).intValue();
                if (drmInitDataA02 == null) {
                    drmInitDataA02 = null;
                } else {
                    drmInitDataA02 = drmInitDataA02.A02(((C7838Ck) pairA09.second).A02);
                }
                if (A01[3].charAt(25) != 'q') {
                    A01[4] = "ClMmTzEirLQQWaoaw26IKZCw";
                    c7819cr.A03[i6] = (C7838Ck) pairA09.second;
                }
            }
            c8145i4.A0Y(quickTimeSoundDescriptionVersion2);
            strA0I = null;
            i7 = AbstractC7816CO.A04;
            atomType = A01[4].length();
            if (atomType != 24) {
                String[] strArr3 = A01;
                strArr3[6] = "Mdkh6Mkttrjr2CfN4mqLgx9XFIE7Y";
                strArr3[2] = "iAZGrP25zg35EJYjSm5Cl3znbejzR";
                if (childPosition2 == i7) {
                    strA0I = A0I(426, 9, 80);
                } else {
                    esdsAtomPosition = AbstractC7816CO.A0M;
                    if (childPosition2 == esdsAtomPosition) {
                        strA0I = A0I(457, 10, 108);
                    } else {
                        i8 = AbstractC7816CO.A0I;
                        String[] strArr4 = A01;
                        String mimeType2 = strArr4[0];
                        String str4 = strArr4[5];
                        length = mimeType2.length();
                        esdsAtomPosition2 = str4.length();
                        if (length == esdsAtomPosition2) {
                            String[] strArr5 = A01;
                            strArr5[6] = "Zqe6d8cjHif8ypNB2BqCb7eNUxdxZ";
                            strArr5[2] = "QA9ktGqLcEAqVLo1te6DtcBXMYCen";
                            if (childPosition2 == i8) {
                                strA0I = A0I(501, 13, 0);
                            } else {
                                esdsAtomPosition3 = AbstractC7816CO.A0K;
                                if (childPosition2 != esdsAtomPosition3) {
                                    esdsAtomPosition4 = AbstractC7816CO.A0L;
                                    if (childPosition2 == esdsAtomPosition4) {
                                        strA0I = A0I(IronSourceConstants.INIT_COMPLETE, 16, 127);
                                    } else {
                                        esdsAtomPosition5 = AbstractC7816CO.A0J;
                                        if (childPosition2 == esdsAtomPosition5) {
                                            strA0I = A0I(IronSourceError.ERROR_AD_UNIT_CAPPED, 28, 29);
                                        } else {
                                            i9 = AbstractC7816CO.A0v;
                                            String[] strArr6 = A01;
                                            String mimeType3 = strArr6[1];
                                            String str5 = strArr6[7];
                                            length2 = mimeType3.length();
                                            esdsAtomPosition6 = str5.length();
                                            if (length2 != esdsAtomPosition6) {
                                                String[] strArr7 = A01;
                                                strArr7[0] = "Za6iKmGifzJSKPrg9mzrH";
                                                strArr7[5] = "sngbP1wZsMOGH9hu1alub";
                                                if (childPosition2 == i9) {
                                                    String[] strArr8 = A01;
                                                    String str6 = strArr8[6];
                                                    str2 = strArr8[2];
                                                    esdsAtomPosition13 = str6.length();
                                                    if (esdsAtomPosition13 == str2.length()) {
                                                        String[] strArr9 = A01;
                                                        strArr9[6] = "ImiLuJdYJHxCSyJBtjj1nlpw8DqsI";
                                                        strArr9[2] = "3ETlNfirEj2exDwwoviDJOepzhB6D";
                                                        strA0I = A0I(TTAdConstant.PACKAGE_NAME_CODE, 10, 116);
                                                    }
                                                } else {
                                                    esdsAtomPosition7 = AbstractC7816CO.A0w;
                                                    if (childPosition2 == esdsAtomPosition7) {
                                                        strA0I = A0I(445, 12, 39);
                                                    } else {
                                                        esdsAtomPosition8 = AbstractC7816CO.A0a;
                                                        if (childPosition2 != esdsAtomPosition8) {
                                                            esdsAtomPosition10 = AbstractC7816CO.A14;
                                                            if (childPosition2 == esdsAtomPosition10) {
                                                                String[] strArr10 = A01;
                                                                String str7 = strArr10[0];
                                                                str = strArr10[5];
                                                                esdsAtomPosition9 = str7.length();
                                                                if (esdsAtomPosition9 != str.length()) {
                                                                    throw new RuntimeException();
                                                                }
                                                                String[] strArr11 = A01;
                                                                strArr11[1] = "HpMoEBh7wJwh423AWemPuBKWXentdM";
                                                                strArr11[7] = "QuzHJbRWBF8tTBbq9KA2qEe5RgzvTY";
                                                                strA0I = A0I(492, 9, 99);
                                                            } else {
                                                                esdsAtomPosition11 = AbstractC7816CO.A03;
                                                                if (childPosition2 == esdsAtomPosition11) {
                                                                    strA0I = A0I(482, 10, 21);
                                                                } else {
                                                                    esdsAtomPosition12 = AbstractC7816CO.A05;
                                                                    if (childPosition2 == esdsAtomPosition12) {
                                                                        strA0I = A0I(435, 10, 88);
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            String[] strArr12 = A01;
                                                            String str8 = strArr12[0];
                                                            str = strArr12[5];
                                                            esdsAtomPosition9 = str8.length();
                                                            if (esdsAtomPosition9 != str.length()) {
                                                                throw new RuntimeException();
                                                            }
                                                            String[] strArr13 = A01;
                                                            strArr13[1] = "HpMoEBh7wJwh423AWemPuBKWXentdM";
                                                            strArr13[7] = "QuzHJbRWBF8tTBbq9KA2qEe5RgzvTY";
                                                            strA0I = A0I(492, 9, 99);
                                                        }
                                                    }
                                                }
                                            } else {
                                                A01[3] = "edjy6hWV1aP471I9DFgChAk6TLiFBb4Y";
                                                if (childPosition2 == i9) {
                                                    String[] strArr14 = A01;
                                                    String str9 = strArr14[6];
                                                    str2 = strArr14[2];
                                                    esdsAtomPosition13 = str9.length();
                                                    if (esdsAtomPosition13 == str2.length()) {
                                                        String[] strArr15 = A01;
                                                        strArr15[6] = "ImiLuJdYJHxCSyJBtjj1nlpw8DqsI";
                                                        strArr15[2] = "3ETlNfirEj2exDwwoviDJOepzhB6D";
                                                        strA0I = A0I(TTAdConstant.PACKAGE_NAME_CODE, 10, 116);
                                                    }
                                                } else {
                                                    esdsAtomPosition7 = AbstractC7816CO.A0w;
                                                    if (childPosition2 == esdsAtomPosition7) {
                                                        strA0I = A0I(445, 12, 39);
                                                    } else {
                                                        esdsAtomPosition8 = AbstractC7816CO.A0a;
                                                        if (childPosition2 != esdsAtomPosition8) {
                                                            esdsAtomPosition10 = AbstractC7816CO.A14;
                                                            if (childPosition2 == esdsAtomPosition10) {
                                                                String[] strArr16 = A01;
                                                                String str10 = strArr16[0];
                                                                str = strArr16[5];
                                                                esdsAtomPosition9 = str10.length();
                                                                if (esdsAtomPosition9 != str.length()) {
                                                                    throw new RuntimeException();
                                                                }
                                                                String[] strArr17 = A01;
                                                                strArr17[1] = "HpMoEBh7wJwh423AWemPuBKWXentdM";
                                                                strArr17[7] = "QuzHJbRWBF8tTBbq9KA2qEe5RgzvTY";
                                                                strA0I = A0I(492, 9, 99);
                                                            } else {
                                                                esdsAtomPosition11 = AbstractC7816CO.A03;
                                                                if (childPosition2 == esdsAtomPosition11) {
                                                                    strA0I = A0I(482, 10, 21);
                                                                } else {
                                                                    esdsAtomPosition12 = AbstractC7816CO.A05;
                                                                    if (childPosition2 == esdsAtomPosition12) {
                                                                        strA0I = A0I(435, 10, 88);
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            String[] strArr18 = A01;
                                                            String str11 = strArr18[0];
                                                            str = strArr18[5];
                                                            esdsAtomPosition9 = str11.length();
                                                            if (esdsAtomPosition9 != str.length()) {
                                                                throw new RuntimeException();
                                                            }
                                                            String[] strArr19 = A01;
                                                            strArr19[1] = "HpMoEBh7wJwh423AWemPuBKWXentdM";
                                                            strArr19[7] = "QuzHJbRWBF8tTBbq9KA2qEe5RgzvTY";
                                                            strA0I = A0I(492, 9, 99);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    strA0I = A0I(IronSourceConstants.INIT_COMPLETE, 16, 127);
                                }
                            }
                        }
                    }
                }
                bArr = null;
                while (quickTimeSoundDescriptionVersion2 - childPosition < i4) {
                    c8145i4.A0Y(quickTimeSoundDescriptionVersion2);
                    childAtomSize = c8145i4.A08();
                    strArr = A01;
                    if (strArr[1].length() != strArr[7].length()) {
                        A01[4] = "77JkTzz3NFo7gTAW49b3hBRm";
                        if (childAtomSize > 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                    } else if (childAtomSize > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    AbstractC8120Hf.A05(z3, A0I(574, 32, 127));
                    iA08 = c8145i4.A08();
                    if (iA08 != AbstractC7816CO.A0S) {
                        if (!z2) {
                        }
                        if (iA08 == AbstractC7816CO.A0E) {
                            c8145i4.A0Y(quickTimeSoundDescriptionVersion2 + 8);
                            c7819cr.A02 = AbstractC7701AV.A07(c8145i4, Integer.toString(i5), mimeType, drmInitDataA02);
                        } else if (iA08 == AbstractC7816CO.A0H) {
                            c8145i4.A0Y(quickTimeSoundDescriptionVersion2 + 8);
                            c7819cr.A02 = AbstractC7701AV.A08(c8145i4, Integer.toString(i5), mimeType, drmInitDataA02);
                        } else if (iA08 == AbstractC7816CO.A0G) {
                            string = Integer.toString(i5);
                            str3 = strA0I;
                            strArr2 = A01;
                            if (strArr2[0].length() != strArr2[5].length()) {
                                c7819cr.A02 = Format.A07(string, str3, null, -1, -1, iA0I, iA0F, null, drmInitDataA02, 0, mimeType);
                            } else {
                                A01[4] = "EBLYUFe8VXGddau7pqu73bNM";
                                c7819cr.A02 = Format.A07(string, str3, null, -1, -1, iA0I, iA0F, null, drmInitDataA02, 0, mimeType);
                            }
                        } else if (iA08 == AbstractC7816CO.A05) {
                            bArr = new byte[childAtomSize];
                            c8145i4.A0Y(quickTimeSoundDescriptionVersion2);
                            c8145i4.A0c(bArr, 0, childAtomSize);
                        }
                    } else {
                        if (iA08 == AbstractC7816CO.A0S) {
                            iA03 = quickTimeSoundDescriptionVersion2;
                        } else {
                            iA03 = A03(c8145i4, quickTimeSoundDescriptionVersion2, childAtomSize);
                        }
                        if (iA03 != -1) {
                            Pair<String, byte[]> pairA07 = A07(c8145i4, iA03);
                            strA0I = (String) pairA07.first;
                            bArr = (byte[]) pairA07.second;
                            if (A0I(467, 15, InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS).equals(strA0I)) {
                                Pair<Integer, Integer> pairA03 = AbstractC8124Hj.A03(bArr);
                                iA0F = ((Integer) pairA03.first).intValue();
                                iA0I = ((Integer) pairA03.second).intValue();
                            }
                        }
                    }
                    quickTimeSoundDescriptionVersion2 += childAtomSize;
                }
                if (c7819cr.A02 == null) {
                    return;
                } else {
                    return;
                }
            }
            String[] strArr20 = A01;
            strArr20[6] = "PwA5j1KgKbwMGSx2ZfBAphzj3gSm0";
            strArr20[2] = "eWbH0yxX37TjnorAUcqiGnPlAT3ga";
            if (childPosition2 == i7) {
                strA0I = A0I(426, 9, 80);
            } else {
                esdsAtomPosition = AbstractC7816CO.A0M;
                if (childPosition2 == esdsAtomPosition) {
                    strA0I = A0I(457, 10, 108);
                } else {
                    i8 = AbstractC7816CO.A0I;
                    String[] strArr21 = A01;
                    String mimeType4 = strArr21[0];
                    String str12 = strArr21[5];
                    length = mimeType4.length();
                    esdsAtomPosition2 = str12.length();
                    if (length == esdsAtomPosition2) {
                        String[] strArr22 = A01;
                        strArr22[6] = "Zqe6d8cjHif8ypNB2BqCb7eNUxdxZ";
                        strArr22[2] = "QA9ktGqLcEAqVLo1te6DtcBXMYCen";
                        if (childPosition2 == i8) {
                            strA0I = A0I(501, 13, 0);
                        } else {
                            esdsAtomPosition3 = AbstractC7816CO.A0K;
                            if (childPosition2 != esdsAtomPosition3) {
                                esdsAtomPosition4 = AbstractC7816CO.A0L;
                                if (childPosition2 == esdsAtomPosition4) {
                                    strA0I = A0I(IronSourceConstants.INIT_COMPLETE, 16, 127);
                                } else {
                                    esdsAtomPosition5 = AbstractC7816CO.A0J;
                                    if (childPosition2 == esdsAtomPosition5) {
                                        strA0I = A0I(IronSourceError.ERROR_AD_UNIT_CAPPED, 28, 29);
                                    } else {
                                        i9 = AbstractC7816CO.A0v;
                                        String[] strArr23 = A01;
                                        String mimeType5 = strArr23[1];
                                        String str13 = strArr23[7];
                                        length2 = mimeType5.length();
                                        esdsAtomPosition6 = str13.length();
                                        if (length2 != esdsAtomPosition6) {
                                            String[] strArr24 = A01;
                                            strArr24[0] = "Za6iKmGifzJSKPrg9mzrH";
                                            strArr24[5] = "sngbP1wZsMOGH9hu1alub";
                                            if (childPosition2 == i9) {
                                                String[] strArr110 = A01;
                                                String str14 = strArr110[6];
                                                str2 = strArr110[2];
                                                esdsAtomPosition13 = str14.length();
                                                if (esdsAtomPosition13 == str2.length()) {
                                                    String[] strArr111 = A01;
                                                    strArr111[6] = "ImiLuJdYJHxCSyJBtjj1nlpw8DqsI";
                                                    strArr111[2] = "3ETlNfirEj2exDwwoviDJOepzhB6D";
                                                    strA0I = A0I(TTAdConstant.PACKAGE_NAME_CODE, 10, 116);
                                                }
                                            } else {
                                                esdsAtomPosition7 = AbstractC7816CO.A0w;
                                                if (childPosition2 == esdsAtomPosition7) {
                                                    strA0I = A0I(445, 12, 39);
                                                } else {
                                                    esdsAtomPosition8 = AbstractC7816CO.A0a;
                                                    if (childPosition2 != esdsAtomPosition8) {
                                                        esdsAtomPosition10 = AbstractC7816CO.A14;
                                                        if (childPosition2 == esdsAtomPosition10) {
                                                            String[] strArr112 = A01;
                                                            String str15 = strArr112[0];
                                                            str = strArr112[5];
                                                            esdsAtomPosition9 = str15.length();
                                                            if (esdsAtomPosition9 != str.length()) {
                                                                throw new RuntimeException();
                                                            }
                                                            String[] strArr113 = A01;
                                                            strArr113[1] = "HpMoEBh7wJwh423AWemPuBKWXentdM";
                                                            strArr113[7] = "QuzHJbRWBF8tTBbq9KA2qEe5RgzvTY";
                                                            strA0I = A0I(492, 9, 99);
                                                        } else {
                                                            esdsAtomPosition11 = AbstractC7816CO.A03;
                                                            if (childPosition2 == esdsAtomPosition11) {
                                                                strA0I = A0I(482, 10, 21);
                                                            } else {
                                                                esdsAtomPosition12 = AbstractC7816CO.A05;
                                                                if (childPosition2 == esdsAtomPosition12) {
                                                                    strA0I = A0I(435, 10, 88);
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        String[] strArr114 = A01;
                                                        String str16 = strArr114[0];
                                                        str = strArr114[5];
                                                        esdsAtomPosition9 = str16.length();
                                                        if (esdsAtomPosition9 != str.length()) {
                                                            throw new RuntimeException();
                                                        }
                                                        String[] strArr115 = A01;
                                                        strArr115[1] = "HpMoEBh7wJwh423AWemPuBKWXentdM";
                                                        strArr115[7] = "QuzHJbRWBF8tTBbq9KA2qEe5RgzvTY";
                                                        strA0I = A0I(492, 9, 99);
                                                    }
                                                }
                                            }
                                        } else {
                                            A01[3] = "edjy6hWV1aP471I9DFgChAk6TLiFBb4Y";
                                            if (childPosition2 == i9) {
                                                String[] strArr116 = A01;
                                                String str17 = strArr116[6];
                                                str2 = strArr116[2];
                                                esdsAtomPosition13 = str17.length();
                                                if (esdsAtomPosition13 == str2.length()) {
                                                    String[] strArr117 = A01;
                                                    strArr117[6] = "ImiLuJdYJHxCSyJBtjj1nlpw8DqsI";
                                                    strArr117[2] = "3ETlNfirEj2exDwwoviDJOepzhB6D";
                                                    strA0I = A0I(TTAdConstant.PACKAGE_NAME_CODE, 10, 116);
                                                }
                                            } else {
                                                esdsAtomPosition7 = AbstractC7816CO.A0w;
                                                if (childPosition2 == esdsAtomPosition7) {
                                                    strA0I = A0I(445, 12, 39);
                                                } else {
                                                    esdsAtomPosition8 = AbstractC7816CO.A0a;
                                                    if (childPosition2 != esdsAtomPosition8) {
                                                        esdsAtomPosition10 = AbstractC7816CO.A14;
                                                        if (childPosition2 == esdsAtomPosition10) {
                                                            String[] strArr118 = A01;
                                                            String str18 = strArr118[0];
                                                            str = strArr118[5];
                                                            esdsAtomPosition9 = str18.length();
                                                            if (esdsAtomPosition9 != str.length()) {
                                                                throw new RuntimeException();
                                                            }
                                                            String[] strArr119 = A01;
                                                            strArr119[1] = "HpMoEBh7wJwh423AWemPuBKWXentdM";
                                                            strArr119[7] = "QuzHJbRWBF8tTBbq9KA2qEe5RgzvTY";
                                                            strA0I = A0I(492, 9, 99);
                                                        } else {
                                                            esdsAtomPosition11 = AbstractC7816CO.A03;
                                                            if (childPosition2 == esdsAtomPosition11) {
                                                                strA0I = A0I(482, 10, 21);
                                                            } else {
                                                                esdsAtomPosition12 = AbstractC7816CO.A05;
                                                                if (childPosition2 == esdsAtomPosition12) {
                                                                    strA0I = A0I(435, 10, 88);
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        String[] strArr1110 = A01;
                                                        String str19 = strArr1110[0];
                                                        str = strArr1110[5];
                                                        esdsAtomPosition9 = str19.length();
                                                        if (esdsAtomPosition9 != str.length()) {
                                                            throw new RuntimeException();
                                                        }
                                                        String[] strArr1111 = A01;
                                                        strArr1111[1] = "HpMoEBh7wJwh423AWemPuBKWXentdM";
                                                        strArr1111[7] = "QuzHJbRWBF8tTBbq9KA2qEe5RgzvTY";
                                                        strA0I = A0I(492, 9, 99);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                strA0I = A0I(IronSourceConstants.INIT_COMPLETE, 16, 127);
                            }
                        }
                    }
                }
            }
            bArr = null;
            while (quickTimeSoundDescriptionVersion2 - childPosition < i4) {
                c8145i4.A0Y(quickTimeSoundDescriptionVersion2);
                childAtomSize = c8145i4.A08();
                strArr = A01;
                if (strArr[1].length() != strArr[7].length()) {
                    A01[4] = "77JkTzz3NFo7gTAW49b3hBRm";
                    if (childAtomSize > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                } else if (childAtomSize > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                AbstractC8120Hf.A05(z3, A0I(574, 32, 127));
                iA08 = c8145i4.A08();
                if (iA08 != AbstractC7816CO.A0S) {
                    if (!z2) {
                    }
                    if (iA08 == AbstractC7816CO.A0E) {
                        c8145i4.A0Y(quickTimeSoundDescriptionVersion2 + 8);
                        c7819cr.A02 = AbstractC7701AV.A07(c8145i4, Integer.toString(i5), mimeType, drmInitDataA02);
                    } else if (iA08 == AbstractC7816CO.A0H) {
                        c8145i4.A0Y(quickTimeSoundDescriptionVersion2 + 8);
                        c7819cr.A02 = AbstractC7701AV.A08(c8145i4, Integer.toString(i5), mimeType, drmInitDataA02);
                    } else if (iA08 == AbstractC7816CO.A0G) {
                        string = Integer.toString(i5);
                        str3 = strA0I;
                        strArr2 = A01;
                        if (strArr2[0].length() != strArr2[5].length()) {
                            c7819cr.A02 = Format.A07(string, str3, null, -1, -1, iA0I, iA0F, null, drmInitDataA02, 0, mimeType);
                        } else {
                            A01[4] = "EBLYUFe8VXGddau7pqu73bNM";
                            c7819cr.A02 = Format.A07(string, str3, null, -1, -1, iA0I, iA0F, null, drmInitDataA02, 0, mimeType);
                        }
                    } else if (iA08 == AbstractC7816CO.A05) {
                        bArr = new byte[childAtomSize];
                        c8145i4.A0Y(quickTimeSoundDescriptionVersion2);
                        c8145i4.A0c(bArr, 0, childAtomSize);
                    }
                } else {
                    if (iA08 == AbstractC7816CO.A0S) {
                        iA03 = quickTimeSoundDescriptionVersion2;
                    } else {
                        iA03 = A03(c8145i4, quickTimeSoundDescriptionVersion2, childAtomSize);
                    }
                    if (iA03 != -1) {
                        Pair<String, byte[]> pairA08 = A07(c8145i4, iA03);
                        strA0I = (String) pairA08.first;
                        bArr = (byte[]) pairA08.second;
                        if (A0I(467, 15, InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS).equals(strA0I)) {
                            Pair<Integer, Integer> pairA04 = AbstractC8124Hj.A03(bArr);
                            iA0F = ((Integer) pairA04.first).intValue();
                            iA0I = ((Integer) pairA04.second).intValue();
                        }
                    }
                }
                quickTimeSoundDescriptionVersion2 += childAtomSize;
            }
            if (c7819cr.A02 == null) {
                return;
            } else {
                return;
            }
        }
        strA0I = null;
        i7 = AbstractC7816CO.A04;
        atomType = A01[4].length();
        if (atomType != 24) {
            String[] strArr25 = A01;
            strArr25[6] = "Mdkh6Mkttrjr2CfN4mqLgx9XFIE7Y";
            strArr25[2] = "iAZGrP25zg35EJYjSm5Cl3znbejzR";
            if (childPosition2 == i7) {
                strA0I = A0I(426, 9, 80);
            } else {
                esdsAtomPosition = AbstractC7816CO.A0M;
                if (childPosition2 == esdsAtomPosition) {
                    strA0I = A0I(457, 10, 108);
                } else {
                    i8 = AbstractC7816CO.A0I;
                    String[] strArr26 = A01;
                    String mimeType6 = strArr26[0];
                    String str110 = strArr26[5];
                    length = mimeType6.length();
                    esdsAtomPosition2 = str110.length();
                    if (length == esdsAtomPosition2) {
                        String[] strArr27 = A01;
                        strArr27[6] = "Zqe6d8cjHif8ypNB2BqCb7eNUxdxZ";
                        strArr27[2] = "QA9ktGqLcEAqVLo1te6DtcBXMYCen";
                        if (childPosition2 == i8) {
                            strA0I = A0I(501, 13, 0);
                        } else {
                            esdsAtomPosition3 = AbstractC7816CO.A0K;
                            if (childPosition2 != esdsAtomPosition3) {
                                esdsAtomPosition4 = AbstractC7816CO.A0L;
                                if (childPosition2 == esdsAtomPosition4) {
                                    strA0I = A0I(IronSourceConstants.INIT_COMPLETE, 16, 127);
                                } else {
                                    esdsAtomPosition5 = AbstractC7816CO.A0J;
                                    if (childPosition2 == esdsAtomPosition5) {
                                        strA0I = A0I(IronSourceError.ERROR_AD_UNIT_CAPPED, 28, 29);
                                    } else {
                                        i9 = AbstractC7816CO.A0v;
                                        String[] strArr28 = A01;
                                        String mimeType7 = strArr28[1];
                                        String str111 = strArr28[7];
                                        length2 = mimeType7.length();
                                        esdsAtomPosition6 = str111.length();
                                        if (length2 != esdsAtomPosition6) {
                                            String[] strArr29 = A01;
                                            strArr29[0] = "Za6iKmGifzJSKPrg9mzrH";
                                            strArr29[5] = "sngbP1wZsMOGH9hu1alub";
                                            if (childPosition2 == i9) {
                                                String[] strArr1112 = A01;
                                                String str112 = strArr1112[6];
                                                str2 = strArr1112[2];
                                                esdsAtomPosition13 = str112.length();
                                                if (esdsAtomPosition13 == str2.length()) {
                                                    String[] strArr1113 = A01;
                                                    strArr1113[6] = "ImiLuJdYJHxCSyJBtjj1nlpw8DqsI";
                                                    strArr1113[2] = "3ETlNfirEj2exDwwoviDJOepzhB6D";
                                                    strA0I = A0I(TTAdConstant.PACKAGE_NAME_CODE, 10, 116);
                                                }
                                            } else {
                                                esdsAtomPosition7 = AbstractC7816CO.A0w;
                                                if (childPosition2 == esdsAtomPosition7) {
                                                    strA0I = A0I(445, 12, 39);
                                                } else {
                                                    esdsAtomPosition8 = AbstractC7816CO.A0a;
                                                    if (childPosition2 != esdsAtomPosition8) {
                                                        esdsAtomPosition10 = AbstractC7816CO.A14;
                                                        if (childPosition2 == esdsAtomPosition10) {
                                                            String[] strArr1114 = A01;
                                                            String str113 = strArr1114[0];
                                                            str = strArr1114[5];
                                                            esdsAtomPosition9 = str113.length();
                                                            if (esdsAtomPosition9 != str.length()) {
                                                                throw new RuntimeException();
                                                            }
                                                            String[] strArr1115 = A01;
                                                            strArr1115[1] = "HpMoEBh7wJwh423AWemPuBKWXentdM";
                                                            strArr1115[7] = "QuzHJbRWBF8tTBbq9KA2qEe5RgzvTY";
                                                            strA0I = A0I(492, 9, 99);
                                                        } else {
                                                            esdsAtomPosition11 = AbstractC7816CO.A03;
                                                            if (childPosition2 == esdsAtomPosition11) {
                                                                strA0I = A0I(482, 10, 21);
                                                            } else {
                                                                esdsAtomPosition12 = AbstractC7816CO.A05;
                                                                if (childPosition2 == esdsAtomPosition12) {
                                                                    strA0I = A0I(435, 10, 88);
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        String[] strArr1116 = A01;
                                                        String str114 = strArr1116[0];
                                                        str = strArr1116[5];
                                                        esdsAtomPosition9 = str114.length();
                                                        if (esdsAtomPosition9 != str.length()) {
                                                            throw new RuntimeException();
                                                        }
                                                        String[] strArr1117 = A01;
                                                        strArr1117[1] = "HpMoEBh7wJwh423AWemPuBKWXentdM";
                                                        strArr1117[7] = "QuzHJbRWBF8tTBbq9KA2qEe5RgzvTY";
                                                        strA0I = A0I(492, 9, 99);
                                                    }
                                                }
                                            }
                                        } else {
                                            A01[3] = "edjy6hWV1aP471I9DFgChAk6TLiFBb4Y";
                                            if (childPosition2 == i9) {
                                                String[] strArr1118 = A01;
                                                String str115 = strArr1118[6];
                                                str2 = strArr1118[2];
                                                esdsAtomPosition13 = str115.length();
                                                if (esdsAtomPosition13 == str2.length()) {
                                                    String[] strArr1119 = A01;
                                                    strArr1119[6] = "ImiLuJdYJHxCSyJBtjj1nlpw8DqsI";
                                                    strArr1119[2] = "3ETlNfirEj2exDwwoviDJOepzhB6D";
                                                    strA0I = A0I(TTAdConstant.PACKAGE_NAME_CODE, 10, 116);
                                                }
                                            } else {
                                                esdsAtomPosition7 = AbstractC7816CO.A0w;
                                                if (childPosition2 == esdsAtomPosition7) {
                                                    strA0I = A0I(445, 12, 39);
                                                } else {
                                                    esdsAtomPosition8 = AbstractC7816CO.A0a;
                                                    if (childPosition2 != esdsAtomPosition8) {
                                                        esdsAtomPosition10 = AbstractC7816CO.A14;
                                                        if (childPosition2 == esdsAtomPosition10) {
                                                            String[] strArr11110 = A01;
                                                            String str116 = strArr11110[0];
                                                            str = strArr11110[5];
                                                            esdsAtomPosition9 = str116.length();
                                                            if (esdsAtomPosition9 != str.length()) {
                                                                throw new RuntimeException();
                                                            }
                                                            String[] strArr11111 = A01;
                                                            strArr11111[1] = "HpMoEBh7wJwh423AWemPuBKWXentdM";
                                                            strArr11111[7] = "QuzHJbRWBF8tTBbq9KA2qEe5RgzvTY";
                                                            strA0I = A0I(492, 9, 99);
                                                        } else {
                                                            esdsAtomPosition11 = AbstractC7816CO.A03;
                                                            if (childPosition2 == esdsAtomPosition11) {
                                                                strA0I = A0I(482, 10, 21);
                                                            } else {
                                                                esdsAtomPosition12 = AbstractC7816CO.A05;
                                                                if (childPosition2 == esdsAtomPosition12) {
                                                                    strA0I = A0I(435, 10, 88);
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        String[] strArr11112 = A01;
                                                        String str117 = strArr11112[0];
                                                        str = strArr11112[5];
                                                        esdsAtomPosition9 = str117.length();
                                                        if (esdsAtomPosition9 != str.length()) {
                                                            throw new RuntimeException();
                                                        }
                                                        String[] strArr11113 = A01;
                                                        strArr11113[1] = "HpMoEBh7wJwh423AWemPuBKWXentdM";
                                                        strArr11113[7] = "QuzHJbRWBF8tTBbq9KA2qEe5RgzvTY";
                                                        strA0I = A0I(492, 9, 99);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                strA0I = A0I(IronSourceConstants.INIT_COMPLETE, 16, 127);
                            }
                        }
                    }
                }
            }
            bArr = null;
            while (quickTimeSoundDescriptionVersion2 - childPosition < i4) {
                c8145i4.A0Y(quickTimeSoundDescriptionVersion2);
                childAtomSize = c8145i4.A08();
                strArr = A01;
                if (strArr[1].length() != strArr[7].length()) {
                    A01[4] = "77JkTzz3NFo7gTAW49b3hBRm";
                    if (childAtomSize > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                } else if (childAtomSize > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                AbstractC8120Hf.A05(z3, A0I(574, 32, 127));
                iA08 = c8145i4.A08();
                if (iA08 != AbstractC7816CO.A0S) {
                    if (iA08 == AbstractC7816CO.A0S) {
                        iA03 = quickTimeSoundDescriptionVersion2;
                    } else {
                        iA03 = A03(c8145i4, quickTimeSoundDescriptionVersion2, childAtomSize);
                    }
                    if (iA03 != -1) {
                        Pair<String, byte[]> pairA010 = A07(c8145i4, iA03);
                        strA0I = (String) pairA010.first;
                        bArr = (byte[]) pairA010.second;
                        if (A0I(467, 15, InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS).equals(strA0I)) {
                            Pair<Integer, Integer> pairA05 = AbstractC8124Hj.A03(bArr);
                            iA0F = ((Integer) pairA05.first).intValue();
                            iA0I = ((Integer) pairA05.second).intValue();
                        }
                    }
                } else if (!z2 && iA08 == AbstractC7816CO.A1V) {
                    int atomType2 = A01[4].length();
                    if (atomType2 != 24) {
                        throw new RuntimeException();
                    }
                    String[] strArr30 = A01;
                    strArr30[1] = "UhNjDCpah48Za7zHs6qx4SD3d3Rscb";
                    strArr30[7] = "O3XcQ3fycqCqLrfQRv5Yk09BCeMxh0";
                    if (iA08 == AbstractC7816CO.A0S) {
                        iA03 = quickTimeSoundDescriptionVersion2;
                    } else {
                        iA03 = A03(c8145i4, quickTimeSoundDescriptionVersion2, childAtomSize);
                    }
                    if (iA03 != -1) {
                        Pair<String, byte[]> pairA011 = A07(c8145i4, iA03);
                        strA0I = (String) pairA011.first;
                        bArr = (byte[]) pairA011.second;
                        if (A0I(467, 15, InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS).equals(strA0I)) {
                            Pair<Integer, Integer> pairA06 = AbstractC8124Hj.A03(bArr);
                            iA0F = ((Integer) pairA06.first).intValue();
                            iA0I = ((Integer) pairA06.second).intValue();
                        }
                    }
                } else if (iA08 == AbstractC7816CO.A0E) {
                    c8145i4.A0Y(quickTimeSoundDescriptionVersion2 + 8);
                    c7819cr.A02 = AbstractC7701AV.A07(c8145i4, Integer.toString(i5), mimeType, drmInitDataA02);
                } else if (iA08 == AbstractC7816CO.A0H) {
                    c8145i4.A0Y(quickTimeSoundDescriptionVersion2 + 8);
                    c7819cr.A02 = AbstractC7701AV.A08(c8145i4, Integer.toString(i5), mimeType, drmInitDataA02);
                } else if (iA08 == AbstractC7816CO.A0G) {
                    string = Integer.toString(i5);
                    str3 = strA0I;
                    strArr2 = A01;
                    if (strArr2[0].length() != strArr2[5].length()) {
                        c7819cr.A02 = Format.A07(string, str3, null, -1, -1, iA0I, iA0F, null, drmInitDataA02, 0, mimeType);
                    } else {
                        A01[4] = "EBLYUFe8VXGddau7pqu73bNM";
                        c7819cr.A02 = Format.A07(string, str3, null, -1, -1, iA0I, iA0F, null, drmInitDataA02, 0, mimeType);
                    }
                } else if (iA08 == AbstractC7816CO.A05) {
                    bArr = new byte[childAtomSize];
                    c8145i4.A0Y(quickTimeSoundDescriptionVersion2);
                    c8145i4.A0c(bArr, 0, childAtomSize);
                }
                quickTimeSoundDescriptionVersion2 += childAtomSize;
            }
            if (c7819cr.A02 == null || strA0I == null) {
                return;
            }
            int atomType3 = A0I(492, 9, 99).equals(strA0I) ? 2 : -1;
            c7819cr.A02 = Format.A06(Integer.toString(i5), strA0I, null, -1, -1, iA0I, iA0F, atomType3, bArr != null ? Collections.singletonList(bArr) : null, drmInitDataA02, 0, mimeType);
            return;
        }
        String[] strArr210 = A01;
        strArr210[6] = "PwA5j1KgKbwMGSx2ZfBAphzj3gSm0";
        strArr210[2] = "eWbH0yxX37TjnorAUcqiGnPlAT3ga";
        if (childPosition2 == i7) {
            strA0I = A0I(426, 9, 80);
        } else {
            esdsAtomPosition = AbstractC7816CO.A0M;
            if (childPosition2 == esdsAtomPosition) {
                strA0I = A0I(457, 10, 108);
            } else {
                i8 = AbstractC7816CO.A0I;
                String[] strArr211 = A01;
                String mimeType8 = strArr211[0];
                String str118 = strArr211[5];
                length = mimeType8.length();
                esdsAtomPosition2 = str118.length();
                if (length == esdsAtomPosition2) {
                    String[] strArr212 = A01;
                    strArr212[6] = "Zqe6d8cjHif8ypNB2BqCb7eNUxdxZ";
                    strArr212[2] = "QA9ktGqLcEAqVLo1te6DtcBXMYCen";
                    if (childPosition2 == i8) {
                        strA0I = A0I(501, 13, 0);
                    } else {
                        esdsAtomPosition3 = AbstractC7816CO.A0K;
                        if (childPosition2 != esdsAtomPosition3) {
                            esdsAtomPosition4 = AbstractC7816CO.A0L;
                            if (childPosition2 == esdsAtomPosition4) {
                                strA0I = A0I(IronSourceConstants.INIT_COMPLETE, 16, 127);
                            } else {
                                esdsAtomPosition5 = AbstractC7816CO.A0J;
                                if (childPosition2 == esdsAtomPosition5) {
                                    strA0I = A0I(IronSourceError.ERROR_AD_UNIT_CAPPED, 28, 29);
                                } else {
                                    i9 = AbstractC7816CO.A0v;
                                    String[] strArr213 = A01;
                                    String mimeType9 = strArr213[1];
                                    String str119 = strArr213[7];
                                    length2 = mimeType9.length();
                                    esdsAtomPosition6 = str119.length();
                                    if (length2 != esdsAtomPosition6) {
                                        String[] strArr214 = A01;
                                        strArr214[0] = "Za6iKmGifzJSKPrg9mzrH";
                                        strArr214[5] = "sngbP1wZsMOGH9hu1alub";
                                        if (childPosition2 == i9) {
                                            String[] strArr11114 = A01;
                                            String str1110 = strArr11114[6];
                                            str2 = strArr11114[2];
                                            esdsAtomPosition13 = str1110.length();
                                            if (esdsAtomPosition13 == str2.length()) {
                                                String[] strArr11115 = A01;
                                                strArr11115[6] = "ImiLuJdYJHxCSyJBtjj1nlpw8DqsI";
                                                strArr11115[2] = "3ETlNfirEj2exDwwoviDJOepzhB6D";
                                                strA0I = A0I(TTAdConstant.PACKAGE_NAME_CODE, 10, 116);
                                            }
                                        } else {
                                            esdsAtomPosition7 = AbstractC7816CO.A0w;
                                            if (childPosition2 == esdsAtomPosition7) {
                                                strA0I = A0I(445, 12, 39);
                                            } else {
                                                esdsAtomPosition8 = AbstractC7816CO.A0a;
                                                if (childPosition2 != esdsAtomPosition8) {
                                                    esdsAtomPosition10 = AbstractC7816CO.A14;
                                                    if (childPosition2 == esdsAtomPosition10) {
                                                        String[] strArr11116 = A01;
                                                        String str1111 = strArr11116[0];
                                                        str = strArr11116[5];
                                                        esdsAtomPosition9 = str1111.length();
                                                        if (esdsAtomPosition9 != str.length()) {
                                                            throw new RuntimeException();
                                                        }
                                                        String[] strArr11117 = A01;
                                                        strArr11117[1] = "HpMoEBh7wJwh423AWemPuBKWXentdM";
                                                        strArr11117[7] = "QuzHJbRWBF8tTBbq9KA2qEe5RgzvTY";
                                                        strA0I = A0I(492, 9, 99);
                                                    } else {
                                                        esdsAtomPosition11 = AbstractC7816CO.A03;
                                                        if (childPosition2 == esdsAtomPosition11) {
                                                            strA0I = A0I(482, 10, 21);
                                                        } else {
                                                            esdsAtomPosition12 = AbstractC7816CO.A05;
                                                            if (childPosition2 == esdsAtomPosition12) {
                                                                strA0I = A0I(435, 10, 88);
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    String[] strArr11118 = A01;
                                                    String str1112 = strArr11118[0];
                                                    str = strArr11118[5];
                                                    esdsAtomPosition9 = str1112.length();
                                                    if (esdsAtomPosition9 != str.length()) {
                                                        throw new RuntimeException();
                                                    }
                                                    String[] strArr11119 = A01;
                                                    strArr11119[1] = "HpMoEBh7wJwh423AWemPuBKWXentdM";
                                                    strArr11119[7] = "QuzHJbRWBF8tTBbq9KA2qEe5RgzvTY";
                                                    strA0I = A0I(492, 9, 99);
                                                }
                                            }
                                        }
                                    } else {
                                        A01[3] = "edjy6hWV1aP471I9DFgChAk6TLiFBb4Y";
                                        if (childPosition2 == i9) {
                                            String[] strArr111110 = A01;
                                            String str1113 = strArr111110[6];
                                            str2 = strArr111110[2];
                                            esdsAtomPosition13 = str1113.length();
                                            if (esdsAtomPosition13 == str2.length()) {
                                                String[] strArr111111 = A01;
                                                strArr111111[6] = "ImiLuJdYJHxCSyJBtjj1nlpw8DqsI";
                                                strArr111111[2] = "3ETlNfirEj2exDwwoviDJOepzhB6D";
                                                strA0I = A0I(TTAdConstant.PACKAGE_NAME_CODE, 10, 116);
                                            }
                                        } else {
                                            esdsAtomPosition7 = AbstractC7816CO.A0w;
                                            if (childPosition2 == esdsAtomPosition7) {
                                                strA0I = A0I(445, 12, 39);
                                            } else {
                                                esdsAtomPosition8 = AbstractC7816CO.A0a;
                                                if (childPosition2 != esdsAtomPosition8) {
                                                    esdsAtomPosition10 = AbstractC7816CO.A14;
                                                    if (childPosition2 == esdsAtomPosition10) {
                                                        String[] strArr111112 = A01;
                                                        String str1114 = strArr111112[0];
                                                        str = strArr111112[5];
                                                        esdsAtomPosition9 = str1114.length();
                                                        if (esdsAtomPosition9 != str.length()) {
                                                            throw new RuntimeException();
                                                        }
                                                        String[] strArr111113 = A01;
                                                        strArr111113[1] = "HpMoEBh7wJwh423AWemPuBKWXentdM";
                                                        strArr111113[7] = "QuzHJbRWBF8tTBbq9KA2qEe5RgzvTY";
                                                        strA0I = A0I(492, 9, 99);
                                                    } else {
                                                        esdsAtomPosition11 = AbstractC7816CO.A03;
                                                        if (childPosition2 == esdsAtomPosition11) {
                                                            strA0I = A0I(482, 10, 21);
                                                        } else {
                                                            esdsAtomPosition12 = AbstractC7816CO.A05;
                                                            if (childPosition2 == esdsAtomPosition12) {
                                                                strA0I = A0I(435, 10, 88);
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    String[] strArr111114 = A01;
                                                    String str1115 = strArr111114[0];
                                                    str = strArr111114[5];
                                                    esdsAtomPosition9 = str1115.length();
                                                    if (esdsAtomPosition9 != str.length()) {
                                                        throw new RuntimeException();
                                                    }
                                                    String[] strArr111115 = A01;
                                                    strArr111115[1] = "HpMoEBh7wJwh423AWemPuBKWXentdM";
                                                    strArr111115[7] = "QuzHJbRWBF8tTBbq9KA2qEe5RgzvTY";
                                                    strA0I = A0I(492, 9, 99);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            strA0I = A0I(IronSourceConstants.INIT_COMPLETE, 16, 127);
                        }
                    }
                }
            }
        }
        bArr = null;
        while (quickTimeSoundDescriptionVersion2 - childPosition < i4) {
            c8145i4.A0Y(quickTimeSoundDescriptionVersion2);
            childAtomSize = c8145i4.A08();
            strArr = A01;
            if (strArr[1].length() != strArr[7].length()) {
                A01[4] = "77JkTzz3NFo7gTAW49b3hBRm";
                if (childAtomSize > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            } else if (childAtomSize > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            AbstractC8120Hf.A05(z3, A0I(574, 32, 127));
            iA08 = c8145i4.A08();
            if (iA08 != AbstractC7816CO.A0S) {
                if (!z2) {
                }
                if (iA08 == AbstractC7816CO.A0E) {
                    c8145i4.A0Y(quickTimeSoundDescriptionVersion2 + 8);
                    c7819cr.A02 = AbstractC7701AV.A07(c8145i4, Integer.toString(i5), mimeType, drmInitDataA02);
                } else if (iA08 == AbstractC7816CO.A0H) {
                    c8145i4.A0Y(quickTimeSoundDescriptionVersion2 + 8);
                    c7819cr.A02 = AbstractC7701AV.A08(c8145i4, Integer.toString(i5), mimeType, drmInitDataA02);
                } else if (iA08 == AbstractC7816CO.A0G) {
                    string = Integer.toString(i5);
                    str3 = strA0I;
                    strArr2 = A01;
                    if (strArr2[0].length() != strArr2[5].length()) {
                        c7819cr.A02 = Format.A07(string, str3, null, -1, -1, iA0I, iA0F, null, drmInitDataA02, 0, mimeType);
                    } else {
                        A01[4] = "EBLYUFe8VXGddau7pqu73bNM";
                        c7819cr.A02 = Format.A07(string, str3, null, -1, -1, iA0I, iA0F, null, drmInitDataA02, 0, mimeType);
                    }
                } else if (iA08 == AbstractC7816CO.A05) {
                    bArr = new byte[childAtomSize];
                    c8145i4.A0Y(quickTimeSoundDescriptionVersion2);
                    c8145i4.A0c(bArr, 0, childAtomSize);
                }
            } else {
                if (iA08 == AbstractC7816CO.A0S) {
                    iA03 = quickTimeSoundDescriptionVersion2;
                } else {
                    iA03 = A03(c8145i4, quickTimeSoundDescriptionVersion2, childAtomSize);
                }
                if (iA03 != -1) {
                    Pair<String, byte[]> pairA012 = A07(c8145i4, iA03);
                    strA0I = (String) pairA012.first;
                    bArr = (byte[]) pairA012.second;
                    if (A0I(467, 15, InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS).equals(strA0I)) {
                        Pair<Integer, Integer> pairA013 = AbstractC8124Hj.A03(bArr);
                        iA0F = ((Integer) pairA013.first).intValue();
                        iA0I = ((Integer) pairA013.second).intValue();
                    }
                }
            }
            quickTimeSoundDescriptionVersion2 += childAtomSize;
        }
        if (c7819cr.A02 == null) {
            return;
        } else {
            return;
        }
        throw new RuntimeException();
    }

    public static boolean A0N(long[] jArr, long j3, long j4, long j5) {
        int length = jArr.length - 1;
        int latestDelayIndex = AbstractC8161IK.A06(3, 0, length);
        int lastIndex = jArr.length;
        return jArr[0] <= j4 && j4 < jArr[latestDelayIndex] && jArr[AbstractC8161IK.A06(lastIndex - 3, 0, length)] < j5 && j5 <= j3;
    }

    public static byte[] A0O(C8145I4 c8145i4, int i3, int i4) {
        int i5 = i3 + 8;
        while (childPosition < i4) {
            c8145i4.A0Y(i5);
            int childAtomType = c8145i4.A08();
            int childAtomSize = c8145i4.A08();
            int childPosition = AbstractC7816CO.A0q;
            if (childAtomSize == childPosition) {
                int childPosition2 = i5 + childAtomType;
                return Arrays.copyOfRange(c8145i4.A00, i5, childPosition2);
            }
            i5 += childAtomType;
        }
        return null;
    }
}
