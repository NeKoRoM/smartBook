package com.json;

import com.json.mediationsdk.AuctionRequestParams;
import com.json.mediationsdk.ISBannerSize;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.l6 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\u000e"}, m150671d2 = {"Lcom/ironsource/l6;", "Lcom/ironsource/n1;", "Lcom/ironsource/mediationsdk/i;", "auctionRequestParams", "", "a", "Lcom/ironsource/mediationsdk/ISBannerSize;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/mediationsdk/ISBannerSize;", C13387d6.f99839u, "Lcom/ironsource/b1;", "adProperties", "<init>", "(Lcom/ironsource/b1;Lcom/ironsource/mediationsdk/ISBannerSize;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13689l6 extends C13822n1 {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private final ISBannerSize bannerSize;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13689l6(@NotNull C13309b1 adProperties, @Nullable ISBannerSize iSBannerSize) {
        super(adProperties);
        Intrinsics.m151744j(adProperties, "adProperties");
        this.bannerSize = iSBannerSize;
    }

    @Override // com.json.C13822n1, com.json.InterfaceC14314z4
    /* JADX INFO: renamed from: a */
    public void mo95834a(@NotNull AuctionRequestParams auctionRequestParams) {
        Intrinsics.m151744j(auctionRequestParams, "auctionRequestParams");
        super.mo95834a(auctionRequestParams);
        auctionRequestParams.m96410a(this.bannerSize);
    }
}
