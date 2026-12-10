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
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class MaxRewardedAd implements MaxFullscreenAdImpl.InterfaceC4633b {

    /* JADX INFO: renamed from: b */
    private static final Map f60982b = new HashMap();

    /* JADX INFO: renamed from: c */
    private static final Object f60983c = new Object();

    /* JADX INFO: renamed from: d */
    private static WeakReference f60984d = new WeakReference(null);

    /* JADX INFO: renamed from: a */
    private final MaxFullscreenAdImpl f60985a;

    private MaxRewardedAd(String str, AppLovinSdk appLovinSdk, Context context) {
        this.f60985a = new MaxFullscreenAdImpl(str.trim(), MaxAdFormat.REWARDED, this, "MaxRewardedAd", appLovinSdk.m54599a(), context);
    }

    public static MaxRewardedAd getInstance(String str, Context context) {
        return getInstance(str, AppLovinSdk.getInstance(context), context);
    }

    public static MaxRewardedAd getInstance(String str, AppLovinSdk appLovinSdk, Context context) {
        AbstractC4640a.logApiCall("MaxRewardedAd", "getInstance(adUnitId=" + str + ", sdk=" + appLovinSdk + ", context=" + context + ")");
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
            f60984d = new WeakReference((Activity) context);
        }
        synchronized (f60983c) {
            try {
                Map map = f60982b;
                MaxRewardedAd maxRewardedAd = (MaxRewardedAd) map.get(str);
                if (maxRewardedAd != null) {
                    return maxRewardedAd;
                }
                MaxRewardedAd maxRewardedAd2 = new MaxRewardedAd(str, appLovinSdk, context);
                map.put(str, maxRewardedAd2);
                return maxRewardedAd2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void destroy() {
        this.f60985a.logApiCall("destroy()");
        synchronized (f60983c) {
            f60982b.remove(this.f60985a.getAdUnitId());
        }
        this.f60985a.destroy();
    }

    @Override // com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.InterfaceC4633b
    public Activity getActivity() {
        this.f60985a.logApiCall("getActivity()");
        return (Activity) f60984d.get();
    }

    public String getAdUnitId() {
        return this.f60985a.getAdUnitId();
    }

    public boolean isReady() {
        boolean zIsReady = this.f60985a.isReady();
        this.f60985a.logApiCall("isReady() " + zIsReady + " for ad unit id " + this.f60985a.getAdUnitId());
        return zIsReady;
    }

    public void loadAd() {
    }

    public void setAdReviewListener(MaxAdReviewListener maxAdReviewListener) {
        this.f60985a.logApiCall("setAdReviewListener(listener=" + maxAdReviewListener + ")");
        this.f60985a.setAdReviewListener(maxAdReviewListener);
    }

    public void setExpirationListener(@Nullable MaxAdExpirationListener maxAdExpirationListener) {
        this.f60985a.logApiCall("setExpirationListener(listener=" + maxAdExpirationListener + ")");
        this.f60985a.setExpirationListener(maxAdExpirationListener);
    }

    public void setExtraParameter(String str, String str2) {
        this.f60985a.logApiCall("setExtraParameter(key=" + str + ", value=" + str2 + ")");
        this.f60985a.setExtraParameter(str, str2);
    }

    public void setListener(MaxRewardedAdListener maxRewardedAdListener) {
        this.f60985a.logApiCall("setListener(listener=" + maxRewardedAdListener + ")");
        this.f60985a.setListener(maxRewardedAdListener);
    }

    public void setLocalExtraParameter(String str, Object obj) {
        this.f60985a.logApiCall("setLocalExtraParameter(key=" + str + ", value=" + obj + ")");
        this.f60985a.setLocalExtraParameter(str, obj);
    }

    public void setRequestListener(MaxAdRequestListener maxAdRequestListener) {
        this.f60985a.logApiCall("setRequestListener(listener=" + maxAdRequestListener + ")");
        this.f60985a.setRequestListener(maxAdRequestListener);
    }

    public void setRevenueListener(MaxAdRevenueListener maxAdRevenueListener) {
        this.f60985a.logApiCall("setRevenueListener(listener=" + maxAdRevenueListener + ")");
        this.f60985a.setRevenueListener(maxAdRevenueListener);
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
        return "" + this.f60985a;
    }
}
