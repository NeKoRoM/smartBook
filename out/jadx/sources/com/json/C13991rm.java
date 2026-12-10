package com.json;

import com.json.mediationsdk.model.NetworkSettings;
import com.json.mediationsdk.utils.IronSourceUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.mediation.LevelPlay;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.rm */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u00102\u001a\u00020\u0016¢\u0006\u0004\b3\u00104J\u0010\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0000R\u0017\u0010\n\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\u000b\u0010\tR\u0017\u0010\u000f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\tR\u0017\u0010\u0012\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0007\u001a\u0004\b\u0011\u0010\tR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0007\u001a\u0004\b\u0014\u0010\tR\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\r\u0010\u0019R%\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0006\u0010\u001eR\u0017\u0010!\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b \u0010\tR\u0017\u0010\"\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\u0004\u0010\tR\u0017\u0010'\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b%\u0010&R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010(R\u001b\u0010,\u001a\u00020)8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010*\u001a\u0004\b\u0017\u0010+R\u0011\u0010.\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b-\u0010\u0019R\u0011\u0010/\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0019R\u0011\u00100\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0019R\u0011\u00101\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0019¨\u00065"}, m150671d2 = {"Lcom/ironsource/rm;", "", "parentProvider", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "a", "Ljava/lang/String;", "j", "()Ljava/lang/String;", "providerName", "i", "providerInstanceName", "c", "l", "providerTypeForReflection", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "h", C14073sm.f103580e, "e", CampaignEx.JSON_KEY_AD_K, C14073sm.f103581f, "Lorg/json/JSONObject;", "f", "Lorg/json/JSONObject;", "()Lorg/json/JSONObject;", "applicationSettings", "", "g", "Ljava/util/Map;", "()Ljava/util/Map;", "adFormatSettings", C13832nb.f102296q, "subProviderId", "adSourceNameForEvents", "", "Z", "o", "()Z", "isMultipleInstances", "Lcom/ironsource/rm;", "Lcom/ironsource/mediationsdk/model/NetworkSettings;", "Lkotlin/Lazy;", "()Lcom/ironsource/mediationsdk/model/NetworkSettings;", "legacyNetworkSettings", "m", "rewardedSettings", "interstitialSettings", "bannerSettings", "nativeAdSettings", "networkSettings", "<init>", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C13991rm {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String providerName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final String providerInstanceName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final String providerTypeForReflection;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final String providerDefaultInstance;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    private final String providerNetworkKey;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    private final JSONObject applicationSettings;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final Map<String, JSONObject> adFormatSettings;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final String subProviderId;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final String adSourceNameForEvents;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final boolean isMultipleInstances;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @Nullable
    private C13991rm parentProvider;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    private final Lazy legacyNetworkSettings;

    /* JADX INFO: renamed from: com.ironsource.rm$a */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Lcom/ironsource/mediationsdk/model/NetworkSettings;", "a", "()Lcom/ironsource/mediationsdk/model/NetworkSettings;"}, m150672k = 3, m150673mv = {1, 8, 0})
    static final class a extends Lambda implements Function0<NetworkSettings> {
        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final NetworkSettings invoke() {
            String providerName = C13991rm.this.getProviderName();
            String providerTypeForReflection = C13991rm.this.getProviderTypeForReflection();
            String providerDefaultInstance = C13991rm.this.getProviderDefaultInstance();
            String providerNetworkKey = C13991rm.this.getProviderNetworkKey();
            JSONObject applicationSettings = C13991rm.this.getApplicationSettings();
            C13991rm c13991rm = C13991rm.this.parentProvider;
            JSONObject jSONObjectMergeJsons = IronSourceUtils.mergeJsons(applicationSettings, c13991rm != null ? c13991rm.getApplicationSettings() : null);
            JSONObject jSONObjectM97771m = C13991rm.this.m97771m();
            C13991rm c13991rm2 = C13991rm.this.parentProvider;
            JSONObject jSONObjectMergeJsons2 = IronSourceUtils.mergeJsons(jSONObjectM97771m, c13991rm2 != null ? c13991rm2.m97771m() : null);
            JSONObject jSONObjectM97763e = C13991rm.this.m97763e();
            C13991rm c13991rm3 = C13991rm.this.parentProvider;
            JSONObject jSONObjectMergeJsons3 = IronSourceUtils.mergeJsons(jSONObjectM97763e, c13991rm3 != null ? c13991rm3.m97763e() : null);
            JSONObject jSONObjectM97762d = C13991rm.this.m97762d();
            C13991rm c13991rm4 = C13991rm.this.parentProvider;
            JSONObject jSONObjectMergeJsons4 = IronSourceUtils.mergeJsons(jSONObjectM97762d, c13991rm4 != null ? c13991rm4.m97762d() : null);
            JSONObject jSONObjectM97765g = C13991rm.this.m97765g();
            C13991rm c13991rm5 = C13991rm.this.parentProvider;
            NetworkSettings networkSettings = new NetworkSettings(providerName, providerTypeForReflection, providerDefaultInstance, providerNetworkKey, jSONObjectMergeJsons, jSONObjectMergeJsons2, jSONObjectMergeJsons3, jSONObjectMergeJsons4, IronSourceUtils.mergeJsons(jSONObjectM97765g, c13991rm5 != null ? c13991rm5.m97765g() : null));
            networkSettings.setIsMultipleInstances(C13991rm.this.getIsMultipleInstances());
            networkSettings.setSubProviderId(C13991rm.this.getSubProviderId());
            networkSettings.setAdSourceNameForEvents(C13991rm.this.getAdSourceNameForEvents());
            return networkSettings;
        }
    }

    public C13991rm(@NotNull String providerName, @NotNull JSONObject networkSettings) {
        Intrinsics.m151744j(providerName, "providerName");
        Intrinsics.m151744j(networkSettings, "networkSettings");
        this.providerName = providerName;
        this.providerInstanceName = providerName;
        String strOptString = networkSettings.optString(C14073sm.f103579d, providerName);
        Intrinsics.m151743i(strOptString, "networkSettings.optStrin…,\n          providerName)");
        this.providerTypeForReflection = strOptString;
        String strOptString2 = networkSettings.optString(C14073sm.f103580e, strOptString);
        Intrinsics.m151743i(strOptString2, "networkSettings.optStrin…roviderTypeForReflection)");
        this.providerDefaultInstance = strOptString2;
        Object objOpt = networkSettings.opt(C14073sm.f103581f);
        this.providerNetworkKey = objOpt instanceof String ? (String) objOpt : null;
        this.applicationSettings = networkSettings.optJSONObject("application");
        LevelPlay.AdFormat[] adFormatArrValues = LevelPlay.AdFormat.values();
        ArrayList arrayList = new ArrayList(adFormatArrValues.length);
        for (LevelPlay.AdFormat adFormat : adFormatArrValues) {
            arrayList.add(C13674ks.m95744a(adFormat));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(CollectionsKt.m151055y(arrayList, 10)), 16));
        for (Object obj : arrayList) {
            String str = (String) obj;
            JSONObject jSONObjectOptJSONObject = networkSettings.optJSONObject("adFormats");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject(str) : null;
            if (jSONObjectOptJSONObject2 == null) {
                jSONObjectOptJSONObject2 = new JSONObject();
            }
            linkedHashMap.put(obj, jSONObjectOptJSONObject2);
        }
        this.adFormatSettings = linkedHashMap;
        String strOptString3 = networkSettings.optString("spId", "0");
        Intrinsics.m151743i(strOptString3, "networkSettings.optStrin…B_PROVIDER_ID_FIELD, \"0\")");
        this.subProviderId = strOptString3;
        String strOptString4 = networkSettings.optString(C14073sm.f103576a);
        Intrinsics.m151743i(strOptString4, "networkSettings.optString(AD_SOURCE_NAME_FIELD)");
        this.adSourceNameForEvents = strOptString4;
        this.isMultipleInstances = networkSettings.optBoolean(C14073sm.f103578c, false);
        this.legacyNetworkSettings = LazyKt.m150666b(new a());
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Map<String, JSONObject> m97758a() {
        return this.adFormatSettings;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getAdSourceNameForEvents() {
        return this.adSourceNameForEvents;
    }

    /* JADX INFO: renamed from: b */
    public final void m97760b(@Nullable C13991rm parentProvider) {
        this.parentProvider = parentProvider;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final JSONObject getApplicationSettings() {
        return this.applicationSettings;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final JSONObject m97762d() {
        JSONObject jSONObjectMergeJsons = IronSourceUtils.mergeJsons(this.adFormatSettings.get("banner"), this.applicationSettings);
        Intrinsics.m151743i(jSONObjectMergeJsons, "mergeJsons(\n            …EY], applicationSettings)");
        return jSONObjectMergeJsons;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final JSONObject m97763e() {
        JSONObject jSONObjectMergeJsons = IronSourceUtils.mergeJsons(this.adFormatSettings.get("interstitial"), this.applicationSettings);
        Intrinsics.m151743i(jSONObjectMergeJsons, "mergeJsons(\n            …EY], applicationSettings)");
        return jSONObjectMergeJsons;
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public final NetworkSettings m97764f() {
        return (NetworkSettings) this.legacyNetworkSettings.getValue();
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public final JSONObject m97765g() {
        JSONObject jSONObjectMergeJsons = IronSourceUtils.mergeJsons(this.adFormatSettings.get(C13672kq.f100979i), this.applicationSettings);
        Intrinsics.m151743i(jSONObjectMergeJsons, "mergeJsons(\n            …EY], applicationSettings)");
        return jSONObjectMergeJsons;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getProviderDefaultInstance() {
        return this.providerDefaultInstance;
    }

    @NotNull
    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getProviderInstanceName() {
        return this.providerInstanceName;
    }

    @NotNull
    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getProviderName() {
        return this.providerName;
    }

    @Nullable
    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getProviderNetworkKey() {
        return this.providerNetworkKey;
    }

    @NotNull
    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getProviderTypeForReflection() {
        return this.providerTypeForReflection;
    }

    @NotNull
    /* JADX INFO: renamed from: m */
    public final JSONObject m97771m() {
        JSONObject jSONObjectMergeJsons = IronSourceUtils.mergeJsons(this.adFormatSettings.get("rewarded"), this.applicationSettings);
        Intrinsics.m151743i(jSONObjectMergeJsons, "mergeJsons(\n            …     applicationSettings)");
        return jSONObjectMergeJsons;
    }

    @NotNull
    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getSubProviderId() {
        return this.subProviderId;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final boolean getIsMultipleInstances() {
        return this.isMultipleInstances;
    }
}
