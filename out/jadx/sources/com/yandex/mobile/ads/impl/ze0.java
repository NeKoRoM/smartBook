package com.yandex.mobile.ads.impl;

import android.widget.ImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ze0 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static String m143539a(@NotNull String url) {
        Intrinsics.m151744j(url, "url");
        return m143540a(url, ImageView.ScaleType.CENTER_INSIDE);
    }

    /* JADX INFO: renamed from: a */
    private static String m143540a(String str, ImageView.ScaleType scaleType) {
        return "#S" + scaleType.ordinal() + str;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static String m143541b(@NotNull String url, @NotNull ImageView.ScaleType scaleType) {
        Intrinsics.m151744j(url, "url");
        Intrinsics.m151744j(scaleType, "scaleType");
        return m143540a(url, scaleType);
    }
}
