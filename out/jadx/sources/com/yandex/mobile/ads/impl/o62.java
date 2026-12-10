package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.source.ads.AdPlaybackState;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
public final class o62 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21771i5 f156185a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final l72 f156186b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final m62 f156187c;

    /* JADX INFO: renamed from: d */
    private boolean f156188d;

    @JvmOverloads
    public o62(@NotNull C21771i5 adPlaybackStateController, @NotNull r62 videoDurationHolder, @NotNull td1 positionProviderHolder, @NotNull l72 videoPlayerEventsController, @NotNull m62 videoCompleteNotifyPolicy) {
        Intrinsics.m151744j(adPlaybackStateController, "adPlaybackStateController");
        Intrinsics.m151744j(videoDurationHolder, "videoDurationHolder");
        Intrinsics.m151744j(positionProviderHolder, "positionProviderHolder");
        Intrinsics.m151744j(videoPlayerEventsController, "videoPlayerEventsController");
        Intrinsics.m151744j(videoCompleteNotifyPolicy, "videoCompleteNotifyPolicy");
        this.f156185a = adPlaybackStateController;
        this.f156186b = videoPlayerEventsController;
        this.f156187c = videoCompleteNotifyPolicy;
    }

    /* JADX INFO: renamed from: a */
    public final void m139366a() {
        if (this.f156188d) {
            return;
        }
        this.f156188d = true;
        AdPlaybackState adPlaybackStateM137226a = this.f156185a.m137226a();
        int i3 = adPlaybackStateM137226a.f77320c;
        for (int i4 = 0; i4 < i3; i4++) {
            AdPlaybackState.AdGroup adGroupM71050d = adPlaybackStateM137226a.m71050d(i4);
            Intrinsics.m151743i(adGroupM71050d, "getAdGroup(...)");
            if (adGroupM71050d.f77334b != Long.MIN_VALUE) {
                if (adGroupM71050d.f77335c < 0) {
                    adPlaybackStateM137226a = adPlaybackStateM137226a.m71055j(i4, 1);
                    Intrinsics.m151743i(adPlaybackStateM137226a, "withAdCount(...)");
                }
                adPlaybackStateM137226a = adPlaybackStateM137226a.m71062q(i4);
                Intrinsics.m151743i(adPlaybackStateM137226a, "withSkippedAdGroup(...)");
                this.f156185a.m137227a(adPlaybackStateM137226a);
            }
        }
        this.f156186b.onVideoCompleted();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m139367b() {
        return this.f156188d;
    }

    /* JADX INFO: renamed from: c */
    public final void m139368c() {
        if (this.f156187c.m138810a()) {
            m139366a();
        }
    }
}
