package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.source.ads.AdPlaybackState;
import com.google.android.exoplayer2.util.Util;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class o40 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final td1 f156161a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final r62 f156162b;

    public o40(@NotNull td1 positionProviderHolder, @NotNull r62 videoDurationHolder) {
        Intrinsics.m151744j(positionProviderHolder, "positionProviderHolder");
        Intrinsics.m151744j(videoDurationHolder, "videoDurationHolder");
        this.f156161a = positionProviderHolder;
        this.f156162b = videoDurationHolder;
    }

    /* JADX INFO: renamed from: a */
    public final void m139351a() {
        this.f156161a.m141065a((q40) null);
    }

    /* JADX INFO: renamed from: a */
    public final void m139352a(@NotNull AdPlaybackState adPlaybackState, int i3) {
        Intrinsics.m151744j(adPlaybackState, "adPlaybackState");
        long jM74032h1 = Util.m74032h1(adPlaybackState.m71050d(i3).f77334b);
        if (jM74032h1 == Long.MIN_VALUE) {
            jM74032h1 = this.f156162b.m140257a();
        }
        this.f156161a.m141065a(new q40(jM74032h1));
    }
}
