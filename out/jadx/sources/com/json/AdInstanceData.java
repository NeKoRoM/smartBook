package com.json;

import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.adunit.adapter.utility.AdData;
import com.json.mediationsdk.impressionData.ImpressionData;
import com.json.mediationsdk.model.NetworkSettings;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.y, reason: from toString */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0011\u001a\u00020\u0006\u0012\u0006\u0010\u0012\u001a\u00020\u0007\u0012\u0006\u0010\u0013\u001a\u00020\t\u0012\u0006\u0010\u0014\u001a\u00020\u000b\u0012\u0006\u0010\u0015\u001a\u00020\r\u0012\u0006\u0010\u0016\u001a\u00020\u000f¢\u0006\u0004\bR\u0010SJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\t\u0010\u0005\u001a\u00020\u0006HÆ\u0003J\t\u0010\b\u001a\u00020\u0007HÆ\u0003J\t\u0010\n\u001a\u00020\tHÆ\u0003J\t\u0010\f\u001a\u00020\u000bHÆ\u0003J\t\u0010\u000e\u001a\u00020\rHÆ\u0003J\t\u0010\u0010\u001a\u00020\u000fHÆ\u0003JE\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\r2\b\b\u0002\u0010\u0016\u001a\u00020\u000fHÆ\u0001J\t\u0010\u0018\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0019\u001a\u00020\u000fHÖ\u0001J\u0013\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0011\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0012\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0013\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u0014\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0015\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\u0016\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u0003\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0017\u00108\u001a\u0002048\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b5\u00107R\u0017\u0010=\u001a\u0002098\u0006¢\u0006\f\n\u0004\b\u001e\u0010:\u001a\u0004\b;\u0010<R\u0017\u0010A\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b'\u0010>\u001a\u0004\b?\u0010@R\u0017\u0010C\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b$\u0010,\u001a\u0004\bB\u0010.R\u0017\u0010E\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\bD\u0010>\u001a\u0004\bD\u0010@R\u0019\u0010G\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b?\u0010)\u001a\u0004\bF\u0010+R\u0017\u0010I\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b*\u0010>\u001a\u0004\bH\u0010@R\u0017\u0010K\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\bB\u0010>\u001a\u0004\bJ\u0010@R\u0017\u0010M\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bF\u0010,\u001a\u0004\bL\u0010.R\u0017\u0010Q\u001a\u00020N8\u0006¢\u0006\f\n\u0004\b;\u0010O\u001a\u0004\b0\u0010P¨\u0006T"}, m150671d2 = {"Lcom/ironsource/y;", "", "Lcom/ironsource/m1$a;", "performance", "", "a", "Lcom/ironsource/s1;", "Lcom/ironsource/mediationsdk/model/NetworkSettings;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/c5;", "c", "Lcom/ironsource/v2;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/ironsource/f5;", "e", "", "f", "adUnitData", C13672kq.f100972b, "auctionData", "adapterConfig", "auctionResponseItem", "sessionDepth", "", "toString", "hashCode", "other", "", "equals", "Lcom/ironsource/s1;", "i", "()Lcom/ironsource/s1;", "Lcom/ironsource/mediationsdk/model/NetworkSettings;", "u", "()Lcom/ironsource/mediationsdk/model/NetworkSettings;", "Lcom/ironsource/c5;", CampaignEx.JSON_KEY_AD_K, "()Lcom/ironsource/c5;", "Lcom/ironsource/v2;", "j", "()Lcom/ironsource/v2;", "Lcom/ironsource/f5;", C13832nb.f102296q, "()Lcom/ironsource/f5;", "I", "v", "()I", "Lcom/ironsource/e0;", "g", "Lcom/ironsource/e0;", "t", "()Lcom/ironsource/e0;", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "h", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "()Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT, "Lorg/json/JSONObject;", "Lorg/json/JSONObject;", CampaignEx.JSON_KEY_AD_Q, "()Lorg/json/JSONObject;", "genericParams", "Ljava/lang/String;", "m", "()Ljava/lang/String;", "auctionId", "o", "auctionTrial", "l", IronSourceConstants.AUCTION_FALLBACK, TtmlNode.TAG_P, "genericNotifications", "r", "instanceName", "w", InAppPurchaseMetaData.KEY_SIGNATURE, "s", "instanceType", "Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdData;", "Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdData;", "()Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdData;", "adData", "<init>", "(Lcom/ironsource/s1;Lcom/ironsource/mediationsdk/model/NetworkSettings;Lcom/ironsource/c5;Lcom/ironsource/v2;Lcom/ironsource/f5;I)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final /* data */ class AdInstanceData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final AbstractC14007s1 adUnitData;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final NetworkSettings providerSettings;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    private final AuctionResponseData auctionData;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    private final C14164v2 adapterConfig;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    private final C13467f5 auctionResponseItem;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final int sessionDepth;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final AdInstancePerformance performance;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final IronSource.AD_UNIT adFormat;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final JSONObject genericParams;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private final String auctionId;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final int auctionTrial;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    private final String auctionFallback;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @Nullable
    private final C13467f5 genericNotifications;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    private final String instanceName;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    private final String signature;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final int instanceType;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @NotNull
    private final AdData adData;

    public AdInstanceData(@NotNull AbstractC14007s1 adUnitData, @NotNull NetworkSettings providerSettings, @NotNull AuctionResponseData auctionData, @NotNull C14164v2 adapterConfig, @NotNull C13467f5 auctionResponseItem, int i3) {
        Intrinsics.m151744j(adUnitData, "adUnitData");
        Intrinsics.m151744j(providerSettings, "providerSettings");
        Intrinsics.m151744j(auctionData, "auctionData");
        Intrinsics.m151744j(adapterConfig, "adapterConfig");
        Intrinsics.m151744j(auctionResponseItem, "auctionResponseItem");
        this.adUnitData = adUnitData;
        this.providerSettings = providerSettings;
        this.auctionData = auctionData;
        this.adapterConfig = adapterConfig;
        this.auctionResponseItem = auctionResponseItem;
        this.sessionDepth = i3;
        this.performance = new AdInstancePerformance(C13728m1.a.DidntAttemptToLoad);
        IronSource.AD_UNIT ad_unit = adUnitData.getAdProperties().getCom.ironsource.mediationsdk.impressionData.ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT java.lang.String();
        this.adFormat = ad_unit;
        this.genericParams = auctionData.m93855h();
        this.auctionId = auctionData.m93854g();
        this.auctionTrial = auctionData.m93856i();
        this.auctionFallback = auctionData.m93853f();
        this.genericNotifications = auctionData.m93857j();
        String strM98607f = adapterConfig.m98607f();
        Intrinsics.m151743i(strM98607f, "adapterConfig.providerName");
        this.instanceName = strM98607f;
        StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
        String str = String.format("%s %s", Arrays.copyOf(new Object[]{strM98607f, Integer.valueOf(hashCode())}, 2));
        Intrinsics.m151743i(str, "format(format, *args)");
        this.signature = str;
        this.instanceType = adapterConfig.m98605d();
        String strM94612j = auctionResponseItem.m94612j();
        Map<String, Object> mapM95197a = C13555hj.m95197a(auctionResponseItem.m94603a());
        Intrinsics.m151743i(mapM95197a, "jsonObjectToMap(auctionResponseItem.adData)");
        mapM95197a.put("adUnit", ad_unit);
        HashMap map = new HashMap();
        Map<String, Object> mapM95197a2 = C13555hj.m95197a(adapterConfig.m98604c());
        Intrinsics.m151743i(mapM95197a2, "jsonObjectToMap(adapterConfig.adUnitSettings)");
        map.putAll(mapM95197a2);
        mapM95197a.put("userId", adUnitData.getUserId());
        mapM95197a.put("adUnitId", adUnitData.getAdProperties().getAdUnitId());
        mapM95197a.put("isMultipleAdUnits", Boolean.TRUE);
        this.adData = new AdData(strM94612j, map, mapM95197a);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ AdInstanceData m98972a(AdInstanceData adInstanceData, AbstractC14007s1 abstractC14007s1, NetworkSettings networkSettings, AuctionResponseData auctionResponseData, C14164v2 c14164v2, C13467f5 c13467f5, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            abstractC14007s1 = adInstanceData.adUnitData;
        }
        if ((i4 & 2) != 0) {
            networkSettings = adInstanceData.providerSettings;
        }
        NetworkSettings networkSettings2 = networkSettings;
        if ((i4 & 4) != 0) {
            auctionResponseData = adInstanceData.auctionData;
        }
        AuctionResponseData auctionResponseData2 = auctionResponseData;
        if ((i4 & 8) != 0) {
            c14164v2 = adInstanceData.adapterConfig;
        }
        C14164v2 c14164v3 = c14164v2;
        if ((i4 & 16) != 0) {
            c13467f5 = adInstanceData.auctionResponseItem;
        }
        C13467f5 c13467f6 = c13467f5;
        if ((i4 & 32) != 0) {
            i3 = adInstanceData.sessionDepth;
        }
        return adInstanceData.m98974a(abstractC14007s1, networkSettings2, auctionResponseData2, c14164v3, c13467f6, i3);
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final AbstractC14007s1 getAdUnitData() {
        return this.adUnitData;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final AdInstanceData m98974a(@NotNull AbstractC14007s1 adUnitData, @NotNull NetworkSettings providerSettings, @NotNull AuctionResponseData auctionData, @NotNull C14164v2 adapterConfig, @NotNull C13467f5 auctionResponseItem, int sessionDepth) {
        Intrinsics.m151744j(adUnitData, "adUnitData");
        Intrinsics.m151744j(providerSettings, "providerSettings");
        Intrinsics.m151744j(auctionData, "auctionData");
        Intrinsics.m151744j(adapterConfig, "adapterConfig");
        Intrinsics.m151744j(auctionResponseItem, "auctionResponseItem");
        return new AdInstanceData(adUnitData, providerSettings, auctionData, adapterConfig, auctionResponseItem, sessionDepth);
    }

    /* JADX INFO: renamed from: a */
    public final void m98975a(@NotNull C13728m1.a performance) {
        Intrinsics.m151744j(performance, "performance");
        this.performance.m94351b(performance);
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final NetworkSettings getProviderSettings() {
        return this.providerSettings;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final AuctionResponseData getAuctionData() {
        return this.auctionData;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final C14164v2 getAdapterConfig() {
        return this.adapterConfig;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final C13467f5 getAuctionResponseItem() {
        return this.auctionResponseItem;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdInstanceData)) {
            return false;
        }
        AdInstanceData adInstanceData = (AdInstanceData) other;
        return Intrinsics.m151739e(this.adUnitData, adInstanceData.adUnitData) && Intrinsics.m151739e(this.providerSettings, adInstanceData.providerSettings) && Intrinsics.m151739e(this.auctionData, adInstanceData.auctionData) && Intrinsics.m151739e(this.adapterConfig, adInstanceData.adapterConfig) && Intrinsics.m151739e(this.auctionResponseItem, adInstanceData.auctionResponseItem) && this.sessionDepth == adInstanceData.sessionDepth;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getSessionDepth() {
        return this.sessionDepth;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final AdData getAdData() {
        return this.adData;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final IronSource.AD_UNIT getAdFormat() {
        return this.adFormat;
    }

    public int hashCode() {
        return (((((((((this.adUnitData.hashCode() * 31) + this.providerSettings.hashCode()) * 31) + this.auctionData.hashCode()) * 31) + this.adapterConfig.hashCode()) * 31) + this.auctionResponseItem.hashCode()) * 31) + this.sessionDepth;
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public final AbstractC14007s1 m98983i() {
        return this.adUnitData;
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public final C14164v2 m98984j() {
        return this.adapterConfig;
    }

    @NotNull
    /* JADX INFO: renamed from: k */
    public final AuctionResponseData m98985k() {
        return this.auctionData;
    }

    @NotNull
    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getAuctionFallback() {
        return this.auctionFallback;
    }

    @NotNull
    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getAuctionId() {
        return this.auctionId;
    }

    @NotNull
    /* JADX INFO: renamed from: n */
    public final C13467f5 m98988n() {
        return this.auctionResponseItem;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final int getAuctionTrial() {
        return this.auctionTrial;
    }

    @Nullable
    /* JADX INFO: renamed from: p, reason: from getter */
    public final C13467f5 getGenericNotifications() {
        return this.genericNotifications;
    }

    @NotNull
    /* JADX INFO: renamed from: q, reason: from getter */
    public final JSONObject getGenericParams() {
        return this.genericParams;
    }

    @NotNull
    /* JADX INFO: renamed from: r, reason: from getter */
    public final String getInstanceName() {
        return this.instanceName;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final int getInstanceType() {
        return this.instanceType;
    }

    @NotNull
    /* JADX INFO: renamed from: t, reason: from getter */
    public final AdInstancePerformance getPerformance() {
        return this.performance;
    }

    @NotNull
    public String toString() {
        return "AdInstanceData(adUnitData=" + this.adUnitData + ", providerSettings=" + this.providerSettings + ", auctionData=" + this.auctionData + ", adapterConfig=" + this.adapterConfig + ", auctionResponseItem=" + this.auctionResponseItem + ", sessionDepth=" + this.sessionDepth + ')';
    }

    @NotNull
    /* JADX INFO: renamed from: u */
    public final NetworkSettings m98995u() {
        return this.providerSettings;
    }

    /* JADX INFO: renamed from: v */
    public final int m98996v() {
        return this.sessionDepth;
    }

    @NotNull
    /* JADX INFO: renamed from: w, reason: from getter */
    public final String getSignature() {
        return this.signature;
    }
}
