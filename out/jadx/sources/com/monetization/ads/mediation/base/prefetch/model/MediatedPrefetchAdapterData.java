package com.monetization.ads.mediation.base.prefetch.model;

import com.json.mediationsdk.impressionData.ImpressionData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b!\u0010\"J\u0010\u0010\u0003\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\t\u0010\nJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0004R\u0017\u0010\f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0007R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\n¨\u0006#"}, m150671d2 = {"Lcom/monetization/ads/mediation/base/prefetch/model/MediatedPrefetchAdapterData;", "", "Lcom/monetization/ads/mediation/base/prefetch/model/MediatedPrefetchNetworkWinner;", "component1", "()Lcom/monetization/ads/mediation/base/prefetch/model/MediatedPrefetchNetworkWinner;", "Lcom/monetization/ads/mediation/base/prefetch/model/MediatedPrefetchRevenue;", "component2", "()Lcom/monetization/ads/mediation/base/prefetch/model/MediatedPrefetchRevenue;", "", "component3", "()Ljava/lang/String;", "networkWinner", ImpressionData.IMPRESSION_DATA_KEY_REVENUE, "networkAdInfo", "copy", "(Lcom/monetization/ads/mediation/base/prefetch/model/MediatedPrefetchNetworkWinner;Lcom/monetization/ads/mediation/base/prefetch/model/MediatedPrefetchRevenue;Ljava/lang/String;)Lcom/monetization/ads/mediation/base/prefetch/model/MediatedPrefetchAdapterData;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/monetization/ads/mediation/base/prefetch/model/MediatedPrefetchNetworkWinner;", "getNetworkWinner", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/monetization/ads/mediation/base/prefetch/model/MediatedPrefetchRevenue;", "getRevenue", "c", "Ljava/lang/String;", "getNetworkAdInfo", "<init>", "(Lcom/monetization/ads/mediation/base/prefetch/model/MediatedPrefetchNetworkWinner;Lcom/monetization/ads/mediation/base/prefetch/model/MediatedPrefetchRevenue;Ljava/lang/String;)V", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
public final /* data */ class MediatedPrefetchAdapterData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final MediatedPrefetchNetworkWinner networkWinner;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final MediatedPrefetchRevenue revenue;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    private final String networkAdInfo;

    public MediatedPrefetchAdapterData(@NotNull MediatedPrefetchNetworkWinner networkWinner, @NotNull MediatedPrefetchRevenue revenue, @NotNull String networkAdInfo) {
        Intrinsics.m151744j(networkWinner, "networkWinner");
        Intrinsics.m151744j(revenue, "revenue");
        Intrinsics.m151744j(networkAdInfo, "networkAdInfo");
        this.networkWinner = networkWinner;
        this.revenue = revenue;
        this.networkAdInfo = networkAdInfo;
    }

    public static /* synthetic */ MediatedPrefetchAdapterData copy$default(MediatedPrefetchAdapterData mediatedPrefetchAdapterData, MediatedPrefetchNetworkWinner mediatedPrefetchNetworkWinner, MediatedPrefetchRevenue mediatedPrefetchRevenue, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            mediatedPrefetchNetworkWinner = mediatedPrefetchAdapterData.networkWinner;
        }
        if ((i3 & 2) != 0) {
            mediatedPrefetchRevenue = mediatedPrefetchAdapterData.revenue;
        }
        if ((i3 & 4) != 0) {
            str = mediatedPrefetchAdapterData.networkAdInfo;
        }
        return mediatedPrefetchAdapterData.copy(mediatedPrefetchNetworkWinner, mediatedPrefetchRevenue, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MediatedPrefetchNetworkWinner getNetworkWinner() {
        return this.networkWinner;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MediatedPrefetchRevenue getRevenue() {
        return this.revenue;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNetworkAdInfo() {
        return this.networkAdInfo;
    }

    @NotNull
    public final MediatedPrefetchAdapterData copy(@NotNull MediatedPrefetchNetworkWinner networkWinner, @NotNull MediatedPrefetchRevenue revenue, @NotNull String networkAdInfo) {
        Intrinsics.m151744j(networkWinner, "networkWinner");
        Intrinsics.m151744j(revenue, "revenue");
        Intrinsics.m151744j(networkAdInfo, "networkAdInfo");
        return new MediatedPrefetchAdapterData(networkWinner, revenue, networkAdInfo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediatedPrefetchAdapterData)) {
            return false;
        }
        MediatedPrefetchAdapterData mediatedPrefetchAdapterData = (MediatedPrefetchAdapterData) other;
        return Intrinsics.m151739e(this.networkWinner, mediatedPrefetchAdapterData.networkWinner) && Intrinsics.m151739e(this.revenue, mediatedPrefetchAdapterData.revenue) && Intrinsics.m151739e(this.networkAdInfo, mediatedPrefetchAdapterData.networkAdInfo);
    }

    @NotNull
    public final String getNetworkAdInfo() {
        return this.networkAdInfo;
    }

    @NotNull
    public final MediatedPrefetchNetworkWinner getNetworkWinner() {
        return this.networkWinner;
    }

    @NotNull
    public final MediatedPrefetchRevenue getRevenue() {
        return this.revenue;
    }

    public int hashCode() {
        return this.networkAdInfo.hashCode() + ((this.revenue.hashCode() + (this.networkWinner.hashCode() * 31)) * 31);
    }

    @NotNull
    public String toString() {
        return "MediatedPrefetchAdapterData(networkWinner=" + this.networkWinner + ", revenue=" + this.revenue + ", networkAdInfo=" + this.networkAdInfo + ")";
    }
}
