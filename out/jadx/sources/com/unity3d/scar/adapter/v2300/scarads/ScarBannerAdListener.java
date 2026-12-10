package com.unity3d.scar.adapter.v2300.scarads;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.LoadAdError;
import com.unity3d.scar.adapter.common.IScarBannerAdListenerWrapper;

/* JADX INFO: loaded from: classes5.dex */
public class ScarBannerAdListener extends ScarAdListener {

    /* JADX INFO: renamed from: b */
    private final IScarBannerAdListenerWrapper f131471b;

    /* JADX INFO: renamed from: c */
    private final ScarBannerAd f131472c;

    /* JADX INFO: renamed from: d */
    private final AdListener f131473d = new AdListener() { // from class: com.unity3d.scar.adapter.v2300.scarads.ScarBannerAdListener.1
        @Override // com.google.android.gms.ads.AdListener, com.google.android.gms.ads.internal.client.zza
        public void onAdClicked() {
            super.onAdClicked();
            ScarBannerAdListener.this.f131471b.onAdClicked();
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdClosed() {
            super.onAdClosed();
            ScarBannerAdListener.this.f131471b.onAdClosed();
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdFailedToLoad(LoadAdError loadAdError) {
            super.onAdFailedToLoad(loadAdError);
            ScarBannerAdListener.this.f131472c.m119836d();
            ScarBannerAdListener.this.f131471b.onAdFailedToLoad(loadAdError.getCode(), loadAdError.getMessage());
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdImpression() {
            super.onAdImpression();
            ScarBannerAdListener.this.f131471b.onAdImpression();
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdLoaded() {
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdOpened() {
            super.onAdOpened();
            ScarBannerAdListener.this.f131471b.onAdOpened();
        }
    };

    public ScarBannerAdListener(IScarBannerAdListenerWrapper iScarBannerAdListenerWrapper, ScarBannerAd scarBannerAd) {
        this.f131471b = iScarBannerAdListenerWrapper;
        this.f131472c = scarBannerAd;
    }

    /* JADX INFO: renamed from: d */
    public AdListener m119839d() {
        return this.f131473d;
    }
}
