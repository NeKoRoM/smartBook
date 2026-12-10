package com.yandex.mobile.ads.impl;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
public final class c71 {
    @JvmStatic
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final wa2 m134734a() {
        return new wa2(new ua2(), new g71());
    }

    @JvmStatic
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final xa2 m134735a(@NotNull C21645g3 adConfiguration, @NotNull ab2 volleyResponseBodyParser) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(volleyResponseBodyParser, "volleyResponseBodyParser");
        pk1 responseBodyParser = new pk1(volleyResponseBodyParser);
        ua2 ua2Var = new ua2();
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(responseBodyParser, "responseBodyParser");
        return new xa2(adConfiguration, volleyResponseBodyParser, responseBodyParser, ua2Var, new j71(adConfiguration, responseBodyParser, new w40(), new nu0(), new il1(), new C22774xp(), new kc0(), new eo0(), new C22549ub(), new C22045m7()));
    }
}
