package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
final class zzld implements zzku {
    public final zzum zza;
    public int zzd;
    public boolean zze;
    public final List zzc = new ArrayList();
    public final Object zzb = new Object();

    public zzld(zzut zzutVar, boolean z2) {
        this.zza = new zzum(zzutVar, z2);
    }

    @Override // com.google.android.gms.internal.ads.zzku
    public final zzbv zza() {
        return this.zza.zzC();
    }

    @Override // com.google.android.gms.internal.ads.zzku
    public final Object zzb() {
        return this.zzb;
    }

    public final void zzc(int i3) {
        this.zzd = i3;
        this.zze = false;
        this.zzc.clear();
    }
}
