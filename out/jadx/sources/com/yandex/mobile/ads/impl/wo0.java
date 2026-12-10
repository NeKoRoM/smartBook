package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class wo0 {
    /* JADX INFO: renamed from: a */
    private static Object m142472a(Context context, String str) {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        Object obj;
        try {
            try {
                applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            } catch (Throwable unused) {
                dl0.m135498c(new Object[0]);
                applicationInfo = null;
            }
            if (applicationInfo == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey(str) || (obj = bundle.get(str)) == null) {
                return null;
            }
            return obj;
        } catch (Throwable unused2) {
            dl0.m135498c(new Object[0]);
            return null;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static String m142473a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        return (String) m142472a(context, xo0.f161018f.m142808a());
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public static Boolean m142474b(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        return (Boolean) m142472a(context, xo0.f161016d.m142808a());
    }

    /* JADX INFO: renamed from: c */
    public static boolean m142475c(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        Boolean bool = (Boolean) m142472a(context, xo0.f161019g.m142808a());
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m142476d(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        Boolean bool = (Boolean) m142472a(context, xo0.f161015c.m142808a());
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public static Boolean m142477e(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        return (Boolean) m142472a(context, xo0.f161017e.m142808a());
    }
}
