package com.yandex.mobile.ads.impl;

import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.util.Util;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
public final class n40 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final sd1 f155792a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final q62 f155793b;

    public n40(@NotNull sd1 positionProviderHolder, @NotNull q62 videoDurationHolder) {
        Intrinsics.m151744j(positionProviderHolder, "positionProviderHolder");
        Intrinsics.m151744j(videoDurationHolder, "videoDurationHolder");
        this.f155792a = positionProviderHolder;
        this.f155793b = videoDurationHolder;
    }

    /* JADX INFO: renamed from: a */
    public final void m139025a() {
        this.f155792a.m140698a((p40) null);
    }

    /* JADX INFO: renamed from: a */
    public final void m139026a(@NotNull AdPlaybackState adPlaybackState, int i3) {
        Intrinsics.m151744j(adPlaybackState, "adPlaybackState");
        long jM33016n1 = Util.m33016n1(adPlaybackState.m31735d(i3).f38805b);
        if (jM33016n1 == Long.MIN_VALUE) {
            jM33016n1 = this.f155793b.m139979a();
        }
        this.f155792a.m140698a(new p40(jM33016n1));
    }
}
