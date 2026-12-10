package com.applovin.mediation.ads;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.impl.mediation.ads.AbstractC4640a;
import com.applovin.impl.mediation.ads.MaxFullscreenAdImpl;
import com.applovin.impl.sdk.C5018j;
import com.applovin.mediation.MaxAdExpirationListener;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRequestListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdReviewListener;
import com.applovin.sdk.AppLovinSdk;

/* JADX INFO: loaded from: classes12.dex */
public class MaxAppOpenAd {

    /* JADX INFO: renamed from: a */
    private final MaxFullscreenAdImpl f60979a;

    public MaxAppOpenAd(@NonNull String str, @NonNull Context context) {
        this(str, AppLovinSdk.getInstance(context), context);
    }

    public MaxAppOpenAd(@NonNull String str, @NonNull AppLovinSdk appLovinSdk) {
        this(str, appLovinSdk, C5018j.m51984m());
    }

    private MaxAppOpenAd(String str, AppLovinSdk appLovinSdk, Context context) {
        AbstractC4640a.logApiCall("MaxAppOpenAd", "MaxAppOpenAd(adUnitId=" + str + ", sdk=" + appLovinSdk + ", context=" + context + ")");
        this.f60979a = new MaxFullscreenAdImpl(str.trim(), MaxAdFormat.APP_OPEN, null, "MaxAppOpenAd", appLovinSdk.m54599a(), context);
    }

    public void destroy() {
        this.f60979a.logApiCall("destroy()");
        this.f60979a.destroy();
    }

    @NonNull
    public String getAdUnitId() {
        return this.f60979a.getAdUnitId();
    }

    public boolean isReady() {
        boolean zIsReady = this.f60979a.isReady();
        this.f60979a.logApiCall("isReady() " + zIsReady + " for ad unit id " + this.f60979a.getAdUnitId());
        return zIsReady;
    }

    public void loadAd() {
    }

    public void setAdReviewListener(MaxAdReviewListener maxAdReviewListener) {
        this.f60979a.logApiCall("setAdReviewListener(listener=" + maxAdReviewListener + ")");
        this.f60979a.setAdReviewListener(maxAdReviewListener);
    }

    public void setExpirationListener(MaxAdExpirationListener maxAdExpirationListener) {
        this.f60979a.logApiCall("setExpirationListener(listener=" + maxAdExpirationListener + ")");
        this.f60979a.setExpirationListener(maxAdExpirationListener);
    }

    public void setExtraParameter(@NonNull String str, @Nullable String str2) {
        this.f60979a.logApiCall("setExtraParameter(key=" + str + ", value=" + str2 + ")");
        this.f60979a.setExtraParameter(str, str2);
    }

    public void setListener(@Nullable MaxAdListener maxAdListener) {
        this.f60979a.logApiCall("setListener(listener=" + maxAdListener + ")");
        this.f60979a.setListener(maxAdListener);
    }

    public void setLocalExtraParameter(@NonNull String str, @Nullable Object obj) {
        this.f60979a.logApiCall("setLocalExtraParameter(key=" + str + ", value=" + obj + ")");
        this.f60979a.setLocalExtraParameter(str, obj);
    }

    public void setRequestListener(MaxAdRequestListener maxAdRequestListener) {
        this.f60979a.logApiCall("setRequestListener(listener=" + maxAdRequestListener + ")");
        this.f60979a.setRequestListener(maxAdRequestListener);
    }

    public void setRevenueListener(@Nullable MaxAdRevenueListener maxAdRevenueListener) {
        this.f60979a.logApiCall("setRevenueListener(listener=" + maxAdRevenueListener + ")");
        this.f60979a.setRevenueListener(maxAdRevenueListener);
    }

    public void showAd() {
    }

    public void showAd(@Nullable String str) {
    }

    public void showAd(@Nullable String str, @Nullable String str2) {
    }

    @NonNull
    public String toString() {
        return "" + this.f60979a;
    }
}
