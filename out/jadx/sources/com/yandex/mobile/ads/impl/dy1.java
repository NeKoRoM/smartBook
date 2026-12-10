package com.yandex.mobile.ads.impl;

import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class dy1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21714h5 f151730a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21255aa f151731b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final sb1 f151732c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final tc1 f151733d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final q62 f151734e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final d12 f151735f;

    @JvmOverloads
    public dy1(@NotNull C21714h5 adPlaybackStateController, @NotNull rc1 playerStateController, @NotNull C21255aa adsPlaybackInitializer, @NotNull sb1 playbackChangesHandler, @NotNull tc1 playerStateHolder, @NotNull q62 videoDurationHolder, @NotNull d12 updatedDurationAdPlaybackProvider) {
        Intrinsics.m151744j(adPlaybackStateController, "adPlaybackStateController");
        Intrinsics.m151744j(playerStateController, "playerStateController");
        Intrinsics.m151744j(adsPlaybackInitializer, "adsPlaybackInitializer");
        Intrinsics.m151744j(playbackChangesHandler, "playbackChangesHandler");
        Intrinsics.m151744j(playerStateHolder, "playerStateHolder");
        Intrinsics.m151744j(videoDurationHolder, "videoDurationHolder");
        Intrinsics.m151744j(updatedDurationAdPlaybackProvider, "updatedDurationAdPlaybackProvider");
        this.f151730a = adPlaybackStateController;
        this.f151731b = adsPlaybackInitializer;
        this.f151732c = playbackChangesHandler;
        this.f151733d = playerStateHolder;
        this.f151734e = videoDurationHolder;
        this.f151735f = updatedDurationAdPlaybackProvider;
    }

    /* JADX INFO: renamed from: a */
    public final void m135613a(@NotNull Timeline timeline) {
        Intrinsics.m151744j(timeline, "timeline");
        if (timeline.m32362u()) {
            return;
        }
        if (timeline.mo32286m() != 1) {
            dl0.m135497b(new Object[0]);
        }
        this.f151733d.m141046a(timeline);
        Timeline.Period periodM32358j = timeline.m32358j(0, this.f151733d.m141045a());
        Intrinsics.m151743i(periodM32358j, "getPeriod(...)");
        long j3 = periodM32358j.f39478f;
        this.f151734e.m139980a(Util.m33016n1(j3));
        if (j3 != C16907C.TIME_UNSET) {
            AdPlaybackState adPlaybackState = this.f151730a.m136899a();
            this.f151735f.getClass();
            Intrinsics.m151744j(adPlaybackState, "adPlaybackState");
            AdPlaybackState adPlaybackStateM31744n = adPlaybackState.m31744n(j3);
            Intrinsics.m151743i(adPlaybackStateM31744n, "withContentDurationUs(...)");
            int i3 = adPlaybackStateM31744n.f38791c;
            for (int i4 = 0; i4 < i3; i4++) {
                if (adPlaybackStateM31744n.m31735d(i4).f38805b > j3) {
                    adPlaybackStateM31744n = adPlaybackStateM31744n.m31747q(i4);
                    Intrinsics.m151743i(adPlaybackStateM31744n, "withSkippedAdGroup(...)");
                }
            }
            this.f151730a.m136900a(adPlaybackStateM31744n);
        }
        if (!this.f151731b.m133875a()) {
            this.f151731b.m133876b();
        }
        this.f151732c.m140676a();
    }
}
