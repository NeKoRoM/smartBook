package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.unity3d.ironsourceads.interstitial.InterstitialAd;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.nh */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\r¨\u0006\u0011"}, m150671d2 = {"Lcom/ironsource/nh;", "Lcom/ironsource/y0;", "Lcom/unity3d/ironsourceads/interstitial/InterstitialAd;", "Lcom/ironsource/mi;", C14170v8.h.f104193p0, "Lcom/ironsource/p4;", "auctionDataReporter", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/j3;", "a", "Lcom/ironsource/j3;", "analytics", "Ljava/util/concurrent/Executor;", "Ljava/util/concurrent/Executor;", "callbackExecutor", "<init>", "(Lcom/ironsource/j3;Ljava/util/concurrent/Executor;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13838nh implements InterfaceC14273y0<InterstitialAd> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13612j3 analytics;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Executor callbackExecutor;

    public C13838nh(@NotNull InterfaceC13612j3 analytics, @NotNull Executor callbackExecutor) {
        Intrinsics.m151744j(analytics, "analytics");
        Intrinsics.m151744j(callbackExecutor, "callbackExecutor");
        this.analytics = analytics;
        this.callbackExecutor = callbackExecutor;
    }

    @Override // com.json.InterfaceC14273y0
    @NotNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterstitialAd mo97102a(@NotNull C13802mi adInstance, @NotNull C13899p4 auctionDataReporter) {
        Intrinsics.m151744j(adInstance, "adInstance");
        Intrinsics.m151744j(auctionDataReporter, "auctionDataReporter");
        return new InterstitialAd(new C13912ph(adInstance, new C14236x0(new C14147um()), auctionDataReporter, this.analytics, null, null, null, null, C13875oh.f102427a, PsExtractor.VIDEO_STREAM_MASK, null));
    }
}
