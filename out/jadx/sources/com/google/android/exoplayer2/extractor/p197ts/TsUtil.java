package com.google.android.exoplayer2.extractor.p197ts;

import com.google.android.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
public final class TsUtil {
    /* JADX INFO: renamed from: a */
    public static int m70000a(byte[] bArr, int i3, int i4) {
        while (i3 < i4 && bArr[i3] != 71) {
            i3++;
        }
        return i3;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m70001b(byte[] bArr, int i3, int i4, int i5) {
        int i6 = 0;
        for (int i7 = -4; i7 <= 4; i7++) {
            int i8 = (i7 * 188) + i5;
            if (i8 < i3 || i8 >= i4 || bArr[i8] != 71) {
                i6 = 0;
            } else {
                i6++;
                if (i6 == 5) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static long m70002c(ParsableByteArray parsableByteArray, int i3, int i4) {
        parsableByteArray.m73853U(i3);
        if (parsableByteArray.m73855a() < 5) {
            return C16907C.TIME_UNSET;
        }
        int iM73868q = parsableByteArray.m73868q();
        if ((8388608 & iM73868q) != 0 || ((2096896 & iM73868q) >> 8) != i4 || (iM73868q & 32) == 0 || parsableByteArray.m73840H() < 7 || parsableByteArray.m73855a() < 7 || (parsableByteArray.m73840H() & 16) != 16) {
            return C16907C.TIME_UNSET;
        }
        byte[] bArr = new byte[6];
        parsableByteArray.m73864l(bArr, 0, 6);
        return m70003d(bArr);
    }

    /* JADX INFO: renamed from: d */
    private static long m70003d(byte[] bArr) {
        return ((((long) bArr[0]) & 255) << 25) | ((((long) bArr[1]) & 255) << 17) | ((((long) bArr[2]) & 255) << 9) | ((((long) bArr[3]) & 255) << 1) | ((255 & ((long) bArr[4])) >> 7);
    }
}
