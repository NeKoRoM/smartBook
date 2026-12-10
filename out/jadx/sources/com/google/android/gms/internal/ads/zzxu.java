package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes7.dex */
final class zzxu extends zzxw implements Comparable {
    private final int zze;
    private final boolean zzf;
    private final boolean zzg;
    private final boolean zzh;
    private final int zzi;
    private final int zzj;
    private final int zzk;
    private final int zzl;
    private final boolean zzm;

    /* JADX WARN: Multi-variable type inference failed */
    public zzxu(int i3, zzbw zzbwVar, int i4, zzxp zzxpVar, int i5, @Nullable String str) {
        int iZzc;
        super(i3, zzbwVar, i4);
        int i6 = 0;
        this.zzf = zzlo.zza(i5, false);
        int i7 = this.zzd.zze;
        int i8 = zzxpVar.zzv;
        this.zzg = 1 == (i7 & 1);
        this.zzh = (i7 & 2) != 0;
        zzfzo zzfzoVarZzo = zzxpVar.zzt.isEmpty() ? zzfzo.zzo("") : zzxpVar.zzt;
        int i9 = 0;
        while (true) {
            if (i9 >= zzfzoVarZzo.size()) {
                i9 = Integer.MAX_VALUE;
                iZzc = 0;
                break;
            } else {
                iZzc = zzyb.zzc(this.zzd, (String) zzfzoVarZzo.get(i9), false);
                if (iZzc > 0) {
                    break;
                } else {
                    i9++;
                }
            }
        }
        this.zzi = i9;
        this.zzj = iZzc;
        int iZzb = zzyb.zzb(this.zzd.zzf, zzxpVar.zzu);
        this.zzk = iZzb;
        this.zzm = (this.zzd.zzf & 1088) != 0;
        int iZzc2 = zzyb.zzc(this.zzd, str, zzyb.zzh(str) == null);
        this.zzl = iZzc2;
        boolean z2 = iZzc > 0 || (zzxpVar.zzt.isEmpty() && iZzb > 0) || this.zzg || (this.zzh && iZzc2 > 0);
        if (zzlo.zza(i5, zzxpVar.zzN) && z2) {
            i6 = 1;
        }
        this.zze = i6;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final int compareTo(zzxu zzxuVar) {
        zzfzd zzfzdVarZzb = zzfzd.zzj().zzd(this.zzf, zzxuVar.zzf).zzc(Integer.valueOf(this.zzi), Integer.valueOf(zzxuVar.zzi), zzgaz.zzc().zza()).zzb(this.zzj, zzxuVar.zzj).zzb(this.zzk, zzxuVar.zzk).zzd(this.zzg, zzxuVar.zzg).zzc(Boolean.valueOf(this.zzh), Boolean.valueOf(zzxuVar.zzh), this.zzj == 0 ? zzgaz.zzc() : zzgaz.zzc().zza()).zzb(this.zzl, zzxuVar.zzl);
        if (this.zzk == 0) {
            zzfzdVarZzb = zzfzdVarZzb.zze(this.zzm, zzxuVar.zzm);
        }
        return zzfzdVarZzb.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzxw
    public final int zzb() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzxw
    public final /* bridge */ /* synthetic */ boolean zzc(zzxw zzxwVar) {
        return false;
    }
}
