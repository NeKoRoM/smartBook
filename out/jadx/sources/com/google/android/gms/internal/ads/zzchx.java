package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
public final class zzchx implements zzhfx {
    private final zzhgp zza;

    public zzchx(zzhgp zzhgpVar, zzhgp zzhgpVar2) {
        this.zza = zzhgpVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhgp, com.google.android.gms.internal.ads.zzhgo
    public final /* bridge */ /* synthetic */ Object zzb() {
        Set setSingleton = ((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzbJ)).booleanValue() ? Collections.singleton(new zzded((zzdur) this.zza.zzb(), zzfin.zzc())) : Collections.emptySet();
        zzhgf.zzb(setSingleton);
        return setSingleton;
    }
}
