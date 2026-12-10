package com.json.mediationsdk;

import android.app.Activity;
import android.content.Context;
import com.json.C13672kq;
import com.json.mediationsdk.demandOnly.ISDemandOnlyBannerLayout;
import com.json.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener;
import com.json.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener;
import com.json.mediationsdk.impressionData.ImpressionDataListener;
import com.json.mediationsdk.logger.LogListener;
import com.json.mediationsdk.model.InterstitialPlacement;
import com.json.mediationsdk.model.Placement;
import com.json.mediationsdk.sdk.InitializationListener;
import com.json.mediationsdk.sdk.LevelPlayInterstitialListener;
import com.json.mediationsdk.sdk.LevelPlayRewardedVideoListener;
import com.json.mediationsdk.sdk.LevelPlayRewardedVideoManualListener;
import com.json.mediationsdk.sdk.SegmentListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public abstract class IronSource {

    /* JADX INFO: loaded from: classes5.dex */
    public enum AD_UNIT {
        REWARDED_VIDEO("rewardedVideo"),
        INTERSTITIAL("interstitial"),
        BANNER("banner"),
        NATIVE_AD(C13672kq.f100979i);


        /* JADX INFO: renamed from: a */
        private String f101357a;

        AD_UNIT(String str) {
            this.f101357a = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f101357a;
        }
    }

    public static void addImpressionDataListener(@NotNull ImpressionDataListener impressionDataListener) {
        C13784p.m96581m().mo96636b(impressionDataListener);
    }

    public static void clearRewardedVideoServerParameters() {
        C13784p.m96581m().mo96632b();
    }

    @Deprecated
    public static IronSourceBannerLayout createBanner(Activity activity, ISBannerSize iSBannerSize) {
        return C13784p.m96581m().m96630b(activity, iSBannerSize);
    }

    public static ISDemandOnlyBannerLayout createBannerForDemandOnly(Activity activity, ISBannerSize iSBannerSize) {
        return C13784p.m96581m().mo93880a(activity, iSBannerSize);
    }

    @Deprecated
    public static void destroyBanner(IronSourceBannerLayout ironSourceBannerLayout) {
        C13784p.m96581m().m96614a(ironSourceBannerLayout);
    }

    public static void destroyISDemandOnlyBanner(String str) {
        C13784p.m96581m().mo93883c(str);
    }

    public static String getAdvertiserId(Context context) {
        return C13784p.m96581m().mo96631b(context);
    }

    public static synchronized String getISDemandOnlyBiddingData(Context context) {
        return C13784p.m96581m().mo93878a(context);
    }

    public static InterstitialPlacement getInterstitialPlacementInfo(String str) {
        return C13784p.m96581m().mo96649g(str);
    }

    public static Placement getRewardedVideoPlacementInfo(String str) {
        return C13784p.m96581m().mo96653i(str);
    }

    public static void init(Context context, String str) {
        init(context, str, (AD_UNIT[]) null);
    }

    public static void init(Context context, String str, InitializationListener initializationListener) {
        init(context, str, initializationListener, null);
    }

    public static void init(Context context, String str, InitializationListener initializationListener, AD_UNIT... ad_unitArr) {
        C13784p.m96581m().m96610a(context, str, false, initializationListener, ad_unitArr);
    }

    public static void init(Context context, String str, AD_UNIT... ad_unitArr) {
        C13784p.m96581m().m96610a(context, str, false, (InitializationListener) null, ad_unitArr);
    }

    @Deprecated
    public static void initISDemandOnly(@NotNull Context context, String str, AD_UNIT... ad_unitArr) {
        C13784p.m96581m().mo93879a(context, str, ad_unitArr);
    }

    @Deprecated
    public static boolean isBannerPlacementCapped(String str) {
        return C13784p.m96581m().m96660q(str);
    }

    public static boolean isISDemandOnlyInterstitialReady(String str) {
        return C13784p.m96581m().mo93888f(str);
    }

    public static boolean isISDemandOnlyRewardedVideoAvailable(String str) {
        return C13784p.m96581m().mo93893j(str);
    }

    public static boolean isInterstitialPlacementCapped(String str) {
        return C13784p.m96581m().m96661r(str);
    }

    public static boolean isInterstitialReady() {
        return C13784p.m96581m().m96593F();
    }

    public static boolean isRewardedVideoAvailable() {
        return C13784p.m96581m().m96594K();
    }

    public static boolean isRewardedVideoPlacementCapped(String str) {
        return C13784p.m96581m().m96663s(str);
    }

    public static void launchTestSuite(@NotNull Context context) {
        C13784p.m96581m().m96642c(context);
    }

    @Deprecated
    public static void loadBanner(IronSourceBannerLayout ironSourceBannerLayout) {
    }

    @Deprecated
    public static void loadBanner(IronSourceBannerLayout ironSourceBannerLayout, String str) {
    }

    public static void loadISDemandOnlyBanner(@NotNull Activity activity, ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, String str) {
        C13784p.m96581m().mo93881a(activity, iSDemandOnlyBannerLayout, str);
    }

    public static void loadISDemandOnlyBannerWithAdm(@NotNull Activity activity, ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, String str, String str2) {
        C13784p.m96581m().mo93882a(activity, iSDemandOnlyBannerLayout, str, str2);
    }

    public static void loadISDemandOnlyInterstitial(@NotNull Activity activity, String str) {
        C13784p.m96581m().mo93884a(activity, str);
    }

    @Deprecated
    public static void loadISDemandOnlyInterstitialWithAdm(@NotNull Activity activity, String str, String str2) {
        C13784p.m96581m().mo93886b(activity, str, str2);
    }

    public static void loadISDemandOnlyRewardedVideo(@NotNull Activity activity, String str) {
        C13784p.m96581m().mo93892b(activity, str);
    }

    @Deprecated
    public static void loadISDemandOnlyRewardedVideoWithAdm(@NotNull Activity activity, String str, String str2) {
        C13784p.m96581m().mo93889a(activity, str, str2);
    }

    public static void loadInterstitial() {
        C13784p.m96581m().m96596P();
    }

    public static void loadRewardedVideo() {
        C13784p.m96581m().m96597Q();
    }

    public static void onPause(Activity activity) {
        C13784p.m96581m().m96609a(activity);
    }

    public static void onResume(Activity activity) {
        C13784p.m96581m().m96633b(activity);
    }

    public static void removeImpressionDataListener(@NotNull ImpressionDataListener impressionDataListener) {
        C13784p.m96581m().mo96618a(impressionDataListener);
    }

    public static void removeInterstitialListener() {
        C13784p.m96581m().mo96643d();
    }

    public static void removeRewardedVideoListener() {
        C13784p.m96581m().mo96639c();
    }

    public static void setAdRevenueData(@NotNull String str, @NotNull JSONObject jSONObject) {
        C13784p.m96581m().m96624a(str, jSONObject);
    }

    public static void setAdaptersDebug(boolean z2) {
        C13784p.m96581m().mo96626a(z2);
    }

    public static void setConsent(boolean z2) {
        C13784p.m96581m().m96638b(z2);
    }

    public static boolean setDynamicUserId(String str) {
        return C13784p.m96581m().mo96646e(str);
    }

    public static void setISDemandOnlyInterstitialListener(ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
        C13784p.m96581m().mo93885a(iSDemandOnlyInterstitialListener);
    }

    public static void setISDemandOnlyRewardedVideoListener(ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
        C13784p.m96581m().mo93890a(iSDemandOnlyRewardedVideoListener);
    }

    public static void setLevelPlayInterstitialListener(LevelPlayInterstitialListener levelPlayInterstitialListener) {
        C13784p.m96581m().m96619a(levelPlayInterstitialListener);
    }

    public static void setLevelPlayRewardedVideoListener(LevelPlayRewardedVideoListener levelPlayRewardedVideoListener) {
        C13784p.m96581m().m96620a(levelPlayRewardedVideoListener);
    }

    public static void setLevelPlayRewardedVideoManualListener(LevelPlayRewardedVideoManualListener levelPlayRewardedVideoManualListener) {
        C13784p.m96581m().m96621a(levelPlayRewardedVideoManualListener);
    }

    public static void setLogListener(LogListener logListener) {
        C13784p.m96581m().mo93564a(logListener);
    }

    public static void setMediationType(String str) {
        C13784p.m96581m().mo96652h(str);
    }

    public static void setMetaData(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        C13784p.m96581m().m96623a(str, arrayList);
    }

    public static void setMetaData(String str, List<String> list) {
        C13784p.m96581m().m96623a(str, list);
    }

    public static void setNetworkData(@NotNull String str, @NotNull JSONObject jSONObject) {
        C13784p.m96581m().m96637b(str, jSONObject);
    }

    public static void setRewardedVideoServerParameters(Map<String, String> map) {
        C13784p.m96581m().mo96625a(map);
    }

    public static void setSegment(IronSourceSegment ironSourceSegment) {
        C13784p.m96581m().m96616a(ironSourceSegment);
    }

    public static void setSegmentListener(SegmentListener segmentListener) {
        C13784p.m96581m().m96622a(segmentListener);
    }

    public static void setUserId(String str) {
        C13784p.m96581m().m96665t(str);
    }

    public static void setWaterfallConfiguration(@NotNull WaterfallConfiguration waterfallConfiguration, @NotNull AD_UNIT ad_unit) {
        C13784p.m96581m().m96612a(ad_unit, waterfallConfiguration);
    }

    public static void shouldTrackNetworkState(Context context, boolean z2) {
        C13784p.m96581m().mo96611a(context, z2);
    }

    public static void showISDemandOnlyInterstitial(String str) {
        C13784p.m96581m().mo93887b(str);
    }

    public static void showISDemandOnlyRewardedVideo(String str) {
        C13784p.m96581m().mo93891a(str);
    }

    public static void showInterstitial() {
        C13784p.m96581m().m96640c((Activity) null);
    }

    public static void showInterstitial(@NotNull Activity activity) {
        C13784p.m96581m().m96640c(activity);
    }

    public static void showInterstitial(@NotNull Activity activity, String str) {
        C13784p.m96581m().m96641c(activity, str);
    }

    public static void showInterstitial(String str) {
        C13784p.m96581m().m96641c(null, str);
    }

    public static void showRewardedVideo() {
        C13784p.m96581m().m96644d((Activity) null);
    }

    public static void showRewardedVideo(@NotNull Activity activity) {
        C13784p.m96581m().m96644d(activity);
    }

    public static void showRewardedVideo(@NotNull Activity activity, String str) {
        C13784p.m96581m().m96648f(activity, str);
    }

    public static void showRewardedVideo(String str) {
        C13784p.m96581m().m96648f(null, str);
    }
}
