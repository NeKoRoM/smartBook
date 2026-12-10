package com.yandex.mobile.ads.impl;

import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.util.Util;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.w3 */
/* JADX INFO: loaded from: classes9.dex */
public final class C22670w3 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21714h5 f160402a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22477t2 f160403b;

    @JvmOverloads
    public C22670w3(@NotNull q62 videoDurationHolder, @NotNull C21714h5 adPlaybackStateController, @NotNull C22477t2 adBreakTimingProvider) {
        Intrinsics.m151744j(videoDurationHolder, "videoDurationHolder");
        Intrinsics.m151744j(adPlaybackStateController, "adPlaybackStateController");
        Intrinsics.m151744j(adBreakTimingProvider, "adBreakTimingProvider");
        this.f160402a = adPlaybackStateController;
        this.f160403b = adBreakTimingProvider;
    }

    /* JADX INFO: renamed from: a */
    public final int m142287a(@NotNull C22645vq adBreakPosition) {
        Intrinsics.m151744j(adBreakPosition, "adBreakPosition");
        long jM140931a = this.f160403b.m140931a(adBreakPosition);
        AdPlaybackState adPlaybackStateM136899a = this.f160402a.m136899a();
        if (jM140931a == Long.MIN_VALUE) {
            int i3 = adPlaybackStateM136899a.f38791c;
            if (i3 <= 0 || adPlaybackStateM136899a.m31735d(i3 - 1).f38805b != Long.MIN_VALUE) {
                return -1;
            }
            return adPlaybackStateM136899a.f38791c - 1;
        }
        long jM32936G0 = Util.m32936G0(jM140931a);
        int i4 = adPlaybackStateM136899a.f38791c;
        for (int i5 = 0; i5 < i4; i5++) {
            long j3 = adPlaybackStateM136899a.m31735d(i5).f38805b;
            if (j3 != Long.MIN_VALUE && Math.abs(j3 - jM32936G0) <= 1000) {
                return i5;
            }
        }
        return -1;
    }
}
