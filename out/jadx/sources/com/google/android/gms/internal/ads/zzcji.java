package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
final class zzcji implements zzfbi {
    private final Context zza;
    private final com.google.android.gms.ads.internal.client.zzs zzb;
    private final String zzc;
    private final zzciy zzd;
    private final zzhgg zze;
    private final zzhgg zzf;
    private final zzhgg zzg;
    private final zzhgg zzh;
    private final zzhgg zzi;
    private final zzhgg zzj;

    /* synthetic */ zzcji(zzciy zzciyVar, Context context, String str, com.google.android.gms.ads.internal.client.zzs zzsVar, zzckd zzckdVar) {
        this.zzd = zzciyVar;
        this.zza = context;
        this.zzb = zzsVar;
        this.zzc = str;
        zzhfx zzhfxVarZza = zzhfy.zza(context);
        this.zze = zzhfxVarZza;
        zzhfx zzhfxVarZza2 = zzhfy.zza(zzsVar);
        this.zzf = zzhfxVarZza2;
        zzhgg zzhggVarZzc = zzhfw.zzc(new zzemt(zzciyVar.zzM));
        this.zzg = zzhggVarZzc;
        zzhgg zzhggVarZzc2 = zzhfw.zzc(zzemy.zza());
        this.zzh = zzhggVarZzc2;
        zzhgg zzhggVarZzc3 = zzhfw.zzc(zzdbm.zza());
        this.zzi = zzhggVarZzc3;
        this.zzj = zzhfw.zzc(new zzfbg(zzhfxVarZza, zzciyVar.zzc, zzhfxVarZza2, zzciyVar.zzS, zzhggVarZzc, zzhggVarZzc2, zzffq.zza(), zzhggVarZzc3));
    }

    @Override // com.google.android.gms.internal.ads.zzfbi
    public final zzely zza() {
        return new zzely(this.zza, this.zzb, this.zzc, (zzfbf) this.zzj.zzb(), (zzems) this.zzg.zzb(), zzcid.zzc(this.zzd.zza), (zzdsm) this.zzd.zzM.zzb());
    }
}
