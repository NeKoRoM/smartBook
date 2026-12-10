package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes11.dex */
public final class zzdhk implements zzhfx {
    private final zzhgp zza;

    public zzdhk(zzhgp zzhgpVar) {
        this.zza = zzhgpVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhgp, com.google.android.gms.internal.ads.zzhgo
    public final /* bridge */ /* synthetic */ Object zzb() {
        Set setSingleton = ((zzdhh) this.zza).zza().zze() != null ? Collections.singleton("banner") : Collections.emptySet();
        zzhgf.zzb(setSingleton);
        return setSingleton;
    }
}
