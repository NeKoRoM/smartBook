package com.json.adapters.yandex.banner;

import android.content.Context;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.C13387d6;
import com.json.C13467f5;
import com.json.C14170v8;
import com.json.adapters.yandex.YandexAdapter;
import com.json.adapters.yandex.banner.YandexBannerAdapter;
import com.json.environment.ContextProvider;
import com.json.mediationsdk.AdapterUtils;
import com.json.mediationsdk.C13775l;
import com.json.mediationsdk.ISBannerSize;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.IronSourceBannerLayout;
import com.json.mediationsdk.adapter.AbstractBannerAdapter;
import com.json.mediationsdk.bidding.BiddingDataCallback;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.sdk.BannerSmashListener;
import com.json.mediationsdk.utils.ErrorBuilder;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.yandex.mobile.ads.banner.BannerAdSize;
import com.yandex.mobile.ads.banner.BannerAdView;
import com.yandex.mobile.ads.common.AdRequest;
import com.yandex.mobile.ads.common.AdType;
import com.yandex.mobile.ads.common.BidderTokenRequestConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0002\u0010\u0004J\"\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u0013\u001a\u00020\fH\u0002J\u0014\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002J,\u0010\u0018\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\bH\u0016J4\u0010\u001d\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u001c\u001a\u00020\bH\u0016J\b\u0010!\u001a\u00020\fH\u0016J\u001a\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020$2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u0015\u0010%\u001a\u00020\f2\u0006\u0010&\u001a\u00020\u0006H\u0000¢\u0006\u0002\b'R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, m150671d2 = {"Lcom/ironsource/adapters/yandex/banner/YandexBannerAdapter;", "Lcom/ironsource/mediationsdk/adapter/AbstractBannerAdapter;", "Lcom/ironsource/adapters/yandex/YandexAdapter;", "adapter", "(Lcom/ironsource/adapters/yandex/YandexAdapter;)V", "mAdView", "Lcom/yandex/mobile/ads/banner/BannerAdView;", "mSmashListener", "Lcom/ironsource/mediationsdk/sdk/BannerSmashListener;", "mYandexAdListener", "Lcom/ironsource/adapters/yandex/banner/YandexBannerAdListener;", "collectBannerBiddingData", "", "config", "Lorg/json/JSONObject;", "adData", "biddingDataCallback", "Lcom/ironsource/mediationsdk/bidding/BiddingDataCallback;", C14170v8.g.f104086R, "destroyBannerViewAd", "getBannerSize", "Lcom/yandex/mobile/ads/banner/BannerAdSize;", C13387d6.f99839u, "Lcom/ironsource/mediationsdk/ISBannerSize;", "initBannerForBidding", "appKey", "", "userId", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "loadBannerForBidding", C13467f5.f100131r, "banner", "Lcom/ironsource/mediationsdk/IronSourceBannerLayout;", "onNetworkInitCallbackSuccess", "releaseMemory", "adUnit", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "setBannerView", "bannerAdView", "setBannerView$yandexadapter_release", "yandexadapter_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class YandexBannerAdapter extends AbstractBannerAdapter<YandexAdapter> {

    @Nullable
    private BannerAdView mAdView;

    @Nullable
    private BannerSmashListener mSmashListener;

    @Nullable
    private YandexBannerAdListener mYandexAdListener;

    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[YandexAdapter.InitState.values().length];
            try {
                iArr[YandexAdapter.InitState.INIT_STATE_SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[YandexAdapter.InitState.INIT_STATE_NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[YandexAdapter.InitState.INIT_STATE_IN_PROGRESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YandexBannerAdapter(@NotNull YandexAdapter adapter) {
        super(adapter);
        Intrinsics.m151744j(adapter, "adapter");
    }

    private final void destroyBannerViewAd() {
        postOnUIThread(new Runnable() { // from class: b0.b
            @Override // java.lang.Runnable
            public final void run() {
                YandexBannerAdapter.destroyBannerViewAd$lambda$4(this.f49660b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void destroyBannerViewAd$lambda$4(YandexBannerAdapter this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        BannerAdView bannerAdView = this$0.mAdView;
        if (bannerAdView != null) {
            bannerAdView.setBannerAdEventListener(null);
        }
        BannerAdView bannerAdView2 = this$0.mAdView;
        if (bannerAdView2 != null) {
            bannerAdView2.destroy();
        }
        this$0.mAdView = null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final BannerAdSize getBannerSize(ISBannerSize bannerSize) {
        if (bannerSize == null) {
            IronLog.INTERNAL.verbose("Banner size is null");
            return null;
        }
        Context context = ContextProvider.getInstance().getApplicationContext();
        String description = bannerSize.getDescription();
        if (description == null) {
            return null;
        }
        switch (description.hashCode()) {
            case -387072689:
                if (!description.equals(C13775l.f101744c)) {
                    return null;
                }
                BannerAdSize.Companion companion = BannerAdSize.INSTANCE;
                Intrinsics.m151743i(context, "context");
                return companion.fixedSize(context, 300, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED);
            case 72205083:
                if (!description.equals(C13775l.f101743b)) {
                    return null;
                }
                BannerAdSize.Companion companion2 = BannerAdSize.INSTANCE;
                Intrinsics.m151743i(context, "context");
                return companion2.fixedSize(context, 320, 90);
            case 79011241:
                if (!description.equals(C13775l.f101746e)) {
                    return null;
                }
                if (AdapterUtils.isLargeScreen(context)) {
                    BannerAdSize.Companion companion3 = BannerAdSize.INSTANCE;
                    Intrinsics.m151743i(context, "context");
                    return companion3.fixedSize(context, 728, 90);
                }
                BannerAdSize.Companion companion4 = BannerAdSize.INSTANCE;
                Intrinsics.m151743i(context, "context");
                return companion4.fixedSize(context, 320, 50);
            case 1951953708:
                if (!description.equals(C13775l.f101742a)) {
                    return null;
                }
                BannerAdSize.Companion companion5 = BannerAdSize.INSTANCE;
                Intrinsics.m151743i(context, "context");
                return companion5.fixedSize(context, 320, 50);
            case 1999208305:
                if (!description.equals(C13775l.f101747f)) {
                    return null;
                }
                int width = bannerSize.getWidth();
                int height = bannerSize.getHeight();
                BannerAdSize.Companion companion6 = BannerAdSize.INSTANCE;
                Intrinsics.m151743i(context, "context");
                return companion6.fixedSize(context, width, height);
            default:
                return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadBannerForBidding$lambda$0(IronSourceBannerLayout ironSourceBannerLayout, BannerSmashListener bannerSmashListener, YandexBannerAdapter yandexBannerAdapter, BannerAdView bannerAdView, AdRequest adRequest) {
    }

    @Override // com.json.mediationsdk.adapter.AbstractBannerAdapter, com.json.mediationsdk.sdk.BannerAdapterInterface
    public void collectBannerBiddingData(@NotNull JSONObject config, @Nullable JSONObject adData, @NotNull BiddingDataCallback biddingDataCallback) {
        Intrinsics.m151744j(config, "config");
        Intrinsics.m151744j(biddingDataCallback, "biddingDataCallback");
        BidderTokenRequestConfiguration.Builder builder = new BidderTokenRequestConfiguration.Builder(AdType.BANNER);
        if (adData != null) {
            Object objOpt = adData.opt("bannerLayout");
            Intrinsics.m151742h(objOpt, "null cannot be cast to non-null type com.ironsource.mediationsdk.IronSourceBannerLayout");
            BannerAdSize bannerSize = getBannerSize(((IronSourceBannerLayout) objOpt).getSize());
            if (bannerSize != null) {
                builder.setBannerAdSize(bannerSize);
            }
        }
        builder.setParameters(getAdapter().getConfigParams());
        getAdapter().collectBiddingData(biddingDataCallback, builder.build());
    }

    @Override // com.json.mediationsdk.adapter.AbstractBannerAdapter, com.json.mediationsdk.sdk.BannerAdapterInterface
    public void destroyBanner(@NotNull JSONObject config) {
        Intrinsics.m151744j(config, "config");
        IronLog.ADAPTER_API.verbose();
        destroyBannerViewAd();
    }

    @Override // com.json.mediationsdk.adapter.AbstractBannerAdapter, com.json.mediationsdk.sdk.BannerAdapterInterface
    public void initBannerForBidding(@Nullable String appKey, @Nullable String userId, @NotNull JSONObject config, @NotNull BannerSmashListener listener) {
        Intrinsics.m151744j(config, "config");
        Intrinsics.m151744j(listener, "listener");
        YandexAdapter.Companion companion = YandexAdapter.INSTANCE;
        String appIdKey = companion.getAppIdKey();
        String configStringValueFromKey = getConfigStringValueFromKey(config, appIdKey);
        if (configStringValueFromKey.length() == 0) {
            IronLog.INTERNAL.error(getAdUnitIdMissingErrorString(appIdKey));
            listener.onBannerInitFailed(ErrorBuilder.buildInitFailedError(getAdUnitIdMissingErrorString(appIdKey), "Banner"));
            return;
        }
        String adUnitIdKey = companion.getAdUnitIdKey();
        String configStringValueFromKey2 = getConfigStringValueFromKey(config, adUnitIdKey);
        if (configStringValueFromKey2.length() == 0) {
            IronLog.INTERNAL.error(getAdUnitIdMissingErrorString(adUnitIdKey));
            listener.onBannerInitFailed(ErrorBuilder.buildInitFailedError(getAdUnitIdMissingErrorString(adUnitIdKey), "Banner"));
            return;
        }
        IronLog.ADAPTER_API.verbose("appId = " + configStringValueFromKey + ", adUnitId = " + configStringValueFromKey2);
        this.mSmashListener = listener;
        int i3 = WhenMappings.$EnumSwitchMapping$0[getAdapter().getInitState().ordinal()];
        if (i3 == 1) {
            listener.onBannerInitSuccess();
        } else if (i3 == 2 || i3 == 3) {
            getAdapter().initSdk(configStringValueFromKey);
        }
    }

    @Override // com.json.mediationsdk.adapter.AbstractBannerAdapter, com.json.mediationsdk.sdk.BannerAdapterInterface
    public void loadBannerForBidding(@NotNull JSONObject config, @Nullable JSONObject adData, @Nullable String serverData, @NotNull IronSourceBannerLayout banner, @NotNull BannerSmashListener listener) {
    }

    @Override // com.json.mediationsdk.adapter.AbstractAdUnitAdapter, com.json.mediationsdk.INetworkInitCallbackListener
    public void onNetworkInitCallbackSuccess() {
        BannerSmashListener bannerSmashListener = this.mSmashListener;
        if (bannerSmashListener != null) {
            bannerSmashListener.onBannerInitSuccess();
        }
    }

    @Override // com.json.mediationsdk.sdk.ReleaseMemoryAdapterInterface
    public void releaseMemory(@NotNull IronSource.AD_UNIT adUnit, @Nullable JSONObject config) {
        Intrinsics.m151744j(adUnit, "adUnit");
        IronLog.INTERNAL.verbose("adUnit = " + adUnit);
        destroyBannerViewAd();
        this.mYandexAdListener = null;
        this.mSmashListener = null;
    }

    public final void setBannerView$yandexadapter_release(@NotNull BannerAdView bannerAdView) {
        Intrinsics.m151744j(bannerAdView, "bannerAdView");
        this.mAdView = bannerAdView;
    }
}
