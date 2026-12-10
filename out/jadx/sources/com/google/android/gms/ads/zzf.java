package com.google.android.gms.ads;

import com.google.android.gms.internal.ads.zzbuj;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class zzf implements Runnable {
    public final /* synthetic */ BaseAdView zza;
    public final /* synthetic */ AdRequest zzb;

    public /* synthetic */ zzf(BaseAdView baseAdView, AdRequest adRequest) {
        this.zza = baseAdView;
        this.zzb = adRequest;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BaseAdView baseAdView = this.zza;
        try {
            baseAdView.zza.zzm(this.zzb.zza);
        } catch (IllegalStateException e3) {
            zzbuj.zza(baseAdView.getContext()).zzh(e3, "BaseAdView.loadAd");
        }
    }
}
