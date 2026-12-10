package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.unity3d.ironsourceads.banner.BannerAdView;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.x5 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016R\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, m150671d2 = {"Lcom/ironsource/x5;", "Lcom/ironsource/w5;", "Lcom/ironsource/mi;", C14170v8.h.f104193p0, "Lcom/ironsource/jf;", "adContainer", "Lcom/ironsource/p4;", "auctionDataReporter", "Lcom/unity3d/ironsourceads/banner/BannerAdView;", "a", "Lcom/ironsource/j3;", "Lcom/ironsource/j3;", "analytics", "Ljava/util/concurrent/Executor;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/concurrent/Executor;", "callbackExecutor", "<init>", "(Lcom/ironsource/j3;Ljava/util/concurrent/Executor;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14241x5 implements InterfaceC14204w5 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13612j3 analytics;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Executor callbackExecutor;

    public C14241x5(@NotNull InterfaceC13612j3 analytics, @NotNull Executor callbackExecutor) {
        Intrinsics.m151744j(analytics, "analytics");
        Intrinsics.m151744j(callbackExecutor, "callbackExecutor");
        this.analytics = analytics;
        this.callbackExecutor = callbackExecutor;
    }

    @Override // com.json.InterfaceC14204w5
    @NotNull
    /* JADX INFO: renamed from: a */
    public BannerAdView mo98755a(@NotNull C13802mi adInstance, @NotNull C13624jf adContainer, @NotNull C13899p4 auctionDataReporter) {
        Intrinsics.m151744j(adInstance, "adInstance");
        Intrinsics.m151744j(adContainer, "adContainer");
        Intrinsics.m151744j(auctionDataReporter, "auctionDataReporter");
        return new BannerAdView(new C13579i6(adInstance, adContainer, auctionDataReporter, this.analytics, null, null, null, null, PsExtractor.VIDEO_STREAM_MASK, null));
    }
}
