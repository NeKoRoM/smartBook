package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes11.dex */
public final class zzery implements zzhfx {
    private final zzhgp zza;

    public zzery(zzhgp zzhgpVar, zzhgp zzhgpVar2) {
        this.zza = zzhgpVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzhgp, com.google.android.gms.internal.ads.zzhgo
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzfzt zzfztVarZzn;
        zzeqr zzeqrVarZza = zzeqt.zza();
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.zza.zzb();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzef)).booleanValue()) {
            zzfztVarZzn = zzfzt.zzo(new zzeun(zzeqrVarZza, ((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzeg)).intValue(), scheduledExecutorService));
        } else {
            zzfztVarZzn = zzfzt.zzn();
        }
        zzhgf.zzb(zzfztVarZzn);
        return zzfztVarZzn;
    }
}
