package com.applovin.impl.adview;

import android.content.Context;
import com.applovin.adview.AppLovinIncentivizedInterstitial;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdRewardListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinSdk;

/* JADX INFO: loaded from: classes9.dex */
public class AppLovinRewardedInterstitialAd {

    /* JADX INFO: renamed from: a */
    private final AppLovinIncentivizedInterstitial f52912a;

    /* JADX INFO: renamed from: b */
    private AppLovinAdDisplayListener f52913b;

    /* JADX INFO: renamed from: c */
    private AppLovinAdClickListener f52914c;

    /* JADX INFO: renamed from: d */
    private AppLovinAdVideoPlaybackListener f52915d;

    public AppLovinRewardedInterstitialAd(AppLovinSdk appLovinSdk) {
        this.f52912a = new AppLovinIncentivizedInterstitial(appLovinSdk);
    }

    public void setAdClickListener(AppLovinAdClickListener appLovinAdClickListener) {
        this.f52914c = appLovinAdClickListener;
    }

    public void setAdDisplayListener(AppLovinAdDisplayListener appLovinAdDisplayListener) {
        this.f52913b = appLovinAdDisplayListener;
    }

    public void setAdVideoPlaybackListener(AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        this.f52915d = appLovinAdVideoPlaybackListener;
    }

    public void show(AppLovinAd appLovinAd, Context context, AppLovinAdRewardListener appLovinAdRewardListener) {
        this.f52912a.show(appLovinAd, context, appLovinAdRewardListener, this.f52915d, this.f52913b, this.f52914c);
    }

    public String toString() {
        return "AppLovinRewardedInterstitialAd{}";
    }
}
