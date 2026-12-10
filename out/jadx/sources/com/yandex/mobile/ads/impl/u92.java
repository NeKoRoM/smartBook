package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
public final class u92 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static String m141378a(@NotNull String string) {
        Intrinsics.m151744j(string, "string");
        String string2 = StringsKt.m158044o1(string).toString();
        if (string2.length() <= 0) {
            return "";
        }
        return "yma_" + string2;
    }
}
