package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class zzhgk {
    private final List zza;
    private final List zzb;

    /* synthetic */ zzhgk(int i3, int i4, zzhgj zzhgjVar) {
        this.zza = zzhfu.zzc(i3);
        this.zzb = zzhfu.zzc(i4);
    }

    public final zzhgk zza(zzhgg zzhggVar) {
        this.zzb.add(zzhggVar);
        return this;
    }

    public final zzhgk zzb(zzhgg zzhggVar) {
        this.zza.add(zzhggVar);
        return this;
    }

    public final zzhgl zzc() {
        return new zzhgl(this.zza, this.zzb, null);
    }
}
