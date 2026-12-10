package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Af */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7711Af extends Exception {
    public static byte[] A00;
    public static String[] A01 = {"UWlpQQTiEDwOX7IrpEHWYNMuR1ZHkPvn", "oPg19ZETYULsNUg5O8QefgKam9gehu", "UM9JT6B", "seJxVbuvrp", "iD9akPgxjmJ1fdcDGVkD2Xrn4fmgc2oX", "GCLVfP1zfZau8msNy1BVLwfXpwZzSt58", "1BDf1JBwZX13Qoaiu6bzE", "X7ABsvepXICTkHYCTs3hwoQ4GB6A1sZ"};

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        int i6 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A01[6].length() != 21) {
                throw new RuntimeException();
            }
            A01[3] = "df";
            if (i6 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 73);
            i6++;
        }
    }

    public static void A01() {
        A00 = new byte[]{40, 64, 114, 36, 40, 82, 17, Ascii.SUB, 19, Ascii.f52483FS, Ascii.f52483FS, Ascii.ETB, Ascii.f52488RS, 1, 82, Ascii.ESC, Ascii.f52483FS, 82, Ascii.ETB, Ascii.f52483FS, 17, Ascii.f52484GS, Ascii.SYN, Ascii.ESC, Ascii.f52483FS, Ascii.NAK, 82, 125, 70, 64, 73, 70, 76, 68, 77, 76, 8, 78, 71, 90, 69, 73, 92, Ascii.DC2, 8};
    }

    static {
        A01();
    }

    public C7711Af(int i3, int i4, int i5) {
        super(A00(27, 18, 97) + i3 + A00(0, 5, 65) + i4 + A00(5, 22, 59) + i5);
    }
}
