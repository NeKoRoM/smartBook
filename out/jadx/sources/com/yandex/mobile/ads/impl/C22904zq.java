package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.instream.InstreamAd;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.zq */
/* JADX INFO: loaded from: classes10.dex */
public final class C22904zq {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static C22458sq m143602a(@NotNull InstreamAd instreamAd) {
        Intrinsics.m151744j(instreamAd, "instreamAd");
        if (instreamAd instanceof vd2) {
            return ((vd2) instreamAd).m141988a();
        }
        throw new IllegalArgumentException("You should pass InstreamAd received from InstreamAdLoader");
    }
}
