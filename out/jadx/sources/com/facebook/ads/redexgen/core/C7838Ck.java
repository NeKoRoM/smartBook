package com.facebook.ads.redexgen.core;

import android.util.Log;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ck */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7838Ck {
    public static byte[] A05;
    public static String[] A06 = {"mFOOXeT", "LexbahN", "kVTxxC3LTF0fLMRDW8jGaPZPlig8JQO1", "0AoiW04D4LYaxFko3LbiIyYKfV5E85gy", "aSBFun93hJrKs5fmh7DDxXeNBftzg4Tu", "XwteBG2Aw0OJWJhPb8yklLP0HTcb60fQ", "dNH0H93SgKuqiJfOfkHJjHC2B9TjjrRJ", "a4Tt0YroJWfViDs7yV1XUKalqcZLTf7A"};
    public final int A00;
    public final C7800C8 A01;
    public final String A02;
    public final boolean A03;
    public final byte[] A04;

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            int i7 = bArrCopyOfRange[i6] - i5;
            String[] strArr = A06;
            if (strArr[7].charAt(14) == strArr[2].charAt(14)) {
                throw new RuntimeException();
            }
            A06[5] = "YmrJEBKdiRZ1L6ltRDAiNut0MqgfCokc";
            bArrCopyOfRange[i6] = (byte) (i7 - 119);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A05 = new byte[]{-7, 0, -14, 19, 69, 69, 71, Utf8.REPLACEMENT_BYTE, 59, 64, 57, -14, 19, Ascii.ETB, 37, -1, Ascii.NAK, 38, 36, -14, 53, 68, 75, 66, 70, 65, -14, Utf8.REPLACEMENT_BYTE, 65, 54, 55, 0, -18, Ascii.f52482FF, -5, -3, 5, -33, 8, -3, Ascii.f52482FF, 19, 10, Ascii.f52490SO, 3, 9, 8, -36, 9, Ascii.DC2, Ascii.SYN, 47, 52, 54, 49, 49, 48, 51, 53, 38, 37, -31, 49, 51, 48, 53, 38, 36, 53, 42, 48, 47, -31, 52, 36, 41, 38, 46, 38, -31, 53, 58, 49, 38, -31, -24, 33, 32, 33, -17, Ascii.f52493VT, 10, Ascii.f52493VT, Ascii.ESC, -31, -29, -20, -31, Ascii.CAN, Ascii.SUB, 35, 40};
    }

    static {
        A02();
    }

    public C7838Ck(boolean z2, String str, int i3, byte[] bArr, int i4, int i5, byte[] bArr2) {
        AbstractC8120Hf.A03((bArr2 == null) ^ (i3 == 0));
        this.A03 = z2;
        this.A02 = str;
        this.A00 = i3;
        this.A04 = bArr2;
        this.A01 = new C7800C8(A00(str), bArr, i4, i5);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x000c  */
    public static int A00(String str) {
        byte b3;
        if (str == null) {
            return 1;
        }
        switch (str.hashCode()) {
            case 3046605:
                if (!str.equals(A01(86, 4, 71))) {
                    b3 = -1;
                } else {
                    b3 = 2;
                }
                break;
            case 3046671:
                if (!str.equals(A01(90, 4, 49))) {
                    b3 = -1;
                } else {
                    b3 = 3;
                }
                break;
            case 3049879:
                if (!str.equals(A01(94, 4, 7))) {
                    b3 = -1;
                } else {
                    b3 = 0;
                }
                break;
            case 3049895:
                if (!str.equals(A01(98, 4, 62))) {
                    b3 = -1;
                } else {
                    b3 = 1;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
            case 1:
                return 1;
            case 2:
            case 3:
                return 2;
            default:
                Log.w(A01(32, 18, 35), A01(50, 36, 74) + str + A01(0, 32, 91));
                return 1;
        }
    }
}
