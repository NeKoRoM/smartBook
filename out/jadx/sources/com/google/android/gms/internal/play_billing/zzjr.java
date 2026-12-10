package com.google.android.gms.internal.play_billing;

import com.applovin.exoplayer2.common.base.Ascii;
import okio.Utf8;

/* JADX INFO: loaded from: classes13.dex */
final class zzjr {
    static /* bridge */ /* synthetic */ void zza(byte b3, byte b4, byte b5, byte b6, char[] cArr, int i3) throws zzhr {
        if (zze(b4) || (((b3 << Ascii.f52483FS) + (b4 + 112)) >> 30) != 0 || zze(b5) || zze(b6)) {
            throw new zzhr("Protocol message had invalid UTF-8.");
        }
        int i4 = ((b3 & 7) << 18) | ((b4 & Utf8.REPLACEMENT_BYTE) << 12) | ((b5 & Utf8.REPLACEMENT_BYTE) << 6) | (b6 & Utf8.REPLACEMENT_BYTE);
        cArr[i3] = (char) ((i4 >>> 10) + Utf8.HIGH_SURROGATE_HEADER);
        cArr[i3 + 1] = (char) ((i4 & 1023) + Utf8.LOG_SURROGATE_HEADER);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0014 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:11:0x0016  */
    /* JADX WARN: Code duplicated, block: B:12:0x0018 A[PHI: r2
      0x0018: PHI (r2v3 byte) = (r2v2 byte), (r2v9 byte) binds: [B:9:0x0012, B:11:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:14:0x001e  */
    static /* bridge */ /* synthetic */ void zzb(byte b3, byte b4, byte b5, char[] cArr, int i3) throws zzhr {
        if (!zze(b4)) {
            if (b3 != -32) {
                if (b3 != -19) {
                    if (!zze(b5)) {
                        cArr[i3] = (char) (((b3 & Ascii.f52489SI) << 12) | ((b4 & Utf8.REPLACEMENT_BYTE) << 6) | (b5 & Utf8.REPLACEMENT_BYTE));
                        return;
                    }
                } else if (b4 < -96) {
                    b3 = -19;
                    if (!zze(b5)) {
                        cArr[i3] = (char) (((b3 & Ascii.f52489SI) << 12) | ((b4 & Utf8.REPLACEMENT_BYTE) << 6) | (b5 & Utf8.REPLACEMENT_BYTE));
                        return;
                    }
                }
            } else if (b4 >= -96) {
                b3 = -32;
                if (b3 != -19) {
                    if (!zze(b5)) {
                        cArr[i3] = (char) (((b3 & Ascii.f52489SI) << 12) | ((b4 & Utf8.REPLACEMENT_BYTE) << 6) | (b5 & Utf8.REPLACEMENT_BYTE));
                        return;
                    }
                } else if (b4 < -96) {
                    b3 = -19;
                    if (!zze(b5)) {
                        cArr[i3] = (char) (((b3 & Ascii.f52489SI) << 12) | ((b4 & Utf8.REPLACEMENT_BYTE) << 6) | (b5 & Utf8.REPLACEMENT_BYTE));
                        return;
                    }
                }
            }
        }
        throw new zzhr("Protocol message had invalid UTF-8.");
    }

    static /* bridge */ /* synthetic */ void zzc(byte b3, byte b4, char[] cArr, int i3) throws zzhr {
        if (b3 < -62 || zze(b4)) {
            throw new zzhr("Protocol message had invalid UTF-8.");
        }
        cArr[i3] = (char) (((b3 & Ascii.f52492US) << 6) | (b4 & Utf8.REPLACEMENT_BYTE));
    }

    static /* bridge */ /* synthetic */ boolean zzd(byte b3) {
        return b3 >= 0;
    }

    private static boolean zze(byte b3) {
        return b3 > -65;
    }
}
