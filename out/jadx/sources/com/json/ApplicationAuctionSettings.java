package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.r3, reason: from toString */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u0013\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001J\t\u0010\u0005\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0007\u001a\u00020\u0006HÖ\u0001J\u0013\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u0010"}, m150671d2 = {"Lcom/ironsource/r3;", "", "", "a", "auctionData", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final /* data */ class ApplicationAuctionSettings {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final String auctionData;

    /* JADX WARN: Multi-variable type inference failed */
    public ApplicationAuctionSettings() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public ApplicationAuctionSettings(@NotNull String auctionData) {
        Intrinsics.m151744j(auctionData, "auctionData");
        this.auctionData = auctionData;
    }

    public /* synthetic */ ApplicationAuctionSettings(String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ ApplicationAuctionSettings m97670a(ApplicationAuctionSettings applicationAuctionSettings, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = applicationAuctionSettings.auctionData;
        }
        return applicationAuctionSettings.m97671a(str);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ApplicationAuctionSettings m97671a(@NotNull String auctionData) {
        Intrinsics.m151744j(auctionData, "auctionData");
        return new ApplicationAuctionSettings(auctionData);
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAuctionData() {
        return this.auctionData;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final String m97673b() {
        return this.auctionData;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ApplicationAuctionSettings) && Intrinsics.m151739e(this.auctionData, ((ApplicationAuctionSettings) other).auctionData);
    }

    public int hashCode() {
        return this.auctionData.hashCode();
    }

    @NotNull
    public String toString() {
        return "ApplicationAuctionSettings(auctionData=" + this.auctionData + ')';
    }
}
