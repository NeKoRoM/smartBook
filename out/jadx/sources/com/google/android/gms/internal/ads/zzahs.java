package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
final class zzahs {
    private static final long[] zza = {128, 64, 32, 16, 8, 4, 2, 1};
    private final byte[] zzb = new byte[8];
    private int zzc;
    private int zzd;

    public static int zzb(int i3) {
        int i4 = 0;
        while (i4 < 8) {
            int i5 = i4 + 1;
            if ((zza[i4] & ((long) i3)) != 0) {
                return i5;
            }
            i4 = i5;
        }
        return -1;
    }

    public static long zzc(byte[] bArr, int i3, boolean z2) {
        long j3 = ((long) bArr[0]) & 255;
        if (z2) {
            j3 &= ~zza[i3 - 1];
        }
        for (int i4 = 1; i4 < i3; i4++) {
            j3 = (j3 << 8) | (((long) bArr[i4]) & 255);
        }
        return j3;
    }

    public final int zza() {
        return this.zzd;
    }

    public final long zzd(zzacs zzacsVar, boolean z2, boolean z3, int i3) throws IOException {
        if (this.zzc == 0) {
            if (!zzacsVar.zzn(this.zzb, 0, 1, z2)) {
                return -1L;
            }
            int iZzb = zzb(this.zzb[0] & 255);
            this.zzd = iZzb;
            if (iZzb == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.zzc = 1;
        }
        int i4 = this.zzd;
        if (i4 > i3) {
            this.zzc = 0;
            return -2L;
        }
        if (i4 != 1) {
            zzacsVar.zzi(this.zzb, 1, i4 - 1);
        }
        this.zzc = 0;
        return zzc(this.zzb, this.zzd, z3);
    }

    public final void zze() {
        this.zzc = 0;
        this.zzd = 0;
    }
}
