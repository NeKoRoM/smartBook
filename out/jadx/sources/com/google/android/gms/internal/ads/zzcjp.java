package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
final class zzcjp implements zzdtw {
    private final Context zza;
    private final zzbkq zzb;
    private final zzciy zzc;
    private final zzcjp zzd = this;
    private final zzhgg zze;
    private final zzhgg zzf;
    private final zzhgg zzg;
    private final zzhgg zzh;

    /* synthetic */ zzcjp(zzciy zzciyVar, Context context, zzbkq zzbkqVar, zzckd zzckdVar) {
        this.zzc = zzciyVar;
        this.zza = context;
        this.zzb = zzbkqVar;
        zzhfx zzhfxVarZza = zzhfy.zza(this);
        this.zze = zzhfxVarZza;
        zzhfx zzhfxVarZza2 = zzhfy.zza(zzbkqVar);
        this.zzf = zzhfxVarZza2;
        zzdts zzdtsVar = new zzdts(zzhfxVarZza2);
        this.zzg = zzdtsVar;
        this.zzh = zzhfw.zzc(new zzdtu(zzhfxVarZza, zzdtsVar));
    }

    @Override // com.google.android.gms.internal.ads.zzdtw
    public final zzdtn zzb() {
        return new zzcjm(this.zzc, this.zzd, null);
    }

    @Override // com.google.android.gms.internal.ads.zzdtw
    public final zzdtt zzd() {
        return (zzdtt) this.zzh.zzb();
    }
}
