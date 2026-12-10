package com.google.android.gms.internal.ads;

import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes3.dex */
final class zzfcc implements zzfwh {
    final /* synthetic */ zzfcg zza;

    zzfcc(zzfcg zzfcgVar) {
        this.zza = zzfcgVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfwh
    @NullableDecl
    public final /* bridge */ /* synthetic */ Object apply(@NullableDecl Object obj) {
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", (zzdyw) obj);
        com.google.android.gms.ads.internal.util.zze.zza("Failed to get a cache key, reverting to legacy flow.");
        zzfcg zzfcgVar = this.zza;
        zzfcgVar.zzd = new zzfce(null, zzfcgVar.zze(), null);
        return this.zza.zzd;
    }
}
