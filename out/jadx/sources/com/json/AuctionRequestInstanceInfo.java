package com.json;

import com.json.mediationsdk.C13770h;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.y4, reason: from toString */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b(\u0010)J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\u001d\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001J\t\u0010\b\u001a\u00020\u0002HÖ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\u0013\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u0016\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012\"\u0004\b\u0003\u0010\u0015R\"\u0010\u001a\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0003\u0010\u0019R.\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u0005\u0010\u001fR$\u0010%\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\"\u001a\u0004\b\u0017\u0010#\"\u0004\b\u0003\u0010$R.\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u001c\u001a\u0004\b\u0013\u0010\u001e\"\u0004\b\u0003\u0010\u001f¨\u0006*"}, m150671d2 = {"Lcom/ironsource/y4;", "", "", "a", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "name", "bidder", "toString", "", "hashCode", "other", "equals", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "Z", "e", "()Z", "c", "i", "(Z)V", "useTestAds", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "h", "(Ljava/lang/String;)V", "plumbus", "", "Ljava/util/Map;", "f", "()Ljava/util/Map;", "(Ljava/util/Map;)V", "biddingData", "Lcom/ironsource/mediationsdk/h;", "Lcom/ironsource/mediationsdk/h;", "()Lcom/ironsource/mediationsdk/h;", "(Lcom/ironsource/mediationsdk/h;)V", "auctionHistory", "", "additionalData", "<init>", "(Ljava/lang/String;Z)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final /* data */ class AuctionRequestInstanceInfo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final boolean bidder;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean useTestAds;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private String plumbus;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private Map<String, ? extends Object> biddingData;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    private C13770h auctionHistory;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private Map<String, Object> additionalData;

    public AuctionRequestInstanceInfo(@NotNull String name, boolean z2) {
        Intrinsics.m151744j(name, "name");
        this.name = name;
        this.bidder = z2;
        this.plumbus = "";
        this.biddingData = MapsKt.m151206k();
        this.additionalData = new HashMap();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ AuctionRequestInstanceInfo m99008a(AuctionRequestInstanceInfo auctionRequestInstanceInfo, String str, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = auctionRequestInstanceInfo.name;
        }
        if ((i3 & 2) != 0) {
            z2 = auctionRequestInstanceInfo.bidder;
        }
        return auctionRequestInstanceInfo.m99009a(str, z2);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final AuctionRequestInstanceInfo m99009a(@NotNull String name, boolean bidder) {
        Intrinsics.m151744j(name, "name");
        return new AuctionRequestInstanceInfo(name, bidder);
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: a */
    public final void m99011a(@Nullable C13770h c13770h) {
        this.auctionHistory = c13770h;
    }

    /* JADX INFO: renamed from: a */
    public final void m99012a(@NotNull String str) {
        Intrinsics.m151744j(str, "<set-?>");
        this.plumbus = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m99013a(@NotNull Map<String, Object> map) {
        Intrinsics.m151744j(map, "<set-?>");
        this.additionalData = map;
    }

    /* JADX INFO: renamed from: a */
    public final void m99014a(boolean z2) {
        this.useTestAds = z2;
    }

    /* JADX INFO: renamed from: b */
    public final void m99015b(@NotNull Map<String, ? extends Object> map) {
        Intrinsics.m151744j(map, "<set-?>");
        this.biddingData = map;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getBidder() {
        return this.bidder;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final Map<String, Object> m99017c() {
        return this.additionalData;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final C13770h getAuctionHistory() {
        return this.auctionHistory;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m99019e() {
        return this.bidder;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuctionRequestInstanceInfo)) {
            return false;
        }
        AuctionRequestInstanceInfo auctionRequestInstanceInfo = (AuctionRequestInstanceInfo) other;
        return Intrinsics.m151739e(this.name, auctionRequestInstanceInfo.name) && this.bidder == auctionRequestInstanceInfo.bidder;
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public final Map<String, Object> m99020f() {
        return this.biddingData;
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public final String m99021g() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getPlumbus() {
        return this.plumbus;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public int hashCode() {
        int iHashCode = this.name.hashCode() * 31;
        boolean z2 = this.bidder;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        return iHashCode + r2;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getUseTestAds() {
        return this.useTestAds;
    }

    @NotNull
    public String toString() {
        return "AuctionRequestInstanceInfo(name=" + this.name + ", bidder=" + this.bidder + ')';
    }
}
