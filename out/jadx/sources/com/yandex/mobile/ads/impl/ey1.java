package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.ads.AdPlaybackState;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class ey1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21771i5 f152205a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21319ba f152206b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final tb1 f152207c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final uc1 f152208d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final r62 f152209e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final e12 f152210f;

    @JvmOverloads
    public ey1(@NotNull C21771i5 adPlaybackStateController, @NotNull sc1 playerStateController, @NotNull C21319ba adsPlaybackInitializer, @NotNull tb1 playbackChangesHandler, @NotNull uc1 playerStateHolder, @NotNull r62 videoDurationHolder, @NotNull e12 updatedDurationAdPlaybackProvider) {
        Intrinsics.m151744j(adPlaybackStateController, "adPlaybackStateController");
        Intrinsics.m151744j(playerStateController, "playerStateController");
        Intrinsics.m151744j(adsPlaybackInitializer, "adsPlaybackInitializer");
        Intrinsics.m151744j(playbackChangesHandler, "playbackChangesHandler");
        Intrinsics.m151744j(playerStateHolder, "playerStateHolder");
        Intrinsics.m151744j(videoDurationHolder, "videoDurationHolder");
        Intrinsics.m151744j(updatedDurationAdPlaybackProvider, "updatedDurationAdPlaybackProvider");
        this.f152205a = adPlaybackStateController;
        this.f152206b = adsPlaybackInitializer;
        this.f152207c = playbackChangesHandler;
        this.f152208d = playerStateHolder;
        this.f152209e = videoDurationHolder;
        this.f152210f = updatedDurationAdPlaybackProvider;
    }

    /* JADX INFO: renamed from: a */
    public final void m136031a(@NotNull Timeline timeline) {
        Intrinsics.m151744j(timeline, "timeline");
        if (timeline.m68261u()) {
            return;
        }
        if (timeline.mo68032m() != 1) {
            dl0.m135497b(new Object[0]);
        }
        this.f152208d.m141388a(timeline);
        Timeline.Period periodM68257j = timeline.m68257j(0, this.f152208d.m141387a());
        Intrinsics.m151743i(periodM68257j, "getPeriod(...)");
        long j3 = periodM68257j.f74235f;
        this.f152209e.m140258a(Util.m74032h1(j3));
        if (j3 != C16907C.TIME_UNSET) {
            AdPlaybackState adPlaybackState = this.f152205a.m137226a();
            this.f152210f.getClass();
            Intrinsics.m151744j(adPlaybackState, "adPlaybackState");
            AdPlaybackState adPlaybackStateM71059n = adPlaybackState.m71059n(j3);
            Intrinsics.m151743i(adPlaybackStateM71059n, "withContentDurationUs(...)");
            int i3 = adPlaybackStateM71059n.f77320c;
            for (int i4 = 0; i4 < i3; i4++) {
                if (adPlaybackStateM71059n.m71050d(i4).f77334b > j3) {
                    adPlaybackStateM71059n = adPlaybackStateM71059n.m71062q(i4);
                    Intrinsics.m151743i(adPlaybackStateM71059n, "withSkippedAdGroup(...)");
                }
            }
            this.f152205a.m137227a(adPlaybackStateM71059n);
        }
        if (!this.f152206b.m134260a()) {
            this.f152206b.m134261b();
        }
        this.f152207c.m141040a();
    }
}
