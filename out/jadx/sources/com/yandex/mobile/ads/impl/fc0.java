package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class fc0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private static final Regex f152349a = new Regex("(?:[a-z0-9](?:[a-z0-9-]{0,61}[a-z0-9])?\\.)+[a-z0-9][a-z0-9-]{0,61}[a-z0-9]");

    /* JADX INFO: renamed from: a */
    public static boolean m136134a(@Nullable String str) {
        if (str != null) {
            return f152349a.m157911i(str);
        }
        return false;
    }
}
