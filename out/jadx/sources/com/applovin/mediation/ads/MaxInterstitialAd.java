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
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRequestListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdReviewListener;
import com.applovin.sdk.AppLovinSdk;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes14.dex */
public class MaxInterstitialAd implements MaxFullscreenAdImpl.InterfaceC4633b {

    /* JADX INFO: renamed from: b */
    private static WeakReference f60980b = new WeakReference(null);

    /* JADX INFO: renamed from: a */
    private final MaxFullscreenAdImpl f60981a;

    public MaxInterstitialAd(String str, Context context) {
        this(str, AppLovinSdk.getInstance(context), context);
    }

    public MaxInterstitialAd(String str, AppLovinSdk appLovinSdk, Context context) {
        AbstractC4640a.logApiCall("MaxInterstitialAd", "MaxInterstitialAd(adUnitId=" + str + ", sdk=" + appLovinSdk + ", context=" + context + ")");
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
            f60980b = new WeakReference((Activity) context);
        }
        this.f60981a = new MaxFullscreenAdImpl(str.trim(), MaxAdFormat.INTERSTITIAL, this, "MaxInterstitialAd", appLovinSdk.m54599a(), context);
    }

    public void destroy() {
        this.f60981a.logApiCall("destroy()");
        this.f60981a.destroy();
    }

    @Override // com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.InterfaceC4633b
    public Activity getActivity() {
        this.f60981a.logApiCall("getActivity()");
        return (Activity) f60980b.get();
    }

    public String getAdUnitId() {
        return this.f60981a.getAdUnitId();
    }

    public boolean isReady() {
        boolean zIsReady = this.f60981a.isReady();
        this.f60981a.logApiCall("isReady() " + zIsReady + " for ad unit id " + this.f60981a.getAdUnitId());
        return zIsReady;
    }

    public void loadAd() {
    }

    public void setAdReviewListener(MaxAdReviewListener maxAdReviewListener) {
        this.f60981a.logApiCall("setAdReviewListener(listener=" + maxAdReviewListener + ")");
        this.f60981a.setAdReviewListener(maxAdReviewListener);
    }

    public void setExpirationListener(@Nullable MaxAdExpirationListener maxAdExpirationListener) {
        this.f60981a.logApiCall("setExpirationListener(listener=" + maxAdExpirationListener + ")");
        this.f60981a.setExpirationListener(maxAdExpirationListener);
    }

    public void setExtraParameter(String str, String str2) {
        this.f60981a.logApiCall("setExtraParameter(key=" + str + ", value=" + str2 + ")");
        this.f60981a.setExtraParameter(str, str2);
    }

    public void setListener(MaxAdListener maxAdListener) {
        this.f60981a.logApiCall("setListener(listener=" + maxAdListener + ")");
        this.f60981a.setListener(maxAdListener);
    }

    public void setLocalExtraParameter(String str, Object obj) {
        this.f60981a.logApiCall("setLocalExtraParameter(key=" + str + ", value=" + obj + ")");
        this.f60981a.setLocalExtraParameter(str, obj);
    }

    public void setRequestListener(MaxAdRequestListener maxAdRequestListener) {
        this.f60981a.logApiCall("setRequestListener(listener=" + maxAdRequestListener + ")");
        this.f60981a.setRequestListener(maxAdRequestListener);
    }

    public void setRevenueListener(MaxAdRevenueListener maxAdRevenueListener) {
        this.f60981a.logApiCall("setRevenueListener(listener=" + maxAdRevenueListener + ")");
        this.f60981a.setRevenueListener(maxAdRevenueListener);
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
        return "" + this.f60981a;
    }
}
