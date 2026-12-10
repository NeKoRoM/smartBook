package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
final class zzcau implements zzgee {
    final /* synthetic */ zzcas zza;
    final /* synthetic */ zzcaq zzb;

    zzcau(zzcav zzcavVar, zzcas zzcasVar, zzcaq zzcaqVar) {
        this.zza = zzcasVar;
        this.zzb = zzcaqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgee
    public final void zza(Throwable th) {
        this.zzb.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzgee
    public final void zzb(@Nullable Object obj) {
        this.zza.zza(obj);
    }
}
