package com.yandex.mobile.ads.impl;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class a41 {
    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final boolean m133830a(@NotNull JSONObject jsonNative, @NotNull String... keys) {
        Intrinsics.m151744j(jsonNative, "jsonNative");
        Intrinsics.m151744j(keys, "keys");
        for (String str : keys) {
            if (!jsonNative.has(str)) {
                return false;
            }
        }
        return true;
    }
}
