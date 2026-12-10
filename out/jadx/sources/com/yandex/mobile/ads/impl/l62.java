package com.yandex.mobile.ads.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class l62 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final q62 f154909a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final sd1 f154910b;

    public l62(@NotNull sd1 positionProviderHolder, @NotNull q62 videoDurationHolder) {
        Intrinsics.m151744j(videoDurationHolder, "videoDurationHolder");
        Intrinsics.m151744j(positionProviderHolder, "positionProviderHolder");
        this.f154909a = videoDurationHolder;
        this.f154910b = positionProviderHolder;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m138394a() {
        long jM139979a = this.f154909a.m139979a();
        if (jM139979a != C16907C.TIME_UNSET) {
            nc1 nc1VarM140699b = this.f154910b.m140699b();
            if ((nc1VarM140699b != null ? nc1VarM140699b.mo139112a() : -1L) + 1000 >= jM139979a) {
                return true;
            }
        }
        return false;
    }
}
