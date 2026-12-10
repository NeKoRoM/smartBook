package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.jl */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u0000 C2\u00020\u0001:\u0001\u0005B_\u0012\u0006\u0010\u001a\u001a\u00020\u0015\u0012\u0006\u0010 \u001a\u00020\u001b\u0012\u0006\u0010#\u001a\u00020\t\u0012\u0006\u0010<\u001a\u00020\u000e\u0012\u0006\u00102\u001a\u00020-\u0012\u0006\u0010,\u001a\u00020\u0015\u0012\u0006\u0010=\u001a\u00020\t\u0012\u0006\u0010>\u001a\u00020\u001b\u0012\u0006\u0010?\u001a\u00020\t\u0012\u0006\u0010@\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\bA\u0010BJ\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u0006J\b\u0010\b\u001a\u00020\u0006H\u0016R\u001a\u0010\r\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u000b\u0010\fR\"\u0010\u0014\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0005\u0010\u0013R\"\u0010\u001a\u001a\u00020\u00158\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u000f\u0010\u0018\"\u0004\b\u0005\u0010\u0019R\"\u0010 \u001a\u00020\u001b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0016\u0010\u001e\"\u0004\b\u0005\u0010\u001fR\"\u0010#\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b!\u0010\n\u001a\u0004\b\u0005\u0010\f\"\u0004\b\u0005\u0010\"R$\u0010(\u001a\u0012\u0012\u0004\u0012\u00020\u00020$j\b\u0012\u0004\u0012\u00020\u0002`%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010*\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010)R\"\u0010,\u001a\u00020\u00158\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b+\u0010\u0017\u001a\u0004\b&\u0010\u0018\"\u0004\b\u000f\u0010\u0019R\"\u00102\u001a\u00020-8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b\u001c\u00100\"\u0004\b\u0005\u00101R\"\u00104\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b3\u0010\n\u001a\u0004\b+\u0010\f\"\u0004\b\u000f\u0010\"R\"\u00105\u001a\u00020\u001b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u001d\u001a\u0004\b.\u0010\u001e\"\u0004\b\u000f\u0010\u001fR\"\u00107\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b6\u0010\n\u001a\u0004\b3\u0010\f\"\u0004\b\u0016\u0010\"R\"\u00109\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b8\u0010\n\u001a\u0004\b6\u0010\f\"\u0004\b\u001c\u0010\"R\u0013\u0010;\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b!\u0010:¨\u0006D"}, m150671d2 = {"Lcom/ironsource/jl;", "", "Lcom/ironsource/ul;", "placement", "", "a", "", C13633jo.f100855d, "toString", "", "Z", CampaignEx.JSON_KEY_AD_K, "()Z", "mSharedManagersThread", "Lcom/ironsource/a4;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/a4;", "g", "()Lcom/ironsource/a4;", "(Lcom/ironsource/a4;)V", "eventsConfigurations", "", "c", "I", "()I", "(I)V", "adaptersSmartLoadAmount", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "J", "()J", "(J)V", "adaptersSmartLoadTimeoutInMills", "e", "(Z)V", "adapterAdvancedLoading", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "f", "Ljava/util/ArrayList;", "mPlacements", "Lcom/ironsource/ul;", "mDefaultPlacement", "h", "delayLoadFailure", "Lcom/ironsource/h5;", "i", "Lcom/ironsource/h5;", "()Lcom/ironsource/h5;", "(Lcom/ironsource/h5;)V", "auctionSettings", "j", "mCollectBiddingDataAsyncEnabled", "mCollectBiddingDataTimeout", "l", "mProvidersParallelInit", "m", "mWaitUntilAllProvidersFinishInit", "()Lcom/ironsource/ul;", "defaultPlacement", "events", "collectBiddingDataAsyncEnabled", "collectBiddingDataTimeout", "providersParallelInit", "waitUntilAllProvidersFinishInit", "<init>", "(IJZLcom/ironsource/a4;Lcom/ironsource/h5;IZJZZZ)V", C13832nb.f102296q, "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13630jl {

    /* JADX INFO: renamed from: o */
    private static final int f100839o = 0;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final boolean mSharedManagersThread;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private C12909a4 eventsConfigurations;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int adaptersSmartLoadAmount;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private long adaptersSmartLoadTimeoutInMills;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private boolean bidderExclusive;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final ArrayList<C14146ul> mPlacements;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    private C14146ul mDefaultPlacement;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private int delayLoadFailure;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private C13541h5 auctionSettings;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private boolean mCollectBiddingDataAsyncEnabled;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private long mCollectBiddingDataTimeout;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private boolean mProvidersParallelInit;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private boolean mWaitUntilAllProvidersFinishInit;

    public C13630jl(int i3, long j3, boolean z2, @NotNull C12909a4 events, @NotNull C13541h5 auctionSettings, int i4, boolean z3, long j4, boolean z4, boolean z5, boolean z6) {
        Intrinsics.m151744j(events, "events");
        Intrinsics.m151744j(auctionSettings, "auctionSettings");
        this.mSharedManagersThread = z6;
        this.mPlacements = new ArrayList<>();
        this.adaptersSmartLoadAmount = i3;
        this.adaptersSmartLoadTimeoutInMills = j3;
        this.bidderExclusive = z2;
        this.eventsConfigurations = events;
        this.delayLoadFailure = i4;
        this.auctionSettings = auctionSettings;
        this.mCollectBiddingDataAsyncEnabled = z3;
        this.mCollectBiddingDataTimeout = j4;
        this.mProvidersParallelInit = z4;
        this.mWaitUntilAllProvidersFinishInit = z5;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final C14146ul m95529a(@NotNull String placementName) {
        Intrinsics.m151744j(placementName, "placementName");
        for (C14146ul c14146ul : this.mPlacements) {
            if (Intrinsics.m151739e(c14146ul.getPlacementName(), placementName)) {
                return c14146ul;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m95530a(int i3) {
        this.adaptersSmartLoadAmount = i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m95531a(long j3) {
        this.adaptersSmartLoadTimeoutInMills = j3;
    }

    /* JADX INFO: renamed from: a */
    public final void m95532a(@NotNull C12909a4 c12909a4) {
        Intrinsics.m151744j(c12909a4, "<set-?>");
        this.eventsConfigurations = c12909a4;
    }

    /* JADX INFO: renamed from: a */
    public final void m95533a(@NotNull C13541h5 c13541h5) {
        Intrinsics.m151744j(c13541h5, "<set-?>");
        this.auctionSettings = c13541h5;
    }

    /* JADX INFO: renamed from: a */
    public final void m95534a(@Nullable C14146ul placement) {
        if (placement != null) {
            this.mPlacements.add(placement);
            if (this.mDefaultPlacement == null || placement.getCom.ironsource.v8.j java.lang.String() == 0) {
                this.mDefaultPlacement = placement;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m95535a(boolean z2) {
        this.bidderExclusive = z2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getBidderExclusive() {
        return this.bidderExclusive;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getAdaptersSmartLoadAmount() {
        return this.adaptersSmartLoadAmount;
    }

    /* JADX INFO: renamed from: b */
    public final void m95538b(int i3) {
        this.delayLoadFailure = i3;
    }

    /* JADX INFO: renamed from: b */
    public final void m95539b(long j3) {
        this.mCollectBiddingDataTimeout = j3;
    }

    /* JADX INFO: renamed from: b */
    public final void m95540b(boolean z2) {
        this.mCollectBiddingDataAsyncEnabled = z2;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getAdaptersSmartLoadTimeoutInMills() {
        return this.adaptersSmartLoadTimeoutInMills;
    }

    /* JADX INFO: renamed from: c */
    public final void m95542c(boolean z2) {
        this.mProvidersParallelInit = z2;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final C13541h5 getAuctionSettings() {
        return this.auctionSettings;
    }

    /* JADX INFO: renamed from: d */
    public final void m95544d(boolean z2) {
        this.mWaitUntilAllProvidersFinishInit = z2;
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public final C14146ul m95545e() {
        for (C14146ul c14146ul : this.mPlacements) {
            if (c14146ul.getIsDefault()) {
                return c14146ul;
            }
        }
        return this.mDefaultPlacement;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getDelayLoadFailure() {
        return this.delayLoadFailure;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final C12909a4 getEventsConfigurations() {
        return this.eventsConfigurations;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getMCollectBiddingDataAsyncEnabled() {
        return this.mCollectBiddingDataAsyncEnabled;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final long getMCollectBiddingDataTimeout() {
        return this.mCollectBiddingDataTimeout;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getMProvidersParallelInit() {
        return this.mProvidersParallelInit;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getMSharedManagersThread() {
        return this.mSharedManagersThread;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getMWaitUntilAllProvidersFinishInit() {
        return this.mWaitUntilAllProvidersFinishInit;
    }

    @NotNull
    public String toString() {
        return "NativeAdConfigurations{parallelLoad=" + this.adaptersSmartLoadAmount + ", bidderExclusive=" + this.bidderExclusive + '}';
    }
}
