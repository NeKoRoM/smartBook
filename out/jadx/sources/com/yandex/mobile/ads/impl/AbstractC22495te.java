package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.te */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC22495te<T, V> {
    @NotNull
    /* JADX INFO: renamed from: a */
    protected static C22061me m141067a(@NotNull String name, @NotNull String type, @NotNull Object value) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(type, "type");
        Intrinsics.m151744j(value, "value");
        return new C22061me(name, type, value, null, false, false);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public abstract C22061me mo134247a(Object obj, @NotNull String str);
}
