package com.yandex.mobile.ads.impl;

import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.t0 */
/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class C22474t0 {
    @Nullable
    /* JADX INFO: renamed from: a */
    public static String m140914a() {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread", false, qw0.class.getClassLoader());
            Intrinsics.m151743i(cls, "forName(...)");
            Method declaredMethod = cls.getDeclaredMethod("currentActivityThread", null);
            declaredMethod.setAccessible(true);
            Method declaredMethod2 = cls.getDeclaredMethod("getProcessName", null);
            declaredMethod2.setAccessible(true);
            Object objInvoke = declaredMethod2.invoke(declaredMethod.invoke(null, null), null);
            Intrinsics.m151742h(objInvoke, "null cannot be cast to non-null type kotlin.String");
            return (String) objInvoke;
        } catch (Throwable unused) {
            dl0.m135498c(new Object[0]);
            return null;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public static String m140915b() {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread", false, qw0.class.getClassLoader());
            Intrinsics.m151743i(cls, "forName(...)");
            Method declaredMethod = cls.getDeclaredMethod("currentProcessName", null);
            declaredMethod.setAccessible(true);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, null);
            Intrinsics.m151742h(objInvoke, "null cannot be cast to non-null type kotlin.String");
            return (String) objInvoke;
        } catch (Throwable unused) {
            dl0.m135498c(new Object[0]);
            return null;
        }
    }
}
