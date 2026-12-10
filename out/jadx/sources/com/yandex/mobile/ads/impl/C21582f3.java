package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.source.ads.AdPlaybackState;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.f3 */
/* JADX INFO: loaded from: classes10.dex */
public final class C21582f3 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22007lj f152265a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22421s5 f152266b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22169o8 f152267c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C21771i5 f152268d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final i30 f152269e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final yc1 f152270f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final uc1 f152271g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final C22043m5 f152272h;

    @JvmOverloads
    public C21582f3(@NotNull C22007lj bindingControllerHolder, @NotNull C22046m8 adStateDataController, @NotNull sc1 playerStateController, @NotNull C22421s5 adPlayerEventsController, @NotNull C22169o8 adStateHolder, @NotNull C21771i5 adPlaybackStateController, @NotNull i30 exoPlayerProvider, @NotNull yc1 playerVolumeController, @NotNull uc1 playerStateHolder, @NotNull C22043m5 adPlaybackStateSkipValidator) {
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
        this.f152265a = bindingControllerHolder;
        this.f152266b = adPlayerEventsController;
        this.f152267c = adStateHolder;
        this.f152268d = adPlaybackStateController;
        this.f152269e = exoPlayerProvider;
        this.f152270f = playerVolumeController;
        this.f152271g = playerStateHolder;
        this.f152272h = adPlaybackStateSkipValidator;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0098  */
    /* JADX INFO: renamed from: a */
    public final void m136077a(@NotNull C22162o4 adInfo, @NotNull tj0 videoAd) {
        boolean z2;
        Intrinsics.m151744j(videoAd, "videoAd");
        Intrinsics.m151744j(adInfo, "adInfo");
        if (!this.f152265a.m138591b()) {
            dl0.m135501f(new Object[0]);
            return;
        }
        if (mi0.f155540b == this.f152267c.m139378a(videoAd)) {
            AdPlaybackState adPlaybackStateM137226a = this.f152268d.m137226a();
            if (adPlaybackStateM137226a.m71053g(adInfo.m139349a(), adInfo.m139350b())) {
                dl0.m135497b(new Object[0]);
                return;
            }
            this.f152267c.m139381a(videoAd, mi0.f155544f);
            AdPlaybackState adPlaybackStateM71061p = adPlaybackStateM137226a.m71061p(adInfo.m139349a(), adInfo.m139350b());
            Intrinsics.m151743i(adPlaybackStateM71061p, "withSkippedAd(...)");
            this.f152268d.m137227a(adPlaybackStateM71061p);
            return;
        }
        if (!this.f152269e.m137212b()) {
            dl0.m135497b(new Object[0]);
            return;
        }
        int iM139349a = adInfo.m139349a();
        int iM139350b = adInfo.m139350b();
        AdPlaybackState adPlaybackState = this.f152268d.m137226a();
        boolean zM71053g = adPlaybackState.m71053g(iM139349a, iM139350b);
        this.f152272h.getClass();
        Intrinsics.m151744j(adPlaybackState, "adPlaybackState");
        if (iM139349a < adPlaybackState.f77320c) {
            AdPlaybackState.AdGroup adGroupM71050d = adPlaybackState.m71050d(iM139349a);
            Intrinsics.m151743i(adGroupM71050d, "getAdGroup(...)");
            int i3 = adGroupM71050d.f77335c;
            if (i3 == -1 || iM139350b >= i3 || adGroupM71050d.f77338g[iM139350b] != 2) {
                z2 = false;
            } else {
                z2 = true;
            }
        } else {
            z2 = false;
        }
        if (zM71053g || z2) {
            dl0.m135497b(new Object[0]);
        } else {
            this.f152267c.m139381a(videoAd, mi0.f155546h);
            AdPlaybackState adPlaybackStateM71058m = adPlaybackState.m71060o(iM139349a, iM139350b).m71058m(0L);
            Intrinsics.m151743i(adPlaybackStateM71058m, "withAdResumePositionUs(...)");
            this.f152268d.m137227a(adPlaybackStateM71058m);
            if (!this.f152271g.m141391c()) {
                this.f152267c.m139380a((bd1) null);
            }
        }
        this.f152270f.m143177b();
        this.f152266b.mo133990f(videoAd);
    }
}
