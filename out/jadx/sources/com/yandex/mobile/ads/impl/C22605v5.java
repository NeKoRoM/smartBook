package com.yandex.mobile.ads.impl;

import android.net.Uri;
import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.MediaItem;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.v5 */
/* JADX INFO: loaded from: classes10.dex */
public final class C22605v5 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22670w3 f159748a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final pj0 f159749b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22420s4 f159750c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C21714h5 f159751d;

    public C22605v5(@NotNull C21980l8 adStateDataController, @NotNull C22670w3 adGroupIndexProvider, @NotNull pj0 instreamSourceUrlProvider) {
        Intrinsics.m151744j(adStateDataController, "adStateDataController");
        Intrinsics.m151744j(adGroupIndexProvider, "adGroupIndexProvider");
        Intrinsics.m151744j(instreamSourceUrlProvider, "instreamSourceUrlProvider");
        this.f159748a = adGroupIndexProvider;
        this.f159749b = instreamSourceUrlProvider;
        this.f159750c = adStateDataController.m138493a();
        this.f159751d = adStateDataController.m138495c();
    }

    /* JADX INFO: renamed from: a */
    public final void m141908a(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        lj0 mediaFile = videoAd.m141114f();
        C22107n4 c22107n4 = new C22107n4(this.f159748a.m142287a(mediaFile.m138593a()), videoAd.m141110b().m135698a() - 1);
        this.f159750c.m140613a(c22107n4, videoAd);
        AdPlaybackState adPlaybackStateM136899a = this.f159751d.m136899a();
        if (adPlaybackStateM136899a.m31738g(c22107n4.m139023a(), c22107n4.m139024b())) {
            return;
        }
        AdPlaybackState adPlaybackStateM31740j = adPlaybackStateM136899a.m31740j(c22107n4.m139023a(), videoAd.m141110b().m135699b());
        Intrinsics.m151743i(adPlaybackStateM31740j, "withAdCount(...)");
        this.f159749b.getClass();
        Intrinsics.m151744j(mediaFile, "mediaFile");
        Intrinsics.m151744j(videoAd, "videoAd");
        AdPlaybackState adPlaybackStateWithAvailableAdMediaItem = adPlaybackStateM31740j.withAvailableAdMediaItem(c22107n4.m139023a(), c22107n4.m139024b(), MediaItem.m31926d(Uri.parse(mediaFile.getUrl())));
        Intrinsics.m151743i(adPlaybackStateWithAvailableAdMediaItem, "withAvailableAdMediaItem(...)");
        this.f159751d.m136900a(adPlaybackStateWithAvailableAdMediaItem);
    }
}
