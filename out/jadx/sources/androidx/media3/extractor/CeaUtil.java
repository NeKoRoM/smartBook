package androidx.media3.extractor;

import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes7.dex */
@UnstableApi
public final class CeaUtil {
    /* JADX INFO: renamed from: a */
    public static void m37223a(long j3, ParsableByteArray parsableByteArray, TrackOutput[] trackOutputArr) {
        while (true) {
            if (parsableByteArray.m32854a() <= 1) {
                return;
            }
            int iM37225c = m37225c(parsableByteArray);
            int iM37225c2 = m37225c(parsableByteArray);
            int iM32858f = parsableByteArray.m32858f() + iM37225c2;
            if (iM37225c2 == -1 || iM37225c2 > parsableByteArray.m32854a()) {
                Log.m32767i("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                iM32858f = parsableByteArray.m32859g();
            } else if (iM37225c == 4 && iM37225c2 >= 8) {
                int iM32839H = parsableByteArray.m32839H();
                int iM32845N = parsableByteArray.m32845N();
                int iM32867q = iM32845N == 49 ? parsableByteArray.m32867q() : 0;
                int iM32839H2 = parsableByteArray.m32839H();
                if (iM32845N == 47) {
                    parsableByteArray.m32853V(1);
                }
                boolean z2 = iM32839H == 181 && (iM32845N == 49 || iM32845N == 47) && iM32839H2 == 3;
                if (iM32845N == 49) {
                    z2 &= iM32867q == 1195456820;
                }
                if (z2) {
                    m37224b(j3, parsableByteArray, trackOutputArr);
                }
            }
            parsableByteArray.m32852U(iM32858f);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m37224b(long j3, ParsableByteArray parsableByteArray, TrackOutput[] trackOutputArr) {
        int iM32839H = parsableByteArray.m32839H();
        if ((iM32839H & 64) != 0) {
            parsableByteArray.m32853V(1);
            int i3 = (iM32839H & 31) * 3;
            int iM32858f = parsableByteArray.m32858f();
            for (TrackOutput trackOutput : trackOutputArr) {
                parsableByteArray.m32852U(iM32858f);
                trackOutput.mo35221b(parsableByteArray, i3);
                if (j3 != C16907C.TIME_UNSET) {
                    trackOutput.mo35225f(j3, 1, i3, 0, null);
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private static int m37225c(ParsableByteArray parsableByteArray) {
        int i3 = 0;
        while (parsableByteArray.m32854a() != 0) {
            int iM32839H = parsableByteArray.m32839H();
            i3 += iM32839H;
            if (iM32839H != 255) {
                return i3;
            }
        }
        return -1;
    }
}
