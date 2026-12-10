package com.yandex.mobile.ads.impl;

import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class zw1 {
    @Nullable
    /* JADX INFO: renamed from: a */
    public static Object m143640a(@NotNull Callable tryBlock, @Nullable Object obj, @NotNull String whileWhat, @NotNull String whatIsNull) {
        Intrinsics.m151744j(tryBlock, "tryBlock");
        Intrinsics.m151744j(whileWhat, "whileWhat");
        Intrinsics.m151744j(whatIsNull, "whatIsNull");
        if (obj == null) {
            dl0.m135501f(new Object[0]);
            return null;
        }
        try {
            return tryBlock.call();
        } catch (Throwable unused) {
            dl0.m135498c(new Object[0]);
            return null;
        }
    }
}
