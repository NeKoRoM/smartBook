package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
final class Java16SealedRecordLoader {

    /* JADX INFO: renamed from: a */
    public static final Java16SealedRecordLoader f177192a = new Java16SealedRecordLoader();

    /* JADX INFO: renamed from: b */
    private static Cache f177193b;

    public static final class Cache {

        /* JADX INFO: renamed from: a */
        private final Method f177194a;

        /* JADX INFO: renamed from: b */
        private final Method f177195b;

        /* JADX INFO: renamed from: c */
        private final Method f177196c;

        /* JADX INFO: renamed from: d */
        private final Method f177197d;

        public Cache(Method method, Method method2, Method method3, Method method4) {
            this.f177194a = method;
            this.f177195b = method2;
            this.f177196c = method3;
            this.f177197d = method4;
        }

        /* JADX INFO: renamed from: a */
        public final Method m153206a() {
            return this.f177195b;
        }

        /* JADX INFO: renamed from: b */
        public final Method m153207b() {
            return this.f177197d;
        }

        /* JADX INFO: renamed from: c */
        public final Method m153208c() {
            return this.f177196c;
        }

        /* JADX INFO: renamed from: d */
        public final Method m153209d() {
            return this.f177194a;
        }
    }

    private Java16SealedRecordLoader() {
    }

    /* JADX INFO: renamed from: a */
    private final Cache m153200a() {
        try {
            return new Cache(Class.class.getMethod("isSealed", null), Class.class.getMethod("getPermittedSubclasses", null), Class.class.getMethod("isRecord", null), Class.class.getMethod("getRecordComponents", null));
        } catch (NoSuchMethodException unused) {
            return new Cache(null, null, null, null);
        }
    }

    /* JADX INFO: renamed from: b */
    private final Cache m153201b() {
        Cache cache = f177193b;
        if (cache != null) {
            return cache;
        }
        Cache cacheM153200a = m153200a();
        f177193b = cacheM153200a;
        return cacheM153200a;
    }

    /* JADX INFO: renamed from: c */
    public final Class[] m153202c(Class clazz) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.m151744j(clazz, "clazz");
        Method methodM153206a = m153201b().m153206a();
        if (methodM153206a == null) {
            return null;
        }
        Object objInvoke = methodM153206a.invoke(clazz, null);
        Intrinsics.m151742h(objInvoke, "null cannot be cast to non-null type kotlin.Array<java.lang.Class<*>>");
        return (Class[]) objInvoke;
    }

    /* JADX INFO: renamed from: d */
    public final Object[] m153203d(Class clazz) {
        Intrinsics.m151744j(clazz, "clazz");
        Method methodM153207b = m153201b().m153207b();
        if (methodM153207b == null) {
            return null;
        }
        return (Object[]) methodM153207b.invoke(clazz, null);
    }

    /* JADX INFO: renamed from: e */
    public final Boolean m153204e(Class clazz) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.m151744j(clazz, "clazz");
        Method methodM153208c = m153201b().m153208c();
        if (methodM153208c == null) {
            return null;
        }
        Object objInvoke = methodM153208c.invoke(clazz, null);
        Intrinsics.m151742h(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
        return (Boolean) objInvoke;
    }

    /* JADX INFO: renamed from: f */
    public final Boolean m153205f(Class clazz) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.m151744j(clazz, "clazz");
        Method methodM153209d = m153201b().m153209d();
        if (methodM153209d == null) {
            return null;
        }
        Object objInvoke = methodM153209d.invoke(clazz, null);
        Intrinsics.m151742h(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
        return (Boolean) objInvoke;
    }
}
