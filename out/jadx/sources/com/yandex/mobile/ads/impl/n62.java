package com.yandex.mobile.ads.impl;

import androidx.media3.common.AdPlaybackState;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
public final class n62 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21714h5 f155808a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final m72 f155809b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final l62 f155810c;

    /* JADX INFO: renamed from: d */
    private boolean f155811d;

    @JvmOverloads
    public n62(@NotNull C21714h5 adPlaybackStateController, @NotNull q62 videoDurationHolder, @NotNull sd1 positionProviderHolder, @NotNull m72 videoPlayerEventsController, @NotNull l62 videoCompleteNotifyPolicy) {
        Intrinsics.m151744j(adPlaybackStateController, "adPlaybackStateController");
        Intrinsics.m151744j(videoDurationHolder, "videoDurationHolder");
        Intrinsics.m151744j(positionProviderHolder, "positionProviderHolder");
        Intrinsics.m151744j(videoPlayerEventsController, "videoPlayerEventsController");
        Intrinsics.m151744j(videoCompleteNotifyPolicy, "videoCompleteNotifyPolicy");
        this.f155808a = adPlaybackStateController;
        this.f155809b = videoPlayerEventsController;
        this.f155810c = videoCompleteNotifyPolicy;
    }

    /* JADX INFO: renamed from: a */
    public final void m139037a() {
        if (this.f155811d) {
            return;
        }
        this.f155811d = true;
        AdPlaybackState adPlaybackStateM136899a = this.f155808a.m136899a();
        int i3 = adPlaybackStateM136899a.f38791c;
        for (int i4 = 0; i4 < i3; i4++) {
            AdPlaybackState.AdGroup adGroupM31735d = adPlaybackStateM136899a.m31735d(i4);
            Intrinsics.m151743i(adGroupM31735d, "getAdGroup(...)");
            if (adGroupM31735d.f38805b != Long.MIN_VALUE) {
                if (adGroupM31735d.f38806c < 0) {
                    adPlaybackStateM136899a = adPlaybackStateM136899a.m31740j(i4, 1);
                    Intrinsics.m151743i(adPlaybackStateM136899a, "withAdCount(...)");
                }
                adPlaybackStateM136899a = adPlaybackStateM136899a.m31747q(i4);
                Intrinsics.m151743i(adPlaybackStateM136899a, "withSkippedAdGroup(...)");
                this.f155808a.m136900a(adPlaybackStateM136899a);
            }
        }
        this.f155809b.onVideoCompleted();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m139038b() {
        return this.f155811d;
    }

    /* JADX INFO: renamed from: c */
    public final void m139039c() {
        if (this.f155810c.m138394a()) {
            m139037a();
        }
    }
}
