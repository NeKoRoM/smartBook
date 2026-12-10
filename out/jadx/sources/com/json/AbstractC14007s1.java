package com.json;

import com.json.mediationsdk.C13748d;
import com.json.mediationsdk.adunit.adapter.utility.AdData;
import com.json.mediationsdk.model.NetworkSettings;
import com.json.mediationsdk.model.Placement;
import com.json.mediationsdk.utils.IronSourceUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.s1 */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0010\b&\u0018\u0000 \u00182\u00020\u0001:\u0001\u0006B¡\u0001\u0012\u0006\u0010\u0011\u001a\u00020\u000e\u0012\u0006\u0010\u0015\u001a\u00020\u0007\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u001b\u0012\u0006\u0010&\u001a\u00020!\u0012\u0006\u0010+\u001a\u00020'\u0012\u0006\u00102\u001a\u00020,\u0012\u0006\u00105\u001a\u00020,\u0012\u0006\u00107\u001a\u00020\u0007\u0012\u0006\u00109\u001a\u00020,\u0012\u0006\u0010;\u001a\u00020,\u0012\u0006\u0010?\u001a\u00020<\u0012\u0006\u0010@\u001a\u00020\u0007\u0012\u0006\u0010D\u001a\u00020A\u0012\u0006\u0010F\u001a\u00020\u0007\u0012\u0006\u0010H\u001a\u00020\u0007\u0012\u0006\u0010J\u001a\u00020\u0007\u0012\b\b\u0002\u0010L\u001a\u00020\u0007¢\u0006\u0004\bO\u0010PJ\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0002J\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010\t\u001a\u00020\u0002J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0005H\u0016R\u001a\u0010\u0011\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\f\u0010\u0010R\u001a\u0010\u0015\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010&\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010+\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b\"\u0010*R\"\u00102\u001a\u00020,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b\u0006\u00101R\u0017\u00105\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b3\u0010.\u001a\u0004\b4\u00100R\"\u00107\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010\u0012\u001a\u0004\b\u001c\u0010\u0014\"\u0004\b\u0006\u00106R\u0017\u00109\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b8\u0010.\u001a\u0004\b3\u00100R\u0017\u0010;\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b:\u0010.\u001a\u0004\b\u0006\u00100R\u0017\u0010?\u001a\u00020<8\u0006¢\u0006\f\n\u0004\b/\u0010=\u001a\u0004\b8\u0010>R\u0017\u0010@\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b(\u0010\u0014R\u0017\u0010D\u001a\u00020A8\u0006¢\u0006\f\n\u0004\b\u001e\u0010B\u001a\u0004\b-\u0010CR\u0017\u0010F\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\bE\u0010\u0012\u001a\u0004\bE\u0010\u0014R\u0017\u0010H\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b$\u0010\u0012\u001a\u0004\bG\u0010\u0014R\u0017\u0010J\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\bI\u0010\u0012\u001a\u0004\bI\u0010\u0014R\"\u0010L\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010\u0012\u001a\u0004\bK\u0010\u0014\"\u0004\b\f\u00106R\u0014\u0010M\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0019R\u0014\u0010N\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b:\u0010\u0019¨\u0006Q"}, m150671d2 = {"Lcom/ironsource/s1;", "", "", "m", "instanceName", "Lcom/ironsource/mediationsdk/model/NetworkSettings;", "a", "", "u", "w", C13672kq.f100972b, "Lorg/json/JSONObject;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdData;", "Lcom/ironsource/b1;", "Lcom/ironsource/b1;", "()Lcom/ironsource/b1;", "adProperties", "Z", "v", "()Z", "isPublisherLoad", "c", "Ljava/lang/String;", "s", "()Ljava/lang/String;", "userId", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/List;", C13832nb.f102296q, "()Ljava/util/List;", "providerList", "Lcom/ironsource/lj;", "e", "Lcom/ironsource/lj;", TtmlNode.TAG_P, "()Lcom/ironsource/lj;", "publisherDataHolder", "Lcom/ironsource/h5;", "f", "Lcom/ironsource/h5;", "()Lcom/ironsource/h5;", "auctionSettings", "", "g", "I", "l", "()I", "(I)V", "maxInstancesToLoad", "h", "i", "instanceLoadTimeout", "(Z)V", "advancedLoading", "j", "delayLoadFailure", CampaignEx.JSON_KEY_AD_K, "adExpirationInMinutes", "Lcom/ironsource/g2;", "Lcom/ironsource/g2;", "()Lcom/ironsource/g2;", "loadingData", "collectBiddingDataAsyncEnabled", "", "J", "()J", "collectBiddingDataTimeout", "o", "providersParallelInit", "t", "waitUntilAllProvidersFinishInit", CampaignEx.JSON_KEY_AD_Q, "sharedManagersThread", "r", C13748d.f101452y, "adUnitPrefix", "managerName", "<init>", "(Lcom/ironsource/b1;ZLjava/lang/String;Ljava/util/List;Lcom/ironsource/lj;Lcom/ironsource/h5;IIZIILcom/ironsource/g2;ZJZZZZ)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public abstract class AbstractC14007s1 {

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: t */
    public static final int f102922t = -1;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C13309b1 adProperties;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final boolean isPublisherLoad;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private final String userId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final List<NetworkSettings> providerList;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final C13709lj publisherDataHolder;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final C13541h5 auctionSettings;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private int maxInstancesToLoad;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final int instanceLoadTimeout;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private boolean advancedLoading;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final int delayLoadFailure;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final int adExpirationInMinutes;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    private final C13501g2 loadingData;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final boolean collectBiddingDataAsyncEnabled;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final long collectBiddingDataTimeout;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final boolean providersParallelInit;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final boolean waitUntilAllProvidersFinishInit;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final boolean sharedManagersThread;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private boolean showPriorityEnabled;

    /* JADX INFO: renamed from: com.ironsource.s1$a, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0014Jc\u0010\u000e\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0016\u0010\n\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00018\u00000\b2\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000bH\u0080\bø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0015"}, m150671d2 = {"Lcom/ironsource/s1$a;", "", "AdFormatConfig", "AdUnitData", "Lcom/ironsource/b1;", "adProperties", "Lcom/ironsource/ak;", "levelPlayConfig", "Lkotlin/Function1;", "Lcom/ironsource/m8;", "getAdFormatConfig", "Lkotlin/Function2;", "Lcom/ironsource/r1;", "createAdUnitData", "a", "(Lcom/ironsource/b1;Lcom/ironsource/ak;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "", "DISABLED", "I", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final <AdFormatConfig, AdUnitData> AdUnitData m97813a(@NotNull C13309b1 adProperties, @Nullable C13291ak levelPlayConfig, @NotNull Function1<? super C13735m8, ? extends AdFormatConfig> getAdFormatConfig, @NotNull Function2<? super AdUnitCommonData, ? super AdFormatConfig, ? extends AdUnitData> createAdUnitData) {
            List<C13991rm> listN;
            C13371cr c13371crM93766d;
            Intrinsics.m151744j(adProperties, "adProperties");
            Intrinsics.m151744j(getAdFormatConfig, "getAdFormatConfig");
            Intrinsics.m151744j(createAdUnitData, "createAdUnitData");
            Object objInvoke = getAdFormatConfig.invoke((levelPlayConfig == null || (c13371crM93766d = levelPlayConfig.m93766d()) == null) ? null : c13371crM93766d.m94103c());
            if (objInvoke == null) {
                throw new IllegalStateException("Error getting " + adProperties.getCom.ironsource.mediationsdk.impressionData.ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT java.lang.String() + " configurations");
            }
            if (levelPlayConfig == null || (listN = levelPlayConfig.m93558b(adProperties.m93612c(), adProperties.getAdUnitId())) == null) {
                listN = CollectionsKt.m151042n();
            }
            String userIdForNetworks = IronSourceUtils.getUserIdForNetworks();
            List<C13991rm> list = listN;
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((C13991rm) it.next()).m97764f());
            }
            C13709lj c13709ljM95904b = C13709lj.m95904b();
            Intrinsics.m151743i(c13709ljM95904b, "getInstance()");
            return (AdUnitData) createAdUnitData.invoke(new AdUnitCommonData(userIdForNetworks, arrayList, c13709ljM95904b), objInvoke);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC14007s1(@NotNull C13309b1 adProperties, boolean z2, @Nullable String str, @NotNull List<? extends NetworkSettings> providerList, @NotNull C13709lj publisherDataHolder, @NotNull C13541h5 auctionSettings, int i3, int i4, boolean z3, int i5, int i6, @NotNull C13501g2 loadingData, boolean z4, long j3, boolean z5, boolean z6, boolean z7, boolean z8) {
        Intrinsics.m151744j(adProperties, "adProperties");
        Intrinsics.m151744j(providerList, "providerList");
        Intrinsics.m151744j(publisherDataHolder, "publisherDataHolder");
        Intrinsics.m151744j(auctionSettings, "auctionSettings");
        Intrinsics.m151744j(loadingData, "loadingData");
        this.adProperties = adProperties;
        this.isPublisherLoad = z2;
        this.userId = str;
        this.providerList = providerList;
        this.publisherDataHolder = publisherDataHolder;
        this.auctionSettings = auctionSettings;
        this.maxInstancesToLoad = i3;
        this.instanceLoadTimeout = i4;
        this.advancedLoading = z3;
        this.delayLoadFailure = i5;
        this.adExpirationInMinutes = i6;
        this.loadingData = loadingData;
        this.collectBiddingDataAsyncEnabled = z4;
        this.collectBiddingDataTimeout = j3;
        this.providersParallelInit = z5;
        this.waitUntilAllProvidersFinishInit = z6;
        this.sharedManagersThread = z7;
        this.showPriorityEnabled = z8;
    }

    public /* synthetic */ AbstractC14007s1(C13309b1 c13309b1, boolean z2, String str, List list, C13709lj c13709lj, C13541h5 c13541h5, int i3, int i4, boolean z3, int i5, int i6, C13501g2 c13501g2, boolean z4, long j3, boolean z5, boolean z6, boolean z7, boolean z8, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(c13309b1, z2, str, list, c13709lj, c13541h5, i3, i4, z3, i5, i6, c13501g2, z4, j3, z5, z6, z7, (i7 & 131072) != 0 ? false : z8);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getAdExpirationInMinutes() {
        return this.adExpirationInMinutes;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public AdData mo94621a(@NotNull NetworkSettings providerSettings) {
        Intrinsics.m151744j(providerSettings, "providerSettings");
        AdData adDataCreateAdDataForNetworkAdapter = AdData.createAdDataForNetworkAdapter(mo94278b(providerSettings), getAdProperties().getCom.ironsource.mediationsdk.impressionData.ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT java.lang.String(), this.userId);
        Intrinsics.m151743i(adDataCreateAdDataForNetworkAdapter, "createAdDataForNetworkAd…perties.adFormat, userId)");
        return adDataCreateAdDataForNetworkAdapter;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final NetworkSettings m97791a(@NotNull String instanceName) {
        Object next;
        Intrinsics.m151744j(instanceName, "instanceName");
        Iterator<T> it = this.providerList.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((NetworkSettings) next).getProviderInstanceName().equals(instanceName)) {
                return (NetworkSettings) next;
            }
        }
        next = null;
        return (NetworkSettings) next;
    }

    /* JADX INFO: renamed from: a */
    public final void m97792a(int i3) {
        this.maxInstancesToLoad = i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m97793a(boolean z2) {
        this.advancedLoading = z2;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public C13309b1 getAdProperties() {
        return this.adProperties;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public abstract JSONObject mo94278b(@NotNull NetworkSettings providerSettings);

    /* JADX INFO: renamed from: b */
    public final void m97794b(boolean z2) {
        this.showPriorityEnabled = z2;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public abstract String getAdUnitPrefix();

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getAdvancedLoading() {
        return this.advancedLoading;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final C13541h5 getAuctionSettings() {
        return this.auctionSettings;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getCollectBiddingDataAsyncEnabled() {
        return this.collectBiddingDataAsyncEnabled;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final long getCollectBiddingDataTimeout() {
        return this.collectBiddingDataTimeout;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getDelayLoadFailure() {
        return this.delayLoadFailure;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getInstanceLoadTimeout() {
        return this.instanceLoadTimeout;
    }

    @NotNull
    /* JADX INFO: renamed from: j, reason: from getter */
    public final C13501g2 getLoadingData() {
        return this.loadingData;
    }

    @NotNull
    /* JADX INFO: renamed from: k */
    public abstract String getManagerName();

    /* JADX INFO: renamed from: l, reason: from getter */
    public final int getMaxInstancesToLoad() {
        return this.maxInstancesToLoad;
    }

    @NotNull
    /* JADX INFO: renamed from: m */
    public final String m97803m() {
        String placementName;
        Placement placement = getAdProperties().getPlacement();
        return (placement == null || (placementName = placement.getPlacementName()) == null) ? "" : placementName;
    }

    @NotNull
    /* JADX INFO: renamed from: n */
    public final List<NetworkSettings> m97804n() {
        return this.providerList;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final boolean getProvidersParallelInit() {
        return this.providersParallelInit;
    }

    @NotNull
    /* JADX INFO: renamed from: p, reason: from getter */
    public final C13709lj getPublisherDataHolder() {
        return this.publisherDataHolder;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final boolean getSharedManagersThread() {
        return this.sharedManagersThread;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final boolean getShowPriorityEnabled() {
        return this.showPriorityEnabled;
    }

    @Nullable
    /* JADX INFO: renamed from: s, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final boolean getWaitUntilAllProvidersFinishInit() {
        return this.waitUntilAllProvidersFinishInit;
    }

    /* JADX INFO: renamed from: u */
    public final boolean m97811u() {
        return this.auctionSettings.m94986g() > 0;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public boolean getIsPublisherLoad() {
        return this.isPublisherLoad;
    }

    @NotNull
    /* JADX INFO: renamed from: w */
    public final String m97812w() {
        String str = String.format(Locale.getDefault(), "%s: %d, %s: %b, %s: %b", C13748d.f101450w, Integer.valueOf(this.maxInstancesToLoad), C13748d.f101451x, Boolean.valueOf(this.advancedLoading), C13748d.f101452y, Boolean.valueOf(this.showPriorityEnabled));
        Intrinsics.m151743i(str, "format(\n          Locale…     showPriorityEnabled)");
        return str;
    }
}
