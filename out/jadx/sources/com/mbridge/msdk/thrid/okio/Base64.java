package com.mbridge.msdk.thrid.okio;

import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes13.dex */
final class Base64 {
    private static final byte[] MAP = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
    private static final byte[] URL_MAP = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

    private Base64() {
    }

    public static byte[] decode(String str) {
        int i3;
        char cCharAt;
        int length = str.length();
        while (length > 0 && ((cCharAt = str.charAt(length - 1)) == '=' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == ' ' || cCharAt == '\t')) {
            length--;
        }
        int i4 = (int) ((((long) length) * 6) / 8);
        byte[] bArr = new byte[i4];
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < length; i8++) {
            char cCharAt2 = str.charAt(i8);
            if (cCharAt2 >= 'A' && cCharAt2 <= 'Z') {
                i3 = cCharAt2 - 'A';
            } else if (cCharAt2 >= 'a' && cCharAt2 <= 'z') {
                i3 = cCharAt2 - 'G';
            } else if (cCharAt2 >= '0' && cCharAt2 <= '9') {
                i3 = cCharAt2 + 4;
            } else if (cCharAt2 == '+' || cCharAt2 == '-') {
                i3 = 62;
            } else {
                if (cCharAt2 == '/' || cCharAt2 == '_') {
                    i3 = 63;
                } else if (cCharAt2 != '\n' && cCharAt2 != '\r' && cCharAt2 != ' ' && cCharAt2 != '\t') {
                    return null;
                }
            }
            i6 = (i6 << 6) | ((byte) i3);
            i5++;
            if (i5 % 4 == 0) {
                bArr[i7] = (byte) (i6 >> 16);
                int i9 = i7 + 2;
                bArr[i7 + 1] = (byte) (i6 >> 8);
                i7 += 3;
                bArr[i9] = (byte) i6;
            }
        }
        int i10 = i5 % 4;
        if (i10 == 1) {
            return null;
        }
        if (i10 == 2) {
            bArr[i7] = (byte) ((i6 << 12) >> 16);
            i7++;
        } else if (i10 == 3) {
            int i11 = i6 << 6;
            int i12 = i7 + 1;
            bArr[i7] = (byte) (i11 >> 16);
            i7 += 2;
            bArr[i12] = (byte) (i11 >> 8);
        }
        if (i7 == i4) {
            return bArr;
        }
        byte[] bArr2 = new byte[i7];
        System.arraycopy(bArr, 0, bArr2, 0, i7);
        return bArr2;
    }

    public static String encode(byte[] bArr) {
        return encode(bArr, MAP);
    }

    private static String encode(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[((bArr.length + 2) / 3) * 4];
        int length = bArr.length - (bArr.length % 3);
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            bArr3[i3] = bArr2[(bArr[i4] & 255) >> 2];
            int i5 = i4 + 1;
            bArr3[i3 + 1] = bArr2[((bArr[i4] & 3) << 4) | ((bArr[i5] & 255) >> 4)];
            int i6 = i3 + 3;
            int i7 = (bArr[i5] & Ascii.f52489SI) << 2;
            int i8 = i4 + 2;
            bArr3[i3 + 2] = bArr2[i7 | ((bArr[i8] & 255) >> 6)];
            i3 += 4;
            bArr3[i6] = bArr2[bArr[i8] & okio.Utf8.REPLACEMENT_BYTE];
        }
        int length2 = bArr.length % 3;
        if (length2 == 1) {
            bArr3[i3] = bArr2[(bArr[length] & 255) >> 2];
            bArr3[i3 + 1] = bArr2[(bArr[length] & 3) << 4];
            bArr3[i3 + 2] = 61;
            bArr3[i3 + 3] = 61;
        } else if (length2 == 2) {
            bArr3[i3] = bArr2[(bArr[length] & 255) >> 2];
            int i9 = (bArr[length] & 3) << 4;
            int i10 = length + 1;
            bArr3[i3 + 1] = bArr2[((bArr[i10] & 255) >> 4) | i9];
            bArr3[i3 + 2] = bArr2[(bArr[i10] & Ascii.f52489SI) << 2];
            bArr3[i3 + 3] = 61;
        }
        try {
            return new String(bArr3, C16907C.ASCII_NAME);
        } catch (UnsupportedEncodingException e3) {
            throw new AssertionError(e3);
        }
    }

    public static String encodeUrl(byte[] bArr) {
        return encode(bArr, URL_MAP);
    }
}
