package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.source.ads.AdPlaybackState;
import com.google.android.exoplayer2.util.Util;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.x3 */
/* JADX INFO: loaded from: classes2.dex */
public final class C22727x3 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21771i5 f160729a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22535u2 f160730b;

    @JvmOverloads
    public C22727x3(@NotNull r62 videoDurationHolder, @NotNull C21771i5 adPlaybackStateController, @NotNull C22535u2 adBreakTimingProvider) {
        Intrinsics.m151744j(videoDurationHolder, "videoDurationHolder");
        Intrinsics.m151744j(adPlaybackStateController, "adPlaybackStateController");
        Intrinsics.m151744j(adBreakTimingProvider, "adBreakTimingProvider");
        this.f160729a = adPlaybackStateController;
        this.f160730b = adBreakTimingProvider;
    }

    /* JADX INFO: renamed from: a */
    public final int m142603a(@NotNull C22645vq adBreakPosition) {
        Intrinsics.m151744j(adBreakPosition, "adBreakPosition");
        long jM141326a = this.f160730b.m141326a(adBreakPosition);
        AdPlaybackState adPlaybackStateM137226a = this.f160729a.m137226a();
        if (jM141326a == Long.MIN_VALUE) {
            int i3 = adPlaybackStateM137226a.f77320c;
            if (i3 <= 0 || adPlaybackStateM137226a.m71050d(i3 - 1).f77334b != Long.MIN_VALUE) {
                return -1;
            }
            return adPlaybackStateM137226a.f77320c - 1;
        }
        long jM73960B0 = Util.m73960B0(jM141326a);
        int i4 = adPlaybackStateM137226a.f77320c;
        for (int i5 = 0; i5 < i4; i5++) {
            long j3 = adPlaybackStateM137226a.m71050d(i5).f77334b;
            if (j3 != Long.MIN_VALUE && Math.abs(j3 - jM73960B0) <= 1000) {
                return i5;
            }
        }
        return -1;
    }
}
