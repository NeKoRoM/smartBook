package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
final class Java16RecordComponentsLoader {

    /* JADX INFO: renamed from: a */
    public static final Java16RecordComponentsLoader f177188a = new Java16RecordComponentsLoader();

    /* JADX INFO: renamed from: b */
    private static Cache f177189b;

    public static final class Cache {

        /* JADX INFO: renamed from: a */
        private final Method f177190a;

        /* JADX INFO: renamed from: b */
        private final Method f177191b;

        public Cache(Method method, Method method2) {
            this.f177190a = method;
            this.f177191b = method2;
        }

        /* JADX INFO: renamed from: a */
        public final Method m153198a() {
            return this.f177191b;
        }

        /* JADX INFO: renamed from: b */
        public final Method m153199b() {
            return this.f177190a;
        }
    }

    private Java16RecordComponentsLoader() {
    }

    /* JADX INFO: renamed from: a */
    private final Cache m153194a(Object obj) {
        Class<?> cls = obj.getClass();
        try {
            return new Cache(cls.getMethod("getType", null), cls.getMethod("getAccessor", null));
        } catch (NoSuchMethodException unused) {
            return new Cache(null, null);
        }
    }

    /* JADX INFO: renamed from: b */
    private final Cache m153195b(Object obj) {
        Cache cache = f177189b;
        if (cache != null) {
            return cache;
        }
        Cache cacheM153194a = m153194a(obj);
        f177189b = cacheM153194a;
        return cacheM153194a;
    }

    /* JADX INFO: renamed from: c */
    public final Method m153196c(Object recordComponent) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.m151744j(recordComponent, "recordComponent");
        Method methodM153198a = m153195b(recordComponent).m153198a();
        if (methodM153198a == null) {
            return null;
        }
        Object objInvoke = methodM153198a.invoke(recordComponent, null);
        Intrinsics.m151742h(objInvoke, "null cannot be cast to non-null type java.lang.reflect.Method");
        return (Method) objInvoke;
    }

    /* JADX INFO: renamed from: d */
    public final Class m153197d(Object recordComponent) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.m151744j(recordComponent, "recordComponent");
        Method methodM153199b = m153195b(recordComponent).m153199b();
        if (methodM153199b == null) {
            return null;
        }
        Object objInvoke = methodM153199b.invoke(recordComponent, null);
        Intrinsics.m151742h(objInvoke, "null cannot be cast to non-null type java.lang.Class<*>");
        return (Class) objInvoke;
    }
}
