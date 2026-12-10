package org.chromium.support_lib_boundary.util;

import android.os.Build;
import androidx.annotation.RequiresApi;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Collection;

/* JADX INFO: loaded from: classes5.dex */
public class BoundaryInterfaceReflectionUtil {

    /* JADX INFO: loaded from: classes2.dex */
    @RequiresApi
    private static class InvocationHandlerWithDelegateGetter implements InvocationHandler {

        /* JADX INFO: renamed from: a */
        private final Object f186036a;

        public InvocationHandlerWithDelegateGetter(Object obj) {
            this.f186036a = obj;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            try {
                return BoundaryInterfaceReflectionUtil.m163605d(method, this.f186036a.getClass().getClassLoader()).invoke(this.f186036a, objArr);
            } catch (InvocationTargetException e3) {
                throw e3.getTargetException();
            } catch (ReflectiveOperationException e4) {
                throw new RuntimeException("Reflection failed for method " + method, e4);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m163602a(Class cls, InvocationHandler invocationHandler) {
        if (invocationHandler == null) {
            return null;
        }
        return cls.cast(Proxy.newProxyInstance(BoundaryInterfaceReflectionUtil.class.getClassLoader(), new Class[]{cls}, invocationHandler));
    }

    /* JADX INFO: renamed from: b */
    public static boolean m163603b(Collection collection, String str) {
        if (!collection.contains(str)) {
            if (m163606e()) {
                if (collection.contains(str + ":dev")) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static InvocationHandler m163604c(Object obj) {
        if (obj == null) {
            return null;
        }
        return new InvocationHandlerWithDelegateGetter(obj);
    }

    /* JADX INFO: renamed from: d */
    public static Method m163605d(Method method, ClassLoader classLoader) throws ClassNotFoundException {
        return Class.forName(method.getDeclaringClass().getName(), true, classLoader).getDeclaredMethod(method.getName(), method.getParameterTypes());
    }

    /* JADX INFO: renamed from: e */
    private static boolean m163606e() {
        String str = Build.TYPE;
        return "eng".equals(str) || "userdebug".equals(str);
    }
}
