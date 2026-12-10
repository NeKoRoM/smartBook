package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
final class zzceg implements zzgd {
    private final zzgd zza;
    private final long zzb;
    private final zzgd zzc;
    private long zzd;
    private Uri zze;

    zzceg(zzgd zzgdVar, int i3, zzgd zzgdVar2) {
        this.zza = zzgdVar;
        this.zzb = i3;
        this.zzc = zzgdVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzn
    public final int zza(byte[] bArr, int i3, int i4) throws IOException {
        int i5;
        long j3 = this.zzd;
        long j4 = this.zzb;
        if (j3 < j4) {
            int iZza = this.zza.zza(bArr, i3, (int) Math.min(i4, j4 - j3));
            long j5 = this.zzd + ((long) iZza);
            this.zzd = j5;
            i5 = iZza;
            j3 = j5;
        } else {
            i5 = 0;
        }
        if (j3 < this.zzb) {
            return i5;
        }
        int iZza2 = this.zzc.zza(bArr, i3 + i5, i4 - i5);
        int i6 = i5 + iZza2;
        this.zzd += (long) iZza2;
        return i6;
    }

    @Override // com.google.android.gms.internal.ads.zzgd
    public final long zzb(zzgi zzgiVar) throws IOException {
        zzgi zzgiVar2;
        this.zze = zzgiVar.zza;
        long j3 = zzgiVar.zze;
        long j4 = this.zzb;
        zzgi zzgiVar3 = null;
        if (j3 >= j4) {
            zzgiVar2 = null;
        } else {
            long j5 = zzgiVar.zzf;
            long jMin = j4 - j3;
            if (j5 != -1) {
                jMin = Math.min(j5, jMin);
            }
            zzgiVar2 = new zzgi(zzgiVar.zza, j3, jMin, null);
        }
        long j6 = zzgiVar.zzf;
        if (j6 == -1 || zzgiVar.zze + j6 > this.zzb) {
            long jMax = Math.max(this.zzb, zzgiVar.zze);
            long j7 = zzgiVar.zzf;
            zzgiVar3 = new zzgi(zzgiVar.zza, jMax, j7 != -1 ? Math.min(j7, (zzgiVar.zze + j7) - this.zzb) : -1L, null);
        }
        long jZzb = zzgiVar2 != null ? this.zza.zzb(zzgiVar2) : 0L;
        long jZzb2 = zzgiVar3 != null ? this.zzc.zzb(zzgiVar3) : 0L;
        this.zzd = zzgiVar.zze;
        if (jZzb == -1 || jZzb2 == -1) {
            return -1L;
        }
        return jZzb + jZzb2;
    }

    @Override // com.google.android.gms.internal.ads.zzgd
    public final Uri zzc() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzgd
    public final void zzd() throws IOException {
        this.zza.zzd();
        this.zzc.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzgd
    public final Map zze() {
        return zzfzr.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzgd
    public final void zzf(zzhd zzhdVar) {
    }
}
