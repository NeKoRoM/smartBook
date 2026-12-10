package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.AbstractList;

/* JADX INFO: loaded from: classes10.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Throwables {

    /* JADX INFO: renamed from: a */
    private static final Object f86127a;

    /* JADX INFO: renamed from: b */
    private static final Method f86128b;

    /* JADX INFO: renamed from: c */
    private static final Method f86129c;

    /* JADX INFO: renamed from: com.google.common.base.Throwables$1 */
    /* JADX INFO: loaded from: classes7.dex */
    class C110341 extends AbstractList<StackTraceElement> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Throwable f86130b;

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public StackTraceElement get(int i3) {
            Method method = Throwables.f86128b;
            java.util.Objects.requireNonNull(method);
            Object obj = Throwables.f86127a;
            java.util.Objects.requireNonNull(obj);
            return (StackTraceElement) Throwables.m79381i(method, obj, this.f86130b, Integer.valueOf(i3));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            Method method = Throwables.f86129c;
            java.util.Objects.requireNonNull(method);
            Object obj = Throwables.f86127a;
            java.util.Objects.requireNonNull(obj);
            return ((Integer) Throwables.m79381i(method, obj, this.f86130b)).intValue();
        }
    }

    static {
        Object objM79378f = m79378f();
        f86127a = objM79378f;
        f86128b = objM79378f == null ? null : m79377e();
        f86129c = objM79378f != null ? m79380h(objM79378f) : null;
    }

    /* JADX INFO: renamed from: e */
    private static Method m79377e() {
        return m79379g("getStackTraceElement", Throwable.class, Integer.TYPE);
    }

    /* JADX INFO: renamed from: f */
    private static Object m79378f() {
        try {
            return Class.forName("sun.misc.SharedSecrets", false, null).getMethod("getJavaLangAccess", null).invoke(null, null);
        } catch (ThreadDeath e3) {
            throw e3;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    private static Method m79379g(String str, Class... clsArr) {
        try {
            return Class.forName("sun.misc.JavaLangAccess", false, null).getMethod(str, clsArr);
        } catch (ThreadDeath e3) {
            throw e3;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    private static Method m79380h(Object obj) {
        try {
            Method methodM79379g = m79379g("getStackTraceDepth", Throwable.class);
            if (methodM79379g == null) {
                return null;
            }
            methodM79379g.invoke(obj, new Throwable());
            return methodM79379g;
        } catch (IllegalAccessException | UnsupportedOperationException | InvocationTargetException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static Object m79381i(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e3) {
            throw new RuntimeException(e3);
        } catch (InvocationTargetException e4) {
            throw m79382j(e4.getCause());
        }
    }

    /* JADX INFO: renamed from: j */
    public static RuntimeException m79382j(Throwable th) {
        m79387o(th);
        throw new RuntimeException(th);
    }

    /* JADX INFO: renamed from: k */
    public static void m79383k(Throwable th, Class cls) throws Throwable {
        if (th != null) {
            m79386n(th, cls);
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m79384l(Throwable th) {
        if (th != null) {
            m79387o(th);
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m79385m(Throwable th, Class cls) throws Throwable {
        m79383k(th, cls);
        m79384l(th);
    }

    /* JADX INFO: renamed from: n */
    public static void m79386n(Throwable th, Class cls) throws Throwable {
        Preconditions.m79303q(th);
        if (cls.isInstance(th)) {
            throw ((Throwable) cls.cast(th));
        }
    }

    /* JADX INFO: renamed from: o */
    public static void m79387o(Throwable th) {
        Preconditions.m79303q(th);
        if (th instanceof RuntimeException) {
            throw ((RuntimeException) th);
        }
        if (th instanceof Error) {
            throw ((Error) th);
        }
    }
}
