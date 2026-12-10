package com.yandex.mobile.ads.impl;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
public final class pu0 {

    /* JADX INFO: renamed from: c */
    @NotNull
    private static final String f156960c = "com.yandex.mobile.ads.mediation";

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f156961d = 0;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f156962a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final List<C22272b> f156963b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pu0$a */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class C22271a {
        /* JADX INFO: renamed from: a */
        private static String m139899a(String str, String str2) {
            return pu0.f156960c + "." + str + "." + str2;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public static List m139900a() {
            return CollectionsKt.m151045q(new pu0("AdColony", CollectionsKt.m151045q(new C22272b("Banner", m139899a("banner", "AdColonyBannerAdapter")), new C22272b("Interstitial", m139899a("interstitial", "AdColonyInterstitialAdapter")), new C22272b("Rewarded", m139899a("rewarded", "AdColonyRewardedAdapter")))), new pu0("AppLovin", CollectionsKt.m151045q(new C22272b("Banner", m139899a("banner", "AppLovinBannerAdapter")), new C22272b("Interstitial", m139899a("interstitial", "AppLovinInterstitialAdapter")), new C22272b("Rewarded", m139899a("rewarded", "AppLovinRewardedAdapter")))), new pu0("Appnext", CollectionsKt.m151045q(new C22272b("Banner", m139899a("banner", "AppNextBannerAdapter")), new C22272b("Interstitial", m139899a("interstitial", "AppNextInterstitialAdapter")), new C22272b("Native", m139899a("nativeads", "AppNextNativeAdapter")), new C22272b("Rewarded", m139899a("rewarded", "AppNextRewardedAdapter")))), new pu0("BigoAds", CollectionsKt.m151045q(new C22272b("Banner", m139899a("banner", "BigoAdsBannerAdapter")), new C22272b("Interstitial", m139899a("interstitial", "BigoAdsInterstitialAdapter")), new C22272b("Native", m139899a("nativeads", "BigoAdsNativeAdapter")), new C22272b("Rewarded", m139899a("rewarded", "BigoAdsRewardedAdapter")))), new pu0("Chartboost", CollectionsKt.m151045q(new C22272b("Banner", m139899a("banner", "ChartboostBannerAdapter")), new C22272b("Interstitial", m139899a("interstitial", "ChartboostInterstitialAdapter")), new C22272b("Rewarded", m139899a("rewarded", "ChartboostRewardedAdapter")))), new pu0("AdMob", CollectionsKt.m151045q(new C22272b("AppOpen", m139899a("appopen", "AdMobAppOpenAdAdapter")), new C22272b("Banner", m139899a("banner", "AdMobBannerAdapter")), new C22272b("Interstitial", m139899a("interstitial", "AdMobInterstitialAdapter")), new C22272b("Native", m139899a("nativeads", "AdMobNativeAdapter")), new C22272b("Rewarded", m139899a("rewarded", "AdMobRewardedAdapter")))), new pu0("AdManager", CollectionsKt.m151045q(new C22272b("Banner", m139899a("banner", "AdManagerBannerAdapter")), new C22272b("Interstitial", m139899a("interstitial", "AdManagerInterstitialAdapter")), new C22272b("Native", m139899a("nativeads", "AdManagerNativeAdapter")), new C22272b("Rewarded", m139899a("rewarded", "AdManagerRewardedAdapter")))), new pu0("InMobi", CollectionsKt.m151045q(new C22272b("Banner", m139899a("banner", "InMobiBannerAdapter")), new C22272b("Interstitial", m139899a("interstitial", "InMobiInterstitialAdapter")), new C22272b("Rewarded", m139899a("rewarded", "InMobiRewardedAdapter")))), new pu0("IronSource", CollectionsKt.m151045q(new C22272b("Banner", m139899a("banner", "IronSourceBannerAdapter")), new C22272b("Interstitial", m139899a("interstitial", "IronSourceInterstitialAdapter")), new C22272b("Rewarded", m139899a("rewarded", "IronSourceRewardedAdapter")))), new pu0("Mintegral", CollectionsKt.m151045q(new C22272b("Banner", m139899a("banner", "MintegralBannerAdapter")), new C22272b("Interstitial", m139899a("interstitial", "MintegralInterstitialAdapter")), new C22272b("Native", m139899a("nativeads", "MintegralNativeAdapter")), new C22272b("Rewarded", m139899a("rewarded", "MintegralRewardedAdapter")))), new pu0("MyTarget", CollectionsKt.m151045q(new C22272b("Banner", m139899a("banner", "MyTargetBannerAdapter")), new C22272b("Interstitial", m139899a("interstitial", "MyTargetInterstitialAdapter")), new C22272b("Native", m139899a("nativeads", "MyTargetNativeAdapter")), new C22272b("Rewarded", m139899a("rewarded", "MyTargetRewardedAdapter")))), new pu0("Pangle", CollectionsKt.m151045q(new C22272b("Interstitial", m139899a("interstitial", "PangleInterstitialAdapter")), new C22272b("Rewarded", m139899a("rewarded", "PangleRewardedAdapter")))), new pu0("StartApp", CollectionsKt.m151045q(new C22272b("Banner", m139899a("banner", "StartAppBannerAdapter")), new C22272b("Interstitial", m139899a("interstitial", "StartAppInterstitialAdapter")), new C22272b("Native", m139899a("nativeads", "StartAppNativeAdapter")), new C22272b("Rewarded", m139899a("rewarded", "StartAppRewardedAdapter")))), new pu0("TapJoy", CollectionsKt.m151045q(new C22272b("Interstitial", m139899a("interstitial", "TapJoyInterstitialAdapter")), new C22272b("Rewarded", m139899a("rewarded", "TapJoyRewardedAdapter")))), new pu0("UnityAds", CollectionsKt.m151045q(new C22272b("Banner", m139899a("banner", "UnityAdsBannerAdapter")), new C22272b("Interstitial", m139899a("interstitial", "UnityAdsInterstitialAdapter")), new C22272b("Rewarded", m139899a("rewarded", "UnityAdsRewardedAdapter")))), new pu0("Vungle", CollectionsKt.m151045q(new C22272b("Banner", m139899a("banner", "VungleBannerAdapter")), new C22272b("Interstitial", m139899a("interstitial", "VungleInterstitialAdapter")), new C22272b("Rewarded", m139899a("rewarded", "VungleRewardedAdapter")))));
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pu0$b */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class C22272b {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final String f156964a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final String f156965b;

        public C22272b(@NotNull String format, @NotNull String className) {
            Intrinsics.m151744j(format, "format");
            Intrinsics.m151744j(className, "className");
            this.f156964a = format;
            this.f156965b = className;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final String m139901a() {
            return this.f156965b;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final String m139902b() {
            return this.f156964a;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C22272b)) {
                return false;
            }
            C22272b c22272b = (C22272b) obj;
            return Intrinsics.m151739e(this.f156964a, c22272b.f156964a) && Intrinsics.m151739e(this.f156965b, c22272b.f156965b);
        }

        public final int hashCode() {
            return this.f156965b.hashCode() + (this.f156964a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            return "MediationAdapterSignature(format=" + this.f156964a + ", className=" + this.f156965b + ")";
        }
    }

    public pu0(@NotNull String name, @NotNull List<C22272b> adapters) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(adapters, "adapters");
        this.f156962a = name;
        this.f156963b = adapters;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final List<C22272b> m139897b() {
        return this.f156963b;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final String m139898c() {
        return this.f156962a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pu0)) {
            return false;
        }
        pu0 pu0Var = (pu0) obj;
        return Intrinsics.m151739e(this.f156962a, pu0Var.f156962a) && Intrinsics.m151739e(this.f156963b, pu0Var.f156963b);
    }

    public final int hashCode() {
        return this.f156963b.hashCode() + (this.f156962a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "MediationNetwork(name=" + this.f156962a + ", adapters=" + this.f156963b + ")";
    }
}
