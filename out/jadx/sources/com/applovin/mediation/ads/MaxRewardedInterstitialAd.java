package com.applovin.mediation.ads;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.p504lifecycle.Lifecycle;
import com.applovin.impl.mediation.ads.AbstractC4640a;
import com.applovin.impl.mediation.ads.MaxFullscreenAdImpl;
import com.applovin.mediation.MaxAdExpirationListener;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdRequestListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdReviewListener;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.sdk.AppLovinSdk;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes10.dex */
public class MaxRewardedInterstitialAd implements MaxFullscreenAdImpl.InterfaceC4633b {

    /* JADX INFO: renamed from: b */
    private static WeakReference f60986b = new WeakReference(null);

    /* JADX INFO: renamed from: a */
    private final MaxFullscreenAdImpl f60987a;

    public MaxRewardedInterstitialAd(String str, Context context) {
        this(str, AppLovinSdk.getInstance(context), context);
    }

    public MaxRewardedInterstitialAd(String str, AppLovinSdk appLovinSdk, Context context) {
        AbstractC4640a.logApiCall("MaxRewardedInterstitialAd", "MaxRewardedInterstitialAd(adUnitId=" + str + ", sdk=" + appLovinSdk + ", context=" + context + ")");
        if (str == null) {
            throw new IllegalArgumentException("No ad unit ID specified");
        }
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Empty ad unit ID specified");
        }
        if (context == null) {
            throw new IllegalArgumentException("No context specified");
        }
        if (appLovinSdk == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        if (context instanceof Activity) {
            f60986b = new WeakReference((Activity) context);
        }
        this.f60987a = new MaxFullscreenAdImpl(str, MaxAdFormat.REWARDED_INTERSTITIAL, this, "MaxRewardedInterstitialAd", appLovinSdk.m54599a(), context);
    }

    public void destroy() {
        this.f60987a.logApiCall("destroy()");
        this.f60987a.destroy();
    }

    @Override // com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.InterfaceC4633b
    public Activity getActivity() {
        this.f60987a.logApiCall("getActivity()");
        return (Activity) f60986b.get();
    }

    public boolean isReady() {
        boolean zIsReady = this.f60987a.isReady();
        this.f60987a.logApiCall("isReady() " + zIsReady + " for ad unit id " + this.f60987a.getAdUnitId());
        return zIsReady;
    }

    public void loadAd() {
    }

    public void setAdReviewListener(MaxAdReviewListener maxAdReviewListener) {
        this.f60987a.logApiCall("setAdReviewListener(listener=" + maxAdReviewListener + ")");
        this.f60987a.setAdReviewListener(maxAdReviewListener);
    }

    public void setExpirationListener(@Nullable MaxAdExpirationListener maxAdExpirationListener) {
        this.f60987a.logApiCall("setExpirationListener(listener=" + maxAdExpirationListener + ")");
        this.f60987a.setExpirationListener(maxAdExpirationListener);
    }

    public void setExtraParameter(String str, String str2) {
        this.f60987a.logApiCall("setExtraParameter(key=" + str + ", value=" + str2 + ")");
        this.f60987a.setExtraParameter(str, str2);
    }

    public void setListener(MaxRewardedAdListener maxRewardedAdListener) {
        this.f60987a.logApiCall("setListener(listener=" + maxRewardedAdListener + ")");
        this.f60987a.setListener(maxRewardedAdListener);
    }

    public void setLocalExtraParameter(String str, Object obj) {
        this.f60987a.logApiCall("setLocalExtraParameter(key=" + str + ", value=" + obj + ")");
        this.f60987a.setLocalExtraParameter(str, obj);
    }

    public void setRequestListener(MaxAdRequestListener maxAdRequestListener) {
        this.f60987a.logApiCall("setRequestListener(listener=" + maxAdRequestListener + ")");
        this.f60987a.setRequestListener(maxAdRequestListener);
    }

    public void setRevenueListener(MaxAdRevenueListener maxAdRevenueListener) {
        this.f60987a.logApiCall("setRevenueListener(listener=" + maxAdRevenueListener + ")");
        this.f60987a.setRevenueListener(maxAdRevenueListener);
    }

    @Deprecated
    public void showAd() {
    }

    public void showAd(Activity activity) {
    }

    @Deprecated
    public void showAd(ViewGroup viewGroup, Lifecycle lifecycle) {
    }

    public void showAd(ViewGroup viewGroup, Lifecycle lifecycle, Activity activity) {
    }

    @Deprecated
    public void showAd(String str) {
    }

    public void showAd(String str, Activity activity) {
    }

    @Deprecated
    public void showAd(String str, ViewGroup viewGroup, Lifecycle lifecycle) {
    }

    public void showAd(String str, ViewGroup viewGroup, Lifecycle lifecycle, Activity activity) {
    }

    @Deprecated
    public void showAd(String str, String str2) {
    }

    public void showAd(String str, String str2, Activity activity) {
    }

    @Deprecated
    public void showAd(String str, String str2, ViewGroup viewGroup, Lifecycle lifecycle) {
    }

    public void showAd(String str, String str2, ViewGroup viewGroup, Lifecycle lifecycle, Activity activity) {
    }

    public String toString() {
        return "" + this.f60987a;
    }
}
