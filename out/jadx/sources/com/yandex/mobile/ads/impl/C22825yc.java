package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yc */
/* JADX INFO: loaded from: classes5.dex */
public final class C22825yc {
    @JvmStatic
    @Nullable
    /* JADX INFO: renamed from: a */
    public static final String m143173a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        try {
            return String.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
        } catch (Exception unused) {
            dl0.m135498c(new Object[0]);
            return null;
        }
    }

    @JvmStatic
    @Nullable
    /* JADX INFO: renamed from: b */
    public static final String m143174b(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            dl0.m135498c(new Object[0]);
            return null;
        }
    }
}
