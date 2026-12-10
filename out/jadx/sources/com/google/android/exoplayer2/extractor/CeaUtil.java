package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class CeaUtil {
    /* JADX INFO: renamed from: a */
    public static void m69304a(long j3, ParsableByteArray parsableByteArray, TrackOutput[] trackOutputArr) {
        while (true) {
            if (parsableByteArray.m73855a() <= 1) {
                return;
            }
            int iM69306c = m69306c(parsableByteArray);
            int iM69306c2 = m69306c(parsableByteArray);
            int iM73859f = parsableByteArray.m73859f() + iM69306c2;
            if (iM69306c2 == -1 || iM69306c2 > parsableByteArray.m73855a()) {
                Log.m73742i("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                iM73859f = parsableByteArray.m73860g();
            } else if (iM69306c == 4 && iM69306c2 >= 8) {
                int iM73840H = parsableByteArray.m73840H();
                int iM73846N = parsableByteArray.m73846N();
                int iM73868q = iM73846N == 49 ? parsableByteArray.m73868q() : 0;
                int iM73840H2 = parsableByteArray.m73840H();
                if (iM73846N == 47) {
                    parsableByteArray.m73854V(1);
                }
                boolean z2 = iM73840H == 181 && (iM73846N == 49 || iM73846N == 47) && iM73840H2 == 3;
                if (iM73846N == 49) {
                    z2 &= iM73868q == 1195456820;
                }
                if (z2) {
                    m69305b(j3, parsableByteArray, trackOutputArr);
                }
            }
            parsableByteArray.m73853U(iM73859f);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m69305b(long j3, ParsableByteArray parsableByteArray, TrackOutput[] trackOutputArr) {
        int iM73840H = parsableByteArray.m73840H();
        if ((iM73840H & 64) != 0) {
            parsableByteArray.m73854V(1);
            int i3 = (iM73840H & 31) * 3;
            int iM73859f = parsableByteArray.m73859f();
            for (TrackOutput trackOutput : trackOutputArr) {
                parsableByteArray.m73853U(iM73859f);
                trackOutput.mo69331c(parsableByteArray, i3);
                if (j3 != C16907C.TIME_UNSET) {
                    trackOutput.mo69333e(j3, 1, i3, 0, null);
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private static int m69306c(ParsableByteArray parsableByteArray) {
        int i3 = 0;
        while (parsableByteArray.m73855a() != 0) {
            int iM73840H = parsableByteArray.m73840H();
            i3 += iM73840H;
            if (iM73840H != 255) {
                return i3;
            }
        }
        return -1;
    }
}
