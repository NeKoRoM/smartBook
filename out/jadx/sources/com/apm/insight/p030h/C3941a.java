package com.apm.insight.p030h;

import android.util.Log;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.apm.insight.h.a */
/* JADX INFO: loaded from: classes.dex */
public class C3941a {

    /* JADX INFO: renamed from: a */
    private static final Map<Class<?>, Class<?>> f52103a;

    /* JADX INFO: renamed from: com.apm.insight.h.a$a */
    public static class a<T> {

        /* JADX INFO: renamed from: a */
        public final Class<? extends T> f52104a;

        /* JADX INFO: renamed from: b */
        public final T f52105b;
    }

    static {
        HashMap map = new HashMap();
        f52103a = map;
        Class cls = Boolean.TYPE;
        map.put(Boolean.class, cls);
        Class cls2 = Byte.TYPE;
        map.put(Byte.class, cls2);
        Class cls3 = Character.TYPE;
        map.put(Character.class, cls3);
        Class cls4 = Short.TYPE;
        map.put(Short.class, cls4);
        Class cls5 = Integer.TYPE;
        map.put(Integer.class, cls5);
        Class cls6 = Float.TYPE;
        map.put(Float.class, cls6);
        Class cls7 = Long.TYPE;
        map.put(Long.class, cls7);
        Class cls8 = Double.TYPE;
        map.put(Double.class, cls8);
        map.put(cls, cls);
        map.put(cls2, cls2);
        map.put(cls3, cls3);
        map.put(cls4, cls4);
        map.put(cls5, cls5);
        map.put(cls6, cls6);
        map.put(cls7, cls7);
        map.put(cls8, cls8);
    }

    /* JADX INFO: renamed from: a */
    public static <T> T m44717a(Class<?> cls, String str, Object... objArr) {
        return (T) m44719a(cls, str, m44722a(objArr)).invoke(null, m44723b(objArr));
    }

    /* JADX INFO: renamed from: a */
    public static <T> T m44718a(String str, String str2, Object... objArr) {
        try {
            return (T) m44717a(Class.forName(str), str2, objArr);
        } catch (Exception e3) {
            Log.w("JavaCalls", "Meet exception when call Method '" + str2 + "' in " + str, e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static Method m44719a(Class<?> cls, String str, Class<?>... clsArr) throws NoSuchMethodException {
        Method methodM44720a = m44720a(cls.getDeclaredMethods(), str, clsArr);
        if (methodM44720a != null) {
            methodM44720a.setAccessible(true);
            return methodM44720a;
        }
        if (cls.getSuperclass() != null) {
            return m44719a((Class<?>) cls.getSuperclass(), str, clsArr);
        }
        throw new NoSuchMethodException();
    }

    /* JADX INFO: renamed from: a */
    private static Method m44720a(Method[] methodArr, String str, Class<?>[] clsArr) {
        if (str == null) {
            throw new NullPointerException("Method name must not be null.");
        }
        for (Method method : methodArr) {
            if (method.getName().equals(str) && m44721a(method.getParameterTypes(), clsArr)) {
                return method;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m44721a(Class<?>[] clsArr, Class<?>[] clsArr2) {
        if (clsArr == null) {
            return clsArr2 == null || clsArr2.length == 0;
        }
        if (clsArr2 == null) {
            return clsArr.length == 0;
        }
        if (clsArr.length != clsArr2.length) {
            return false;
        }
        for (int i3 = 0; i3 < clsArr.length; i3++) {
            if (!clsArr[i3].isAssignableFrom(clsArr2[i3])) {
                Map<Class<?>, Class<?>> map = f52103a;
                if (!map.containsKey(clsArr[i3]) || !map.get(clsArr[i3]).equals(map.get(clsArr2[i3]))) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    private static Class<?>[] m44722a(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return null;
        }
        Class<?>[] clsArr = new Class[objArr.length];
        for (int i3 = 0; i3 < objArr.length; i3++) {
            Object obj = objArr[i3];
            if (obj == null || !(obj instanceof a)) {
                clsArr[i3] = obj == null ? null : obj.getClass();
            } else {
                clsArr[i3] = ((a) obj).f52104a;
            }
        }
        return clsArr;
    }

    /* JADX INFO: renamed from: b */
    private static Object[] m44723b(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return null;
        }
        Object[] objArr2 = new Object[objArr.length];
        for (int i3 = 0; i3 < objArr.length; i3++) {
            Object obj = objArr[i3];
            if (obj == null || !(obj instanceof a)) {
                objArr2[i3] = obj;
            } else {
                objArr2[i3] = ((a) obj).f52105b;
            }
        }
        return objArr2;
    }
}
