package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.c9 */
/* JADX INFO: loaded from: classes.dex */
public final class C21395c9 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final dz1 f150839a;

    public /* synthetic */ C21395c9() {
        this(new dz1());
    }

    @JvmOverloads
    public C21395c9(@NotNull dz1 trackingDataCreator) {
        Intrinsics.m151744j(trackingDataCreator, "trackingDataCreator");
        this.f150839a = trackingDataCreator;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final q61 m134746a(@NotNull rz0 nativeAdBlock) {
        Intrinsics.m151744j(nativeAdBlock, "nativeAdBlock");
        s11 s11VarM140588c = nativeAdBlock.m140588c();
        List<C22061me<?>> listM140596b = s11VarM140588c.m140596b();
        dz1 dz1Var = this.f150839a;
        List<kr1> listM140603i = s11VarM140588c.m140603i();
        dz1Var.getClass();
        ArrayList arrayListM135619a = dz1.m135619a(null, listM140603i);
        dz1 dz1Var2 = this.f150839a;
        List<String> listM140601g = s11VarM140588c.m140601g();
        dz1Var2.getClass();
        return new q61(listM140596b, arrayListM135619a, dz1.m135619a(null, listM140601g), "ad_unit", s11VarM140588c.m140598d());
    }
}
