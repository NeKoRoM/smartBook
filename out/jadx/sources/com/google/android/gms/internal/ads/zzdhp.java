package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes5.dex */
public final class zzdhp implements zzhfx {
    private final zzhgp zza;
    private final zzhgp zzb;
    private final zzhgp zzc;
    private final zzhgp zzd;
    private final zzhgp zze;
    private final zzhgp zzf;

    public zzdhp(zzhgp zzhgpVar, zzhgp zzhgpVar2, zzhgp zzhgpVar3, zzhgp zzhgpVar4, zzhgp zzhgpVar5, zzhgp zzhgpVar6) {
        this.zza = zzhgpVar;
        this.zzb = zzhgpVar2;
        this.zzc = zzhgpVar3;
        this.zzd = zzhgpVar4;
        this.zze = zzhgpVar5;
        this.zzf = zzhgpVar6;
    }

    @Override // com.google.android.gms.internal.ads.zzhgp, com.google.android.gms.internal.ads.zzhgo
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzchk zzchkVar = (zzchk) this.zza.zzb();
        zzcvu zzcvuVarZza = ((zzcwe) this.zzb).zza();
        zzdcf zzdcfVarZza = ((zzdcz) this.zzc).zza();
        zzdhe zzdheVarZza = ((zzdhg) this.zzd).zza();
        zzcze zzczeVarZzb = ((zzcpc) this.zze).zzb();
        zzeiv zzeivVar = (zzeiv) this.zzf.zzb();
        zzcqg zzcqgVarZze = zzchkVar.zze();
        zzcqgVarZze.zzi(zzcvuVarZza.zzj());
        zzcqgVarZze.zzf(zzdcfVarZza);
        zzcqgVarZze.zzd(zzdheVarZza);
        zzcqgVarZze.zze(new zzelb(null));
        zzcqgVarZze.zzg(new zzcri(zzczeVarZzb, null));
        zzcqgVarZze.zzc(new zzcpa(null));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzdJ)).booleanValue()) {
            zzcqgVarZze.zzj(zzeje.zzb(zzeivVar));
        }
        zzcrt zzcrtVarZzc = zzcqgVarZze.zzh().zzc();
        zzhgf.zzb(zzcrtVarZzc);
        return zzcrtVarZzc;
    }
}
