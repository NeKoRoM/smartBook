package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.source.ads.AdPlaybackState;
import com.google.android.exoplayer2.util.Util;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
public final class tn0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final td1 f158848a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final r62 f158849b;

    public tn0(@NotNull td1 positionProviderHolder, @NotNull r62 videoDurationHolder) {
        Intrinsics.m151744j(positionProviderHolder, "positionProviderHolder");
        Intrinsics.m151744j(videoDurationHolder, "videoDurationHolder");
        this.f158848a = positionProviderHolder;
        this.f158849b = videoDurationHolder;
    }

    /* JADX INFO: renamed from: a */
    public final int m141133a(@NotNull AdPlaybackState adPlaybackState) {
        Intrinsics.m151744j(adPlaybackState, "adPlaybackState");
        oc1 oc1VarM141066b = this.f158848a.m141066b();
        if (oc1VarM141066b == null) {
            return -1;
        }
        long jM73960B0 = Util.m73960B0(this.f158849b.m140257a());
        long jM73960B1 = Util.m73960B0(oc1VarM141066b.mo139405a());
        int iM71052f = adPlaybackState.m71052f(jM73960B1, jM73960B0);
        return iM71052f == -1 ? adPlaybackState.m71051e(jM73960B1, jM73960B0) : iM71052f;
    }
}
