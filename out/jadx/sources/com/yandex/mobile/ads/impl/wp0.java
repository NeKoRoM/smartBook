package com.yandex.mobile.ads.impl;

import java.util.Locale;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class wp0 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static String m142483a() {
        String string = UUID.randomUUID().toString();
        Intrinsics.m151743i(string, "toString(...)");
        String lowerCase = StringsKt.m157963J(string, "-", "", false, 4, null).toLowerCase(Locale.ROOT);
        Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }
}
