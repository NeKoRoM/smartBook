package com.mbridge.msdk.foundation.tools;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.y */
/* JADX INFO: loaded from: classes5.dex */
public final class C16527y {

    /* JADX INFO: renamed from: a */
    public static final char[] f123653a;

    /* JADX INFO: renamed from: b */
    public static final int[] f123654b;

    static {
        char[] charArray = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();
        f123653a = charArray;
        int[] iArr = new int[256];
        f123654b = iArr;
        Arrays.fill(iArr, -1);
        int length = charArray.length;
        for (int i3 = 0; i3 < length; i3++) {
            f123654b[f123653a[i3]] = i3;
        }
        f123654b[61] = 0;
    }

    /* JADX INFO: renamed from: a */
    public static String m113183a(String str) {
        int i3;
        int i4;
        byte[] bArr;
        int length = str.length();
        if (length == 0) {
            bArr = new byte[0];
        } else {
            int i5 = length - 1;
            int i6 = 0;
            while (i6 < i5 && f123654b[str.charAt(i6) & 255] < 0) {
                i6++;
            }
            while (i5 > 0 && f123654b[str.charAt(i5) & 255] < 0) {
                i5--;
            }
            if (str.charAt(i5) == '=') {
                i3 = str.charAt(i5 + (-1)) == '=' ? 2 : 1;
            } else {
                i3 = 0;
            }
            int i7 = (i5 - i6) + 1;
            if (length > 76) {
                i4 = (str.charAt(76) == '\r' ? i7 / 78 : 0) << 1;
            } else {
                i4 = 0;
            }
            int i8 = (((i7 - i4) * 6) >> 3) - i3;
            byte[] bArr2 = new byte[i8];
            int i9 = (i8 / 3) * 3;
            int i10 = 0;
            int i11 = 0;
            while (i10 < i9) {
                int[] iArr = f123654b;
                int i12 = i6 + 4;
                int i13 = iArr[str.charAt(i6 + 3)] | (iArr[str.charAt(i6 + 1)] << 12) | (iArr[str.charAt(i6)] << 18) | (iArr[str.charAt(i6 + 2)] << 6);
                bArr2[i10] = (byte) (i13 >> 16);
                int i14 = i10 + 2;
                bArr2[i10 + 1] = (byte) (i13 >> 8);
                i10 += 3;
                bArr2[i14] = (byte) i13;
                if (i4 <= 0 || (i11 = i11 + 1) != 19) {
                    i6 = i12;
                } else {
                    i6 += 6;
                    i11 = 0;
                }
            }
            if (i10 < i8) {
                int i15 = 0;
                int i16 = 0;
                while (i6 <= i5 - i3) {
                    i15 |= f123654b[str.charAt(i6)] << (18 - (i16 * 6));
                    i16++;
                    i6++;
                }
                int i17 = 16;
                while (i10 < i8) {
                    bArr2[i10] = (byte) (i15 >> i17);
                    i17 -= 8;
                    i10++;
                }
            }
            bArr = bArr2;
        }
        return bArr.length == 0 ? "" : new String(bArr, StandardCharsets.UTF_8);
    }
}
