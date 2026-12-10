package com.yandex.mobile.ads.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class m62 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final r62 f155396a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final td1 f155397b;

    public m62(@NotNull td1 positionProviderHolder, @NotNull r62 videoDurationHolder) {
        Intrinsics.m151744j(videoDurationHolder, "videoDurationHolder");
        Intrinsics.m151744j(positionProviderHolder, "positionProviderHolder");
        this.f155396a = videoDurationHolder;
        this.f155397b = positionProviderHolder;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m138810a() {
        long jM140257a = this.f155396a.m140257a();
        if (jM140257a != C16907C.TIME_UNSET) {
            oc1 oc1VarM141066b = this.f155397b.m141066b();
            if ((oc1VarM141066b != null ? oc1VarM141066b.mo139405a() : -1L) + 1000 >= jM140257a) {
                return true;
            }
        }
        return false;
    }
}
