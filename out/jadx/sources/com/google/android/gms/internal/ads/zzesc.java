package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes7.dex */
public final class zzesc implements zzhfx {
    private final zzhgp zza;
    private final zzhgp zzb;

    public zzesc(zzhgp zzhgpVar, zzhgp zzhgpVar2) {
        this.zza = zzhgpVar;
        this.zzb = zzhgpVar2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0030  */
    @Override // com.google.android.gms.internal.ads.zzhgp, com.google.android.gms.internal.ads.zzhgo
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzfzt zzfztVarZzn;
        zzesz zzeszVarZzb = ((zzetb) this.zza).zzb();
        Context contextZza = ((zzchq) this.zzb).zza();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzkZ)).booleanValue()) {
            com.google.android.gms.ads.internal.zzv.zzq();
            if (com.google.android.gms.ads.internal.util.zzs.zzB(contextZza)) {
                zzfztVarZzn = zzfzt.zzo(zzeszVarZzb);
            } else {
                zzfztVarZzn = zzfzt.zzn();
            }
        } else {
            zzfztVarZzn = zzfzt.zzn();
        }
        zzhgf.zzb(zzfztVarZzn);
        return zzfztVarZzn;
    }
}
