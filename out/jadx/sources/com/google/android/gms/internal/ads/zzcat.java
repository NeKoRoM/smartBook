package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes13.dex */
final class zzcat implements zzgee {
    final /* synthetic */ zzcav zza;

    zzcat(zzcav zzcavVar) {
        this.zza = zzcavVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgee
    public final void zza(Throwable th) {
        this.zza.zzb.set(-1);
    }

    @Override // com.google.android.gms.internal.ads.zzgee
    public final void zzb(@Nullable Object obj) {
        this.zza.zzb.set(1);
    }
}
