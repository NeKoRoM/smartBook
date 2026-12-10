package com.yandex.mobile.ads.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.t2 */
/* JADX INFO: loaded from: classes13.dex */
public final class C22477t2 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final q62 f158563a;

    public C22477t2(@NotNull q62 videoDurationHolder) {
        Intrinsics.m151744j(videoDurationHolder, "videoDurationHolder");
        this.f158563a = videoDurationHolder;
    }

    /* JADX INFO: renamed from: a */
    public final long m140931a(@NotNull C22645vq adBreakPosition) {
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
            if (this.f158563a.m139979a() != C16907C.TIME_UNSET) {
                return (long) ((jM142183b / 100) * this.f158563a.m139979a());
            }
        }
        return -1L;
    }
}
