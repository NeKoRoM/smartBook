package com.mbridge.msdk.mbsignalcommon.p286c;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.C16489af;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.mbridge.msdk.mbsignalcommon.c.a */
/* JADX INFO: loaded from: classes8.dex */
public final class C16596a {

    /* JADX INFO: renamed from: a */
    private static a f124043a;

    /* JADX INFO: renamed from: com.mbridge.msdk.mbsignalcommon.c.a$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        boolean m113463a(b.a aVar);
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.mbsignalcommon.c.a$b */
    public static abstract class b {

        /* JADX INFO: renamed from: com.mbridge.msdk.mbsignalcommon.c.a$b$a */
        /* JADX INFO: loaded from: classes6.dex */
        public static class a extends Throwable {

            /* JADX INFO: renamed from: a */
            private Class<?> f124044a;

            /* JADX INFO: renamed from: b */
            private String f124045b;

            public a(Exception exc) {
                super(exc);
            }

            public a(String str) {
                super(str);
            }

            /* JADX INFO: renamed from: a */
            public final void m113464a(Class<?> cls) {
                this.f124044a = cls;
            }

            /* JADX INFO: renamed from: a */
            public final void m113465a(String str) {
                this.f124045b = str;
            }

            @Override // java.lang.Throwable
            public final String toString() {
                if (getCause() == null) {
                    return super.toString();
                }
                return a.class.getName() + ": " + getCause();
            }
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.mbsignalcommon.c.a$c */
    public static class c<C> {

        /* JADX INFO: renamed from: a */
        protected Class<C> f124046a;

        public c(Class<C> cls) {
            this.f124046a = cls;
        }

        /* JADX INFO: renamed from: a */
        public final d m113466a(String str, Class<?>... clsArr) throws b.a {
            return new d(this.f124046a, str, clsArr, 0);
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.mbsignalcommon.c.a$d */
    /* JADX INFO: loaded from: classes5.dex */
    public static class d {

        /* JADX INFO: renamed from: a */
        protected final Method f124047a;

        d(Class<?> cls, String str, Class<?>[] clsArr, int i3) throws b.a {
            Method declaredMethod = null;
            if (cls == null) {
                this.f124047a = null;
                return;
            }
            while (cls != Object.class && cls != null) {
                try {
                    declaredMethod = cls.getDeclaredMethod(str, clsArr);
                    break;
                } catch (NoSuchMethodException e3) {
                    if (MBridgeConstans.DEBUG && cls.getSuperclass() == Object.class) {
                        e3.printStackTrace();
                    }
                    cls = cls.getSuperclass();
                } catch (SecurityException e4) {
                    try {
                        try {
                            if (MBridgeConstans.DEBUG && cls.getSuperclass() == Object.class) {
                                e4.printStackTrace();
                            }
                            cls = cls.getSuperclass();
                        } catch (Exception e5) {
                            b.a aVar = new b.a(e5);
                            aVar.m113464a(cls);
                            aVar.m113465a(str);
                            C16596a.m113462b(aVar);
                        }
                    } catch (Throwable th) {
                        this.f124047a = declaredMethod;
                        throw th;
                    }
                }
            }
            if (declaredMethod != null) {
                if (i3 > 0 && (declaredMethod.getModifiers() & i3) != i3) {
                    C16596a.m113462b(new b.a(declaredMethod + " does not match modifiers: " + i3));
                }
                declaredMethod.setAccessible(true);
            }
            this.f124047a = declaredMethod;
        }

        /* JADX INFO: renamed from: a */
        public final Object m113467a(Object obj, Object... objArr) throws IllegalArgumentException, InvocationTargetException {
            Method method = this.f124047a;
            if (method == null) {
                return null;
            }
            try {
                return method.invoke(obj, objArr);
            } catch (Exception e3) {
                C16489af.m112964a("MappingedMethod", "invoke error:" + e3.getMessage());
                return null;
            }
        }

        /* JADX INFO: renamed from: a */
        public final Method m113468a() {
            return this.f124047a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static <T> c<T> m113460a(ClassLoader classLoader, String str) throws b.a {
        try {
            return new c<>(classLoader.loadClass(str));
        } catch (Exception e3) {
            m113462b(new b.a(e3));
            return new c<>(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static void m113462b(b.a aVar) throws b.a {
        a aVar2 = f124043a;
        if (aVar2 == null || !aVar2.m113463a(aVar)) {
            throw aVar;
        }
    }
}
