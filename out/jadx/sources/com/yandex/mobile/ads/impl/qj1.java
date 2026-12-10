package com.yandex.mobile.ads.impl;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class qj1 {
    /* JADX INFO: renamed from: a */
    public static void m140084a(@NotNull Uri.Builder builder, @NotNull String key, @Nullable String str) {
        Intrinsics.m151744j(builder, "builder");
        Intrinsics.m151744j(key, "key");
        if (str == null || str.length() == 0) {
            return;
        }
        builder.appendQueryParameter(key, str);
    }
}
