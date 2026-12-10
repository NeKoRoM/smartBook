package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public final class zzdrm implements zzhfx {
    private final zzhgp zza;
    private final zzhgp zzb;
    private final zzhgp zzc;

    public zzdrm(zzhgp zzhgpVar, zzhgp zzhgpVar2, zzhgp zzhgpVar3, zzhgp zzhgpVar4) {
        this.zza = zzhgpVar;
        this.zzb = zzhgpVar2;
        this.zzc = zzhgpVar4;
    }

    @Override // com.google.android.gms.internal.ads.zzhgp, com.google.android.gms.internal.ads.zzhgo
    public final /* bridge */ /* synthetic */ Object zzb() {
        Set setEmptySet;
        final String str = (String) this.zza.zzb();
        Context contextZza = ((zzchq) this.zzb).zza();
        zzges zzgesVarZzc = zzfin.zzc();
        Map mapZzb = ((zzhgb) this.zzc).zzb();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzeV)).booleanValue()) {
            zzbbl zzbblVar = new zzbbl(new zzbbr(contextZza));
            zzbblVar.zzb(new zzbbk() { // from class: com.google.android.gms.internal.ads.zzdrn
                @Override // com.google.android.gms.internal.ads.zzbbk
                public final void zza(zzbbs.zzt.zza zzaVar) {
                    zzaVar.zzO(str);
                }
            });
            setEmptySet = Collections.singleton(new zzded(new zzdrp(zzbblVar, mapZzb), zzgesVarZzc));
        } else {
            setEmptySet = Collections.emptySet();
        }
        zzhgf.zzb(setEmptySet);
        return setEmptySet;
    }
}
