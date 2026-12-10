package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.applovin.impl.ep */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC4334ep {
    /* JADX INFO: renamed from: a */
    public static int m47683a(byte[] bArr, int i3, int i4) {
        while (i3 < i4 && bArr[i3] != 71) {
            i3++;
        }
        return i3;
    }

    /* JADX INFO: renamed from: a */
    public static long m47684a(C4177ah c4177ah, int i3, int i4) {
        c4177ah.m46093f(i3);
        if (c4177ah.m46076a() < 5) {
            return C16907C.TIME_UNSET;
        }
        int iM46098j = c4177ah.m46098j();
        if ((8388608 & iM46098j) != 0 || ((2096896 & iM46098j) >> 8) != i4 || (iM46098j & 32) == 0 || c4177ah.m46111w() < 7 || c4177ah.m46076a() < 7 || (c4177ah.m46111w() & 16) != 16) {
            return C16907C.TIME_UNSET;
        }
        byte[] bArr = new byte[6];
        c4177ah.m46083a(bArr, 0, 6);
        return m47685a(bArr);
    }

    /* JADX INFO: renamed from: a */
    private static long m47685a(byte[] bArr) {
        return ((((long) bArr[0]) & 255) << 25) | ((((long) bArr[1]) & 255) << 17) | ((((long) bArr[2]) & 255) << 9) | ((((long) bArr[3]) & 255) << 1) | ((255 & ((long) bArr[4])) >> 7);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m47686a(byte[] bArr, int i3, int i4, int i5) {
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
}
