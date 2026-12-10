package com.monetization.ads.mediation.base.prefetch.model;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0003\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0005\u0010\u0004J$\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0004J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0004R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\u0004¨\u0006\u0019"}, m150671d2 = {"Lcom/monetization/ads/mediation/base/prefetch/model/MediatedPrefetchNetworkWinner;", "", "", "component1", "()Ljava/lang/String;", "component2", "networkName", "networkAdUnit", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/monetization/ads/mediation/base/prefetch/model/MediatedPrefetchNetworkWinner;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getNetworkName", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getNetworkAdUnit", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
public final /* data */ class MediatedPrefetchNetworkWinner {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final String networkName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final String networkAdUnit;

    public MediatedPrefetchNetworkWinner(@NotNull String networkName, @NotNull String networkAdUnit) {
        Intrinsics.m151744j(networkName, "networkName");
        Intrinsics.m151744j(networkAdUnit, "networkAdUnit");
        this.networkName = networkName;
        this.networkAdUnit = networkAdUnit;
    }

    public static /* synthetic */ MediatedPrefetchNetworkWinner copy$default(MediatedPrefetchNetworkWinner mediatedPrefetchNetworkWinner, String str, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = mediatedPrefetchNetworkWinner.networkName;
        }
        if ((i3 & 2) != 0) {
            str2 = mediatedPrefetchNetworkWinner.networkAdUnit;
        }
        return mediatedPrefetchNetworkWinner.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNetworkName() {
        return this.networkName;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNetworkAdUnit() {
        return this.networkAdUnit;
    }

    @NotNull
    public final MediatedPrefetchNetworkWinner copy(@NotNull String networkName, @NotNull String networkAdUnit) {
        Intrinsics.m151744j(networkName, "networkName");
        Intrinsics.m151744j(networkAdUnit, "networkAdUnit");
        return new MediatedPrefetchNetworkWinner(networkName, networkAdUnit);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediatedPrefetchNetworkWinner)) {
            return false;
        }
        MediatedPrefetchNetworkWinner mediatedPrefetchNetworkWinner = (MediatedPrefetchNetworkWinner) other;
        return Intrinsics.m151739e(this.networkName, mediatedPrefetchNetworkWinner.networkName) && Intrinsics.m151739e(this.networkAdUnit, mediatedPrefetchNetworkWinner.networkAdUnit);
    }

    @NotNull
    public final String getNetworkAdUnit() {
        return this.networkAdUnit;
    }

    @NotNull
    public final String getNetworkName() {
        return this.networkName;
    }

    public int hashCode() {
        return this.networkAdUnit.hashCode() + (this.networkName.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "MediatedPrefetchNetworkWinner(networkName=" + this.networkName + ", networkAdUnit=" + this.networkAdUnit + ")";
    }
}
