package com.bytedance.sdk.openadsdk.p190wN;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.qsH.qsH;
import com.bytedance.sdk.component.utils.VOe;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.YFl.p153Sg.C6310wN;
import com.bytedance.sdk.openadsdk.YFl.p155wN.C6317Sg;
import com.bytedance.sdk.openadsdk.api.PAGRequest;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.api.factory.IADLoader;
import com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeRequest;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenRequest;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedRequest;
import com.bytedance.sdk.openadsdk.common.InterfaceC6463wN;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.qsH.DSW;
import com.bytedance.sdk.openadsdk.utils.Sco;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class YFl implements IADTypeLoaderFactory {
    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGBannerRequest, PAGBannerAdLoadListener> createBannerAdLoader() {
        return new IADLoader<PAGBannerRequest, PAGBannerAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.wN.YFl.2
            public void YFl(String str, PAGBannerRequest pAGBannerRequest, PAGBannerAdLoadListener pAGBannerAdLoadListener) {
                if (com.bytedance.sdk.openadsdk.YFl.YFl.YFl(str, pAGBannerRequest, pAGBannerAdLoadListener)) {
                    return;
                }
                AdSlot.Builder codeId = new AdSlot.Builder().setCodeId(str);
                com.bytedance.sdk.openadsdk.YFl.YFl.YFl(codeId, pAGBannerRequest);
                if (!TextUtils.isEmpty(pAGBannerRequest.getAdString())) {
                    codeId.withBid(pAGBannerRequest.getAdString());
                }
                PAGBannerSize adSize = pAGBannerRequest.getAdSize();
                if (adSize != null) {
                    codeId.setExpressViewAcceptedSize(adSize.getWidth(), adSize.getHeight());
                }
                final AdSlot adSlotBuild = codeId.setRequestExtraMap(pAGBannerRequest.getExtraInfo()).build();
                final com.bytedance.sdk.openadsdk.YFl.YFl.YFl yFl = new com.bytedance.sdk.openadsdk.YFl.YFl.YFl(pAGBannerAdLoadListener);
                com.bytedance.sdk.openadsdk.YFl.YFl.YFl(new qsH("loadBannerExpressAd") { // from class: com.bytedance.sdk.openadsdk.wN.YFl.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!C6707lG.AlY().rkt() && Sco.m60119qO()) {
                            yFl.onError(-18, "Blind mode does not allow requesting ads");
                            return;
                        }
                        if (com.bytedance.sdk.openadsdk.YFl.YFl.YFl(yFl)) {
                            return;
                        }
                        AdSlot adSlot = adSlotBuild;
                        if (adSlot == null) {
                            yFl.onError(-4, "adslot is null");
                            return;
                        }
                        adSlot.setNativeAdType(1);
                        adSlotBuild.setDurationSlotType(1);
                        DSW.YFl(C6707lG.YFl()).YFl(adSlotBuild, 1, yFl, 5000);
                    }
                }, yFl, adSlotBuild);
            }

            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            public /* synthetic */ void loadAd(String str, PAGRequest pAGRequest, InterfaceC6463wN interfaceC6463wN) {
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGInterstitialRequest, PAGInterstitialAdLoadListener> createInterstitialAdLoader() {
        return new IADLoader<PAGInterstitialRequest, PAGInterstitialAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.wN.YFl.5
            public void YFl(String str, PAGInterstitialRequest pAGInterstitialRequest, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
                if (com.bytedance.sdk.openadsdk.YFl.YFl.YFl(str, pAGInterstitialRequest, pAGInterstitialAdLoadListener)) {
                    return;
                }
                AdSlot.Builder codeId = new AdSlot.Builder().setRequestExtraMap(pAGInterstitialRequest.getExtraInfo()).setCodeId(str);
                com.bytedance.sdk.openadsdk.YFl.YFl.YFl(codeId, pAGInterstitialRequest);
                if (!TextUtils.isEmpty(pAGInterstitialRequest.getAdString())) {
                    codeId.withBid(pAGInterstitialRequest.getAdString());
                }
                final AdSlot adSlotBuild = codeId.build();
                final com.bytedance.sdk.openadsdk.YFl.p154tN.YFl yFl = new com.bytedance.sdk.openadsdk.YFl.p154tN.YFl(pAGInterstitialAdLoadListener);
                com.bytedance.sdk.openadsdk.YFl.YFl.YFl(new qsH("loadInterstitialAd") { // from class: com.bytedance.sdk.openadsdk.wN.YFl.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!C6707lG.AlY().rkt() && Sco.m60119qO()) {
                            yFl.onError(-18, "Blind mode does not allow requesting ads");
                            return;
                        }
                        if (com.bytedance.sdk.openadsdk.YFl.YFl.YFl(yFl)) {
                            return;
                        }
                        if (adSlotBuild == null) {
                            yFl.onError(-4, "adslot is null");
                            return;
                        }
                        try {
                            Method methodYFl = VOe.YFl("com.bytedance.sdk.openadsdk.TTC3Proxy", "loadFull", Context.class, AdSlot.class, PAGInterstitialAdLoadListener.class);
                            if (methodYFl != null) {
                                methodYFl.invoke(null, C6707lG.YFl(), adSlotBuild, yFl);
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }, yFl, adSlotBuild);
            }

            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            public /* synthetic */ void loadAd(String str, PAGRequest pAGRequest, InterfaceC6463wN interfaceC6463wN) {
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGNativeRequest, PAGNativeAdLoadListener> createNativeAdLoader() {
        return new IADLoader<PAGNativeRequest, PAGNativeAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.wN.YFl.3
            public void YFl(String str, PAGNativeRequest pAGNativeRequest, PAGNativeAdLoadListener pAGNativeAdLoadListener) {
                if (com.bytedance.sdk.openadsdk.YFl.YFl.YFl(str, pAGNativeRequest, pAGNativeAdLoadListener)) {
                    return;
                }
                final C6310wN c6310wN = new C6310wN(pAGNativeAdLoadListener);
                AdSlot.Builder builderWithBid = new AdSlot.Builder().setCodeId(str).withBid(pAGNativeRequest != null ? pAGNativeRequest.getAdString() : null);
                com.bytedance.sdk.openadsdk.YFl.YFl.YFl(builderWithBid, pAGNativeRequest);
                final AdSlot adSlotBuild = builderWithBid.setRequestExtraMap(pAGNativeRequest.getExtraInfo()).build();
                com.bytedance.sdk.openadsdk.YFl.YFl.YFl(new qsH("loadFeedAd") { // from class: com.bytedance.sdk.openadsdk.wN.YFl.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!C6707lG.AlY().rkt() && Sco.m60119qO()) {
                            c6310wN.onError(-18, "Blind mode does not allow requesting ads");
                            return;
                        }
                        if (com.bytedance.sdk.openadsdk.YFl.YFl.YFl(c6310wN)) {
                            return;
                        }
                        if (adSlotBuild == null) {
                            c6310wN.onError(-4, "adslot is null");
                            return;
                        }
                        try {
                            Method methodYFl = VOe.YFl("com.bytedance.sdk.openadsdk.TTC5Proxy", "loadFeed", Context.class, AdSlot.class, PAGNativeAdLoadListener.class);
                            if (methodYFl != null) {
                                methodYFl.invoke(null, C6707lG.YFl(), adSlotBuild, c6310wN);
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }, c6310wN, adSlotBuild);
            }

            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            public /* synthetic */ void loadAd(String str, PAGRequest pAGRequest, InterfaceC6463wN interfaceC6463wN) {
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGAppOpenRequest, PAGAppOpenAdLoadListener> createOpenAdLoader() {
        return new IADLoader<PAGAppOpenRequest, PAGAppOpenAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.wN.YFl.1

            /* JADX INFO: renamed from: Sg */
            private int f67604Sg;

            public void YFl(String str, PAGAppOpenRequest pAGAppOpenRequest, PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener) {
                if (com.bytedance.sdk.openadsdk.YFl.YFl.YFl(str, pAGAppOpenRequest, pAGAppOpenAdLoadListener)) {
                    return;
                }
                AdSlot.Builder builder = new AdSlot.Builder();
                com.bytedance.sdk.openadsdk.YFl.YFl.YFl(builder, pAGAppOpenRequest);
                if (!TextUtils.isEmpty(pAGAppOpenRequest.getAdString())) {
                    builder.withBid(pAGAppOpenRequest.getAdString());
                }
                final AdSlot adSlotBuild = builder.setCodeId(str).setRequestExtraMap(pAGAppOpenRequest.getExtraInfo()).build();
                this.f67604Sg = pAGAppOpenRequest.getTimeout();
                final com.bytedance.sdk.openadsdk.YFl.AlY.YFl yFl = new com.bytedance.sdk.openadsdk.YFl.AlY.YFl(pAGAppOpenAdLoadListener);
                com.bytedance.sdk.openadsdk.YFl.YFl.YFl(new qsH("loadSplashAd") { // from class: com.bytedance.sdk.openadsdk.wN.YFl.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            if (!C6707lG.AlY().rkt() && Sco.m60119qO()) {
                                yFl.onError(-18, "Blind mode does not allow requesting ads");
                                return;
                            }
                            if (com.bytedance.sdk.openadsdk.YFl.YFl.YFl(yFl)) {
                                return;
                            }
                            if (adSlotBuild == null) {
                                yFl.onError(-4, "adslot is null");
                                return;
                            }
                            Method methodYFl = VOe.YFl("com.bytedance.sdk.openadsdk.TTC2Proxy", "load", Context.class, AdSlot.class, PAGAppOpenAdLoadListener.class, Integer.TYPE);
                            if (methodYFl != null) {
                                methodYFl.invoke(null, C6707lG.YFl(), adSlotBuild, yFl, Integer.valueOf(C69901.this.f67604Sg));
                            }
                        } catch (Throwable th) {
                            YoT.YFl("ADNFactory", "open component maybe not exist, please check", th);
                        }
                    }
                }, yFl, adSlotBuild);
            }

            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            public /* synthetic */ void loadAd(String str, PAGRequest pAGRequest, InterfaceC6463wN interfaceC6463wN) {
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGRewardedRequest, PAGRewardedAdLoadListener> createRewardAdLoader() {
        return new IADLoader<PAGRewardedRequest, PAGRewardedAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.wN.YFl.4
            public void YFl(String str, PAGRewardedRequest pAGRewardedRequest, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
                if (com.bytedance.sdk.openadsdk.YFl.YFl.YFl(str, pAGRewardedRequest, pAGRewardedAdLoadListener)) {
                    return;
                }
                AdSlot.Builder codeId = new AdSlot.Builder().setCodeId(str);
                if (!TextUtils.isEmpty(pAGRewardedRequest.getAdString())) {
                    codeId.withBid(pAGRewardedRequest.getAdString());
                }
                com.bytedance.sdk.openadsdk.YFl.YFl.YFl(codeId, pAGRewardedRequest);
                final AdSlot adSlotBuild = codeId.setRequestExtraMap(pAGRewardedRequest.getExtraInfo()).build();
                final C6317Sg c6317Sg = new C6317Sg(pAGRewardedAdLoadListener);
                com.bytedance.sdk.openadsdk.YFl.YFl.YFl(new qsH("loadRewardVideoAd") { // from class: com.bytedance.sdk.openadsdk.wN.YFl.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!C6707lG.AlY().rkt() && Sco.m60119qO()) {
                            c6317Sg.onError(-18, "Blind mode does not allow requesting ads");
                            return;
                        }
                        if (com.bytedance.sdk.openadsdk.YFl.YFl.YFl(c6317Sg)) {
                            return;
                        }
                        if (adSlotBuild == null) {
                            c6317Sg.onError(-4, "adslot is null");
                            return;
                        }
                        try {
                            Method methodYFl = VOe.YFl("com.bytedance.sdk.openadsdk.TTC3Proxy", "loadReward", Context.class, AdSlot.class, PAGRewardedAdLoadListener.class);
                            if (methodYFl != null) {
                                methodYFl.invoke(null, C6707lG.YFl(), adSlotBuild, c6317Sg);
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }, c6317Sg, adSlotBuild);
            }

            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            public /* synthetic */ void loadAd(String str, PAGRequest pAGRequest, InterfaceC6463wN interfaceC6463wN) {
            }
        };
    }
}
