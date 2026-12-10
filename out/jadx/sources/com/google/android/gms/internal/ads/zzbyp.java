package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.common.util.Clock;

/* JADX INFO: loaded from: classes6.dex */
final class zzbyp extends zzbyw {
    private final Clock zzb;
    private final zzhgg zzc;
    private final zzhgg zzd;
    private final zzhgg zze;
    private final zzhgg zzf;
    private final zzhgg zzg;
    private final zzhgg zzh;
    private final zzhgg zzi;
    private final zzhgg zzj;

    /* synthetic */ zzbyp(Context context, Clock clock, com.google.android.gms.ads.internal.util.zzg zzgVar, zzbyv zzbyvVar, zzbyq zzbyqVar) {
        this.zzb = clock;
        zzhfx zzhfxVarZza = zzhfy.zza(context);
        this.zzc = zzhfxVarZza;
        zzhfx zzhfxVarZza2 = zzhfy.zza(zzgVar);
        this.zzd = zzhfxVarZza2;
        this.zze = zzhfw.zzc(new zzbyj(zzhfxVarZza, zzhfxVarZza2));
        zzhfx zzhfxVarZza3 = zzhfy.zza(clock);
        this.zzf = zzhfxVarZza3;
        zzhfx zzhfxVarZza4 = zzhfy.zza(zzbyvVar);
        this.zzg = zzhfxVarZza4;
        zzhgg zzhggVarZzc = zzhfw.zzc(new zzbyl(zzhfxVarZza3, zzhfxVarZza2, zzhfxVarZza4));
        this.zzh = zzhggVarZzc;
        zzbyn zzbynVar = new zzbyn(zzhfxVarZza3, zzhggVarZzc);
        this.zzi = zzbynVar;
        this.zzj = zzhfw.zzc(new zzbzb(zzhfxVarZza, zzbynVar));
    }

    @Override // com.google.android.gms.internal.ads.zzbyw
    final zzbyi zza() {
        return (zzbyi) this.zze.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzbyw
    final zzbym zzb() {
        return new zzbym(this.zzb, (zzbyk) this.zzh.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzbyw
    final zzbza zzc() {
        return (zzbza) this.zzj.zzb();
    }
}
