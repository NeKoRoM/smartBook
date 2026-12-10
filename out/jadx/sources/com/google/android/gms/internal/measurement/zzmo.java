package com.google.android.gms.internal.measurement;

import com.applovin.exoplayer2.common.base.Ascii;
import okio.Utf8;

/* JADX INFO: loaded from: classes7.dex */
final class zzmo {
    static /* synthetic */ void zza(byte b3, byte b4, byte b5, byte b6, char[] cArr, int i3) throws zzkb {
        if (zza(b4) || (((b3 << Ascii.f52483FS) + (b4 + 112)) >> 30) != 0 || zza(b5) || zza(b6)) {
            throw zzkb.zzd();
        }
        int i4 = ((b3 & 7) << 18) | ((b4 & Utf8.REPLACEMENT_BYTE) << 12) | ((b5 & Utf8.REPLACEMENT_BYTE) << 6) | (b6 & Utf8.REPLACEMENT_BYTE);
        cArr[i3] = (char) ((i4 >>> 10) + Utf8.HIGH_SURROGATE_HEADER);
        cArr[i3 + 1] = (char) ((i4 & 1023) + Utf8.LOG_SURROGATE_HEADER);
    }

    static /* synthetic */ void zza(byte b3, byte b4, byte b5, char[] cArr, int i3) throws zzkb {
        if (zza(b4) || ((b3 == -32 && b4 < -96) || ((b3 == -19 && b4 >= -96) || zza(b5)))) {
            throw zzkb.zzd();
        }
        cArr[i3] = (char) (((b3 & Ascii.f52489SI) << 12) | ((b4 & Utf8.REPLACEMENT_BYTE) << 6) | (b5 & Utf8.REPLACEMENT_BYTE));
    }

    static /* synthetic */ void zza(byte b3, byte b4, char[] cArr, int i3) throws zzkb {
        if (b3 < -62 || zza(b4)) {
            throw zzkb.zzd();
        }
        cArr[i3] = (char) (((b3 & Ascii.f52492US) << 6) | (b4 & Utf8.REPLACEMENT_BYTE));
    }

    static /* synthetic */ void zza(byte b3, char[] cArr, int i3) {
        cArr[i3] = (char) b3;
    }

    private static boolean zza(byte b3) {
        return b3 > -65;
    }
}
