package com.applovin.adview;

import android.content.Context;
import com.applovin.impl.C4944sb;
import com.applovin.sdk.AppLovinSdk;

/* JADX INFO: loaded from: classes12.dex */
public class AppLovinInterstitialAd {
    public static AppLovinInterstitialAdDialog create(AppLovinSdk appLovinSdk, Context context) {
        if (appLovinSdk == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        if (context != null) {
            return new C4944sb(appLovinSdk, context);
        }
        throw new IllegalArgumentException("No context specified");
    }

    public String toString() {
        return "AppLovinInterstitialAd{}";
    }
}
