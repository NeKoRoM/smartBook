package com.json;

import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.ironsourceads.banner.BannerAdLoaderListener;
import com.unity3d.ironsourceads.banner.BannerAdView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.y6 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016R\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0012"}, m150671d2 = {"Lcom/ironsource/y6;", "Lcom/ironsource/p0;", "Lcom/unity3d/ironsourceads/banner/BannerAdView;", "adObject", "", "a", "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "error", C13337bt.f99455b, "Lcom/ironsource/jt;", "Lcom/ironsource/jt;", "threadManager", "Lcom/unity3d/ironsourceads/banner/BannerAdLoaderListener;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/unity3d/ironsourceads/banner/BannerAdLoaderListener;", "publisherListener", "<init>", "(Lcom/ironsource/jt;Lcom/unity3d/ironsourceads/banner/BannerAdLoaderListener;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14279y6 implements InterfaceC13895p0<BannerAdView> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13638jt threadManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final BannerAdLoaderListener publisherListener;

    public C14279y6(@NotNull InterfaceC13638jt threadManager, @NotNull BannerAdLoaderListener publisherListener) {
        Intrinsics.m151744j(threadManager, "threadManager");
        Intrinsics.m151744j(publisherListener, "publisherListener");
        this.threadManager = threadManager;
        this.publisherListener = publisherListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m99026a(C14279y6 this$0, IronSourceError error) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(error, "$error");
        this$0.publisherListener.onBannerAdLoadFailed(error);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m99027a(C14279y6 this$0, BannerAdView adObject) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(adObject, "$adObject");
        this$0.publisherListener.onBannerAdLoaded(adObject);
    }

    @Override // com.json.InterfaceC13895p0
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo94318a(@NotNull final BannerAdView adObject) {
        Intrinsics.m151744j(adObject, "adObject");
        this.threadManager.mo95573a(new Runnable() { // from class: com.ironsource.o10
            @Override // java.lang.Runnable
            public final void run() {
                C14279y6.m99027a(this.f102375b, adObject);
            }
        });
    }

    @Override // com.json.InterfaceC13895p0
    public void onAdLoadFailed(@NotNull final IronSourceError error) {
        Intrinsics.m151744j(error, "error");
        this.threadManager.mo95573a(new Runnable() { // from class: com.ironsource.n10
            @Override // java.lang.Runnable
            public final void run() {
                C14279y6.m99026a(this.f102212b, error);
            }
        });
    }
}
