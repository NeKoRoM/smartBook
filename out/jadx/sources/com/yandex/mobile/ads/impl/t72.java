package com.yandex.mobile.ads.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
public final class t72 implements uf1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22113n8 f158691a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final sd1 f158692b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final q62 f158693c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final tc1 f158694d;

    @JvmOverloads
    public t72(@NotNull C22113n8 adStateHolder, @NotNull rc1 playerStateController, @NotNull sd1 positionProviderHolder, @NotNull q62 videoDurationHolder, @NotNull tc1 playerStateHolder) {
        Intrinsics.m151744j(adStateHolder, "adStateHolder");
        Intrinsics.m151744j(playerStateController, "playerStateController");
        Intrinsics.m151744j(positionProviderHolder, "positionProviderHolder");
        Intrinsics.m151744j(videoDurationHolder, "videoDurationHolder");
        Intrinsics.m151744j(playerStateHolder, "playerStateHolder");
        this.f158691a = adStateHolder;
        this.f158692b = positionProviderHolder;
        this.f158693c = videoDurationHolder;
        this.f158694d = playerStateHolder;
    }

    @Override // com.yandex.mobile.ads.impl.uf1
    @NotNull
    /* JADX INFO: renamed from: a */
    public final cc1 mo138392a() {
        long jMo139112a;
        qd1 qd1VarM140696a = this.f158692b.m140696a();
        nc1 nc1VarM140699b = this.f158692b.m140699b();
        if (qd1VarM140696a != null) {
            jMo139112a = qd1VarM140696a.mo139112a();
        } else {
            jMo139112a = (nc1VarM140699b == null || this.f158691a.m139076b() || this.f158694d.m141049c()) ? -1L : nc1VarM140699b.mo139112a();
        }
        return new cc1(jMo139112a, this.f158693c.m139979a() != C16907C.TIME_UNSET ? this.f158693c.m139979a() : -1L);
    }
}
