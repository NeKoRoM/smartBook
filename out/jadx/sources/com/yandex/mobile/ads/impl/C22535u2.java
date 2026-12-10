package com.yandex.mobile.ads.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.u2 */
/* JADX INFO: loaded from: classes13.dex */
public final class C22535u2 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final r62 f159082a;

    public C22535u2(@NotNull r62 videoDurationHolder) {
        Intrinsics.m151744j(videoDurationHolder, "videoDurationHolder");
        this.f159082a = videoDurationHolder;
    }

    /* JADX INFO: renamed from: a */
    public final long m141326a(@NotNull C22645vq adBreakPosition) {
        Intrinsics.m151744j(adBreakPosition, "adBreakPosition");
        long jM142183b = adBreakPosition.m142183b();
        int iOrdinal = adBreakPosition.m142182a().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return jM142183b;
            }
        } else {
            if (jM142183b == 100) {
                return Long.MIN_VALUE;
            }
            if (jM142183b == 0) {
                return 0L;
            }
            if (this.f159082a.m140257a() != C16907C.TIME_UNSET) {
                return (long) ((jM142183b / 100) * this.f159082a.m140257a());
            }
        }
        return -1L;
    }
}
