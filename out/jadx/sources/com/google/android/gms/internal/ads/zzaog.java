package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes8.dex */
final class zzaog implements zzaof {
    private final zzacu zza;
    private final zzadx zzb;
    private final zzaoi zzc;
    private final zzad zzd;
    private final int zze;
    private long zzf;
    private int zzg;
    private long zzh;

    public zzaog(zzacu zzacuVar, zzadx zzadxVar, zzaoi zzaoiVar, String str, int i3) throws zzbh {
        this.zza = zzacuVar;
        this.zzb = zzadxVar;
        this.zzc = zzaoiVar;
        int i4 = zzaoiVar.zzb * zzaoiVar.zze;
        int i5 = zzaoiVar.zzd;
        int i6 = i4 / 8;
        if (i5 != i6) {
            throw zzbh.zza("Expected block size: " + i6 + "; got: " + i5, null);
        }
        int i7 = zzaoiVar.zzc * i6;
        int i8 = i7 * 8;
        int iMax = Math.max(i6, i7 / 10);
        this.zze = iMax;
        zzab zzabVar = new zzab();
        zzabVar.zzZ(str);
        zzabVar.zzy(i8);
        zzabVar.zzU(i8);
        zzabVar.zzQ(iMax);
        zzabVar.zzz(zzaoiVar.zzb);
        zzabVar.zzaa(zzaoiVar.zzc);
        zzabVar.zzT(i3);
        this.zzd = zzabVar.zzaf();
    }

    @Override // com.google.android.gms.internal.ads.zzaof
    public final void zza(int i3, long j3) {
        this.zza.zzO(new zzaol(this.zzc, 1, i3, j3));
        this.zzb.zzl(this.zzd);
    }

    @Override // com.google.android.gms.internal.ads.zzaof
    public final void zzb(long j3) {
        this.zzf = j3;
        this.zzg = 0;
        this.zzh = 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzaof
    public final boolean zzc(zzacs zzacsVar, long j3) throws IOException {
        int i3;
        int i4;
        long j4 = j3;
        while (j4 > 0 && (i3 = this.zzg) < (i4 = this.zze)) {
            int iZzf = this.zzb.zzf(zzacsVar, (int) Math.min(i4 - i3, j4), true);
            if (iZzf == -1) {
                j4 = 0;
            } else {
                this.zzg += iZzf;
                j4 -= (long) iZzf;
            }
        }
        zzaoi zzaoiVar = this.zzc;
        int i5 = this.zzg;
        int i6 = zzaoiVar.zzd;
        int i7 = i5 / i6;
        if (i7 > 0) {
            long jZzu = this.zzf + zzen.zzu(this.zzh, 1000000L, zzaoiVar.zzc, RoundingMode.FLOOR);
            int i8 = i7 * i6;
            int i9 = this.zzg - i8;
            this.zzb.zzs(jZzu, 1, i8, i9, null);
            this.zzh += (long) i7;
            this.zzg = i9;
        }
        return j4 <= 0;
    }
}
