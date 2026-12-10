package com.applovin.mediation.nativeAds;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.applovin.impl.mediation.ads.AbstractC4640a;
import com.applovin.impl.mediation.ads.MaxNativeAdLoaderImpl;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdReviewListener;
import com.applovin.sdk.AppLovinSdk;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class MaxNativeAdLoader {

    /* JADX INFO: renamed from: a */
    private final MaxNativeAdLoaderImpl f61006a;

    public MaxNativeAdLoader(String str, Context context) {
        this(str, AppLovinSdk.getInstance(context), context);
    }

    public MaxNativeAdLoader(String str, AppLovinSdk appLovinSdk, Context context) {
        AbstractC4640a.logApiCall("MaxNativeAdLoader", "MaxNativeAdLoader(adUnitId=" + str + ", sdk=" + appLovinSdk + ")");
        if (str == null) {
            throw new IllegalArgumentException("No ad unit ID specified");
        }
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Empty ad unit ID specified");
        }
        if (appLovinSdk == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        if (context == null) {
            throw new IllegalArgumentException("No context specified");
        }
        this.f61006a = new MaxNativeAdLoaderImpl(str, appLovinSdk.m54599a());
    }

    /* JADX INFO: renamed from: a */
    public void m54575a(List<View> list, ViewGroup viewGroup, MaxAd maxAd) {
        this.f61006a.logApiCall("a()");
        this.f61006a.registerClickableViews(list, viewGroup, maxAd);
    }

    /* JADX INFO: renamed from: b */
    public void m54576b(MaxAd maxAd) {
        this.f61006a.logApiCall("b()");
        this.f61006a.handleNativeAdViewRendered(maxAd);
    }

    public void destroy() {
        this.f61006a.logApiCall("destroy()");
        this.f61006a.destroy();
    }

    public void destroy(MaxAd maxAd) {
        this.f61006a.logApiCall("destroy(nativeAd=" + maxAd + ")");
        this.f61006a.destroy(maxAd);
    }

    public String getAdUnitId() {
        return this.f61006a.getAdUnitId();
    }

    public String getPlacement() {
        this.f61006a.logApiCall("getPlacement()");
        return this.f61006a.getPlacement();
    }

    public void loadAd() {
    }

    public void loadAd(MaxNativeAdView maxNativeAdView) {
    }

    public boolean render(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
        this.f61006a.logApiCall("render(adView=" + maxNativeAdView + ", ad=" + maxAd + ")");
        return this.f61006a.render(maxNativeAdView, maxAd);
    }

    public void setAdReviewListener(MaxAdReviewListener maxAdReviewListener) {
        this.f61006a.logApiCall("setAdReviewListener(listener=" + maxAdReviewListener + ")");
        this.f61006a.setAdReviewListener(maxAdReviewListener);
    }

    public void setCustomData(String str) {
        this.f61006a.logApiCall("setCustomData(value=" + str + ")");
        this.f61006a.setCustomData(str);
    }

    public void setExtraParameter(String str, String str2) {
        this.f61006a.logApiCall("setExtraParameter(key=" + str + ", value=" + str2 + ")");
        this.f61006a.setExtraParameter(str, str2);
    }

    public void setLocalExtraParameter(String str, Object obj) {
        this.f61006a.logApiCall("setLocalExtraParameter(key=" + str + ", value=" + obj + ")");
        this.f61006a.setLocalExtraParameter(str, obj);
    }

    public void setNativeAdListener(MaxNativeAdListener maxNativeAdListener) {
        this.f61006a.logApiCall("setNativeAdListener(listener=" + maxNativeAdListener + ")");
        this.f61006a.setNativeAdListener(maxNativeAdListener);
    }

    public void setPlacement(String str) {
        this.f61006a.logApiCall("setPlacement(placement=" + str + ")");
        this.f61006a.setPlacement(str);
    }

    public void setRevenueListener(MaxAdRevenueListener maxAdRevenueListener) {
        this.f61006a.logApiCall("setRevenueListener(listener=" + maxAdRevenueListener + ")");
        this.f61006a.setRevenueListener(maxAdRevenueListener);
    }
}
