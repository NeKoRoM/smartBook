package com.facebook.ads.redexgen.core;

import android.util.Log;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.EZ */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7932EZ implements InterfaceC9157Ya {
    public static byte[] A03;
    public static String[] A04 = {"hDr4AhOelyV4M87pxxzrySU8", "ag02JsPBw1CSC6lAevKl8ElSb7ghegxm", "8KgIWPNY6Gpuv5I23X99L6M1", "BC5znNfWRALdfcPg4enkL0n", "sH1sq28fUh4pGPjb57fY53htTKBjXus7", "cCA6T6hrJ6nKn0yn0LF0tCx", "oJ6ugJrvZKDALziksWoJHm", "OeXUOmYCRuSHACW5UkCDsaSWUNhRh"};
    public final long A00;
    public final long[] A01;
    public final long[] A02;

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 122);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        String[] strArr = A04;
        if (strArr[5].length() != strArr[3].length()) {
            throw new RuntimeException();
        }
        A04[4] = "eDFZ3Zqg0xNSdShrMJsmVraFmK4fXi8F";
        A03 = new byte[]{48, 60, 83, 71, 87, 76, 37, 97, 100, 113, 100, 37, 118, 108, Ascii.DEL, 96, 37, 104, 108, 118, 104, 100, 113, 102, 109, Utf8.REPLACEMENT_BYTE, 37, Ascii.SUB, 46, 62, 37, Ascii.f52492US, 41, 41, 39, 41, 62};
    }

    static {
        A02();
    }

    public C7932EZ(long[] jArr, long[] jArr2, long j3) {
        this.A02 = jArr;
        this.A01 = jArr2;
        this.A00 = j3;
    }

    public static C7932EZ A00(long j3, long j4, C7795C3 c7795c3, C8145I4 c8145i4) {
        int iA0E;
        long j5 = j4;
        c8145i4.A0Z(10);
        int numFrames = c8145i4.A08();
        if (numFrames <= 0) {
            return null;
        }
        int sampleRate = c7795c3.A03;
        long jA0F = AbstractC8161IK.A0F(numFrames, ((long) (sampleRate >= 32000 ? 1152 : 576)) * 1000000, sampleRate);
        int iA0I = c8145i4.A0I();
        int numFrames2 = c8145i4.A0I();
        int iA0I2 = c8145i4.A0I();
        c8145i4.A0Z(2);
        long j6 = j5 + ((long) c7795c3.A02);
        long[] jArr = new long[iA0I];
        long[] jArr2 = new long[iA0I];
        for (int scale = 0; scale < iA0I; scale++) {
            jArr[scale] = (((long) scale) * jA0F) / ((long) iA0I);
            jArr2[scale] = Math.max(j5, j6);
            switch (iA0I2) {
                case 1:
                    iA0E = c8145i4.A0E();
                    break;
                case 2:
                    iA0E = c8145i4.A0I();
                    break;
                case 3:
                    iA0E = c8145i4.A0G();
                    break;
                case 4:
                    iA0E = c8145i4.A0H();
                    break;
                default:
                    return null;
            }
            j5 += (long) (iA0E * numFrames2);
        }
        if (j3 != -1 && j3 != j5) {
            Log.w(A01(27, 10, 54), A01(2, 25, 127) + j3 + A01(0, 2, 102) + j5);
        }
        return new C7932EZ(jArr, jArr2, jA0F);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7798C6
    public final long A7F() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7798C6
    public final C7797C5 A8H(long j3) {
        int iA0B = AbstractC8161IK.A0B(this.A02, j3, true, true);
        C7799C7 c7799c7 = new C7799C7(this.A02[iA0B], this.A01[iA0B]);
        if (c7799c7.A01 < j3) {
            int tableIndex = this.A02.length;
            if (iA0B != tableIndex - 1) {
                int tableIndex2 = iA0B + 1;
                long j4 = this.A02[tableIndex2];
                int tableIndex3 = iA0B + 1;
                C7799C7 nextSeekPoint = new C7799C7(j4, this.A01[tableIndex3]);
                return new C7797C5(c7799c7, nextSeekPoint);
            }
        }
        return new C7797C5(c7799c7);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9157Ya
    public final long A8W(long j3) {
        return this.A02[AbstractC8161IK.A0B(this.A01, j3, true, true)];
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7798C6
    public final boolean A9h() {
        return true;
    }
}
