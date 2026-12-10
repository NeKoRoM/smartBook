package com.yandex.mobile.ads.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class u72 implements vf1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22169o8 f159137a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final td1 f159138b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final r62 f159139c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final uc1 f159140d;

    @JvmOverloads
    public u72(@NotNull C22169o8 adStateHolder, @NotNull sc1 playerStateController, @NotNull td1 positionProviderHolder, @NotNull r62 videoDurationHolder, @NotNull uc1 playerStateHolder) {
        Intrinsics.m151744j(adStateHolder, "adStateHolder");
        Intrinsics.m151744j(playerStateController, "playerStateController");
        Intrinsics.m151744j(positionProviderHolder, "positionProviderHolder");
        Intrinsics.m151744j(videoDurationHolder, "videoDurationHolder");
        Intrinsics.m151744j(playerStateHolder, "playerStateHolder");
        this.f159137a = adStateHolder;
        this.f159138b = positionProviderHolder;
        this.f159139c = videoDurationHolder;
        this.f159140d = playerStateHolder;
    }

    @Override // com.yandex.mobile.ads.impl.vf1
    @NotNull
    /* JADX INFO: renamed from: a */
    public final bc1 mo138808a() {
        long jMo139405a;
        rd1 rd1VarM141063a = this.f159138b.m141063a();
        oc1 oc1VarM141066b = this.f159138b.m141066b();
        if (rd1VarM141063a != null) {
            jMo139405a = rd1VarM141063a.mo139405a();
        } else {
            jMo139405a = (oc1VarM141066b == null || this.f159137a.m139382b() || this.f159140d.m141391c()) ? -1L : oc1VarM141066b.mo139405a();
        }
        return new bc1(jMo139405a, this.f159139c.m140257a() != C16907C.TIME_UNSET ? this.f159139c.m140257a() : -1L);
    }
}
