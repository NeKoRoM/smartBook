package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes8.dex */
final class zzoc {
    final /* synthetic */ zzod zza;
    private final String zzb;
    private int zzc;
    private long zzd;
    private zzur zze;
    private boolean zzf;
    private boolean zzg;

    public zzoc(zzod zzodVar, String str, @Nullable int i3, zzur zzurVar) {
        this.zza = zzodVar;
        this.zzb = str;
        this.zzc = i3;
        this.zzd = zzurVar == null ? -1L : zzurVar.zzd;
        if (zzurVar == null || !zzurVar.zzb()) {
            return;
        }
        this.zze = zzurVar;
    }

    public final void zzg(int i3, @Nullable zzur zzurVar) {
        if (this.zzd == -1 && i3 == this.zzc && zzurVar != null) {
            zzod zzodVar = this.zza;
            long j3 = zzurVar.zzd;
            if (j3 >= zzodVar.zzl()) {
                this.zzd = j3;
            }
        }
    }

    public final boolean zzj(int i3, @Nullable zzur zzurVar) {
        if (zzurVar == null) {
            return i3 == this.zzc;
        }
        zzur zzurVar2 = this.zze;
        if (zzurVar2 == null) {
            return !zzurVar.zzb() && zzurVar.zzd == this.zzd;
        }
        return zzurVar.zzd == zzurVar2.zzd && zzurVar.zzb == zzurVar2.zzb && zzurVar.zzc == zzurVar2.zzc;
    }

    public final boolean zzk(zzlx zzlxVar) {
        zzur zzurVar = zzlxVar.zzd;
        if (zzurVar == null) {
            return this.zzc != zzlxVar.zzc;
        }
        long j3 = this.zzd;
        if (j3 == -1) {
            return false;
        }
        if (zzurVar.zzd > j3) {
            return true;
        }
        if (this.zze == null) {
            return false;
        }
        zzbv zzbvVar = zzlxVar.zzb;
        int iZza = zzbvVar.zza(zzurVar.zza);
        int iZza2 = zzbvVar.zza(this.zze.zza);
        zzur zzurVar2 = zzlxVar.zzd;
        if (zzurVar2.zzd < this.zze.zzd || iZza < iZza2) {
            return false;
        }
        if (iZza > iZza2) {
            return true;
        }
        if (!zzurVar2.zzb()) {
            int i3 = zzlxVar.zzd.zze;
            return i3 == -1 || i3 > this.zze.zzb;
        }
        zzur zzurVar3 = zzlxVar.zzd;
        int i4 = zzurVar3.zzb;
        int i5 = zzurVar3.zzc;
        zzur zzurVar4 = this.zze;
        int i6 = zzurVar4.zzb;
        if (i4 <= i6) {
            return i4 == i6 && i5 > zzurVar4.zzc;
        }
        return true;
    }

    public final boolean zzl(zzbv zzbvVar, zzbv zzbvVar2) {
        int i3 = this.zzc;
        if (i3 < zzbvVar.zzc()) {
            zzbvVar.zze(i3, this.zza.zzc, 0L);
            int i4 = this.zza.zzc.zzn;
            while (true) {
                if (i4 > this.zza.zzc.zzo) {
                    i3 = -1;
                    break;
                }
                int iZza = zzbvVar2.zza(zzbvVar.zzf(i4));
                if (iZza != -1) {
                    i3 = zzbvVar2.zzd(iZza, this.zza.zzd, false).zzc;
                    break;
                }
                i4++;
            }
        } else if (i3 >= zzbvVar2.zzc()) {
            i3 = -1;
            break;
        }
        this.zzc = i3;
        if (i3 == -1) {
            return false;
        }
        zzur zzurVar = this.zze;
        return zzurVar == null || zzbvVar2.zza(zzurVar.zza) != -1;
    }
}
