package com.json;

import com.json.mediationsdk.C13748d;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.model.NetworkSettings;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.q0 */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\r\b\u0016\u0018\u0000 \u00072\u00020\u0001:\u0001\u0005B\u009b\u0001\u0012\u0006\u0010\r\u001a\u00020\t\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u001c\u001a\u00020\u0018\u0012\u0006\u0010#\u001a\u00020\u001d\u0012\u0006\u0010&\u001a\u00020\u001d\u0012\u0006\u0010+\u001a\u00020\u0006\u0012\u0006\u0010-\u001a\u00020\u001d\u0012\u0006\u0010/\u001a\u00020\u001d\u0012\u0006\u00103\u001a\u000200\u0012\u0006\u00107\u001a\u000204\u0012\u0006\u00109\u001a\u00020\u0006\u0012\u0006\u0010>\u001a\u00020:\u0012\u0006\u0010@\u001a\u00020\u0006\u0012\u0006\u0010B\u001a\u00020\u0006\u0012\u0006\u0010C\u001a\u00020\u0006\u0012\b\b\u0002\u0010D\u001a\u00020\u0006¢\u0006\u0004\bE\u0010FJ\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0007\u001a\u00020\u0006J\u0006\u0010\b\u001a\u00020\u0002R\u0017\u0010\r\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001c\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\"\u0010#\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\u0005\u0010\"R\u0017\u0010&\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010!R\"\u0010+\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b\u0013\u0010)\"\u0004\b\u0005\u0010*R\u0017\u0010-\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b,\u0010\u001f\u001a\u0004\b'\u0010!R\u0017\u0010/\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b.\u0010\u001f\u001a\u0004\b\u0005\u0010!R\u0017\u00103\u001a\u0002008\u0006¢\u0006\f\n\u0004\b \u00101\u001a\u0004\b.\u00102R\u0017\u00107\u001a\u0002048\u0006¢\u0006\f\n\u0004\b\u0015\u00105\u001a\u0004\b,\u00106R\u0017\u00109\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b8\u0010(\u001a\u0004\b\u001e\u0010)R\u0017\u0010>\u001a\u00020:8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b$\u0010=R\u0017\u0010@\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b?\u0010(\u001a\u0004\b8\u0010)R\u0017\u0010B\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b%\u0010(\u001a\u0004\bA\u0010)R\u0017\u0010C\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010(\u001a\u0004\b;\u0010)R\"\u0010D\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010(\u001a\u0004\b?\u0010)\"\u0004\b\u000b\u0010*¨\u0006G"}, m150671d2 = {"Lcom/ironsource/q0;", "", "", "instanceName", "Lcom/ironsource/mediationsdk/model/NetworkSettings;", "a", "", "r", "s", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "adUnit", "Ljava/lang/String;", TtmlNode.TAG_P, "()Ljava/lang/String;", "userId", "", "c", "Ljava/util/List;", CampaignEx.JSON_KEY_AD_K, "()Ljava/util/List;", "providerList", "Lcom/ironsource/h5;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/ironsource/h5;", "()Lcom/ironsource/h5;", "auctionSettings", "", "e", "I", "j", "()I", "(I)V", "maxSmashesToLoad", "f", "o", "smashLoadTimeout", "g", "Z", "()Z", "(Z)V", "advancedLoading", "h", "delayLoadFailure", "i", "adExpirationInMinutes", "Lcom/ironsource/g2;", "Lcom/ironsource/g2;", "()Lcom/ironsource/g2;", "loadingData", "Lcom/ironsource/b2;", "Lcom/ironsource/b2;", "()Lcom/ironsource/b2;", "interactionData", "l", "collectBiddingDataAsyncEnabled", "", "m", "J", "()J", "collectBiddingDataTimeout", C13832nb.f102296q, "providersParallelInit", CampaignEx.JSON_KEY_AD_Q, "waitUntilAllProvidersFinishInit", "sharedManagersThread", C13748d.f101452y, "<init>", "(Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;Ljava/lang/String;Ljava/util/List;Lcom/ironsource/h5;IIZIILcom/ironsource/g2;Lcom/ironsource/b2;ZJZZZZ)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public class C13932q0 {

    /* JADX INFO: renamed from: s */
    public static final int f102580s = -1;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final IronSource.AD_UNIT adUnit;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private final String userId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private final List<NetworkSettings> providerList;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final C13541h5 auctionSettings;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private int maxSmashesToLoad;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final int smashLoadTimeout;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private boolean advancedLoading;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final int delayLoadFailure;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final int adExpirationInMinutes;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private final C13501g2 loadingData;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    private final AdUnitInteractionData interactionData;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final boolean collectBiddingDataAsyncEnabled;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final long collectBiddingDataTimeout;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final boolean providersParallelInit;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final boolean waitUntilAllProvidersFinishInit;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final boolean sharedManagersThread;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private boolean showPriorityEnabled;

    /* JADX WARN: Multi-variable type inference failed */
    public C13932q0(@NotNull IronSource.AD_UNIT adUnit, @Nullable String str, @Nullable List<? extends NetworkSettings> list, @NotNull C13541h5 auctionSettings, int i3, int i4, boolean z2, int i5, int i6, @NotNull C13501g2 loadingData, @NotNull AdUnitInteractionData interactionData, boolean z3, long j3, boolean z4, boolean z5, boolean z6, boolean z7) {
        Intrinsics.m151744j(adUnit, "adUnit");
        Intrinsics.m151744j(auctionSettings, "auctionSettings");
        Intrinsics.m151744j(loadingData, "loadingData");
        Intrinsics.m151744j(interactionData, "interactionData");
        this.adUnit = adUnit;
        this.userId = str;
        this.providerList = list;
        this.auctionSettings = auctionSettings;
        this.maxSmashesToLoad = i3;
        this.smashLoadTimeout = i4;
        this.advancedLoading = z2;
        this.delayLoadFailure = i5;
        this.adExpirationInMinutes = i6;
        this.loadingData = loadingData;
        this.interactionData = interactionData;
        this.collectBiddingDataAsyncEnabled = z3;
        this.collectBiddingDataTimeout = j3;
        this.providersParallelInit = z4;
        this.waitUntilAllProvidersFinishInit = z5;
        this.sharedManagersThread = z6;
        this.showPriorityEnabled = z7;
    }

    public /* synthetic */ C13932q0(IronSource.AD_UNIT ad_unit, String str, List list, C13541h5 c13541h5, int i3, int i4, boolean z2, int i5, int i6, C13501g2 c13501g2, AdUnitInteractionData adUnitInteractionData, boolean z3, long j3, boolean z4, boolean z5, boolean z6, boolean z7, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(ad_unit, str, list, c13541h5, i3, i4, z2, i5, i6, c13501g2, adUnitInteractionData, z3, j3, z4, z5, z6, (i7 & 65536) != 0 ? false : z7);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getAdExpirationInMinutes() {
        return this.adExpirationInMinutes;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final NetworkSettings m97544a(@NotNull String instanceName) {
        Intrinsics.m151744j(instanceName, "instanceName");
        List<NetworkSettings> listMo90681k = mo90681k();
        Object obj = null;
        if (listMo90681k == null) {
            return null;
        }
        for (Object obj2 : listMo90681k) {
            if (((NetworkSettings) obj2).getProviderInstanceName().equals(instanceName)) {
                obj = obj2;
                break;
            }
        }
        return (NetworkSettings) obj;
    }

    /* JADX INFO: renamed from: a */
    public final void m97545a(int i3) {
        this.maxSmashesToLoad = i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m97546a(boolean z2) {
        this.advancedLoading = z2;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final IronSource.AD_UNIT getAdUnit() {
        return this.adUnit;
    }

    /* JADX INFO: renamed from: b */
    public final void m97548b(boolean z2) {
        this.showPriorityEnabled = z2;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getAdvancedLoading() {
        return this.advancedLoading;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final C13541h5 getAuctionSettings() {
        return this.auctionSettings;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getCollectBiddingDataAsyncEnabled() {
        return this.collectBiddingDataAsyncEnabled;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getCollectBiddingDataTimeout() {
        return this.collectBiddingDataTimeout;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getDelayLoadFailure() {
        return this.delayLoadFailure;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final AdUnitInteractionData getInteractionData() {
        return this.interactionData;
    }

    @NotNull
    /* JADX INFO: renamed from: i, reason: from getter */
    public final C13501g2 getLoadingData() {
        return this.loadingData;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getMaxSmashesToLoad() {
        return this.maxSmashesToLoad;
    }

    @Nullable
    /* JADX INFO: renamed from: k */
    public List<NetworkSettings> mo90681k() {
        return this.providerList;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getProvidersParallelInit() {
        return this.providersParallelInit;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final boolean getSharedManagersThread() {
        return this.sharedManagersThread;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final boolean getShowPriorityEnabled() {
        return this.showPriorityEnabled;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final int getSmashLoadTimeout() {
        return this.smashLoadTimeout;
    }

    @Nullable
    /* JADX INFO: renamed from: p, reason: from getter */
    public String getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final boolean getWaitUntilAllProvidersFinishInit() {
        return this.waitUntilAllProvidersFinishInit;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m97562r() {
        return this.auctionSettings.m94986g() > 0;
    }

    @NotNull
    /* JADX INFO: renamed from: s */
    public final String m97563s() {
        String str = String.format(Locale.getDefault(), "%s: %d, %s: %b, %s: %b", C13748d.f101450w, Integer.valueOf(this.maxSmashesToLoad), C13748d.f101451x, Boolean.valueOf(this.advancedLoading), C13748d.f101452y, Boolean.valueOf(this.showPriorityEnabled));
        Intrinsics.m151743i(str, "format(\n          Locale…     showPriorityEnabled)");
        return str;
    }
}
