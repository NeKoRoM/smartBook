package com.json;

import android.app.Activity;
import android.content.Context;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.mediationsdk.C13747c;
import com.json.mediationsdk.C13784p;
import com.json.mediationsdk.ISBannerSize;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.IronSourceBannerLayout;
import com.json.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.json.mediationsdk.adunit.adapter.internal.AdapterBaseWrapper;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.model.NetworkSettings;
import com.json.mediationsdk.model.Placement;
import com.json.mediationsdk.sdk.LevelPlayBannerListener;
import com.json.mediationsdk.sdk.LevelPlayInterstitialListener;
import com.json.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener;
import com.json.mediationsdk.utils.IronSourceUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.zs */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b0\u00101J\u001a\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0002J\u0010\u0010\t\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0007J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0007J\u0010\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010\t\u001a\u00020\u0005J\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\f0\u000bJ\u0006\u0010\n\u001a\u00020\u0005J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eJ\u0010\u0010\u0006\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010J\u0010\u0010\u0006\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0013J\u0010\u0010\u0006\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0014J\u0016\u0010\u0006\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017J\u0006\u0010\u0006\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u0012J\u0010\u0010\u0006\u001a\u00020\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bJ\u000e\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001dJ\u0016\u0010\u0006\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00020\u0015J\u0006\u0010\u001f\u001a\u00020\u0012J\u0006\u0010 \u001a\u00020\u000eJ\u0010\u0010\u0006\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!J\u0006\u0010#\u001a\u00020\u0012J\u0006\u0010$\u001a\u00020\u000eJ\u0010\u0010\t\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!J \u0010\u0006\u001a\u00020(2\b\u0010%\u001a\u0004\u0018\u00010\u00022\u0006\u0010&\u001a\u00020\u00192\u0006\u0010'\u001a\u00020\u0019J\u0016\u0010\u0006\u001a\u00020*2\u0006\u0010\"\u001a\u00020!2\u0006\u0010)\u001a\u00020(J\u0010\u0010\t\u001a\u00020\u00122\b\u0010+\u001a\u0004\u0018\u00010*J\u0010\u0010\u0006\u001a\u00020\u00122\b\u0010+\u001a\u0004\u0018\u00010*J\u000e\u0010\t\u001a\u00020\u00122\u0006\u0010,\u001a\u00020\u0002J\u0016\u0010\u0006\u001a\u00020\u00122\u0006\u0010-\u001a\u00020\u00192\u0006\u0010.\u001a\u00020\u0005J\u000e\u0010\u0006\u001a\u00020\u00022\u0006\u0010/\u001a\u00020\u0002¨\u00062"}, m150671d2 = {"Lcom/ironsource/zs;", "", "", C13960qs.f102758c, "sdkVersion", "Lorg/json/JSONObject;", "a", "Landroid/content/Context;", "context", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "Ljava/util/concurrent/ConcurrentHashMap;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "", "isDemandOnlyMode", "Lcom/ironsource/mediationsdk/sdk/LevelPlayInterstitialListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "Lcom/ironsource/mediationsdk/sdk/LevelPlayRewardedVideoBaseListener;", "Lcom/ironsource/mediationsdk/sdk/LevelPlayBannerListener;", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "adUnit", "Lcom/ironsource/ts;", "loadAdConfig", "", "i", "Lcom/ironsource/mediationsdk/model/Placement;", "placement", "Lcom/ironsource/mediationsdk/model/NetworkSettings;", "networkSettings", "g", "e", "Landroid/app/Activity;", "activity", "h", "f", "description", "width", "height", "Lcom/ironsource/mediationsdk/ISBannerSize;", "size", "Lcom/ironsource/mediationsdk/IronSourceBannerLayout;", "banner", PglCryptUtils.KEY_MESSAGE, "eventId", "data", C14170v8.h.f104159W, "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C14338zs {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C14338zs f104944a = new C14338zs();

    private C14338zs() {
    }

    /* JADX INFO: renamed from: a */
    private final JSONObject m99232a(String adapterVersion, String sdkVersion) {
        return new JSONObject(MapsKt.m151210o(TuplesKt.m150704a(C13960qs.f102758c, adapterVersion), TuplesKt.m150704a("sdkVersion", sdkVersion)));
    }

    /* JADX INFO: renamed from: a */
    public final int m99233a() {
        return C13439el.INSTANCE.m94448d().mo94422f().mo93934j();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ISBannerSize m99234a(@Nullable String description, int width, int height) {
        return new ISBannerSize(description, width, height);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final IronSourceBannerLayout m99235a(@NotNull Activity activity, @NotNull ISBannerSize size) {
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(size, "size");
        IronSourceBannerLayout ironSourceBannerLayoutM96630b = C13784p.m96581m().m96630b(activity, size);
        Intrinsics.m151743i(ironSourceBannerLayoutM96630b, "getInstance().createBanner(activity, size)");
        return ironSourceBannerLayoutM96630b;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m99236a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        return C14165v3.m98615a(context, m99254c(context));
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m99237a(@NotNull NetworkSettings networkSettings) {
        Intrinsics.m151744j(networkSettings, "networkSettings");
        String providerDefaultInstance = networkSettings.getProviderDefaultInstance();
        return providerDefaultInstance == null ? new String() : providerDefaultInstance;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m99238a(@Nullable Placement placement) {
        String placementName;
        return (placement == null || (placementName = placement.getPlacementName()) == null) ? new String() : placementName;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m99239a(@NotNull String key) {
        List listO0;
        Intrinsics.m151744j(key, "key");
        try {
            if (StringsKt.m158007W(key, "-", false, 2, null)) {
                String str = (String) CollectionsKt.m151093G0(StringsKt.m157995O0(key, new String[]{"-"}, false, 0, 6, null));
                if (!StringsKt.m158007W(str, "_", false, 2, null)) {
                    return str;
                }
                listO0 = StringsKt.m157995O0(str, new String[]{"_"}, false, 0, 6, null);
            } else {
                if (!StringsKt.m158007W(key, "_", false, 2, null)) {
                    return key;
                }
                listO0 = StringsKt.m157995O0(key, new String[]{"_"}, false, 0, 6, null);
            }
            return (String) CollectionsKt.m151148u0(listO0);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.getMessage());
            return key;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final JSONObject m99240a(boolean isDemandOnlyMode) {
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(isDemandOnlyMode);
        Intrinsics.m151743i(mediationAdditionalData, "getMediationAdditionalData(isDemandOnlyMode)");
        return mediationAdditionalData;
    }

    /* JADX INFO: renamed from: a */
    public final void m99241a(int eventId, @NotNull JSONObject data) {
        Intrinsics.m151744j(data, "data");
        C13994rp.m97779i().mo94818a(new C13657kb(eventId, data));
    }

    /* JADX INFO: renamed from: a */
    public final void m99242a(@Nullable Activity activity) {
        if (activity != null) {
            IronSource.showInterstitial(activity);
        } else {
            IronSource.showInterstitial();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m99243a(@NotNull IronSource.AD_UNIT adUnit, @NotNull C14116ts loadAdConfig) {
        Intrinsics.m151744j(adUnit, "adUnit");
        Intrinsics.m151744j(loadAdConfig, "loadAdConfig");
        C13784p.m96581m().m96613a(adUnit, loadAdConfig);
    }

    /* JADX INFO: renamed from: a */
    public final void m99244a(@Nullable IronSourceBannerLayout banner) {
        IronSource.destroyBanner(banner);
    }

    /* JADX INFO: renamed from: a */
    public final void m99245a(@Nullable LevelPlayBannerListener listener) {
        C13732m5.m96006a().m96033b(listener);
    }

    /* JADX INFO: renamed from: a */
    public final void m99246a(@Nullable LevelPlayInterstitialListener listener) {
        C13514gf.m94830a().m94862b(listener);
    }

    /* JADX INFO: renamed from: a */
    public final void m99247a(@Nullable LevelPlayRewardedVideoBaseListener listener) {
        C14112to.m98407a().m98443b(listener);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m99248a(@NotNull NetworkSettings networkSettings, @NotNull IronSource.AD_UNIT adUnit) {
        Intrinsics.m151744j(networkSettings, "networkSettings");
        Intrinsics.m151744j(adUnit, "adUnit");
        return networkSettings.isBidder(adUnit);
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final String m99249b(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        return C14165v3.m98619b(context, m99254c(context));
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final JSONObject m99250b() {
        JSONObject jSONObjectM98937b = C14248xc.m98933a().m98937b();
        Intrinsics.m151743i(jSONObjectM98937b, "getProperties().toJSON()");
        return jSONObjectM98937b;
    }

    /* JADX INFO: renamed from: b */
    public final void m99251b(@Nullable Activity activity) {
        if (activity != null) {
            IronSource.showRewardedVideo(activity);
        } else {
            IronSource.showRewardedVideo();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m99252b(@Nullable IronSourceBannerLayout banner) {
        IronSource.loadBanner(banner);
    }

    /* JADX INFO: renamed from: b */
    public final void m99253b(@NotNull String message) {
        Intrinsics.m151744j(message, "message");
        IronLog.INTERNAL.error(message);
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final String m99254c(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        return C14165v3.m98626g(context);
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final JSONObject m99255c() {
        JSONObject jSONObject = new JSONObject();
        try {
            ConcurrentHashMap<String, AdapterBaseWrapper> networkAdaptersMap = C13747c.m96225b().m96242d();
            Intrinsics.m151743i(networkAdaptersMap, "networkAdaptersMap");
            for (Map.Entry<String, AdapterBaseWrapper> entry : networkAdaptersMap.entrySet()) {
                if (entry.getValue().getAdapterBaseInterface() != null) {
                    C14338zs c14338zs = f104944a;
                    String key = entry.getKey();
                    Intrinsics.m151743i(key, "entry.key");
                    String strM99239a = c14338zs.m99239a(key);
                    AdapterBaseInterface adapterBaseInterface = entry.getValue().getAdapterBaseInterface();
                    Intrinsics.m151743i(adapterBaseInterface, "entry.value.adapterBaseInterface");
                    String adapterVersion = adapterBaseInterface.getAdapterVersion();
                    Intrinsics.m151743i(adapterVersion, "adapterBaseInterface.adapterVersion");
                    jSONObject.putOpt(strM99239a, c14338zs.m99232a(adapterVersion, adapterBaseInterface.getNetworkSDKVersion()));
                }
            }
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
        }
        return jSONObject;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final ConcurrentHashMap<String, List<String>> m99256d() {
        ConcurrentHashMap<String, List<String>> concurrentHashMap = new ConcurrentHashMap<>();
        concurrentHashMap.putAll(C13747c.m96225b().m96241c());
        concurrentHashMap.putAll(C13709lj.m95904b().m95909c());
        return concurrentHashMap;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m99257e() {
        return IronSource.isInterstitialReady();
    }

    /* JADX INFO: renamed from: f */
    public final boolean m99258f() {
        return IronSource.isRewardedVideoAvailable();
    }

    /* JADX INFO: renamed from: g */
    public final void m99259g() {
        IronSource.loadInterstitial();
    }

    /* JADX INFO: renamed from: h */
    public final void m99260h() {
        IronSource.loadRewardedVideo();
    }

    /* JADX INFO: renamed from: i */
    public final void m99261i() {
        C13784p.m96581m().m96598R();
    }
}
