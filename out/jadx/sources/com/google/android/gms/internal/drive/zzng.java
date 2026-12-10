package com.google.android.gms.internal.drive;

import com.applovin.exoplayer2.common.base.Ascii;
import okio.Utf8;

/* JADX INFO: loaded from: classes10.dex */
final class zzng {
    /* JADX INFO: Access modifiers changed from: private */
    public static void zza(byte b3, byte b4, byte b5, byte b6, char[] cArr, int i3) throws zzkq {
        if (zzg(b4) || (((b3 << Ascii.f52483FS) + (b4 + 112)) >> 30) != 0 || zzg(b5) || zzg(b6)) {
            throw zzkq.zzdn();
        }
        int i4 = ((b3 & 7) << 18) | ((b4 & Utf8.REPLACEMENT_BYTE) << 12) | ((b5 & Utf8.REPLACEMENT_BYTE) << 6) | (b6 & Utf8.REPLACEMENT_BYTE);
        cArr[i3] = (char) ((i4 >>> 10) + Utf8.HIGH_SURROGATE_HEADER);
        cArr[i3 + 1] = (char) ((i4 & 1023) + Utf8.LOG_SURROGATE_HEADER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zza(byte b3, byte b4, byte b5, char[] cArr, int i3) throws zzkq {
        if (zzg(b4) || ((b3 == -32 && b4 < -96) || ((b3 == -19 && b4 >= -96) || zzg(b5)))) {
            throw zzkq.zzdn();
        }
        cArr[i3] = (char) (((b3 & Ascii.f52489SI) << 12) | ((b4 & Utf8.REPLACEMENT_BYTE) << 6) | (b5 & Utf8.REPLACEMENT_BYTE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zza(byte b3, byte b4, char[] cArr, int i3) throws zzkq {
        if (b3 < -62 || zzg(b4)) {
            throw zzkq.zzdn();
        }
        cArr[i3] = (char) (((b3 & Ascii.f52492US) << 6) | (b4 & Utf8.REPLACEMENT_BYTE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zza(byte b3, char[] cArr, int i3) {
        cArr[i3] = (char) b3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean zzd(byte b3) {
        return b3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean zze(byte b3) {
        return b3 < -32;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean zzf(byte b3) {
        return b3 < -16;
    }

    private static boolean zzg(byte b3) {
        return b3 > -65;
    }
}
