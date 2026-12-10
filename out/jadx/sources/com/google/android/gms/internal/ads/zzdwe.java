package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.LoadAdError;

/* JADX INFO: loaded from: classes6.dex */
final class zzdwe extends AdListener {
    final /* synthetic */ String zza;
    final /* synthetic */ zzdwh zzb;

    zzdwe(zzdwh zzdwhVar, String str) {
        this.zza = str;
        this.zzb = zzdwhVar;
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        this.zzb.zzm(zzdwh.zzl(loadAdError), this.zza);
    }
}
