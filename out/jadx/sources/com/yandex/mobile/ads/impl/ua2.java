package com.yandex.mobile.ads.impl;

import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class ua2 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static jk1 m141382a(@NotNull d71 response) {
        Intrinsics.m151744j(response, "response");
        int i3 = response.f151316a;
        nk1 nk1Var = new nk1(response.f151317b);
        Map<String, String> mapK = response.f151318c;
        if (mapK == null) {
            mapK = MapsKt.m151206k();
        }
        return new jk1(i3, nk1Var, mapK);
    }
}
