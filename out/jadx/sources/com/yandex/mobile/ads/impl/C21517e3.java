package com.yandex.mobile.ads.impl;

import androidx.media3.common.AdPlaybackState;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.e3 */
/* JADX INFO: loaded from: classes10.dex */
public final class C21517e3 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21934kj f151803a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22353r5 f151804b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22113n8 f151805c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C21714h5 f151806d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final h30 f151807e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final xc1 f151808f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final tc1 f151809g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final C21971l5 f151810h;

    @JvmOverloads
    public C21517e3(@NotNull C21934kj bindingControllerHolder, @NotNull C21980l8 adStateDataController, @NotNull rc1 playerStateController, @NotNull C22353r5 adPlayerEventsController, @NotNull C22113n8 adStateHolder, @NotNull C21714h5 adPlaybackStateController, @NotNull h30 exoPlayerProvider, @NotNull xc1 playerVolumeController, @NotNull tc1 playerStateHolder, @NotNull C21971l5 adPlaybackStateSkipValidator) {
        Intrinsics.m151744j(bindingControllerHolder, "bindingControllerHolder");
        Intrinsics.m151744j(adStateDataController, "adStateDataController");
        Intrinsics.m151744j(playerStateController, "playerStateController");
        Intrinsics.m151744j(adPlayerEventsController, "adPlayerEventsController");
        Intrinsics.m151744j(adStateHolder, "adStateHolder");
        Intrinsics.m151744j(adPlaybackStateController, "adPlaybackStateController");
        Intrinsics.m151744j(exoPlayerProvider, "exoPlayerProvider");
        Intrinsics.m151744j(playerVolumeController, "playerVolumeController");
        Intrinsics.m151744j(playerStateHolder, "playerStateHolder");
        Intrinsics.m151744j(adPlaybackStateSkipValidator, "adPlaybackStateSkipValidator");
        this.f151803a = bindingControllerHolder;
        this.f151804b = adPlayerEventsController;
        this.f151805c = adStateHolder;
        this.f151806d = adPlaybackStateController;
        this.f151807e = exoPlayerProvider;
        this.f151808f = playerVolumeController;
        this.f151809g = playerStateHolder;
        this.f151810h = adPlaybackStateSkipValidator;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0098  */
    /* JADX INFO: renamed from: a */
    public final void m135675a(@NotNull C22107n4 adInfo, @NotNull tj0 videoAd) {
        boolean z2;
        Intrinsics.m151744j(videoAd, "videoAd");
        Intrinsics.m151744j(adInfo, "adInfo");
        if (!this.f151803a.m138233b()) {
            dl0.m135501f(new Object[0]);
            return;
        }
        if (li0.f155133b == this.f151805c.m139072a(videoAd)) {
            AdPlaybackState adPlaybackStateM136899a = this.f151806d.m136899a();
            if (adPlaybackStateM136899a.m31738g(adInfo.m139023a(), adInfo.m139024b())) {
                dl0.m135497b(new Object[0]);
                return;
            }
            this.f151805c.m139075a(videoAd, li0.f155137f);
            AdPlaybackState adPlaybackStateM31746p = adPlaybackStateM136899a.m31746p(adInfo.m139023a(), adInfo.m139024b());
            Intrinsics.m151743i(adPlaybackStateM31746p, "withSkippedAd(...)");
            this.f151806d.m136900a(adPlaybackStateM31746p);
            return;
        }
        if (!this.f151807e.m136895b()) {
            dl0.m135497b(new Object[0]);
            return;
        }
        int iM139023a = adInfo.m139023a();
        int iM139024b = adInfo.m139024b();
        AdPlaybackState adPlaybackState = this.f151806d.m136899a();
        boolean zM31738g = adPlaybackState.m31738g(iM139023a, iM139024b);
        this.f151810h.getClass();
        Intrinsics.m151744j(adPlaybackState, "adPlaybackState");
        if (iM139023a < adPlaybackState.f38791c) {
            AdPlaybackState.AdGroup adGroupM31735d = adPlaybackState.m31735d(iM139023a);
            Intrinsics.m151743i(adGroupM31735d, "getAdGroup(...)");
            int i3 = adGroupM31735d.f38806c;
            if (i3 == -1 || iM139024b >= i3 || adGroupM31735d.f38809g[iM139024b] != 2) {
                z2 = false;
            } else {
                z2 = true;
            }
        } else {
            z2 = false;
        }
        if (zM31738g || z2) {
            dl0.m135497b(new Object[0]);
        } else {
            this.f151805c.m139075a(videoAd, li0.f155139h);
            AdPlaybackState adPlaybackStateM31743m = adPlaybackState.m31745o(iM139023a, iM139024b).m31743m(0L);
            Intrinsics.m151743i(adPlaybackStateM31743m, "withAdResumePositionUs(...)");
            this.f151806d.m136900a(adPlaybackStateM31743m);
            if (!this.f151809g.m141049c()) {
                this.f151805c.m139074a((ad1) null);
            }
        }
        this.f151808f.m142707b();
        this.f151804b.mo133990f(videoAd);
    }
}
