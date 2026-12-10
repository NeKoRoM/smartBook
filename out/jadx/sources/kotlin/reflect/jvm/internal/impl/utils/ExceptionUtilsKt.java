package kotlin.reflect.jvm.internal.impl.utils;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class ExceptionUtilsKt {
    /* JADX INFO: renamed from: a */
    public static final boolean m157713a(Throwable th) {
        Intrinsics.m151744j(th, "<this>");
        Class<?> superclass = th.getClass();
        while (!Intrinsics.m151739e(superclass.getCanonicalName(), "com.intellij.openapi.progress.ProcessCanceledException")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static final RuntimeException m157714b(Throwable e3) throws Throwable {
        Intrinsics.m151744j(e3, "e");
        throw e3;
    }
}
