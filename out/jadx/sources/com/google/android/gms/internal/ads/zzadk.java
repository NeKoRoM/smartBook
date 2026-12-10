package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: classes.dex */
public final class zzadk {
    private static final String[] zza = {MimeTypes.AUDIO_MPEG_L1, MimeTypes.AUDIO_MPEG_L2, MimeTypes.AUDIO_MPEG};
    private static final int[] zzb = {44100, 48000, 32000};
    private static final int[] zzc = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};
    private static final int[] zzd = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};
    private static final int[] zze = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};
    private static final int[] zzf = {32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};
    private static final int[] zzg = {8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};

    public static int zzb(int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        if (!zzm(i3) || (i4 = (i3 >>> 19) & 3) == 1 || (i5 = (i3 >>> 17) & 3) == 0 || (i6 = (i3 >>> 12) & 15) == 0 || i6 == 15 || (i7 = (i3 >>> 10) & 3) == 3) {
            return -1;
        }
        int i9 = i6 - 1;
        int i10 = zzb[i7];
        if (i4 == 2) {
            i10 /= 2;
        } else if (i4 == 0) {
            i10 /= 4;
        }
        int i11 = (i3 >>> 9) & 1;
        if (i5 == 3) {
            return ((((i4 == 3 ? zzc[i9] : zzd[i9]) * 12) / i10) + i11) * 4;
        }
        if (i4 == 3) {
            i8 = i5 == 2 ? zze[i9] : zzf[i9];
        } else {
            i8 = zzg[i9];
        }
        if (i4 == 3) {
            return ((i8 * 144) / i10) + i11;
        }
        return (((i5 == 1 ? 72 : 144) * i8) / i10) + i11;
    }

    public static int zzc(int i3) {
        int i4;
        int i5;
        if (!zzm(i3) || (i4 = (i3 >>> 19) & 3) == 1 || (i5 = (i3 >>> 17) & 3) == 0) {
            return -1;
        }
        int i6 = i3 >>> 12;
        int i7 = (i3 >>> 10) & 3;
        int i8 = i6 & 15;
        if (i8 == 0 || i8 == 15 || i7 == 3) {
            return -1;
        }
        return zzl(i4, i5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zzl(int i3, int i4) {
        if (i4 != 1) {
            return i4 != 2 ? 384 : 1152;
        }
        return i3 == 3 ? 1152 : 576;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean zzm(int i3) {
        return (i3 & (-2097152)) == -2097152;
    }
}
