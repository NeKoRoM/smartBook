package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class zzfcn implements zzhfx {
    private final zzhgp zza;
    private final zzhgp zzb;
    private final zzhgp zzc;

    public zzfcn(zzhgp zzhgpVar, zzhgp zzhgpVar2, zzhgp zzhgpVar3) {
        this.zza = zzhgpVar;
        this.zzb = zzhgpVar2;
        this.zzc = zzhgpVar3;
    }

    @Override // com.google.android.gms.internal.ads.zzhgp, com.google.android.gms.internal.ads.zzhgo
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzfck zzb() {
        Context context = (Context) this.zza.zzb();
        zzfgy zzfgyVar = (zzfgy) this.zzb.zzb();
        zzfhq zzfhqVar = (zzfhq) this.zzc.zzb();
        zzbzt zzbztVarZzg = ((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzgh)).booleanValue() ? com.google.android.gms.ads.internal.zzv.zzp().zzi().zzg() : com.google.android.gms.ads.internal.zzv.zzp().zzi().zzh();
        boolean z2 = false;
        if (zzbztVarZzg != null && zzbztVarZzg.zzh()) {
            z2 = true;
        }
        if (((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzgj)).intValue() > 0) {
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzgg)).booleanValue() || z2) {
                zzfhp zzfhpVarZza = zzfhqVar.zza(zzfhg.Rewarded, context, zzfgyVar, new zzfbo(new zzfbl()));
                zzfca zzfcaVar = new zzfca(new zzfbz());
                zzfhc zzfhcVar = zzfhpVarZza.zza;
                zzges zzgesVar = zzcaj.zza;
                return new zzfbq(zzfcaVar, new zzfbw(zzfhcVar, zzgesVar), zzfhpVarZza.zzb, zzfhpVarZza.zza.zza().zzf, zzgesVar);
            }
        }
        return new zzfbz();
    }
}
