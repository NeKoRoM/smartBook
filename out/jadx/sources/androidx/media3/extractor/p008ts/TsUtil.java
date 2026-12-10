package androidx.media3.extractor.p008ts;

import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public final class TsUtil {
    /* JADX INFO: renamed from: a */
    public static int m38438a(byte[] bArr, int i3, int i4) {
        while (i3 < i4 && bArr[i3] != 71) {
            i3++;
        }
        return i3;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m38439b(byte[] bArr, int i3, int i4, int i5) {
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
    public static long m38440c(ParsableByteArray parsableByteArray, int i3, int i4) {
        parsableByteArray.m32852U(i3);
        if (parsableByteArray.m32854a() < 5) {
            return C16907C.TIME_UNSET;
        }
        int iM32867q = parsableByteArray.m32867q();
        if ((8388608 & iM32867q) != 0 || ((2096896 & iM32867q) >> 8) != i4 || (iM32867q & 32) == 0 || parsableByteArray.m32839H() < 7 || parsableByteArray.m32854a() < 7 || (parsableByteArray.m32839H() & 16) != 16) {
            return C16907C.TIME_UNSET;
        }
        byte[] bArr = new byte[6];
        parsableByteArray.m32863l(bArr, 0, 6);
        return m38441d(bArr);
    }

    /* JADX INFO: renamed from: d */
    private static long m38441d(byte[] bArr) {
        return ((((long) bArr[0]) & 255) << 25) | ((((long) bArr[1]) & 255) << 17) | ((((long) bArr[2]) & 255) << 9) | ((((long) bArr[3]) & 255) << 1) | ((255 & ((long) bArr[4])) >> 7);
    }
}
