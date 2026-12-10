package com.yandex.mobile.ads.impl;

import android.util.Base64;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vh */
/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class C22629vh {
    @Nullable
    /* JADX INFO: renamed from: a */
    public static String m142001a(@NotNull String value) {
        Intrinsics.m151744j(value, "value");
        byte[] bytes = value.getBytes(Charsets.UTF_8);
        Intrinsics.m151743i(bytes, "getBytes(...)");
        return m142002a(bytes);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static String m142002a(@NotNull byte[] data) {
        Object objM150685b;
        Intrinsics.m151744j(data, "data");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM150685b = Result.m150685b(Base64.encodeToString(data, 2));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        if (Result.m150688e(objM150685b) != null) {
            dl0.m135498c(new Object[0]);
        }
        if (Result.m150690g(objM150685b)) {
            objM150685b = null;
        }
        return (String) objM150685b;
    }
}
