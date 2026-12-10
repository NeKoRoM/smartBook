package com.json;

import com.json.mediationsdk.C13748d;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.g5, reason: from toString */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0080\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010\u0003\u001a\u00020\u0002HÂ\u0003J\u0006\u0010\u0004\u001a\u00020\u0002J\u0006\u0010\u0005\u001a\u00020\u0002J\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006J\u0013\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000fR\u001c\u0010\u0013\u001a\n \u0011*\u0004\u0018\u00010\u00100\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012¨\u0006\u0016"}, m150671d2 = {"Lcom/ironsource/g5;", "", "", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "a", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, C13467f5.f100131r, "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "Lcom/ironsource/mediationsdk/d;", "kotlin.jvm.PlatformType", "Lcom/ironsource/mediationsdk/d;", "auctionDataUtils", "<init>", "(Ljava/lang/String;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final /* data */ class AuctionServerData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final String serverData;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final C13748d auctionDataUtils;

    public AuctionServerData(@NotNull String serverData) {
        Intrinsics.m151744j(serverData, "serverData");
        this.serverData = serverData;
        this.auctionDataUtils = C13748d.m96246b();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ AuctionServerData m94776a(AuctionServerData auctionServerData, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = auctionServerData.serverData;
        }
        return auctionServerData.m94778a(str);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    private final String getServerData() {
        return this.serverData;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final AuctionServerData m94778a(@NotNull String serverData) {
        Intrinsics.m151744j(serverData, "serverData");
        return new AuctionServerData(serverData);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m94779a() {
        String strM96248a = this.auctionDataUtils.m96248a(this.serverData);
        Intrinsics.m151743i(strM96248a, "auctionDataUtils.getAdmFromServerData(serverData)");
        return strM96248a;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final Map<String, String> m94780b() {
        Map<String, String> mapM96254b = this.auctionDataUtils.m96254b(this.serverData);
        Intrinsics.m151743i(mapM96254b, "auctionDataUtils.getAuct…verDataParams(serverData)");
        return mapM96254b;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final String m94781d() {
        String strM96255c = this.auctionDataUtils.m96255c(this.serverData);
        Intrinsics.m151743i(strM96255c, "auctionDataUtils.getDyna…romServerData(serverData)");
        return strM96255c;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AuctionServerData) && Intrinsics.m151739e(this.serverData, ((AuctionServerData) other).serverData);
    }

    public int hashCode() {
        return this.serverData.hashCode();
    }

    @NotNull
    public String toString() {
        return "AuctionServerData(serverData=" + this.serverData + ')';
    }
}
