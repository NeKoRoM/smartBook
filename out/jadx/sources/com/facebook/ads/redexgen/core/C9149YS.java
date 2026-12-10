package com.facebook.ads.redexgen.core;

import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.metadata.C13781a;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.YS */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9149YS implements InterfaceC7789Bx {
    public static byte[] A0X;
    public static String[] A0Y = {"NLNd4eI8orA1H4rBpr8HMLqUS8K0bIhZ", "4iV8K", "FgNr", "GaBUpY3lkp20WVhZ3rI", "4koLIaX6bKg5r0b1Lqm", "8ZnkkLJNVKhhCexk35olMcz5oR9RrYh", "DMCEbABAxHK2JHC68zvJPiYU4vzbcsY5", "h5GR"};
    public static final InterfaceC7792C0 A0Z;
    public static final int A0a;
    public static final Format A0b;
    public static final byte[] A0c;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public long A07;
    public long A08;
    public long A09;
    public long A0A;
    public long A0B;
    public InterfaceC7791Bz A0C;
    public C7828Ca A0D;
    public C8145I4 A0E;
    public boolean A0F;
    public boolean A0G;
    public InterfaceC7801C9[] A0H;
    public InterfaceC7801C9[] A0I;
    public final int A0J;
    public final SparseArray<C7828Ca> A0K;
    public final DrmInitData A0L;
    public final InterfaceC7801C9 A0M;
    public final C7837Cj A0N;
    public final C8145I4 A0O;
    public final C8145I4 A0P;
    public final C8145I4 A0Q;
    public final C8145I4 A0R;
    public final C8157IG A0S;
    public final ArrayDeque<C9155YY> A0T;
    public final ArrayDeque<C7827CZ> A0U;
    public final List<Format> A0V;
    public final byte[] A0W;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static int A00(C7828Ca c7828Ca, int i3, long j3, int i4, C8145I4 c8145i4, int i5) {
        int iA08;
        int i6 = i5;
        long j4 = j3;
        c8145i4.A0Y(8);
        int iA00 = AbstractC7816CO.A00(c8145i4.A08());
        C7837Cj c7837Cj = c7828Ca.A05;
        C7839Cl c7839Cl = c7828Ca.A07;
        C7822CU c7822cu = c7839Cl.A07;
        c7839Cl.A0E[i3] = c8145i4.A0H();
        c7839Cl.A0G[i3] = c7839Cl.A05;
        if ((iA00 & 1) != 0) {
            long[] jArr = c7839Cl.A0G;
            long j5 = jArr[i3];
            long jA08 = c8145i4.A08();
            String[] strArr = A0Y;
            if (strArr[0].charAt(25) == strArr[6].charAt(25)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0Y;
            strArr2[4] = "sBrX2EtwYh6muAXVYmp";
            strArr2[3] = "Nkb2elyGZGwJQHQIPXA";
            jArr[i3] = j5 + jA08;
        }
        int i7 = iA00 & 4;
        String[] strArr3 = A0Y;
        if (strArr3[1].length() == strArr3[5].length()) {
            throw new RuntimeException();
        }
        String[] strArr4 = A0Y;
        strArr4[4] = "HmZMGavRpWiJTUMCOGz";
        strArr4[3] = "B8AJYf0RCBxmiXX5ezT";
        boolean z2 = i7 != 0;
        int iA0H = c7822cu.A01;
        if (z2) {
            iA0H = c8145i4.A0H();
        }
        boolean z3 = (iA00 & 256) != 0;
        boolean z4 = (iA00 & 512) != 0;
        boolean z5 = (iA00 & 1024) != 0;
        boolean z6 = (iA00 & C13781a.f101803n) != 0;
        long jA0F = 0;
        if (c7837Cj.A08 != null && c7837Cj.A08.length == 1 && c7837Cj.A08[0] == 0) {
            jA0F = AbstractC8161IK.A0F(c7837Cj.A09[0], 1000L, c7837Cj.A06);
        }
        int[] iArr = c7839Cl.A0D;
        int[] iArr2 = c7839Cl.A0C;
        long[] jArr2 = c7839Cl.A0F;
        boolean[] zArr = c7839Cl.A0I;
        boolean z7 = c7837Cj.A03 == 2 && (i4 & 1) != 0;
        int i8 = i6 + c7839Cl.A0E[i3];
        long j6 = c7837Cj.A06;
        if (i3 > 0) {
            j4 = c7839Cl.A06;
        }
        String[] strArr5 = A0Y;
        if (strArr5[7].length() != strArr5[2].length()) {
            throw new RuntimeException();
        }
        String[] strArr6 = A0Y;
        strArr6[7] = "ymkz";
        strArr6[2] = "tPkJ";
        while (i6 < i8) {
            int iA0H2 = z3 ? c8145i4.A0H() : c7822cu.A00;
            int iA0H3 = z4 ? c8145i4.A0H() : c7822cu.A03;
            if (i6 == 0 && z2) {
                iA08 = iA0H;
            } else {
                iA08 = z5 ? c8145i4.A08() : c7822cu.A01;
            }
            if (z6) {
                iArr2[i6] = (int) ((((long) c8145i4.A08()) * 1000) / j6);
            } else {
                iArr2[i6] = 0;
            }
            jArr2[i6] = AbstractC8161IK.A0F(j4, 1000L, j6) - jA0F;
            iArr[i6] = iA0H3;
            zArr[i6] = ((iA08 >> 16) & 1) == 0 && (!z7 || i6 == 0);
            j4 += (long) iA0H2;
            i6++;
        }
        c7839Cl.A06 = j4;
        return i8;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static Pair<Long, C9176Yt> A04(C8145I4 c8145i4, long j3) throws C7670A0 {
        long jA0N;
        long jA0N2;
        c8145i4.A0Y(8);
        int iA01 = AbstractC7816CO.A01(c8145i4.A08());
        c8145i4.A0Z(4);
        long jA0M = c8145i4.A0M();
        if (iA01 == 0) {
            jA0N = c8145i4.A0M();
            jA0N2 = j3 + c8145i4.A0M();
        } else {
            jA0N = c8145i4.A0N();
            jA0N2 = j3 + c8145i4.A0N();
        }
        long jA0F = AbstractC8161IK.A0F(jA0N, 1000000L, jA0M);
        c8145i4.A0Z(2);
        int iA0I = c8145i4.A0I();
        int[] iArr = new int[iA0I];
        long[] jArr = new long[iA0I];
        long[] jArr2 = new long[iA0I];
        long[] jArr3 = new long[iA0I];
        long jA0F2 = jA0F;
        for (int i3 = 0; i3 < iA0I; i3++) {
            int iA08 = c8145i4.A08();
            if ((Integer.MIN_VALUE & iA08) != 0) {
                throw new C7670A0(A0A(581, 28, 60));
            }
            long jA0M2 = c8145i4.A0M();
            iArr[i3] = Integer.MAX_VALUE & iA08;
            jArr[i3] = jA0N2;
            jArr3[i3] = jA0F2;
            jA0N += jA0M2;
            jA0F2 = AbstractC8161IK.A0F(jA0N, 1000000L, jA0M);
            jArr2[i3] = jA0F2 - jArr3[i3];
            c8145i4.A0Z(4);
            jA0N2 += (long) iArr[i3];
        }
        return Pair.create(Long.valueOf(jA0F), new C9176Yt(iArr, jArr, jArr2, jArr3));
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 12 out of bounds for length 11
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static C7828Ca A09(C8145I4 c8145i4, SparseArray<C7828Ca> sparseArray) {
        c8145i4.A0Y(8);
        int iA00 = AbstractC7816CO.A00(c8145i4.A08());
        C7828Ca c7828CaA08 = A08(sparseArray, c8145i4.A08());
        if (c7828CaA08 == null) {
            return null;
        }
        int i3 = iA00 & 1;
        String[] strArr = A0Y;
        if (strArr[4].length() == strArr[3].length()) {
            String[] strArr2 = A0Y;
            strArr2[7] = "FJhT";
            strArr2[2] = "Pkvr";
            if (i3 != 0) {
                long jA0N = c8145i4.A0N();
                c7828CaA08.A07.A05 = jA0N;
                c7828CaA08.A07.A04 = jA0N;
            }
            C7822CU c7822cu = c7828CaA08.A04;
            int iA0H = (iA00 & 2) != 0 ? c8145i4.A0H() - 1 : c7822cu.A02;
            int i4 = iA00 & 8;
            String[] strArr3 = A0Y;
            if (strArr3[1].length() != strArr3[5].length()) {
                String[] strArr4 = A0Y;
                strArr4[1] = "0FTku";
                strArr4[5] = "hJQPen4eUYzTZKVdfpRcJxs2T1l2JpI";
                c7828CaA08.A07.A07 = new C7822CU(iA0H, i4 != 0 ? c8145i4.A0H() : c7822cu.A00, (iA00 & 16) != 0 ? c8145i4.A0H() : c7822cu.A03, (iA00 & 32) != 0 ? c8145i4.A0H() : c7822cu.A01);
                return c7828CaA08;
            }
        }
        throw new RuntimeException();
    }

    public static String A0A(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0X, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 51);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0D() {
        A0X = new byte[]{41, 37, 102, 83, 72, 74, 7, 84, 78, 93, 66, 7, 75, 66, 84, 84, 7, 83, 79, 70, 73, 7, 79, 66, 70, 67, 66, 85, 7, 75, 66, 73, 64, 83, 79, 7, Ascii.f52489SI, 82, 73, 84, 82, 87, 87, 72, 85, 83, 66, 67, Ascii.f52490SO, 9, 117, 94, 68, 66, 73, Ascii.DLE, 83, 95, 69, 94, 68, Ascii.DLE, 89, 94, Ascii.DLE, 67, 82, 87, 64, Ascii.DLE, 17, Ascii.f52480CR, Ascii.DLE, 1, Ascii.DLE, Ascii.CAN, 69, 94, 67, 69, 64, 64, 95, 66, 68, 85, 84, Ascii.f52481EM, Ascii.f52488RS, 56, 19, 9, Ascii.f52489SI, 4, 93, Ascii.f52488RS, Ascii.DC2, 8, 19, 9, 93, Ascii.DC4, 19, 93, Ascii.f52490SO, Ascii.SUB, Ascii.f52480CR, Ascii.f52481EM, 93, 92, 64, 93, 76, 93, 85, 8, 19, Ascii.f52490SO, 8, Ascii.f52480CR, Ascii.f52480CR, Ascii.DC2, Ascii.f52489SI, 9, Ascii.CAN, Ascii.f52481EM, 84, 83, 40, Ascii.f52483FS, Ascii.f52489SI, 9, 3, Ascii.f52493VT, 0, Ascii.SUB, Ascii.f52493VT, 10, 35, Ascii.f52488RS, 90, 43, Ascii.SYN, Ascii.SUB, Ascii.f52483FS, Ascii.f52489SI, Ascii.f52480CR, Ascii.SUB, 1, Ascii.f52483FS, 10, 36, 45, 44, 49, 42, 45, 36, 99, 45, 38, 36, 34, 55, 42, 53, 38, 99, 44, 37, 37, 48, 38, 55, 99, 55, 44, 99, 48, 34, 46, 51, 47, 38, 99, 39, 34, 55, 34, 109, 58, 19, Ascii.ETB, Ascii.DLE, 86, Ascii.ETB, 2, Ascii.f52481EM, Ascii.ESC, 86, Ascii.DC2, 19, Ascii.DLE, Ascii.f52492US, Ascii.CAN, 19, 5, 86, 19, Ascii.f52490SO, 2, 19, Ascii.CAN, Ascii.DC2, 19, Ascii.DC2, 86, Ascii.ETB, 2, Ascii.f52481EM, Ascii.ESC, 86, 5, Ascii.f52492US, Ascii.f52482FF, 19, 86, 94, 3, Ascii.CAN, 5, 3, 6, 6, Ascii.f52481EM, 4, 2, 19, Ascii.DC2, 95, 88, 110, 71, 67, 68, 2, 67, 86, 77, 79, 2, 85, 75, 86, 74, 2, 78, 71, 76, 69, 86, 74, 2, Ascii.f52483FS, 2, Ascii.DLE, 19, Ascii.SYN, Ascii.NAK, Ascii.SYN, Ascii.SUB, 17, Ascii.DC4, Ascii.SYN, Ascii.NAK, 2, 10, 87, 76, 81, 87, 82, 82, 77, 80, 86, 71, 70, Ascii.f52493VT, Ascii.f52482FF, 122, 83, 88, 81, 66, 94, Ascii.SYN, 91, 95, 69, 91, 87, 66, 85, 94, Ascii.f52482FF, Ascii.SYN, 35, 10, 10, Ascii.f52492US, 9, Ascii.CAN, 76, Ascii.CAN, 3, 76, 9, 2, Ascii.f52489SI, Ascii.f52488RS, Ascii.NAK, Ascii.f52483FS, Ascii.CAN, 5, 3, 2, 76, 8, Ascii.f52480CR, Ascii.CAN, Ascii.f52480CR, 76, Ascii.ESC, Ascii.f52480CR, Ascii.f52492US, 76, 2, 9, Ascii.f52493VT, Ascii.f52480CR, Ascii.CAN, 5, Ascii.SUB, 9, 66, 69, 108, 108, 121, 111, 126, 42, 126, 101, 42, 111, 100, 110, 42, 101, 108, 42, 103, 110, 107, 126, 42, 125, 107, 121, 42, 100, 111, 109, 107, 126, 99, 124, 111, 36, Ascii.DLE, 41, 58, 45, 45, 54, 59, 54, 49, 56, Ascii.DEL, Ascii.f52493VT, 45, 62, 60, 52, Ascii.SUB, 49, 60, 45, 38, 47, 43, 54, 48, 49, Ascii.f52484GS, 48, 39, Ascii.DEL, 47, 62, 45, 62, 50, 58, 43, 58, 45, 44, Ascii.DEL, 54, 44, Ascii.DEL, 42, 49, 44, 42, 47, 47, 48, 45, 43, 58, 59, 113, Ascii.f52493VT, 51, 49, 40, 40, 61, 60, 120, 40, 43, 43, 48, 120, 57, 44, 55, 53, 120, 112, 62, 57, 49, 52, 61, 60, 120, 44, 55, 120, 61, 32, 44, 42, 57, 59, 44, 120, 45, 45, 49, 60, 113, Ascii.DC4, 44, 46, 55, 55, 46, 41, 32, 103, 38, 51, 40, 42, 103, 48, 46, 51, 47, 103, 43, 34, 41, 32, 51, 47, 103, 121, 103, 117, 118, 115, 112, 115, Ascii.DEL, 116, 113, 115, 112, 103, 111, 50, 41, 52, 50, 55, 55, 40, 53, 51, 34, 35, 110, 105, 77, 118, 125, 96, 104, 125, 123, 108, 125, 124, 56, 117, 119, 119, 110, 56, 122, 119, 96, 54, 72, 115, 120, 101, 109, 120, 126, 105, 120, 121, 61, 110, 124, 116, 114, 61, 120, 115, 105, 111, 100, 61, 126, 114, 104, 115, 105, 39, 61, 90, 97, 103, 110, 97, 107, 99, 106, 107, 47, 102, 97, 107, 102, 125, 106, 108, 123, 47, 125, 106, 105, 106, 125, 106, 97, 108, 106, 86, 97, 114, 105, 97, 98, 108, 101, 32, 108, 101, 110, 103, 116, 104, 32, 100, 101, 115, 99, 114, 105, 112, 116, 105, 111, 110, 32, 105, 110, 32, 115, 103, 112, 100, 32, 102, 111, 117, 110, 100, 32, 40, 117, 110, 115, 117, 112, 112, 111, 114, 116, 101, 100, 41, 41, 56, 56, 36, 33, 43, 41, 60, 33, 39, 38, 103, 48, 101, 45, 37, 59, 47, 37, 51, Utf8.REPLACEMENT_BYTE, 49, 122, 101, 104, 105, 99, 35, 100, 105, 122, 111, 34, 61, 48, 49, 59, 123, 57, 36, 96};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private void A0K(C9155YY c9155yy) throws C7670A0 {
        AbstractC8120Hf.A06(this.A0N == null, A0A(532, 20, 43));
        DrmInitData drmInitData = this.A0L;
        String[] strArr = A0Y;
        if (strArr[1].length() == strArr[5].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0Y;
        strArr2[0] = "cITVXbucFjOfeClWrkS0v9B8d8WyNU66";
        strArr2[6] = "gc4qcVgrZ1gcE7K2dExDGvJ4qDD8VQ1r";
        DrmInitData drmInitDataA05 = drmInitData != null ? this.A0L : A05(c9155yy.A02);
        C9155YY c9155yyA06 = c9155yy.A06(AbstractC7816CO.A0m);
        SparseArray<C7822CU> sparseArray = new SparseArray<>();
        long jA01 = C16907C.TIME_UNSET;
        int size = c9155yyA06.A02.size();
        for (int i3 = 0; i3 < size; i3++) {
            C9154YX c9154yx = c9155yyA06.A02.get(i3);
            if (((AbstractC7816CO) c9154yx).A00 == AbstractC7816CO.A1M) {
                Pair<Integer, C7822CU> pairA03 = A03(c9154yx.A00);
                sparseArray.put(((Integer) pairA03.first).intValue(), (C7822CU) pairA03.second);
            } else if (((AbstractC7816CO) c9154yx).A00 == AbstractC7816CO.A0f) {
                jA01 = A01(c9154yx.A00);
            }
        }
        SparseArray sparseArray2 = new SparseArray();
        int size2 = c9155yy.A01.size();
        for (int i4 = 0; i4 < size2; i4++) {
            C9155YY c9155yy2 = c9155yy.A01.get(i4);
            if (((AbstractC7816CO) c9155yy2).A00 == AbstractC7816CO.A1L) {
                C7837Cj c7837CjA0C = AbstractC7821CT.A0C(c9155yy2, c9155yy.A07(AbstractC7816CO.A0n), jA01, drmInitDataA05, (this.A0J & 16) != 0, false);
                if (c7837CjA0C != null) {
                    sparseArray2.put(c7837CjA0C.A00, c7837CjA0C);
                }
            }
        }
        int size3 = sparseArray2.size();
        if (this.A0K.size() != 0) {
            AbstractC8120Hf.A04(this.A0K.size() == size3);
            for (int i5 = 0; i5 < size3; i5++) {
                C7837Cj c7837Cj = (C7837Cj) sparseArray2.valueAt(i5);
                this.A0K.get(c7837Cj.A00).A07(c7837Cj, A06(sparseArray, c7837Cj.A00));
            }
            return;
        }
        for (int i6 = 0; i6 < size3; i6++) {
            C7837Cj c7837Cj2 = (C7837Cj) sparseArray2.valueAt(i6);
            C7828Ca c7828Ca = new C7828Ca(this.A0C.AHA(i6, c7837Cj2.A03));
            c7828Ca.A07(c7837Cj2, A06(sparseArray, c7837Cj2.A00));
            this.A0K.put(c7837Cj2.A00, c7828Ca);
            this.A08 = Math.max(this.A08, c7837Cj2.A04);
        }
        A0C();
        this.A0C.A5u();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 19 out of bounds for length 11
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static void A0M(C9155YY c9155yy, SparseArray<C7828Ca> sparseArray, int i3, byte[] bArr) throws C7670A0 {
        C7828Ca c7828CaA09 = A09(c9155yy.A07(AbstractC7816CO.A1I).A00, sparseArray);
        if (c7828CaA09 == null) {
            return;
        }
        C7839Cl c7839Cl = c7828CaA09.A07;
        long jA02 = c7839Cl.A06;
        c7828CaA09.A04();
        if (c9155yy.A07(AbstractC7816CO.A1H) != null && (i3 & 2) == 0) {
            jA02 = A02(c9155yy.A07(AbstractC7816CO.A1H).A00);
        }
        A0N(c9155yy, c7828CaA09, jA02, i3);
        C7837Cj c7837Cj = c7828CaA09.A05;
        C7822CU c7822cu = c7839Cl.A07;
        String[] strArr = A0Y;
        if (strArr[4].length() != strArr[3].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0Y;
        strArr2[4] = "WU7oMBOObJevND1f7OB";
        strArr2[3] = "wctXeW8hr2zoeToUczf";
        C7838Ck c7838CkA00 = c7837Cj.A00(c7822cu.A02);
        C9154YX c9154yxA07 = c9155yy.A07(AbstractC7816CO.A0u);
        if (c9154yxA07 != null) {
            A0P(c7838CkA00, c9154yxA07.A00, c7839Cl);
        }
        C9154YX c9154yxA08 = c9155yy.A07(AbstractC7816CO.A0t);
        if (c9154yxA08 != null) {
            A0S(c9154yxA08.A00, c7839Cl);
        }
        C9154YX c9154yxA09 = c9155yy.A07(AbstractC7816CO.A10);
        if (c9154yxA09 != null) {
            A0T(c9154yxA09.A00, c7839Cl);
        }
        C9154YX c9154yxA010 = c9155yy.A07(AbstractC7816CO.A0x);
        C9154YX c9154yxA011 = c9155yy.A07(AbstractC7816CO.A11);
        if (c9154yxA010 != null && c9154yxA011 != null) {
            A0V(c9154yxA010.A00, c9154yxA011.A00, c7838CkA00 != null ? c7838CkA00.A02 : null, c7839Cl);
        }
        int size = c9155yy.A02.size();
        for (int i4 = 0; i4 < size; i4++) {
            List<C9154YX> list = c9155yy.A02;
            String[] strArr3 = A0Y;
            if (strArr3[0].charAt(25) == strArr3[6].charAt(25)) {
                throw new RuntimeException();
            }
            String[] strArr4 = A0Y;
            strArr4[1] = "paWge";
            strArr4[5] = "dXzfuXi73AxT86ALLJ8HbAy7LfB3Ldz";
            C9154YX c9154yx = list.get(i4);
            if (((AbstractC7816CO) c9154yx).A00 == AbstractC7816CO.A1Q) {
                A0U(c9154yx.A00, c7839Cl, bArr);
            }
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static void A0P(C7838Ck c7838Ck, C8145I4 c8145i4, C7839Cl c7839Cl) throws C7670A0 {
        int i3 = c7838Ck.A00;
        c8145i4.A0Y(8);
        if ((AbstractC7816CO.A00(c8145i4.A08()) & 1) == 1) {
            c8145i4.A0Z(8);
        }
        int iA0E = c8145i4.A0E();
        int iA0H = c8145i4.A0H();
        if (iA0H != c7839Cl.A00) {
            throw new C7670A0(A0A(290, 17, 5) + iA0H + A0A(0, 2, 54) + c7839Cl.A00);
        }
        int i4 = 0;
        if (iA0E == 0) {
            boolean[] zArr = c7839Cl.A0H;
            for (int i5 = 0; i5 < iA0H; i5++) {
                int iA0E2 = c8145i4.A0E();
                i4 += iA0E2;
                zArr[i5] = iA0E2 > i3;
            }
        } else {
            i4 = 0 + (iA0E * iA0H);
            Arrays.fill(c7839Cl.A0H, 0, iA0H, iA0E > i3);
        }
        c7839Cl.A02(i4);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x009f A[PHI: r0
      0x009f: PHI (r0v25 int) = (r0v15 int), (r0v28 int) binds: [B:29:0x00a4, B:24:0x009d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x00a7 A[PHI: r0
      0x00a7: PHI (r0v16 int) = (r0v15 int), (r0v28 int) binds: [B:29:0x00a4, B:24:0x009d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static void A0V(C8145I4 c8145i4, C8145I4 c8145i5, String str, C7839Cl c7839Cl) throws C7670A0 {
        int i3;
        boolean z2;
        c8145i4.A0Y(8);
        int iA08 = c8145i4.A08();
        if (c8145i4.A08() != A0a) {
            return;
        }
        if (AbstractC7816CO.A01(iA08) == 1) {
            c8145i4.A0Z(4);
        }
        if (c8145i4.A08() != 1) {
            throw new C7670A0(A0A(50, 39, 3));
        }
        c8145i5.A0Y(8);
        int iA09 = c8145i5.A08();
        if (c8145i5.A08() != A0a) {
            return;
        }
        int iA01 = AbstractC7816CO.A01(iA09);
        if (iA01 == 1) {
            long jA0M = c8145i5.A0M();
            String[] strArr = A0Y;
            if (strArr[1].length() == strArr[5].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0Y;
            strArr2[0] = "Yi6XpDuUaBAqz4Q9RTtXdhx6bInSLOYw";
            strArr2[6] = "EJ7sM7qc4WMJT6Oi5h30pL90chEObdKG";
            if (jA0M == 0) {
                throw new C7670A0(A0A(IronSourceError.ERROR_BN_INSTANCE_RELOAD_TIMEOUT, 55, 51));
            }
        } else if (iA01 >= 2) {
            c8145i5.A0Z(4);
        }
        if (c8145i5.A0M() != 1) {
            throw new C7670A0(A0A(89, 39, 78));
        }
        c8145i5.A0Z(1);
        int iA0E = c8145i5.A0E();
        int i4 = (iA0E & PsExtractor.VIDEO_STREAM_MASK) >> 4;
        int i5 = iA0E & 15;
        int iA0E2 = c8145i5.A0E();
        String[] strArr3 = A0Y;
        if (strArr3[0].charAt(25) != strArr3[6].charAt(25)) {
            String[] strArr4 = A0Y;
            strArr4[1] = "uSoFd";
            strArr4[5] = "9dYUw5Rswq6IyquMiBU8DnR3Itf6z4D";
            i3 = 0;
            if (iA0E2 == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            i3 = 0;
            if (iA0E2 == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        if (z2) {
            int iA0E3 = c8145i5.A0E();
            byte[] bArr = new byte[16];
            c8145i5.A0c(bArr, i3, bArr.length);
            byte[] bArr2 = null;
            if (z2 && iA0E3 == 0) {
                int iA0E4 = c8145i5.A0E();
                bArr2 = new byte[iA0E4];
                c8145i5.A0c(bArr2, i3, iA0E4);
                String[] strArr5 = A0Y;
                if (strArr5[7].length() != strArr5[2].length()) {
                    throw new RuntimeException();
                }
                String[] strArr6 = A0Y;
                strArr6[0] = "NMPbPFPzZieJ0klTqiPiG8lUGoZuO9ot";
                strArr6[6] = "33Uf7pkjTP2iaKo1mKQ7ReS4dLx9vP9t";
            }
            c7839Cl.A0A = true;
            c7839Cl.A08 = new C7838Ck(z2, str, iA0E3, bArr, i4, i5, bArr2);
        }
    }

    static {
        A0D();
        A0Z = new C9150YT();
        A0a = AbstractC8161IK.A08(A0A(682, 4, 101));
        A0c = new byte[]{-94, 57, 79, 82, 90, -101, 79, Ascii.DC4, -94, 68, 108, 66, 124, 100, -115, -12};
        A0b = Format.A02(null, A0A(664, 18, 123), Long.MAX_VALUE);
    }

    public C9149YS() {
        this(0);
    }

    public C9149YS(int i3) {
        this(i3, null);
    }

    public C9149YS(int i3, C8157IG c8157ig) {
        this(i3, c8157ig, null, null);
    }

    public C9149YS(int i3, C8157IG c8157ig, C7837Cj c7837Cj, DrmInitData drmInitData) {
        this(i3, c8157ig, c7837Cj, drmInitData, Collections.emptyList());
    }

    public C9149YS(int i3, C8157IG c8157ig, C7837Cj c7837Cj, DrmInitData drmInitData, List<Format> closedCaptionFormats) {
        this(i3, c8157ig, c7837Cj, drmInitData, closedCaptionFormats, null);
    }

    public C9149YS(int i3, C8157IG c8157ig, C7837Cj c7837Cj, DrmInitData drmInitData, List<Format> closedCaptionFormats, InterfaceC7801C9 interfaceC7801C9) {
        this.A0J = (c7837Cj != null ? 8 : 0) | i3;
        this.A0S = c8157ig;
        this.A0N = c7837Cj;
        this.A0L = drmInitData;
        this.A0V = Collections.unmodifiableList(closedCaptionFormats);
        this.A0M = interfaceC7801C9;
        this.A0O = new C8145I4(16);
        this.A0R = new C8145I4(AbstractC8141I0.A03);
        this.A0Q = new C8145I4(5);
        this.A0P = new C8145I4();
        this.A0W = new byte[16];
        this.A0T = new ArrayDeque<>();
        this.A0U = new ArrayDeque<>();
        this.A0K = new SparseArray<>();
        this.A08 = C16907C.TIME_UNSET;
        this.A0A = C16907C.TIME_UNSET;
        this.A0B = C16907C.TIME_UNSET;
        A0B();
    }

    public static long A01(C8145I4 c8145i4) {
        c8145i4.A0Y(8);
        int fullAtom = c8145i4.A08();
        return AbstractC7816CO.A01(fullAtom) == 0 ? c8145i4.A0M() : c8145i4.A0N();
    }

    public static long A02(C8145I4 c8145i4) {
        c8145i4.A0Y(8);
        int fullAtom = c8145i4.A08();
        int version = AbstractC7816CO.A01(fullAtom);
        return version == 1 ? c8145i4.A0N() : c8145i4.A0M();
    }

    public static Pair<Integer, C7822CU> A03(C8145I4 c8145i4) {
        c8145i4.A0Y(12);
        int defaultSampleDescriptionIndex = c8145i4.A08();
        int trackId = c8145i4.A0H();
        int defaultSampleFlags = c8145i4.A0H();
        int defaultSampleSize = c8145i4.A0H();
        int defaultSampleDuration = c8145i4.A08();
        return Pair.create(Integer.valueOf(defaultSampleDescriptionIndex), new C7822CU(trackId - 1, defaultSampleFlags, defaultSampleSize, defaultSampleDuration));
    }

    public static DrmInitData A05(List<C9154YX> list) {
        ArrayList arrayList = null;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            C9154YX c9154yx = list.get(i3);
            int leafChildrenSize = ((AbstractC7816CO) c9154yx).A00;
            if (leafChildrenSize == AbstractC7816CO.A0r) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArr = c9154yx.A00.A00;
                UUID uuidA02 = AbstractC7834Cg.A02(bArr);
                if (uuidA02 == null) {
                    Log.w(A0A(128, 22, 93), A0A(437, 42, 107));
                } else {
                    arrayList.add(new DrmInitData.SchemeData(uuidA02, A0A(696, 9, InterfaceC13347c3.d.b.f99513d), bArr));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new DrmInitData(arrayList);
    }

    private C7822CU A06(SparseArray<C7822CU> sparseArray, int i3) {
        if (sparseArray.size() == 1) {
            return sparseArray.valueAt(0);
        }
        return (C7822CU) AbstractC8120Hf.A01(sparseArray.get(i3));
    }

    public static C7828Ca A07(SparseArray<C7828Ca> sparseArray) {
        C7828Ca c7828Ca = null;
        long j3 = Long.MAX_VALUE;
        int size = sparseArray.size();
        for (int i3 = 0; i3 < size; i3++) {
            C7828Ca c7828CaValueAt = sparseArray.valueAt(i3);
            if (c7828CaValueAt.A02 != c7828CaValueAt.A07.A02) {
                long nextTrackRunOffset = c7828CaValueAt.A07.A0G[c7828CaValueAt.A02];
                if (nextTrackRunOffset < j3) {
                    c7828Ca = c7828CaValueAt;
                    j3 = nextTrackRunOffset;
                }
            }
        }
        return c7828Ca;
    }

    public static C7828Ca A08(SparseArray<C7828Ca> sparseArray, int i3) {
        if (sparseArray.size() == 1) {
            return sparseArray.valueAt(0);
        }
        return sparseArray.get(i3);
    }

    private void A0B() {
        this.A02 = 0;
        this.A00 = 0;
    }

    private void A0C() {
        if (this.A0I == null) {
            this.A0I = new InterfaceC7801C9[2];
            int i3 = 0;
            if (this.A0M != null) {
                this.A0I[0] = this.A0M;
                i3 = 0 + 1;
            }
            int emsgTrackOutputCount = this.A0J;
            if ((emsgTrackOutputCount & 4) != 0) {
                this.A0I[i3] = this.A0C.AHA(this.A0K.size(), 4);
                i3++;
            }
            this.A0I = (InterfaceC7801C9[]) Arrays.copyOf(this.A0I, i3);
            for (InterfaceC7801C9 interfaceC7801C9 : this.A0I) {
                interfaceC7801C9.A69(A0b);
            }
        }
        if (this.A0H == null) {
            this.A0H = new InterfaceC7801C9[this.A0V.size()];
            for (int i4 = 0; i4 < i; i4++) {
                InterfaceC7791Bz interfaceC7791Bz = this.A0C;
                int i5 = this.A0K.size();
                InterfaceC7801C9 output = interfaceC7791Bz.AHA(i5 + 1 + i4, 3);
                output.A69(this.A0V.get(i4));
                this.A0H[i4] = output;
            }
        }
    }

    private void A0E(long j3) {
        while (!this.A0U.isEmpty()) {
            C7827CZ c7827czRemoveFirst = this.A0U.removeFirst();
            this.A03 -= c7827czRemoveFirst.A00;
            long jA06 = j3 + c7827czRemoveFirst.A01;
            if (this.A0S != null) {
                jA06 = this.A0S.A06(jA06);
            }
            for (InterfaceC7801C9 interfaceC7801C9 : this.A0I) {
                interfaceC7801C9.AFw(jA06, 1, c7827czRemoveFirst.A00, this.A03, null);
            }
        }
    }

    private void A0F(long j3) throws C7670A0 {
        while (!this.A0T.isEmpty()) {
            C9155YY c9155yyPeek = this.A0T.peek();
            String[] strArr = A0Y;
            if (strArr[0].charAt(25) == strArr[6].charAt(25)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0Y;
            strArr2[4] = "gNXaBBDJLYyRWj2Z7QI";
            strArr2[3] = "TD4PDa0LhqSPzxNxfPG";
            if (c9155yyPeek.A00 != j3) {
                break;
            } else {
                A0I(this.A0T.pop());
            }
        }
        A0B();
    }

    private void A0G(InterfaceC7790By interfaceC7790By) throws InterruptedException, IOException {
        int i3 = ((int) this.A07) - this.A00;
        if (this.A0E != null) {
            interfaceC7790By.readFully(this.A0E.A00, 8, i3);
            int atomPayloadSize = this.A01;
            A0O(new C9154YX(atomPayloadSize, this.A0E), interfaceC7790By.A86());
        } else {
            interfaceC7790By.AGq(i3);
        }
        A0F(interfaceC7790By.A86());
        String[] strArr = A0Y;
        String str = strArr[0];
        String str2 = strArr[6];
        int atomPayloadSize2 = str.charAt(25);
        if (atomPayloadSize2 == str2.charAt(25)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0Y;
        strArr2[1] = "4FJvf";
        strArr2[5] = "L9aSIrlhJLOJ4gZHMUtL1skIFqYjh5f";
    }

    private void A0H(InterfaceC7790By interfaceC7790By) throws InterruptedException, IOException {
        C7828Ca nextTrackBundle = null;
        long j3 = Long.MAX_VALUE;
        int size = this.A0K.size();
        for (int i3 = 0; i3 < size; i3++) {
            C7839Cl c7839Cl = this.A0K.valueAt(i3).A07;
            if (c7839Cl.A0B && c7839Cl.A04 < j3) {
                j3 = c7839Cl.A04;
                SparseArray<C7828Ca> sparseArray = this.A0K;
                String[] strArr = A0Y;
                if (strArr[4].length() != strArr[3].length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0Y;
                strArr2[1] = "kt1A3";
                strArr2[5] = "mNo1CSqVUFLWh990elZl1WPNTwsUo12";
                C7828Ca nextTrackBundle2 = sparseArray.valueAt(i3);
                nextTrackBundle = nextTrackBundle2;
            }
        }
        if (nextTrackBundle == null) {
            this.A02 = 3;
            return;
        }
        int iA86 = (int) (j3 - interfaceC7790By.A86());
        if (iA86 >= 0) {
            interfaceC7790By.AGq(iA86);
            nextTrackBundle.A07.A04(interfaceC7790By);
            return;
        }
        throw new C7670A0(A0A(307, 39, 95));
    }

    private void A0I(C9155YY c9155yy) throws C7670A0 {
        if (((AbstractC7816CO) c9155yy).A00 == AbstractC7816CO.A0j) {
            A0K(c9155yy);
        } else if (((AbstractC7816CO) c9155yy).A00 == AbstractC7816CO.A0i) {
            A0J(c9155yy);
        } else {
            if (this.A0T.isEmpty()) {
                return;
            }
            this.A0T.peek().A08(c9155yy);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x007d  */
    /* JADX WARN: Code duplicated, block: B:19:0x0097  */
    /* JADX WARN: Code duplicated, block: B:21:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:25:0x00c8 A[LOOP:1: B:20:0x00a4->B:25:0x00c8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x00da  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:? A[RETURN, SYNTHETIC] */
    private void A0J(C9155YY c9155yy) throws C7670A0 {
        int size;
        String[] strArr;
        int i3;
        C7828Ca c7828CaValueAt;
        long j3;
        String str;
        int trackCount;
        A0L(c9155yy, this.A0K, this.A0J, this.A0W);
        DrmInitData drmInitDataA05 = this.A0L != null ? null : A05(c9155yy.A02);
        if (drmInitDataA05 == null) {
            if (this.A0A != C16907C.TIME_UNSET) {
                size = this.A0K.size();
                strArr = A0Y;
                if (strArr[0].charAt(25) != strArr[6].charAt(25)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0Y;
                strArr2[1] = "SLujA";
                strArr2[5] = "54hBL6ZhhAHwudix1T3OFjmqjeaVz8V";
                for (i3 = 0; i3 < size; i3++) {
                    c7828CaValueAt = this.A0K.valueAt(i3);
                    j3 = this.A0A;
                    String[] strArr3 = A0Y;
                    String str2 = strArr3[7];
                    str = strArr3[2];
                    trackCount = str2.length();
                    if (trackCount != str.length()) {
                        String[] strArr4 = A0Y;
                        strArr4[0] = "JzptpZA4eYxy2xJI1KlH0ejrbcDGS6Rm";
                        strArr4[6] = "qWlvxcI9Vh7HD5II0LoLiUDgTr4SEUlu";
                        c7828CaValueAt.A05(j3);
                    }
                }
                this.A0A = C16907C.TIME_UNSET;
                return;
            }
            return;
        }
        int size2 = this.A0K.size();
        String[] strArr5 = A0Y;
        if (strArr5[1].length() != strArr5[5].length()) {
            String[] strArr6 = A0Y;
            strArr6[0] = "AYjZd4g6T0IxTHPvW5j6vW4JlA5KT5rF";
            strArr6[6] = "Mee0jY90dwUegeNg5bKbsrEqYZuyqQmD";
            int i4 = 0;
            while (i4 < size2) {
                C7828Ca c7828CaValueAt2 = this.A0K.valueAt(i4);
                String[] strArr7 = A0Y;
                String str3 = strArr7[1];
                String str4 = strArr7[5];
                int trackCount2 = str3.length();
                if (trackCount2 != str4.length()) {
                    String[] strArr8 = A0Y;
                    strArr8[0] = "9D0DcxlbTrvCOM9kwdnib1tB4ktxoksB";
                    strArr8[6] = "xmyCm9TqbgmL7mY9bOatvH3VH7vFgkg3";
                    c7828CaValueAt2.A06(drmInitDataA05);
                    i4++;
                } else {
                    c7828CaValueAt2.A06(drmInitDataA05);
                    i4++;
                }
            }
            if (this.A0A != C16907C.TIME_UNSET) {
                size = this.A0K.size();
                strArr = A0Y;
                if (strArr[0].charAt(25) != strArr[6].charAt(25)) {
                    throw new RuntimeException();
                }
                String[] strArr9 = A0Y;
                strArr9[1] = "SLujA";
                strArr9[5] = "54hBL6ZhhAHwudix1T3OFjmqjeaVz8V";
                while (i3 < size) {
                    c7828CaValueAt = this.A0K.valueAt(i3);
                    j3 = this.A0A;
                    String[] strArr10 = A0Y;
                    String str5 = strArr10[7];
                    str = strArr10[2];
                    trackCount = str5.length();
                    if (trackCount != str.length()) {
                        String[] strArr11 = A0Y;
                        strArr11[0] = "JzptpZA4eYxy2xJI1KlH0ejrbcDGS6Rm";
                        strArr11[6] = "qWlvxcI9Vh7HD5II0LoLiUDgTr4SEUlu";
                        c7828CaValueAt.A05(j3);
                    }
                }
                this.A0A = C16907C.TIME_UNSET;
                return;
            }
            return;
        }
        throw new RuntimeException();
    }

    public static void A0L(C9155YY c9155yy, SparseArray<C7828Ca> sparseArray, int i3, byte[] bArr) throws C7670A0 {
        int size = c9155yy.A01.size();
        for (int i4 = 0; i4 < size; i4++) {
            C9155YY child = c9155yy.A01.get(i4);
            int i5 = ((AbstractC7816CO) child).A00;
            int moofContainerChildrenSize = AbstractC7816CO.A1K;
            if (i5 == moofContainerChildrenSize) {
                A0M(child, sparseArray, i3, bArr);
            }
        }
    }

    public static void A0N(C9155YY c9155yy, C7828Ca c7828Ca, long j3, int trunIndex) {
        int i3 = 0;
        int trunSampleCount = 0;
        List<C9154YX> list = c9155yy.A02;
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            C9154YX c9154yx = list.get(i4);
            if (((AbstractC7816CO) c9154yx).A00 == AbstractC7816CO.A1N) {
                C8145I4 trunData = c9154yx.A00;
                trunData.A0Y(12);
                int iA0H = trunData.A0H();
                if (iA0H > 0) {
                    trunSampleCount += iA0H;
                    String[] strArr = A0Y;
                    if (strArr[4].length() != strArr[3].length()) {
                        throw new RuntimeException();
                    }
                    String[] strArr2 = A0Y;
                    strArr2[0] = "ra20oBhvV3095H1tQEj3cUfqdugQ0hdh";
                    strArr2[6] = "LUb7Sxx6Lbmy90ZTUB4vzQSJRbj77A9K";
                    i3++;
                } else {
                    continue;
                }
            }
        }
        c7828Ca.A02 = 0;
        c7828Ca.A00 = 0;
        c7828Ca.A01 = 0;
        c7828Ca.A07.A03(i3, trunSampleCount);
        int i5 = 0;
        int trunStartPosition = 0;
        for (int i6 = 0; i6 < size; i6++) {
            C9154YX c9154yx2 = list.get(i6);
            int trunIndex2 = ((AbstractC7816CO) c9154yx2).A00;
            if (trunIndex2 == AbstractC7816CO.A1N) {
                trunStartPosition = A00(c7828Ca, i5, j3, trunIndex, c9154yx2.A00, trunStartPosition);
                i5++;
            }
        }
    }

    private void A0O(C9154YX c9154yx, long j3) throws C7670A0 {
        if (!this.A0T.isEmpty()) {
            this.A0T.peek().A09(c9154yx);
            return;
        }
        if (((AbstractC7816CO) c9154yx).A00 == AbstractC7816CO.A12) {
            Pair<Long, C9176Yt> pairA04 = A04(c9154yx.A00, j3);
            this.A0B = ((Long) pairA04.first).longValue();
            this.A0C.AG8((InterfaceC7798C6) pairA04.second);
            this.A0F = true;
            return;
        }
        if (((AbstractC7816CO) c9154yx).A00 != AbstractC7816CO.A0P) {
            return;
        }
        A0Q(c9154yx.A00);
    }

    private void A0Q(C8145I4 c8145i4) {
        if (this.A0I == null || this.A0I.length == 0) {
            return;
        }
        c8145i4.A0Y(12);
        int iA04 = c8145i4.A04();
        c8145i4.A0Q();
        c8145i4.A0Q();
        long jA0F = AbstractC8161IK.A0F(c8145i4.A0M(), 1000000L, c8145i4.A0M());
        for (InterfaceC7801C9 interfaceC7801C9 : this.A0I) {
            c8145i4.A0Y(12);
            interfaceC7801C9.AFv(c8145i4, iA04);
        }
        if (this.A0B != C16907C.TIME_UNSET) {
            long jA06 = this.A0B + jA0F;
            if (this.A0S != null) {
                jA06 = this.A0S.A06(jA06);
            }
            for (InterfaceC7801C9 interfaceC7801C10 : this.A0I) {
                interfaceC7801C10.AFw(jA06, 1, iA04, 0, null);
            }
            return;
        }
        this.A0U.addLast(new C7827CZ(jA0F, iA04));
        this.A03 += iA04;
    }

    public static void A0R(C8145I4 c8145i4, int i3, C7839Cl c7839Cl) throws C7670A0 {
        c8145i4.A0Y(i3 + 8);
        int fullAtom = c8145i4.A08();
        int flags = AbstractC7816CO.A00(fullAtom);
        int fullAtom2 = flags & 1;
        if (fullAtom2 == 0) {
            int fullAtom3 = flags & 2;
            boolean z2 = fullAtom3 != 0;
            int sampleCount = c8145i4.A0H();
            int fullAtom4 = c7839Cl.A00;
            if (sampleCount == fullAtom4) {
                Arrays.fill(c7839Cl.A0H, 0, sampleCount, z2);
                int iA04 = c8145i4.A04();
                String[] strArr = A0Y;
                String str = strArr[7];
                String str2 = strArr[2];
                int flags2 = str.length();
                int fullAtom5 = str2.length();
                if (flags2 != fullAtom5) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0Y;
                strArr2[7] = "AHUK";
                strArr2[2] = "TJdi";
                c7839Cl.A02(iA04);
                c7839Cl.A05(c8145i4);
                return;
            }
            StringBuilder sbAppend = new StringBuilder().append(A0A(290, 17, 5)).append(sampleCount).append(A0A(0, 2, 54));
            int fullAtom6 = c7839Cl.A00;
            throw new C7670A0(sbAppend.append(fullAtom6).toString());
        }
        throw new C7670A0(A0A(381, 56, 108));
    }

    public static void A0S(C8145I4 c8145i4, C7839Cl c7839Cl) throws C7670A0 {
        c8145i4.A0Y(8);
        int flags = c8145i4.A08();
        int fullAtom = AbstractC7816CO.A00(flags) & 1;
        if (fullAtom == 1) {
            c8145i4.A0Z(8);
        }
        int iA0H = c8145i4.A0H();
        if (iA0H == 1) {
            int entryCount = AbstractC7816CO.A01(flags);
            c7839Cl.A04 += entryCount == 0 ? c8145i4.A0M() : c8145i4.A0N();
            return;
        }
        throw new C7670A0(A0A(552, 29, 46) + iA0H);
    }

    public static void A0T(C8145I4 c8145i4, C7839Cl c7839Cl) throws C7670A0 {
        A0R(c8145i4, 0, c7839Cl);
    }

    public static void A0U(C8145I4 c8145i4, C7839Cl c7839Cl, byte[] bArr) throws C7670A0 {
        c8145i4.A0Y(8);
        c8145i4.A0c(bArr, 0, 16);
        if (!Arrays.equals(bArr, A0c)) {
            return;
        }
        A0R(c8145i4, 16, c7839Cl);
    }

    public static boolean A0W(int i3) {
        if (i3 != AbstractC7816CO.A0j) {
            int i4 = AbstractC7816CO.A1L;
            String[] strArr = A0Y;
            if (strArr[7].length() != strArr[2].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0Y;
            strArr2[4] = "z52WapgDuUmRrJT6dfh";
            strArr2[3] = "pwB1eRxling54jqU6H4";
            if (i3 != i4 && i3 != AbstractC7816CO.A0d && i3 != AbstractC7816CO.A0h && i3 != AbstractC7816CO.A16 && i3 != AbstractC7816CO.A0i && i3 != AbstractC7816CO.A1K && i3 != AbstractC7816CO.A0m && i3 != AbstractC7816CO.A0N) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00a2  */
    public static boolean A0X(int i3) {
        if (i3 != AbstractC7816CO.A0V) {
            int i4 = AbstractC7816CO.A0c;
            String[] strArr = A0Y;
            if (strArr[1].length() == strArr[5].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0Y;
            strArr2[4] = "7R4knsjQsoYw3FkbVRD";
            strArr2[3] = "IJ7EeFeEp8TvkaWnmhI";
            if (i3 != i4 && i3 != AbstractC7816CO.A0n && i3 != AbstractC7816CO.A12 && i3 != AbstractC7816CO.A1A && i3 != AbstractC7816CO.A1H && i3 != AbstractC7816CO.A1I && i3 != AbstractC7816CO.A1J && i3 != AbstractC7816CO.A1M) {
                int i5 = AbstractC7816CO.A1N;
                String[] strArr3 = A0Y;
                if (strArr3[0].charAt(25) == strArr3[6].charAt(25)) {
                    throw new RuntimeException();
                }
                String[] strArr4 = A0Y;
                strArr4[7] = "XNpM";
                strArr4[2] = "Sb63";
                if (i3 != i5 && i3 != AbstractC7816CO.A0r && i3 != AbstractC7816CO.A0u && i3 != AbstractC7816CO.A0t && i3 != AbstractC7816CO.A10 && i3 != AbstractC7816CO.A1Q && i3 != AbstractC7816CO.A0x) {
                    int i6 = AbstractC7816CO.A11;
                    String[] strArr5 = A0Y;
                    if (strArr5[0].charAt(25) != strArr5[6].charAt(25)) {
                        String[] strArr6 = A0Y;
                        strArr6[7] = "rn1A";
                        strArr6[2] = "2A15";
                        if (i3 != i6) {
                            if (i3 == AbstractC7816CO.A0O && i3 != AbstractC7816CO.A0f && i3 != AbstractC7816CO.A0P) {
                                return false;
                            }
                        }
                    } else if (i3 != i6) {
                        if (i3 == AbstractC7816CO.A0O) {
                        }
                    }
                }
            }
        }
        return true;
    }

    private boolean A0Y(InterfaceC7790By interfaceC7790By) throws InterruptedException, IOException {
        if (this.A00 == 0) {
            if (!interfaceC7790By.AEp(this.A0O.A00, 0, 8, true)) {
                return false;
            }
            this.A00 = 8;
            this.A0O.A0Y(0);
            this.A07 = this.A0O.A0M();
            this.A01 = this.A0O.A08();
        }
        long j3 = this.A07;
        String[] strArr = A0Y;
        if (strArr[4].length() != strArr[3].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0Y;
        strArr2[7] = "deGD";
        strArr2[2] = "uZkj";
        if (j3 == 1) {
            interfaceC7790By.readFully(this.A0O.A00, 8, 8);
            int headerBytesRemaining = this.A00;
            this.A00 = headerBytesRemaining + 8;
            this.A07 = this.A0O.A0N();
        } else if (this.A07 == 0) {
            long jA7g = interfaceC7790By.A7g();
            if (jA7g == -1 && !this.A0T.isEmpty()) {
                jA7g = this.A0T.peek().A00;
            }
            if (jA7g != -1) {
                long jA86 = jA7g - interfaceC7790By.A86();
                int trackCount = this.A00;
                this.A07 = jA86 + ((long) trackCount);
            }
        }
        if (this.A07 >= this.A00) {
            long jA87 = interfaceC7790By.A86() - ((long) this.A00);
            if (this.A01 == AbstractC7816CO.A0i) {
                int size = this.A0K.size();
                for (int i3 = 0; i3 < size; i3++) {
                    C7839Cl c7839Cl = this.A0K.valueAt(i3).A07;
                    c7839Cl.A03 = jA87;
                    c7839Cl.A04 = jA87;
                    c7839Cl.A05 = jA87;
                }
            }
            if (this.A01 == AbstractC7816CO.A0b) {
                this.A0D = null;
                this.A09 = this.A07 + jA87;
                if (!this.A0F) {
                    this.A0C.AG8(new C9171Yo(this.A08, jA87));
                    this.A0F = true;
                }
                this.A02 = 2;
                return true;
            }
            if (A0W(this.A01)) {
                long jA88 = (interfaceC7790By.A86() + this.A07) - 8;
                this.A0T.push(new C9155YY(this.A01, jA88));
                if (this.A07 == this.A00) {
                    A0F(jA88);
                } else {
                    A0B();
                }
            } else if (A0X(this.A01)) {
                if (this.A00 != 8) {
                    throw new C7670A0(A0A(190, 51, 69));
                }
                if (this.A07 <= 2147483647L) {
                    this.A0E = new C8145I4((int) this.A07);
                    System.arraycopy(this.A0O.A00, 0, this.A0E.A00, 0, 8);
                    this.A02 = 1;
                } else {
                    throw new C7670A0(A0A(241, 49, 17));
                }
            } else if (this.A07 <= 2147483647L) {
                this.A0E = null;
                String[] strArr3 = A0Y;
                if (strArr3[4].length() != strArr3[3].length()) {
                    throw new RuntimeException();
                }
                String[] strArr4 = A0Y;
                strArr4[0] = "CFkyaDHKl829MEsfGeCJV98D86mxwRuG";
                strArr4[6] = "SvrGe4OZrAn9QexWiwFyRQyCjduNZ0ii";
                this.A02 = 1;
            } else {
                throw new C7670A0(A0A(479, 53, 116));
            }
            return true;
        }
        throw new C7670A0(A0A(2, 48, 20));
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:36:0x0104  */
    /* JADX WARN: Code duplicated, block: B:39:0x011c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0145  */
    /* JADX WARN: Code duplicated, block: B:45:0x0161  */
    /* JADX WARN: Code duplicated, block: B:47:0x0175  */
    /* JADX WARN: Code duplicated, block: B:49:0x0184  */
    /* JADX WARN: Code duplicated, block: B:52:0x0199  */
    /* JADX WARN: Code duplicated, block: B:55:0x019f  */
    /* JADX WARN: Code duplicated, block: B:57:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:58:0x0202 A[LOOP:1: B:58:0x0202->B:64:0x022d, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:60:0x0208  */
    /* JADX WARN: Code duplicated, block: B:64:0x022d A[LOOP:1: B:58:0x0202->B:64:0x022d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x0245  */
    /* JADX WARN: Code duplicated, block: B:69:0x024c  */
    /* JADX WARN: Code duplicated, block: B:73:0x0266  */
    /* JADX WARN: Code duplicated, block: B:76:0x026e  */
    /* JADX WARN: Code duplicated, block: B:78:0x019b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x0120 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0227 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private boolean A0Z(InterfaceC7790By interfaceC7790By) throws InterruptedException, IOException {
        C7839Cl c7839Cl;
        C7837Cj c7837Cj;
        InterfaceC7801C9 interfaceC7801C9;
        long jA00;
        int iAFu;
        String[] strArr;
        boolean z2;
        C7800C8 c7800c8;
        int i3;
        C7838Ck c7838CkA00;
        byte[] bArr;
        int i4;
        int i5;
        boolean z3;
        String str;
        String[] strArr2;
        int iAFu2;
        int i6 = 4;
        int i7 = 1;
        int i8 = 0;
        if (this.A02 == 3) {
            if (this.A0D == null) {
                C7828Ca c7828CaA07 = A07(this.A0K);
                if (c7828CaA07 == null) {
                    int iA86 = (int) (this.A09 - interfaceC7790By.A86());
                    if (iA86 >= 0) {
                        interfaceC7790By.AGq(iA86);
                        A0B();
                        return false;
                    }
                    throw new C7670A0(A0A(346, 35, 57));
                }
                int iA87 = (int) (c7828CaA07.A07.A0G[c7828CaA07.A02] - interfaceC7790By.A86());
                if (iA87 < 0) {
                    Log.w(A0A(128, 22, 93), A0A(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 40, InterfaceC13347c3.d.b.f99519j));
                    iA87 = 0;
                }
                interfaceC7790By.AGq(iA87);
                String[] strArr3 = A0Y;
                if (strArr3[0].charAt(25) != strArr3[6].charAt(25)) {
                    String[] strArr4 = A0Y;
                    strArr4[7] = "cA3P";
                    strArr4[2] = "KFDs";
                    this.A0D = c7828CaA07;
                }
            }
            this.A06 = this.A0D.A07.A0D[this.A0D.A01];
            if (this.A0D.A01 < this.A0D.A03) {
                interfaceC7790By.AGq(this.A06);
                this.A0D.A01();
                if (!this.A0D.A08()) {
                    this.A0D = null;
                }
                this.A02 = 3;
                return true;
            }
            if (this.A0D.A05.A02 == 1) {
                this.A06 -= 8;
                interfaceC7790By.AGq(8);
            }
            this.A04 = this.A0D.A03();
            this.A06 += this.A04;
            this.A02 = 4;
            this.A05 = 0;
            c7839Cl = this.A0D.A07;
            c7837Cj = this.A0D.A05;
            interfaceC7801C9 = this.A0D.A06;
            int i9 = this.A0D.A01;
            jA00 = c7839Cl.A00(i9) * 1000;
            if (this.A0S != null) {
                jA00 = this.A0S.A06(jA00);
            }
            if (c7837Cj.A01 != 0) {
                while (this.A04 < this.A06) {
                    iAFu = this.A04 + interfaceC7801C9.AFu(interfaceC7790By, this.A06 - this.A04, false);
                    strArr = A0Y;
                    if (strArr[4].length() != strArr[3].length()) {
                        String[] strArr5 = A0Y;
                        strArr5[0] = "1P85sOMrC7mCK5MksTIy5txI4uRDM7tn";
                        strArr5[6] = "xlzTK0ml8rlPwpKJ6n8uO0ndQxCezJLP";
                        this.A04 = iAFu;
                    }
                }
            } else {
                bArr = this.A0Q.A00;
                bArr[0] = 0;
                bArr[1] = 0;
                bArr[2] = 0;
                i4 = c7837Cj.A01 + 1;
                i5 = 4 - c7837Cj.A01;
                while (this.A04 < this.A06) {
                    if (this.A05 == 0) {
                        interfaceC7790By.readFully(bArr, i5, i4);
                        this.A0Q.A0Y(i8);
                        this.A05 = this.A0Q.A0H() - i7;
                        this.A0R.A0Y(i8);
                        interfaceC7801C9.AFv(this.A0R, i6);
                        interfaceC7801C9.AFv(this.A0Q, i7);
                        if (this.A0H.length > 0) {
                            str = c7837Cj.A07.A0O;
                            strArr2 = A0Y;
                            if (strArr2[0].charAt(25) != strArr2[6].charAt(25)) {
                                String[] strArr6 = A0Y;
                                strArr6[7] = "X4NM";
                                strArr6[2] = "aVjU";
                                if (AbstractC8141I0.A0C(str, bArr[i6])) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                            } else {
                                String[] strArr7 = A0Y;
                                strArr7[7] = "WpBt";
                                strArr7[2] = "lWmW";
                                if (AbstractC8141I0.A0C(str, bArr[i6])) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        this.A0G = z3;
                        this.A04 += 5;
                        this.A06 += i5;
                    } else {
                        if (this.A0G) {
                            this.A0P.A0W(this.A05);
                            interfaceC7790By.readFully(this.A0P.A00, i8, this.A05);
                            interfaceC7801C9.AFv(this.A0P, this.A05);
                            iAFu2 = this.A05;
                            int iA02 = AbstractC8141I0.A02(this.A0P.A00, this.A0P.A07());
                            this.A0P.A0Y(A0A(686, 10, 63).equals(c7837Cj.A07.A0O) ? 1 : 0);
                            this.A0P.A0X(iA02);
                            AbstractC8022G3.A03(jA00, this.A0P, this.A0H);
                        } else {
                            iAFu2 = interfaceC7801C9.AFu(interfaceC7790By, this.A05, false);
                        }
                        this.A04 += iAFu2;
                        this.A05 -= iAFu2;
                        i6 = 4;
                        i7 = 1;
                        i8 = 0;
                    }
                }
            }
            z2 = c7839Cl.A0I[i9];
            c7800c8 = null;
            i3 = z2;
            if (c7839Cl.A0A) {
                int i10 = (z2 ? 1 : 0) | 1073741824;
                if (c7839Cl.A08 != null) {
                    c7838CkA00 = c7839Cl.A08;
                } else {
                    c7838CkA00 = c7837Cj.A00(c7839Cl.A07.A02);
                }
                c7800c8 = c7838CkA00.A01;
                i3 = i10;
            }
            interfaceC7801C9.AFw(jA00, i3, this.A06, 0, c7800c8);
            A0E(jA00);
            if (!this.A0D.A08()) {
                this.A0D = null;
            }
            this.A02 = 3;
            return true;
        }
        c7839Cl = this.A0D.A07;
        c7837Cj = this.A0D.A05;
        interfaceC7801C9 = this.A0D.A06;
        int i11 = this.A0D.A01;
        jA00 = c7839Cl.A00(i11) * 1000;
        if (this.A0S != null) {
            jA00 = this.A0S.A06(jA00);
        }
        if (c7837Cj.A01 != 0) {
            while (this.A04 < this.A06) {
                iAFu = this.A04 + interfaceC7801C9.AFu(interfaceC7790By, this.A06 - this.A04, false);
                strArr = A0Y;
                if (strArr[4].length() != strArr[3].length()) {
                    String[] strArr8 = A0Y;
                    strArr8[0] = "1P85sOMrC7mCK5MksTIy5txI4uRDM7tn";
                    strArr8[6] = "xlzTK0ml8rlPwpKJ6n8uO0ndQxCezJLP";
                    this.A04 = iAFu;
                }
            }
        } else {
            bArr = this.A0Q.A00;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            i4 = c7837Cj.A01 + 1;
            i5 = 4 - c7837Cj.A01;
            while (this.A04 < this.A06) {
                if (this.A05 == 0) {
                    interfaceC7790By.readFully(bArr, i5, i4);
                    this.A0Q.A0Y(i8);
                    this.A05 = this.A0Q.A0H() - i7;
                    this.A0R.A0Y(i8);
                    interfaceC7801C9.AFv(this.A0R, i6);
                    interfaceC7801C9.AFv(this.A0Q, i7);
                    if (this.A0H.length > 0) {
                        str = c7837Cj.A07.A0O;
                        strArr2 = A0Y;
                        if (strArr2[0].charAt(25) != strArr2[6].charAt(25)) {
                            String[] strArr9 = A0Y;
                            strArr9[7] = "X4NM";
                            strArr9[2] = "aVjU";
                            if (AbstractC8141I0.A0C(str, bArr[i6])) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                        } else {
                            String[] strArr10 = A0Y;
                            strArr10[7] = "WpBt";
                            strArr10[2] = "lWmW";
                            if (AbstractC8141I0.A0C(str, bArr[i6])) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                        }
                    } else {
                        z3 = false;
                    }
                    this.A0G = z3;
                    this.A04 += 5;
                    this.A06 += i5;
                } else {
                    if (this.A0G) {
                        this.A0P.A0W(this.A05);
                        interfaceC7790By.readFully(this.A0P.A00, i8, this.A05);
                        interfaceC7801C9.AFv(this.A0P, this.A05);
                        iAFu2 = this.A05;
                        int iA03 = AbstractC8141I0.A02(this.A0P.A00, this.A0P.A07());
                        this.A0P.A0Y(A0A(686, 10, 63).equals(c7837Cj.A07.A0O) ? 1 : 0);
                        this.A0P.A0X(iA03);
                        AbstractC8022G3.A03(jA00, this.A0P, this.A0H);
                    } else {
                        iAFu2 = interfaceC7801C9.AFu(interfaceC7790By, this.A05, false);
                    }
                    this.A04 += iAFu2;
                    this.A05 -= iAFu2;
                    i6 = 4;
                    i7 = 1;
                    i8 = 0;
                }
            }
        }
        z2 = c7839Cl.A0I[i11];
        c7800c8 = null;
        i3 = z2;
        if (c7839Cl.A0A) {
            int i12 = (z2 ? 1 : 0) | 1073741824;
            if (c7839Cl.A08 != null) {
                c7838CkA00 = c7839Cl.A08;
            } else {
                c7838CkA00 = c7837Cj.A00(c7839Cl.A07.A02);
            }
            c7800c8 = c7838CkA00.A01;
            i3 = i12;
        }
        interfaceC7801C9.AFw(jA00, i3, this.A06, 0, c7800c8);
        A0E(jA00);
        if (!this.A0D.A08()) {
            this.A0D = null;
        }
        this.A02 = 3;
        return true;
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final void A9D(InterfaceC7791Bz interfaceC7791Bz) {
        this.A0C = interfaceC7791Bz;
        if (this.A0N != null) {
            C7828Ca c7828Ca = new C7828Ca(interfaceC7791Bz.AHA(0, this.A0N.A03));
            c7828Ca.A07(this.A0N, new C7822CU(0, 0, 0, 0));
            this.A0K.put(0, c7828Ca);
            A0C();
            this.A0C.A5u();
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final int AEk(InterfaceC7790By interfaceC7790By, C7796C4 c7796c4) throws InterruptedException, IOException {
        while (true) {
            switch (this.A02) {
                case 0:
                    if (!A0Y(interfaceC7790By)) {
                        return -1;
                    }
                    break;
                    break;
                case 1:
                    A0G(interfaceC7790By);
                    break;
                case 2:
                    A0H(interfaceC7790By);
                    break;
                default:
                    if (A0Z(interfaceC7790By)) {
                        return 0;
                    }
                    break;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final void AG7(long j3, long j4) {
        int size = this.A0K.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.A0K.valueAt(i3).A04();
        }
        this.A0U.clear();
        this.A03 = 0;
        this.A0A = j4;
        this.A0T.clear();
        A0B();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final boolean AGs(InterfaceC7790By interfaceC7790By) throws InterruptedException, IOException {
        return AbstractC7835Ch.A03(interfaceC7790By);
    }
}
