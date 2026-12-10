package com.json.mediationsdk;

import com.json.AuctionRequestInstanceInfo;
import com.json.C12918ad;
import com.json.C13387d6;
import com.json.C13832nb;
import com.json.C14128u3;
import com.json.mediationsdk.impressionData.ImpressionData;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.mediationsdk.i, reason: from toString */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010%\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b]\u0010^J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\t\u0010\u0005\u001a\u00020\u0006HÆ\u0003J\u0013\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\t\u0010\t\u001a\u00020\bHÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R'\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0012j\b\u0012\u0004\u0012\u00020\u0002`\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\"\u0010\u001d\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u0010\u0010\u001cR\"\u0010#\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\u0010\u0010\"R\"\u0010&\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0019\u001a\u0004\b%\u0010\u001b\"\u0004\b\u0014\u0010\u001cR4\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010'8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b(\u0010)\u0012\u0004\b-\u0010.\u001a\u0004\b*\u0010+\"\u0004\b\u0005\u0010,R.\u00106\u001a\b\u0012\u0004\u0012\u00020\b008\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b*\u00101\u0012\u0004\b5\u0010.\u001a\u0004\b2\u00103\"\u0004\b\u0005\u00104R\"\u0010<\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b\u0005\u0010;R$\u0010A\u001a\u0004\u0018\u00010=8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010>\u001a\u0004\b$\u0010?\"\u0004\b\u0005\u0010@R$\u0010G\u001a\u0004\u0018\u00010B8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010C\u001a\u0004\bD\u0010E\"\u0004\b\u0005\u0010FR\"\u0010I\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010\u001f\u001a\u0004\bH\u0010!\"\u0004\b\u001e\u0010\"R$\u0010O\u001a\u0004\u0018\u00010J8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\b(\u0010M\"\u0004\b\u0005\u0010NR\"\u0010Q\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010\u0019\u001a\u0004\bP\u0010\u001b\"\u0004\b\u0005\u0010\u001cR\"\u0010S\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010\u0019\u001a\u0004\bR\u0010\u001b\"\u0004\b\u001e\u0010\u001cR\"\u0010U\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010\u0019\u001a\u0004\bT\u0010\u001b\"\u0004\b$\u0010\u001cR$\u0010V\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010\u001f\u001a\u0004\b\u001e\u0010!\"\u0004\b\u0014\u0010\"R$\u0010W\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010\u001f\u001a\u0004\b\u0014\u0010!\"\u0004\b\u0005\u0010\"R$\u0010\\\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b\u0005\u0010[¨\u0006_"}, m150671d2 = {"Lcom/ironsource/mediationsdk/i;", "", "Lcom/ironsource/y4;", "instanceInfo", "", "a", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "adUnit", "", "toString", "", "hashCode", "other", "", "equals", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "c", "()Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/ArrayList;", "j", "()Ljava/util/ArrayList;", "instancesInfo", "Z", "u", "()Z", "(Z)V", "isOneFlow", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/String;", "i", "()Ljava/lang/String;", "(Ljava/lang/String;)V", "instanceId", "e", "s", "isEncryptedResponse", "", "f", "Ljava/util/Map;", "g", "()Ljava/util/Map;", "(Ljava/util/Map;)V", "getBidders$annotations", "()V", "bidders", "", "Ljava/util/List;", CampaignEx.JSON_KEY_AD_K, "()Ljava/util/List;", "(Ljava/util/List;)V", "getNonBidders$annotations", "nonBidders", "h", "I", C13832nb.f102296q, "()I", "(I)V", "sessionDepth", "Lcom/ironsource/mediationsdk/h;", "Lcom/ironsource/mediationsdk/h;", "()Lcom/ironsource/mediationsdk/h;", "(Lcom/ironsource/mediationsdk/h;)V", "auctionHistory", "Lcom/ironsource/mediationsdk/IronSourceSegment;", "Lcom/ironsource/mediationsdk/IronSourceSegment;", "m", "()Lcom/ironsource/mediationsdk/IronSourceSegment;", "(Lcom/ironsource/mediationsdk/IronSourceSegment;)V", C14128u3.f103866i, CampaignEx.JSON_KEY_AD_Q, "waterfallString", "Lcom/ironsource/mediationsdk/ISBannerSize;", "l", "Lcom/ironsource/mediationsdk/ISBannerSize;", "()Lcom/ironsource/mediationsdk/ISBannerSize;", "(Lcom/ironsource/mediationsdk/ISBannerSize;)V", C13387d6.f99839u, "r", IronSourceConstants.EVENTS_DEMAND_ONLY, "o", "testSuiteLaunched", TtmlNode.TAG_P, "useTestAds", "adUnitId", ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT, "Ljava/lang/Boolean;", "t", "()Ljava/lang/Boolean;", "(Ljava/lang/Boolean;)V", C12918ad.f95447d0, "<init>", "(Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final /* data */ class AuctionRequestParams {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final IronSource.AD_UNIT adUnit;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final ArrayList<AuctionRequestInstanceInfo> instancesInfo;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean isOneFlow;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private String instanceId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private boolean isEncryptedResponse;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private Map<String, Object> bidders;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private List<String> nonBidders;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private int sessionDepth;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    private C13770h auctionHistory;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    private IronSourceSegment segment;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    private String waterfallString;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    private ISBannerSize bannerSize;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private boolean isDemandOnly;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private boolean testSuiteLaunched;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private boolean useTestAds;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @Nullable
    private String adUnitId;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @Nullable
    private String adFormat;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @Nullable
    private Boolean isMultipleAdsFlow;

    public AuctionRequestParams(@NotNull IronSource.AD_UNIT adUnit) {
        Intrinsics.m151744j(adUnit, "adUnit");
        this.adUnit = adUnit;
        this.instancesInfo = new ArrayList<>();
        this.instanceId = "";
        this.bidders = new HashMap();
        this.nonBidders = new ArrayList();
        this.sessionDepth = -1;
        this.waterfallString = "";
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ AuctionRequestParams m96404a(AuctionRequestParams auctionRequestParams, IronSource.AD_UNIT ad_unit, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            ad_unit = auctionRequestParams.adUnit;
        }
        return auctionRequestParams.m96408a(ad_unit);
    }

    @Deprecated
    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m96405h() {
    }

    @Deprecated
    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m96406l() {
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final IronSource.AD_UNIT getAdUnit() {
        return this.adUnit;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final AuctionRequestParams m96408a(@NotNull IronSource.AD_UNIT adUnit) {
        Intrinsics.m151744j(adUnit, "adUnit");
        return new AuctionRequestParams(adUnit);
    }

    /* JADX INFO: renamed from: a */
    public final void m96409a(int i3) {
        this.sessionDepth = i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m96410a(@Nullable ISBannerSize iSBannerSize) {
        this.bannerSize = iSBannerSize;
    }

    /* JADX INFO: renamed from: a */
    public final void m96411a(@Nullable IronSourceSegment ironSourceSegment) {
        this.segment = ironSourceSegment;
    }

    /* JADX INFO: renamed from: a */
    public final void m96412a(@Nullable C13770h c13770h) {
        this.auctionHistory = c13770h;
    }

    /* JADX INFO: renamed from: a */
    public final void m96413a(@NotNull AuctionRequestInstanceInfo instanceInfo) {
        Intrinsics.m151744j(instanceInfo, "instanceInfo");
        this.instancesInfo.add(instanceInfo);
    }

    /* JADX INFO: renamed from: a */
    public final void m96414a(@Nullable Boolean bool) {
        this.isMultipleAdsFlow = bool;
    }

    /* JADX INFO: renamed from: a */
    public final void m96415a(@Nullable String str) {
        this.adFormat = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m96416a(@NotNull List<String> list) {
        Intrinsics.m151744j(list, "<set-?>");
        this.nonBidders = list;
    }

    /* JADX INFO: renamed from: a */
    public final void m96417a(@NotNull Map<String, Object> map) {
        Intrinsics.m151744j(map, "<set-?>");
        this.bidders = map;
    }

    /* JADX INFO: renamed from: a */
    public final void m96418a(boolean z2) {
        this.isDemandOnly = z2;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getAdFormat() {
        return this.adFormat;
    }

    /* JADX INFO: renamed from: b */
    public final void m96420b(@Nullable String str) {
        this.adUnitId = str;
    }

    /* JADX INFO: renamed from: b */
    public final void m96421b(boolean z2) {
        this.isEncryptedResponse = z2;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final IronSource.AD_UNIT m96422c() {
        return this.adUnit;
    }

    /* JADX INFO: renamed from: c */
    public final void m96423c(@NotNull String str) {
        Intrinsics.m151744j(str, "<set-?>");
        this.instanceId = str;
    }

    /* JADX INFO: renamed from: c */
    public final void m96424c(boolean z2) {
        this.isOneFlow = z2;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getAdUnitId() {
        return this.adUnitId;
    }

    /* JADX INFO: renamed from: d */
    public final void m96426d(@NotNull String str) {
        Intrinsics.m151744j(str, "<set-?>");
        this.waterfallString = str;
    }

    /* JADX INFO: renamed from: d */
    public final void m96427d(boolean z2) {
        this.testSuiteLaunched = z2;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final C13770h getAuctionHistory() {
        return this.auctionHistory;
    }

    /* JADX INFO: renamed from: e */
    public final void m96429e(boolean z2) {
        this.useTestAds = z2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AuctionRequestParams) && this.adUnit == ((AuctionRequestParams) other).adUnit;
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final ISBannerSize getBannerSize() {
        return this.bannerSize;
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public final Map<String, Object> m96431g() {
        return this.bidders;
    }

    public int hashCode() {
        return this.adUnit.hashCode();
    }

    @NotNull
    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getInstanceId() {
        return this.instanceId;
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public final ArrayList<AuctionRequestInstanceInfo> m96433j() {
        return this.instancesInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: k */
    public final List<String> m96434k() {
        return this.nonBidders;
    }

    @Nullable
    /* JADX INFO: renamed from: m, reason: from getter */
    public final IronSourceSegment getSegment() {
        return this.segment;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final int getSessionDepth() {
        return this.sessionDepth;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final boolean getTestSuiteLaunched() {
        return this.testSuiteLaunched;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final boolean getUseTestAds() {
        return this.useTestAds;
    }

    @NotNull
    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getWaterfallString() {
        return this.waterfallString;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final boolean getIsDemandOnly() {
        return this.isDemandOnly;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final boolean getIsEncryptedResponse() {
        return this.isEncryptedResponse;
    }

    @Nullable
    /* JADX INFO: renamed from: t, reason: from getter */
    public final Boolean getIsMultipleAdsFlow() {
        return this.isMultipleAdsFlow;
    }

    @NotNull
    public String toString() {
        return "AuctionRequestParams(adUnit=" + this.adUnit + ')';
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final boolean getIsOneFlow() {
        return this.isOneFlow;
    }
}
