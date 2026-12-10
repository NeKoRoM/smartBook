package com.yandex.mobile.ads.impl;

import android.net.Uri;
import com.google.android.exoplayer2.source.ads.AdPlaybackState;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.w5 */
/* JADX INFO: loaded from: classes10.dex */
public final class C22673w5 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22727x3 f160413a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final pj0 f160414b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22481t4 f160415c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C21771i5 f160416d;

    public C22673w5(@NotNull C22046m8 adStateDataController, @NotNull C22727x3 adGroupIndexProvider, @NotNull pj0 instreamSourceUrlProvider) {
        Intrinsics.m151744j(adStateDataController, "adStateDataController");
        Intrinsics.m151744j(adGroupIndexProvider, "adGroupIndexProvider");
        Intrinsics.m151744j(instreamSourceUrlProvider, "instreamSourceUrlProvider");
        this.f160413a = adGroupIndexProvider;
        this.f160414b = instreamSourceUrlProvider;
        this.f160415c = adStateDataController.m138814a();
        this.f160416d = adStateDataController.m138816c();
    }

    /* JADX INFO: renamed from: a */
    public final void m142295a(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        lj0 mediaFile = videoAd.m141114f();
        C22162o4 c22162o4 = new C22162o4(this.f160413a.m142603a(mediaFile.m138593a()), videoAd.m141110b().m135698a() - 1);
        this.f160415c.m140967a(c22162o4, videoAd);
        AdPlaybackState adPlaybackStateM137226a = this.f160416d.m137226a();
        if (adPlaybackStateM137226a.m71053g(c22162o4.m139349a(), c22162o4.m139350b())) {
            return;
        }
        AdPlaybackState adPlaybackStateM71055j = adPlaybackStateM137226a.m71055j(c22162o4.m139349a(), videoAd.m141110b().m135699b());
        Intrinsics.m151743i(adPlaybackStateM71055j, "withAdCount(...)");
        this.f160414b.getClass();
        Intrinsics.m151744j(mediaFile, "mediaFile");
        Intrinsics.m151744j(videoAd, "videoAd");
        AdPlaybackState adPlaybackStateWithAdUri = adPlaybackStateM71055j.withAdUri(c22162o4.m139349a(), c22162o4.m139350b(), Uri.parse(mediaFile.getUrl()));
        Intrinsics.m151743i(adPlaybackStateWithAdUri, "withAdUri(...)");
        this.f160416d.m137227a(adPlaybackStateWithAdUri);
    }
}
