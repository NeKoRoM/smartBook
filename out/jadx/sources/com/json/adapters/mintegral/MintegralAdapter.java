package com.json.adapters.mintegral;

import android.content.Context;
import android.widget.FrameLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.C13387d6;
import com.json.C13467f5;
import com.json.C14170v8;
import com.json.environment.ContextProvider;
import com.json.mediationsdk.AbstractAdapter;
import com.json.mediationsdk.AdapterUtils;
import com.json.mediationsdk.C13775l;
import com.json.mediationsdk.INetworkInitCallbackListener;
import com.json.mediationsdk.ISBannerSize;
import com.json.mediationsdk.IntegrationData;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.IronSourceBannerLayout;
import com.json.mediationsdk.LoadWhileShowSupportState;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.metadata.MetaData;
import com.json.mediationsdk.metadata.MetaDataUtils;
import com.json.mediationsdk.sdk.BannerSmashListener;
import com.json.mediationsdk.sdk.InterstitialSmashListener;
import com.json.mediationsdk.sdk.RewardedVideoSmashListener;
import com.json.mediationsdk.utils.ErrorBuilder;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.MBridgeSDK;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.same.net.C16418Aa;
import com.mbridge.msdk.mbbid.out.BidManager;
import com.mbridge.msdk.newinterstitial.out.MBBidNewInterstitialHandler;
import com.mbridge.msdk.out.BannerSize;
import com.mbridge.msdk.out.MBBannerView;
import com.mbridge.msdk.out.MBBidRewardVideoHandler;
import com.mbridge.msdk.out.MBridgeSDKFactory;
import com.mbridge.msdk.out.SDKInitStatusListener;
import com.mbridge.msdk.system.MBridgeSDKImpl;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridge;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010!\n\u0002\b\u0007\u0018\u0000 c2\u00020\u00012\u00020\u0002:\u0001cB\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0018\u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0002J\u0018\u0010%\u001a\u00020&2\u0006\u0010!\u001a\u00020\"2\u0006\u0010'\u001a\u00020$H\u0002J\u0010\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0016J(\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020.\u0018\u00010-2\u0006\u0010*\u001a\u00020+2\b\u0010/\u001a\u0004\u0018\u00010+H\u0016J\u0010\u00100\u001a\u0004\u0018\u00010\u00112\u0006\u00101\u001a\u00020\u0004J\u0010\u00102\u001a\u0004\u0018\u00010\u000f2\u0006\u00101\u001a\u00020\u0004J\u0016\u00103\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020.\u0018\u00010-H\u0002J\b\u00104\u001a\u00020\u0004H\u0016J(\u00105\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020.\u0018\u00010-2\u0006\u0010*\u001a\u00020+2\b\u0010/\u001a\u0004\u0018\u00010+H\u0016J(\u00106\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020.\u0018\u00010-2\u0006\u0010*\u001a\u00020+2\b\u0010/\u001a\u0004\u0018\u00010+H\u0016J\b\u00107\u001a\u00020\u0004H\u0016J,\u00108\u001a\u00020)2\b\u00109\u001a\u0004\u0018\u00010\u00042\b\u0010:\u001a\u0004\u0018\u00010\u00042\u0006\u0010*\u001a\u00020+2\u0006\u0010;\u001a\u00020\u0013H\u0016J,\u0010<\u001a\u00020)2\b\u00109\u001a\u0004\u0018\u00010\u00042\b\u0010:\u001a\u0004\u0018\u00010\u00042\u0006\u0010*\u001a\u00020+2\u0006\u0010;\u001a\u00020\u0018H\u0016J,\u0010=\u001a\u00020)2\b\u00109\u001a\u0004\u0018\u00010\u00042\b\u0010:\u001a\u0004\u0018\u00010\u00042\u0006\u0010*\u001a\u00020+2\u0006\u0010;\u001a\u00020\u001fH\u0016J\u0018\u0010>\u001a\u00020)2\u0006\u0010?\u001a\u00020\u00042\u0006\u0010@\u001a\u00020\u0004H\u0002J\u0018\u0010A\u001a\u00020\u00072\u0006\u0010B\u001a\u00020\u00042\u0006\u0010C\u001a\u00020\u0004H\u0002J\u0010\u0010D\u001a\u00020\u00072\u0006\u0010*\u001a\u00020+H\u0016J\u0010\u0010E\u001a\u00020\u00072\b\u0010F\u001a\u0004\u0018\u00010\u0004J\u0010\u0010G\u001a\u00020\u00072\u0006\u0010*\u001a\u00020+H\u0016J\u0010\u0010H\u001a\u00020\u00072\u0006\u0010I\u001a\u00020JH\u0016J6\u0010K\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\b\u0010/\u001a\u0004\u0018\u00010+2\b\u0010L\u001a\u0004\u0018\u00010\u00042\b\u0010M\u001a\u0004\u0018\u00010N2\u0006\u0010;\u001a\u00020\u0013H\u0016J,\u0010O\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\b\u0010/\u001a\u0004\u0018\u00010+2\b\u0010L\u001a\u0004\u0018\u00010\u00042\u0006\u0010;\u001a\u00020\u0018H\u0016J,\u0010P\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\b\u0010/\u001a\u0004\u0018\u00010+2\b\u0010L\u001a\u0004\u0018\u00010\u00042\u0006\u0010;\u001a\u00020\u001fH\u0016J\u0012\u0010Q\u001a\u00020)2\b\u0010R\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010S\u001a\u00020)H\u0016J\u001a\u0010T\u001a\u00020)2\u0006\u0010I\u001a\u00020J2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\u0010\u0010U\u001a\u00020)2\u0006\u0010V\u001a\u00020\u0007H\u0002J\u0010\u0010W\u001a\u00020)2\u0006\u0010C\u001a\u00020\u0007H\u0002J\b\u0010X\u001a\u00020)H\u0002J\u0010\u0010Y\u001a\u00020)2\u0006\u0010Z\u001a\u00020\u0007H\u0014J\u001e\u0010[\u001a\u00020)2\u0006\u0010B\u001a\u00020\u00042\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00040]H\u0014J\u0018\u0010^\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010;\u001a\u00020\u0018H\u0016J\u0018\u0010_\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010;\u001a\u00020\u001fH\u0016J\u0016\u0010`\u001a\u00020)2\u0006\u00101\u001a\u00020\u00042\u0006\u0010a\u001a\u00020\u0007J\u0016\u0010b\u001a\u00020)2\u0006\u00101\u001a\u00020\u00042\u0006\u0010a\u001a\u00020\u0007R\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\bR\u0012\u0010\t\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\bR\u0012\u0010\n\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\bR\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00110\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00130\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00160\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00180\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001a0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001d0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001f0\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006d"}, m150671d2 = {"Lcom/ironsource/adapters/mintegral/MintegralAdapter;", "Lcom/ironsource/mediationsdk/AbstractAdapter;", "Lcom/ironsource/mediationsdk/INetworkInitCallbackListener;", "providerName", "", "(Ljava/lang/String;)V", "consentCollectingUserData", "", "Ljava/lang/Boolean;", "coppaUserData", "doNotSellCollectingUserData", "mBannerPlacementIdToAdListener", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/ironsource/adapters/mintegral/MintegralBannerListener;", "mBannerPlacementIdToAdView", "Lcom/mbridge/msdk/out/MBBannerView;", "mBannerPlacementIdToLayout", "Landroid/widget/FrameLayout$LayoutParams;", "mBannerPlacementIdToSmashListener", "Lcom/ironsource/mediationsdk/sdk/BannerSmashListener;", "mInterstitialPlacementIdToAdAvailability", "mInterstitialPlacementIdToAdListener", "Lcom/ironsource/adapters/mintegral/MintegralInterstitialListener;", "mInterstitialPlacementIdToSmashListener", "Lcom/ironsource/mediationsdk/sdk/InterstitialSmashListener;", "mRewardedVideoPlacementIdToAd", "Lcom/mbridge/msdk/out/MBBidRewardVideoHandler;", "mRewardedVideoPlacementIdToAdAvailability", "mRewardedVideoPlacementIdToAdListener", "Lcom/ironsource/adapters/mintegral/MintergralRewardedVideoListener;", "mRewardedVideoPlacementIdToSmashListener", "Lcom/ironsource/mediationsdk/sdk/RewardedVideoSmashListener;", "createBannerLayoutParams", "context", "Landroid/content/Context;", "size", "Lcom/ironsource/mediationsdk/ISBannerSize;", "createBannerSize", "Lcom/mbridge/msdk/out/BannerSize;", C13387d6.f99839u, C14170v8.g.f104086R, "", "config", "Lorg/json/JSONObject;", "getBannerBiddingData", "", "", "adData", "getBannerLayoutParams", "placementId", "getBannerView", "getBiddingData", "getCoreSDKVersion", "getInterstitialBiddingData", "getRewardedVideoBiddingData", MobileAdsBridge.versionMethodName, "initBannerForBidding", "ironsourceAppKey", "userId", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "initInterstitialForBidding", "initRewardedVideoWithCallback", "initSdk", MintegralAdapter.APP_ID_KEY, "appKey", "isCOPPAMetaData", C14170v8.h.f104159W, "value", "isInterstitialReady", "isNoFillError", "errorString", "isRewardedVideoAvailable", "isUsingActivityBeforeImpression", "adUnit", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "loadBannerForBidding", C13467f5.f100131r, "banner", "Lcom/ironsource/mediationsdk/IronSourceBannerLayout;", "loadInterstitialForBidding", "loadRewardedVideoForBidding", "onNetworkInitCallbackFailed", "error", "onNetworkInitCallbackSuccess", "releaseMemory", "setCCPAValue", "ccpa", "setCOPPAValue", "setChannelCode", "setConsent", C14170v8.i.f104243b0, "setMetaData", "values", "", C14170v8.g.f104075G, C14170v8.g.f104103h, "updateInterstitialAvailability", "isAvailable", "updateRewardedVideoAvailability", "Companion", "mintegraladapter_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class MintegralAdapter extends AbstractAdapter implements INetworkInitCallbackListener {

    @NotNull
    private static final String APP_ID_KEY = "appId";

    @NotNull
    private static final String APP_KEY = "appKey";

    @NotNull
    private static final String GitHash = "b515122";

    @NotNull
    private static final String META_DATA_MINTEGRAL_COPPA_KEY = "Mintergral_COPPA";

    @NotNull
    public static final String MINTERGRAL_NO_FILL_EXCEPTION_RETURN_EMPTY = "EXCEPTION_RETURN_EMPTY";

    @NotNull
    private static final String NETWORK_NAME = "Mintegral";

    @NotNull
    private static final String PLACEMENT_ID_KEY = "placementId";

    @NotNull
    private static final String UNIT_ID_KEY = "unitId";

    @NotNull
    private static final String VERSION = "4.3.29";

    @Nullable
    private Boolean consentCollectingUserData;

    @Nullable
    private Boolean coppaUserData;

    @Nullable
    private Boolean doNotSellCollectingUserData;

    @NotNull
    private final ConcurrentHashMap<String, MintegralBannerListener> mBannerPlacementIdToAdListener;

    @NotNull
    private final ConcurrentHashMap<String, MBBannerView> mBannerPlacementIdToAdView;

    @NotNull
    private final ConcurrentHashMap<String, FrameLayout.LayoutParams> mBannerPlacementIdToLayout;

    @NotNull
    private ConcurrentHashMap<String, BannerSmashListener> mBannerPlacementIdToSmashListener;

    @NotNull
    private final ConcurrentHashMap<String, Boolean> mInterstitialPlacementIdToAdAvailability;

    @NotNull
    private final ConcurrentHashMap<String, MintegralInterstitialListener> mInterstitialPlacementIdToAdListener;

    @NotNull
    private ConcurrentHashMap<String, InterstitialSmashListener> mInterstitialPlacementIdToSmashListener;

    @NotNull
    private final ConcurrentHashMap<String, MBBidRewardVideoHandler> mRewardedVideoPlacementIdToAd;

    @NotNull
    private final ConcurrentHashMap<String, Boolean> mRewardedVideoPlacementIdToAdAvailability;

    @NotNull
    private final ConcurrentHashMap<String, MintergralRewardedVideoListener> mRewardedVideoPlacementIdToAdListener;

    @NotNull
    private ConcurrentHashMap<String, RewardedVideoSmashListener> mRewardedVideoPlacementIdToSmashListener;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final AtomicBoolean mDidCallInit = new AtomicBoolean(false);

    @NotNull
    private static Companion.EInitState mInitState = Companion.EInitState.NOT_INIT;

    @NotNull
    private static final HashSet<INetworkInitCallbackListener> initCallbackListeners = new HashSet<>();

    @NotNull
    private static final ConcurrentHashMap<String, MBBidNewInterstitialHandler> mInterstitialPlacementIdToAd = new ConcurrentHashMap<>();

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\"B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u001a\u001a\u00020\u0004H\u0007J\u0012\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0007J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001e\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u000ej\b\u0012\u0004\u0012\u00020\u000f`\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006#"}, m150671d2 = {"Lcom/ironsource/adapters/mintegral/MintegralAdapter$Companion;", "", "()V", "APP_ID_KEY", "", "APP_KEY", "GitHash", "META_DATA_MINTEGRAL_COPPA_KEY", "MINTERGRAL_NO_FILL_EXCEPTION_RETURN_EMPTY", "NETWORK_NAME", "PLACEMENT_ID_KEY", "UNIT_ID_KEY", "VERSION", "initCallbackListeners", "Ljava/util/HashSet;", "Lcom/ironsource/mediationsdk/INetworkInitCallbackListener;", "Lkotlin/collections/HashSet;", "mDidCallInit", "Ljava/util/concurrent/atomic/AtomicBoolean;", "mInitState", "Lcom/ironsource/adapters/mintegral/MintegralAdapter$Companion$EInitState;", "mInterstitialPlacementIdToAd", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/mbridge/msdk/newinterstitial/out/MBBidNewInterstitialHandler;", "getMInterstitialPlacementIdToAd", "()Ljava/util/concurrent/ConcurrentHashMap;", "getAdapterSDKVersion", "getIntegrationData", "Lcom/ironsource/mediationsdk/IntegrationData;", "context", "Landroid/content/Context;", IronSourceConstants.START_ADAPTER, "Lcom/ironsource/adapters/mintegral/MintegralAdapter;", "providerName", "EInitState", "mintegraladapter_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: loaded from: classes9.dex */
        @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m150671d2 = {"Lcom/ironsource/adapters/mintegral/MintegralAdapter$Companion$EInitState;", "", "(Ljava/lang/String;I)V", "NOT_INIT", "INIT_IN_PROGRESS", "INIT_SUCCESS", "INIT_FAIL", "mintegraladapter_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
        enum EInitState {
            NOT_INIT,
            INIT_IN_PROGRESS,
            INIT_SUCCESS,
            INIT_FAIL
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final String getAdapterSDKVersion() {
            return "MAL_16.8.51";
        }

        @JvmStatic
        @NotNull
        public final IntegrationData getIntegrationData(@Nullable Context context) {
            return new IntegrationData(MintegralAdapter.NETWORK_NAME, "4.3.29");
        }

        @NotNull
        public final ConcurrentHashMap<String, MBBidNewInterstitialHandler> getMInterstitialPlacementIdToAd() {
            return MintegralAdapter.mInterstitialPlacementIdToAd;
        }

        @JvmStatic
        @NotNull
        public final MintegralAdapter startAdapter(@NotNull String providerName) {
            Intrinsics.m151744j(providerName, "providerName");
            return new MintegralAdapter(providerName);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[Companion.EInitState.values().length];
            try {
                iArr[Companion.EInitState.INIT_SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Companion.EInitState.INIT_FAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Companion.EInitState.NOT_INIT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Companion.EInitState.INIT_IN_PROGRESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[IronSource.AD_UNIT.values().length];
            try {
                iArr2[IronSource.AD_UNIT.REWARDED_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[IronSource.AD_UNIT.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[IronSource.AD_UNIT.BANNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MintegralAdapter(@NotNull String providerName) {
        super(providerName);
        Intrinsics.m151744j(providerName, "providerName");
        this.mRewardedVideoPlacementIdToSmashListener = new ConcurrentHashMap<>();
        this.mRewardedVideoPlacementIdToAdListener = new ConcurrentHashMap<>();
        this.mRewardedVideoPlacementIdToAd = new ConcurrentHashMap<>();
        this.mRewardedVideoPlacementIdToAdAvailability = new ConcurrentHashMap<>();
        this.mInterstitialPlacementIdToSmashListener = new ConcurrentHashMap<>();
        this.mInterstitialPlacementIdToAdListener = new ConcurrentHashMap<>();
        this.mInterstitialPlacementIdToAdAvailability = new ConcurrentHashMap<>();
        this.mBannerPlacementIdToSmashListener = new ConcurrentHashMap<>();
        this.mBannerPlacementIdToAdListener = new ConcurrentHashMap<>();
        this.mBannerPlacementIdToAdView = new ConcurrentHashMap<>();
        this.mBannerPlacementIdToLayout = new ConcurrentHashMap<>();
        this.mLWSSupportState = LoadWhileShowSupportState.LOAD_WHILE_SHOW_BY_INSTANCE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final FrameLayout.LayoutParams createBannerLayoutParams(Context context, ISBannerSize size) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, 0);
        String description = size.getDescription();
        if (description != null) {
            switch (description.hashCode()) {
                case -387072689:
                    if (description.equals(C13775l.f101744c)) {
                        layoutParams = new FrameLayout.LayoutParams(AdapterUtils.dpToPixels(context, 300), AdapterUtils.dpToPixels(context, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED));
                    }
                    break;
                case 72205083:
                    if (description.equals(C13775l.f101743b)) {
                        layoutParams = new FrameLayout.LayoutParams(AdapterUtils.dpToPixels(context, 320), AdapterUtils.dpToPixels(context, 90));
                    }
                    break;
                case 79011241:
                    if (description.equals(C13775l.f101746e)) {
                        layoutParams = AdapterUtils.isLargeScreen(context) ? new FrameLayout.LayoutParams(AdapterUtils.dpToPixels(context, 728), AdapterUtils.dpToPixels(context, 90)) : new FrameLayout.LayoutParams(AdapterUtils.dpToPixels(context, 320), AdapterUtils.dpToPixels(context, 50));
                    }
                    break;
                case 1951953708:
                    if (description.equals(C13775l.f101742a)) {
                        layoutParams = new FrameLayout.LayoutParams(AdapterUtils.dpToPixels(context, 320), AdapterUtils.dpToPixels(context, 50));
                    }
                    break;
                case 1999208305:
                    if (description.equals(C13775l.f101747f)) {
                        layoutParams = new FrameLayout.LayoutParams(AdapterUtils.dpToPixels(context, size.getWidth()), AdapterUtils.dpToPixels(context, size.getHeight()));
                    }
                    break;
            }
        }
        layoutParams.gravity = 17;
        return layoutParams;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final BannerSize createBannerSize(Context context, ISBannerSize bannerSize) {
        String description = bannerSize.getDescription();
        if (description != null) {
            switch (description.hashCode()) {
                case -387072689:
                    if (description.equals(C13775l.f101744c)) {
                        return new BannerSize(2, 300, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED);
                    }
                    break;
                case 72205083:
                    if (description.equals(C13775l.f101743b)) {
                        return new BannerSize(1, 320, 90);
                    }
                    break;
                case 79011241:
                    if (description.equals(C13775l.f101746e)) {
                        return AdapterUtils.isLargeScreen(context) ? new BannerSize(3, 728, 90) : new BannerSize(4, 320, 50);
                    }
                    break;
                case 1951953708:
                    if (description.equals(C13775l.f101742a)) {
                        return new BannerSize(4, 320, 50);
                    }
                    break;
                case 1999208305:
                    if (description.equals(C13775l.f101747f)) {
                        return new BannerSize(5, bannerSize.getWidth(), bannerSize.getHeight());
                    }
                    break;
            }
        }
        return new BannerSize(5, bannerSize.getWidth(), bannerSize.getHeight());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void destroyBanner$lambda$8(String str, MintegralAdapter this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        IronLog.ADAPTER_API.verbose("release banner placementId = " + str);
        MBBannerView mBBannerView = this$0.mBannerPlacementIdToAdView.get(str);
        if (mBBannerView != null) {
            mBBannerView.release();
        }
        this$0.mBannerPlacementIdToAdView.remove(str);
    }

    @JvmStatic
    @NotNull
    public static final String getAdapterSDKVersion() {
        return INSTANCE.getAdapterSDKVersion();
    }

    private final Map<String, Object> getBiddingData() {
        if (mInitState != Companion.EInitState.INIT_SUCCESS) {
            IronLog.INTERNAL.verbose("returning null as token since init is not successful");
            return null;
        }
        HashMap map = new HashMap();
        String buyerUid = BidManager.getBuyerUid(ContextProvider.getInstance().getApplicationContext());
        if (buyerUid == null) {
            buyerUid = "";
        }
        IronLog.ADAPTER_API.verbose("token = " + buyerUid);
        map.put("token", buyerUid);
        return map;
    }

    @JvmStatic
    @NotNull
    public static final IntegrationData getIntegrationData(@Nullable Context context) {
        return INSTANCE.getIntegrationData(context);
    }

    private final void initSdk(final String appId, final String appKey) {
        if (mInitState == Companion.EInitState.NOT_INIT || mInitState == Companion.EInitState.INIT_IN_PROGRESS) {
            initCallbackListeners.add(this);
        }
        if (mDidCallInit.compareAndSet(false, true)) {
            mInitState = Companion.EInitState.INIT_IN_PROGRESS;
            if (isAdaptersDebugEnabled()) {
                MBridgeConstans.DEBUG = true;
            }
            final MBridgeSDKImpl mBridgeSDK = MBridgeSDKFactory.getMBridgeSDK();
            Intrinsics.m151743i(mBridgeSDK, "getMBridgeSDK()");
            final Map<String, String> mBConfigurationMap = mBridgeSDK.getMBConfigurationMap(appId, appKey);
            setChannelCode();
            AbstractAdapter.postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.mintegral.c
                @Override // java.lang.Runnable
                public final void run() {
                    MintegralAdapter.initSdk$lambda$2(this.f95830b, appId, appKey, mBridgeSDK, mBConfigurationMap);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initSdk$lambda$2(final MintegralAdapter this$0, String appId, String appKey, MBridgeSDK sdk, Map map) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(appId, "$appId");
        Intrinsics.m151744j(appKey, "$appKey");
        Intrinsics.m151744j(sdk, "$sdk");
        Boolean bool = this$0.consentCollectingUserData;
        if (bool != null) {
            this$0.setConsent(bool.booleanValue());
        }
        Boolean bool2 = this$0.doNotSellCollectingUserData;
        if (bool2 != null) {
            this$0.setCCPAValue(bool2.booleanValue());
        }
        IronLog.ADAPTER_API.verbose(this$0.getProviderName() + " initSDK with appId=" + appId + " and appKey=" + appKey);
        sdk.init((Map<String, String>) map, ContextProvider.getInstance().getCurrentActiveActivity().getApplication(), new SDKInitStatusListener() { // from class: com.ironsource.adapters.mintegral.MintegralAdapter$initSdk$1$3
            @Override // com.mbridge.msdk.out.SDKInitStatusListener
            public void onInitFail(@NotNull String errorMsg) {
                Intrinsics.m151744j(errorMsg, "errorMsg");
                IronLog.ADAPTER_CALLBACK.verbose("error= " + errorMsg);
                MintegralAdapter.Companion companion = MintegralAdapter.INSTANCE;
                MintegralAdapter.mInitState = MintegralAdapter.Companion.EInitState.INIT_FAIL;
                for (Object initCallbackListeners2 : MintegralAdapter.initCallbackListeners) {
                    Intrinsics.m151743i(initCallbackListeners2, "initCallbackListeners");
                    ((INetworkInitCallbackListener) initCallbackListeners2).onNetworkInitCallbackFailed("SDK failed to init.");
                }
                MintegralAdapter.initCallbackListeners.clear();
            }

            @Override // com.mbridge.msdk.out.SDKInitStatusListener
            public void onInitSuccess() {
                IronLog.ADAPTER_CALLBACK.verbose();
                MintegralAdapter.Companion companion = MintegralAdapter.INSTANCE;
                MintegralAdapter.mInitState = MintegralAdapter.Companion.EInitState.INIT_SUCCESS;
                Boolean bool3 = this.this$0.coppaUserData;
                if (bool3 != null) {
                    this.this$0.setCOPPAValue(bool3.booleanValue());
                }
                for (Object initCallbackListeners2 : MintegralAdapter.initCallbackListeners) {
                    Intrinsics.m151743i(initCallbackListeners2, "initCallbackListeners");
                    ((INetworkInitCallbackListener) initCallbackListeners2).onNetworkInitCallbackSuccess();
                }
                MintegralAdapter.initCallbackListeners.clear();
            }
        });
    }

    private final boolean isCOPPAMetaData(String key, String value) {
        return StringsKt.m157954A(key, META_DATA_MINTEGRAL_COPPA_KEY, true) && value.length() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadBannerForBidding$lambda$7(IronSourceBannerLayout ironSourceBannerLayout, BannerSmashListener bannerSmashListener, MintegralAdapter mintegralAdapter, String str, String str2, String str3) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadInterstitialForBidding$lambda$5(String str, String str2, String str3, MBBidNewInterstitialHandler interstitialHandler) {
        Intrinsics.m151744j(interstitialHandler, "$interstitialHandler");
        IronLog.ADAPTER_API.verbose("load interstitial with placementId=" + str + " unitId=" + str2 + " serverData=" + str3);
        interstitialHandler.loadFromBid(str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadRewardedVideoForBidding$lambda$3(String str, String str2, String str3, MBBidRewardVideoHandler rewardedVideoHandler) {
        Intrinsics.m151744j(rewardedVideoHandler, "$rewardedVideoHandler");
        IronLog.ADAPTER_API.verbose("load rewarded video with placementId=" + str + " unitId=" + str2 + " serverData=" + str3);
        rewardedVideoHandler.loadFromBid(str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void releaseMemory$lambda$9(MBBannerView bannerView, MintegralAdapter this$0) {
        Intrinsics.m151744j(bannerView, "$bannerView");
        Intrinsics.m151744j(this$0, "this$0");
        IronLog.ADAPTER_API.verbose("cleaning BN memory");
        bannerView.release();
        this$0.mBannerPlacementIdToAdView.clear();
    }

    private final void setCCPAValue(boolean ccpa) {
        int i3 = WhenMappings.$EnumSwitchMapping$0[mInitState.ordinal()];
        if (i3 == 3) {
            this.doNotSellCollectingUserData = Boolean.valueOf(ccpa);
            return;
        }
        if (i3 != 4) {
            return;
        }
        MBridgeSDKImpl mBridgeSDK = MBridgeSDKFactory.getMBridgeSDK();
        Intrinsics.m151743i(mBridgeSDK, "getMBridgeSDK()");
        IronLog.ADAPTER_API.verbose("setDoNotTrackStatus with ccpa = " + ccpa);
        mBridgeSDK.setDoNotTrackStatus(ContextProvider.getInstance().getApplicationContext(), ccpa);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCOPPAValue(final boolean value) {
        IronLog.ADAPTER_API.verbose("value = " + value);
        if (WhenMappings.$EnumSwitchMapping$0[mInitState.ordinal()] == 1) {
            AbstractAdapter.postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.mintegral.a
                @Override // java.lang.Runnable
                public final void run() {
                    MintegralAdapter.setCOPPAValue$lambda$12$lambda$11(value);
                }
            });
        } else {
            this.coppaUserData = Boolean.valueOf(value);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCOPPAValue$lambda$12$lambda$11(boolean z2) {
        MBridgeSDKImpl mBridgeSDK = MBridgeSDKFactory.getMBridgeSDK();
        Intrinsics.m151743i(mBridgeSDK, "getMBridgeSDK()");
        IronLog.ADAPTER_API.verbose("set coppa value = " + z2);
        mBridgeSDK.setCoppaStatus(ContextProvider.getInstance().getApplicationContext(), z2);
    }

    private final void setChannelCode() {
        try {
            Method declaredMethod = C16418Aa.class.getDeclaredMethod(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, String.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(C16418Aa.class, "Y+H6DFttYrPQYcIb+F2F+F5/Hv==");
        } catch (Throwable th) {
            th.printStackTrace();
            IronLog.INTERNAL.error("Error setting channel code " + th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showInterstitial$lambda$6(MintegralAdapter this$0, JSONObject config, String placementId, InterstitialSmashListener listener) {
        ConcurrentHashMap<String, MBBidNewInterstitialHandler> concurrentHashMap;
        MBBidNewInterstitialHandler mBBidNewInterstitialHandler;
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(config, "$config");
        Intrinsics.m151744j(listener, "$listener");
        if (this$0.isInterstitialReady(config) && (mBBidNewInterstitialHandler = (concurrentHashMap = mInterstitialPlacementIdToAd).get(placementId)) != null && mBBidNewInterstitialHandler.isBidReady()) {
            IronLog.ADAPTER_API.verbose("show interstitial with placementId = " + placementId);
            MBBidNewInterstitialHandler mBBidNewInterstitialHandler2 = concurrentHashMap.get(placementId);
            if (mBBidNewInterstitialHandler2 != null) {
                mBBidNewInterstitialHandler2.showFromBid();
            }
        } else {
            listener.onInterstitialAdShowFailed(ErrorBuilder.buildNoAdsToShowError("Interstitial"));
        }
        ConcurrentHashMap<String, Boolean> concurrentHashMap2 = this$0.mInterstitialPlacementIdToAdAvailability;
        Intrinsics.m151743i(placementId, "placementId");
        concurrentHashMap2.put(placementId, Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showRewardedVideo$lambda$4(MintegralAdapter this$0, JSONObject config, String placementId, RewardedVideoSmashListener listener) {
        MBBidRewardVideoHandler mBBidRewardVideoHandler;
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(config, "$config");
        Intrinsics.m151744j(listener, "$listener");
        if (this$0.isRewardedVideoAvailable(config) && (mBBidRewardVideoHandler = this$0.mRewardedVideoPlacementIdToAd.get(placementId)) != null && mBBidRewardVideoHandler.isBidReady()) {
            IronLog.ADAPTER_API.verbose("show rewarded video with placementId = " + placementId);
            MBBidRewardVideoHandler mBBidRewardVideoHandler2 = this$0.mRewardedVideoPlacementIdToAd.get(placementId);
            if (mBBidRewardVideoHandler2 != null) {
                mBBidRewardVideoHandler2.showFromBid();
            }
        } else {
            listener.onRewardedVideoAdShowFailed(ErrorBuilder.buildNoAdsToShowError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
        }
        ConcurrentHashMap<String, Boolean> concurrentHashMap = this$0.mRewardedVideoPlacementIdToAdAvailability;
        Intrinsics.m151743i(placementId, "placementId");
        concurrentHashMap.put(placementId, Boolean.FALSE);
    }

    @JvmStatic
    @NotNull
    public static final MintegralAdapter startAdapter(@NotNull String str) {
        return INSTANCE.startAdapter(str);
    }

    @Override // com.json.mediationsdk.AbstractAdapter, com.json.mediationsdk.sdk.BannerAdapterInterface
    public void destroyBanner(@NotNull JSONObject config) {
        Intrinsics.m151744j(config, "config");
        final String strOptString = config.optString("placementId");
        if (strOptString == null || strOptString.length() == 0) {
            return;
        }
        AbstractAdapter.postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.mintegral.g
            @Override // java.lang.Runnable
            public final void run() {
                MintegralAdapter.destroyBanner$lambda$8(strOptString, this);
            }
        });
    }

    @Override // com.json.mediationsdk.AbstractAdapter, com.json.mediationsdk.sdk.BannerAdapterInterface
    @Nullable
    public Map<String, Object> getBannerBiddingData(@NotNull JSONObject config, @Nullable JSONObject adData) {
        Intrinsics.m151744j(config, "config");
        return getBiddingData();
    }

    @Nullable
    public final FrameLayout.LayoutParams getBannerLayoutParams(@NotNull String placementId) {
        Intrinsics.m151744j(placementId, "placementId");
        return this.mBannerPlacementIdToLayout.get(placementId);
    }

    @Nullable
    public final MBBannerView getBannerView(@NotNull String placementId) {
        Intrinsics.m151744j(placementId, "placementId");
        return this.mBannerPlacementIdToAdView.get(placementId);
    }

    @Override // com.json.mediationsdk.AbstractAdapter
    @NotNull
    public String getCoreSDKVersion() {
        return INSTANCE.getAdapterSDKVersion();
    }

    @Override // com.json.mediationsdk.AbstractAdapter, com.json.mediationsdk.sdk.InterstitialAdapterInterface
    @Nullable
    public Map<String, Object> getInterstitialBiddingData(@NotNull JSONObject config, @Nullable JSONObject adData) {
        Intrinsics.m151744j(config, "config");
        return getBiddingData();
    }

    @Override // com.json.mediationsdk.AbstractAdapter, com.json.mediationsdk.sdk.RewardedVideoAdapterInterface
    @Nullable
    public Map<String, Object> getRewardedVideoBiddingData(@NotNull JSONObject config, @Nullable JSONObject adData) {
        Intrinsics.m151744j(config, "config");
        return getBiddingData();
    }

    @Override // com.json.mediationsdk.AbstractAdapter
    @NotNull
    public String getVersion() {
        return "4.3.29";
    }

    @Override // com.json.mediationsdk.AbstractAdapter, com.json.mediationsdk.sdk.BannerAdapterInterface
    public void initBannerForBidding(@Nullable String ironsourceAppKey, @Nullable String userId, @NotNull JSONObject config, @NotNull BannerSmashListener listener) {
        Intrinsics.m151744j(config, "config");
        Intrinsics.m151744j(listener, "listener");
        String appId = config.optString(APP_ID_KEY);
        String appKey = config.optString("appKey");
        String placementId = config.optString("placementId");
        if (appId == null || appId.length() == 0) {
            IronLog.INTERNAL.error("Missing appId");
            listener.onBannerInitFailed(ErrorBuilder.buildInitFailedError("Missing params: appId", "Banner"));
            return;
        }
        if (appKey == null || appKey.length() == 0) {
            IronLog.INTERNAL.error("Missing appKey");
            listener.onBannerInitFailed(ErrorBuilder.buildInitFailedError("Missing params: appKey", "Banner"));
            return;
        }
        if (placementId == null || placementId.length() == 0) {
            IronLog.INTERNAL.error("Missing placementId");
            listener.onBannerInitFailed(ErrorBuilder.buildInitFailedError("Missing params: placementId", "Banner"));
            return;
        }
        ConcurrentHashMap<String, BannerSmashListener> concurrentHashMap = this.mBannerPlacementIdToSmashListener;
        Intrinsics.m151743i(placementId, "placementId");
        concurrentHashMap.put(placementId, listener);
        int i3 = WhenMappings.$EnumSwitchMapping$0[mInitState.ordinal()];
        if (i3 == 1) {
            listener.onBannerInitSuccess();
        } else {
            if (i3 == 2) {
                listener.onBannerInitFailed(ErrorBuilder.buildInitFailedError("SDK failed to init.", "Banner"));
                return;
            }
            Intrinsics.m151743i(appId, "appId");
            Intrinsics.m151743i(appKey, "appKey");
            initSdk(appId, appKey);
        }
    }

    @Override // com.json.mediationsdk.AbstractAdapter, com.json.mediationsdk.sdk.InterstitialAdapterInterface
    public void initInterstitialForBidding(@Nullable String ironsourceAppKey, @Nullable String userId, @NotNull JSONObject config, @NotNull InterstitialSmashListener listener) {
        Intrinsics.m151744j(config, "config");
        Intrinsics.m151744j(listener, "listener");
        String appId = config.optString(APP_ID_KEY);
        String appKey = config.optString("appKey");
        String placementId = config.optString("placementId");
        if (appId == null || appId.length() == 0) {
            IronLog.INTERNAL.error("Missing appId");
            listener.onInterstitialInitFailed(ErrorBuilder.buildInitFailedError("Missing params: appId", "Interstitial"));
            return;
        }
        if (appKey == null || appKey.length() == 0) {
            IronLog.INTERNAL.error("Missing appKey");
            listener.onInterstitialInitFailed(ErrorBuilder.buildInitFailedError("Missing params: appKey", "Interstitial"));
            return;
        }
        if (placementId == null || placementId.length() == 0) {
            IronLog.INTERNAL.error("Missing placementId");
            listener.onInterstitialInitFailed(ErrorBuilder.buildInitFailedError("Missing params: placementId", "Interstitial"));
            return;
        }
        ConcurrentHashMap<String, InterstitialSmashListener> concurrentHashMap = this.mInterstitialPlacementIdToSmashListener;
        Intrinsics.m151743i(placementId, "placementId");
        concurrentHashMap.put(placementId, listener);
        int i3 = WhenMappings.$EnumSwitchMapping$0[mInitState.ordinal()];
        if (i3 == 1) {
            listener.onInterstitialInitSuccess();
        } else {
            if (i3 == 2) {
                listener.onInterstitialInitFailed(ErrorBuilder.buildInitFailedError("SDK failed to init.", "Interstitial"));
                return;
            }
            Intrinsics.m151743i(appId, "appId");
            Intrinsics.m151743i(appKey, "appKey");
            initSdk(appId, appKey);
        }
    }

    @Override // com.json.mediationsdk.AbstractAdapter, com.json.mediationsdk.sdk.RewardedVideoAdapterInterface
    public void initRewardedVideoWithCallback(@Nullable String ironsourceAppKey, @Nullable String userId, @NotNull JSONObject config, @NotNull RewardedVideoSmashListener listener) {
        Intrinsics.m151744j(config, "config");
        Intrinsics.m151744j(listener, "listener");
        String appId = config.optString(APP_ID_KEY);
        String appKey = config.optString("appKey");
        String placementId = config.optString("placementId");
        if (appId == null || appId.length() == 0) {
            IronLog.INTERNAL.error("Missing appId");
            listener.onRewardedVideoInitFailed(ErrorBuilder.buildInitFailedError("Missing params: appId", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
            return;
        }
        if (appKey == null || appKey.length() == 0) {
            IronLog.INTERNAL.error("Missing appKey");
            listener.onRewardedVideoInitFailed(ErrorBuilder.buildInitFailedError("Missing params: appKey", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
            return;
        }
        if (placementId == null || placementId.length() == 0) {
            IronLog.INTERNAL.error("Missing placementId");
            listener.onRewardedVideoInitFailed(ErrorBuilder.buildInitFailedError("Missing params: placementId", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
            return;
        }
        ConcurrentHashMap<String, RewardedVideoSmashListener> concurrentHashMap = this.mRewardedVideoPlacementIdToSmashListener;
        Intrinsics.m151743i(placementId, "placementId");
        concurrentHashMap.put(placementId, listener);
        int i3 = WhenMappings.$EnumSwitchMapping$0[mInitState.ordinal()];
        if (i3 == 1) {
            listener.onRewardedVideoInitSuccess();
        } else {
            if (i3 == 2) {
                listener.onRewardedVideoInitFailed(ErrorBuilder.buildInitFailedError("SDK failed to init.", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                return;
            }
            Intrinsics.m151743i(appId, "appId");
            Intrinsics.m151743i(appKey, "appKey");
            initSdk(appId, appKey);
        }
    }

    @Override // com.json.mediationsdk.AbstractAdapter, com.json.mediationsdk.sdk.InterstitialAdapterInterface
    public boolean isInterstitialReady(@NotNull JSONObject config) {
        Intrinsics.m151744j(config, "config");
        return Intrinsics.m151739e(this.mInterstitialPlacementIdToAdAvailability.get(config.optString("placementId")), Boolean.TRUE);
    }

    public final boolean isNoFillError(@Nullable String errorString) {
        return errorString != null && StringsKt.m158007W(errorString, MINTERGRAL_NO_FILL_EXCEPTION_RETURN_EMPTY, false, 2, null);
    }

    @Override // com.json.mediationsdk.AbstractAdapter, com.json.mediationsdk.sdk.RewardedVideoAdapterInterface
    public boolean isRewardedVideoAvailable(@NotNull JSONObject config) {
        Intrinsics.m151744j(config, "config");
        return Intrinsics.m151739e(this.mRewardedVideoPlacementIdToAdAvailability.get(config.optString("placementId")), Boolean.TRUE);
    }

    @Override // com.json.mediationsdk.AbstractAdapter
    public boolean isUsingActivityBeforeImpression(@NotNull IronSource.AD_UNIT adUnit) {
        Intrinsics.m151744j(adUnit, "adUnit");
        return false;
    }

    @Override // com.json.mediationsdk.AbstractAdapter, com.json.mediationsdk.sdk.BannerAdapterInterface
    public void loadBannerForBidding(@NotNull JSONObject config, @Nullable JSONObject adData, @Nullable String serverData, @Nullable IronSourceBannerLayout banner, @NotNull BannerSmashListener listener) {
    }

    @Override // com.json.mediationsdk.AbstractAdapter, com.json.mediationsdk.sdk.InterstitialAdapterInterface
    public void loadInterstitialForBidding(@NotNull JSONObject config, @Nullable JSONObject adData, @Nullable final String serverData, @NotNull InterstitialSmashListener listener) {
        Intrinsics.m151744j(config, "config");
        Intrinsics.m151744j(listener, "listener");
        final String placementId = config.optString("placementId");
        final String strOptString = config.optString("unitId");
        if (strOptString == null || strOptString.length() == 0) {
            IronLog.INTERNAL.error("Missing unitId");
            listener.onInterstitialAdLoadFailed(ErrorBuilder.buildLoadFailedError("Missing params: unitId"));
            return;
        }
        ConcurrentHashMap<String, MBBidNewInterstitialHandler> concurrentHashMap = mInterstitialPlacementIdToAd;
        if (concurrentHashMap.get(placementId) != null) {
            String str = "Mintegral can't load multiple interstitial ads for the same placementId - " + placementId + ", skipping load attempt since there is a loaded interstitial ad for this placementId";
            IronLog.INTERNAL.info(str);
            listener.onInterstitialAdLoadFailed(ErrorBuilder.buildLoadFailedError(str));
            return;
        }
        ConcurrentHashMap<String, Boolean> concurrentHashMap2 = this.mInterstitialPlacementIdToAdAvailability;
        Intrinsics.m151743i(placementId, "placementId");
        concurrentHashMap2.put(placementId, Boolean.FALSE);
        MintegralInterstitialListener mintegralInterstitialListener = new MintegralInterstitialListener(placementId, new WeakReference(listener), new WeakReference(this));
        this.mInterstitialPlacementIdToAdListener.put(placementId, mintegralInterstitialListener);
        final MBBidNewInterstitialHandler mBBidNewInterstitialHandler = new MBBidNewInterstitialHandler(ContextProvider.getInstance().getApplicationContext(), placementId, strOptString);
        mBBidNewInterstitialHandler.setInterstitialVideoListener(mintegralInterstitialListener);
        concurrentHashMap.put(placementId, mBBidNewInterstitialHandler);
        AbstractAdapter.postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.mintegral.e
            @Override // java.lang.Runnable
            public final void run() {
                MintegralAdapter.loadInterstitialForBidding$lambda$5(placementId, strOptString, serverData, mBBidNewInterstitialHandler);
            }
        });
    }

    @Override // com.json.mediationsdk.AbstractAdapter, com.json.mediationsdk.sdk.RewardedVideoAdapterInterface
    public void loadRewardedVideoForBidding(@NotNull JSONObject config, @Nullable JSONObject adData, @Nullable final String serverData, @NotNull RewardedVideoSmashListener listener) {
        Intrinsics.m151744j(config, "config");
        Intrinsics.m151744j(listener, "listener");
        final String placementId = config.optString("placementId");
        final String strOptString = config.optString("unitId");
        if (strOptString == null || strOptString.length() == 0) {
            IronLog.INTERNAL.error("Missing unitId");
            listener.onRewardedVideoAvailabilityChanged(false);
            return;
        }
        ConcurrentHashMap<String, Boolean> concurrentHashMap = this.mRewardedVideoPlacementIdToAdAvailability;
        Intrinsics.m151743i(placementId, "placementId");
        concurrentHashMap.put(placementId, Boolean.FALSE);
        MintergralRewardedVideoListener mintergralRewardedVideoListener = new MintergralRewardedVideoListener(placementId, new WeakReference(listener), new WeakReference(this));
        this.mRewardedVideoPlacementIdToAdListener.put(placementId, mintergralRewardedVideoListener);
        final MBBidRewardVideoHandler mBBidRewardVideoHandler = new MBBidRewardVideoHandler(ContextProvider.getInstance().getApplicationContext(), placementId, strOptString);
        mBBidRewardVideoHandler.setRewardVideoListener(mintergralRewardedVideoListener);
        this.mRewardedVideoPlacementIdToAd.put(placementId, mBBidRewardVideoHandler);
        AbstractAdapter.postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.mintegral.b
            @Override // java.lang.Runnable
            public final void run() {
                MintegralAdapter.loadRewardedVideoForBidding$lambda$3(placementId, strOptString, serverData, mBBidRewardVideoHandler);
            }
        });
    }

    @Override // com.json.mediationsdk.AbstractAdapter, com.json.mediationsdk.INetworkInitCallbackListener
    public void onNetworkInitCallbackFailed(@Nullable String error) {
        for (Map.Entry<String, RewardedVideoSmashListener> entry : this.mRewardedVideoPlacementIdToSmashListener.entrySet()) {
            Intrinsics.m151743i(entry, "mRewardedVideoPlacementIdToSmashListener.entries");
            entry.getValue().onRewardedVideoInitFailed(ErrorBuilder.buildInitFailedError("failed to init: " + error, IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
        }
        for (Map.Entry<String, InterstitialSmashListener> entry2 : this.mInterstitialPlacementIdToSmashListener.entrySet()) {
            Intrinsics.m151743i(entry2, "mInterstitialPlacementIdToSmashListener.entries");
            entry2.getValue().onInterstitialInitFailed(ErrorBuilder.buildInitFailedError("failed to init: " + error, "Interstitial"));
        }
        for (Map.Entry<String, BannerSmashListener> entry3 : this.mBannerPlacementIdToSmashListener.entrySet()) {
            Intrinsics.m151743i(entry3, "mBannerPlacementIdToSmashListener.entries");
            entry3.getValue().onBannerInitFailed(ErrorBuilder.buildInitFailedError("failed to init: " + error, "Banner"));
        }
    }

    @Override // com.json.mediationsdk.AbstractAdapter, com.json.mediationsdk.INetworkInitCallbackListener
    public void onNetworkInitCallbackSuccess() {
        for (Map.Entry<String, RewardedVideoSmashListener> entry : this.mRewardedVideoPlacementIdToSmashListener.entrySet()) {
            Intrinsics.m151743i(entry, "mRewardedVideoPlacementIdToSmashListener.entries");
            entry.getValue().onRewardedVideoInitSuccess();
        }
        for (Map.Entry<String, InterstitialSmashListener> entry2 : this.mInterstitialPlacementIdToSmashListener.entrySet()) {
            Intrinsics.m151743i(entry2, "mInterstitialPlacementIdToSmashListener.entries");
            entry2.getValue().onInterstitialInitSuccess();
        }
        for (Map.Entry<String, BannerSmashListener> entry3 : this.mBannerPlacementIdToSmashListener.entrySet()) {
            Intrinsics.m151743i(entry3, "mBannerPlacementIdToSmashListener.entries");
            entry3.getValue().onBannerInitSuccess();
        }
    }

    @Override // com.json.mediationsdk.AbstractAdapter, com.json.mediationsdk.sdk.ReleaseMemoryAdapterInterface
    public void releaseMemory(@NotNull IronSource.AD_UNIT adUnit, @Nullable JSONObject config) {
        Intrinsics.m151744j(adUnit, "adUnit");
        int i3 = WhenMappings.$EnumSwitchMapping$1[adUnit.ordinal()];
        if (i3 == 1) {
            this.mRewardedVideoPlacementIdToSmashListener.clear();
            this.mRewardedVideoPlacementIdToAd.clear();
            this.mRewardedVideoPlacementIdToAdListener.clear();
            this.mRewardedVideoPlacementIdToAdAvailability.clear();
            return;
        }
        if (i3 == 2) {
            this.mInterstitialPlacementIdToSmashListener.clear();
            mInterstitialPlacementIdToAd.clear();
            this.mInterstitialPlacementIdToAdListener.clear();
            this.mInterstitialPlacementIdToAdAvailability.clear();
            return;
        }
        if (i3 != 3) {
            return;
        }
        for (final MBBannerView mBBannerView : this.mBannerPlacementIdToAdView.values()) {
            AbstractAdapter.postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.mintegral.h
                @Override // java.lang.Runnable
                public final void run() {
                    MintegralAdapter.releaseMemory$lambda$9(mBBannerView, this);
                }
            });
        }
        this.mBannerPlacementIdToSmashListener.clear();
        this.mBannerPlacementIdToLayout.clear();
        this.mBannerPlacementIdToAdListener.clear();
        this.mBannerPlacementIdToAdView.clear();
    }

    @Override // com.json.mediationsdk.AbstractAdapter
    protected void setConsent(boolean consent) {
        int i3 = WhenMappings.$EnumSwitchMapping$0[mInitState.ordinal()];
        if (i3 == 3) {
            this.consentCollectingUserData = Boolean.valueOf(consent);
            return;
        }
        if (i3 != 4) {
            return;
        }
        MBridgeSDKImpl mBridgeSDK = MBridgeSDKFactory.getMBridgeSDK();
        Intrinsics.m151743i(mBridgeSDK, "getMBridgeSDK()");
        IronLog.ADAPTER_API.verbose("setConsentStatus consentStatus = " + (consent ? 1 : 0));
        mBridgeSDK.setConsentStatus(ContextProvider.getInstance().getApplicationContext(), consent ? 1 : 0);
    }

    @Override // com.json.mediationsdk.AbstractAdapter
    protected void setMetaData(@NotNull String key, @NotNull List<String> values) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(values, "values");
        if (values.isEmpty()) {
            return;
        }
        String str = values.get(0);
        IronLog.ADAPTER_API.verbose("key = " + key + ", value = " + str);
        if (MetaDataUtils.isValidCCPAMetaData(key, str)) {
            setCCPAValue(MetaDataUtils.getMetaDataBooleanValue(str));
            return;
        }
        String valueForType = MetaDataUtils.formatValueForType(str, MetaData.MetaDataValueTypes.META_DATA_VALUE_BOOLEAN);
        Intrinsics.m151743i(valueForType, "formatValueForType(value….META_DATA_VALUE_BOOLEAN)");
        if (isCOPPAMetaData(key, valueForType)) {
            setCOPPAValue(MetaDataUtils.getMetaDataBooleanValue(valueForType));
        }
    }

    @Override // com.json.mediationsdk.AbstractAdapter, com.json.mediationsdk.sdk.InterstitialAdapterInterface
    public void showInterstitial(@NotNull final JSONObject config, @NotNull final InterstitialSmashListener listener) {
        Intrinsics.m151744j(config, "config");
        Intrinsics.m151744j(listener, "listener");
        final String strOptString = config.optString("placementId");
        AbstractAdapter.postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.mintegral.f
            @Override // java.lang.Runnable
            public final void run() {
                MintegralAdapter.showInterstitial$lambda$6(this.f95843b, config, strOptString, listener);
            }
        });
    }

    @Override // com.json.mediationsdk.AbstractAdapter, com.json.mediationsdk.sdk.RewardedVideoAdapterInterface
    public void showRewardedVideo(@NotNull final JSONObject config, @NotNull final RewardedVideoSmashListener listener) {
        Intrinsics.m151744j(config, "config");
        Intrinsics.m151744j(listener, "listener");
        final String strOptString = config.optString("placementId");
        AbstractAdapter.postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.mintegral.d
            @Override // java.lang.Runnable
            public final void run() {
                MintegralAdapter.showRewardedVideo$lambda$4(this.f95835b, config, strOptString, listener);
            }
        });
    }

    public final void updateInterstitialAvailability(@NotNull String placementId, boolean isAvailable) {
        Intrinsics.m151744j(placementId, "placementId");
        this.mInterstitialPlacementIdToAdAvailability.put(placementId, Boolean.valueOf(isAvailable));
    }

    public final void updateRewardedVideoAvailability(@NotNull String placementId, boolean isAvailable) {
        Intrinsics.m151744j(placementId, "placementId");
        this.mRewardedVideoPlacementIdToAdAvailability.put(placementId, Boolean.valueOf(isAvailable));
    }
}
