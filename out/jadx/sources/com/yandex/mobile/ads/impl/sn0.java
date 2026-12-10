package com.yandex.mobile.ads.impl;

import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.util.Util;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class sn0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final sd1 f158401a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final q62 f158402b;

    public sn0(@NotNull sd1 positionProviderHolder, @NotNull q62 videoDurationHolder) {
        Intrinsics.m151744j(positionProviderHolder, "positionProviderHolder");
        Intrinsics.m151744j(videoDurationHolder, "videoDurationHolder");
        this.f158401a = positionProviderHolder;
        this.f158402b = videoDurationHolder;
    }

    /* JADX INFO: renamed from: a */
    public final int m140787a(@NotNull AdPlaybackState adPlaybackState) {
        Intrinsics.m151744j(adPlaybackState, "adPlaybackState");
        nc1 nc1VarM140699b = this.f158401a.m140699b();
        if (nc1VarM140699b == null) {
            return -1;
        }
        long jM32936G0 = Util.m32936G0(this.f158402b.m139979a());
        long jM32936G1 = Util.m32936G0(nc1VarM140699b.mo139112a());
        int iM31737f = adPlaybackState.m31737f(jM32936G1, jM32936G0);
        return iM31737f == -1 ? adPlaybackState.m31736e(jM32936G1, jM32936G0) : iM31737f;
    }
}
