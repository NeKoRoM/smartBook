package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes8.dex */
public final class zzaoc {
    public static int zza(byte[] bArr, int i3, int i4) {
        while (i3 < i4 && bArr[i3] != 71) {
            i3++;
        }
        return i3;
    }

    public static long zzb(zzed zzedVar, int i3, int i4) {
        zzedVar.zzL(i3);
        if (zzedVar.zzb() < 5) {
            return C16907C.TIME_UNSET;
        }
        int iZzg = zzedVar.zzg();
        if ((8388608 & iZzg) != 0 || ((iZzg >> 8) & 8191) != i4 || (iZzg & 32) == 0 || zzedVar.zzm() < 7 || zzedVar.zzb() < 7 || (zzedVar.zzm() & 16) != 16) {
            return C16907C.TIME_UNSET;
        }
        byte[] bArr = new byte[6];
        zzedVar.zzH(bArr, 0, 6);
        long j3 = bArr[0];
        long j4 = bArr[1];
        long j5 = bArr[2];
        long j6 = bArr[3] & 255;
        return ((j3 & 255) << 25) | ((j4 & 255) << 17) | ((j5 & 255) << 9) | (j6 + j6) | ((((long) bArr[4]) & 255) >> 7);
    }
}
