package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes9.dex */
public final class zzegn implements zzhfx {
    private final zzhgp zza;
    private final zzhgp zzb;

    public zzegn(zzhgp zzhgpVar, zzhgp zzhgpVar2) {
        this.zza = zzhgpVar;
        this.zzb = zzhgpVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzhgp, com.google.android.gms.internal.ads.zzhgo
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzegm zzb() {
        return new zzegm((Context) this.zza.zzb(), (zzcqh) this.zzb.zzb());
    }
}
