package com.pgl.ssdk;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.pgl.ssdk.I */
/* JADX INFO: loaded from: classes11.dex */
public class C18298I {

    /* JADX INFO: renamed from: a */
    private static final Map<Class<?>, Class<?>> f130456a;

    /* JADX INFO: renamed from: com.pgl.ssdk.I$a */
    public static class a<T> {

        /* JADX INFO: renamed from: a */
        public final Class<? extends T> f130457a;

        /* JADX INFO: renamed from: b */
        public final T f130458b;
    }

    static {
        HashMap map = new HashMap();
        f130456a = map;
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    private static Method m119220a(Class<?> cls, String str, Class... clsArr) throws NoSuchMethodException, SecurityException {
        Method method;
        Method[] declaredMethods = cls.getDeclaredMethods();
        if (str == null) {
            throw new NullPointerException("Method name must not be null.");
        }
        int length = declaredMethods.length;
        int i3 = 0;
        loop0: while (true) {
            if (i3 >= length) {
                method = null;
                break;
            }
            method = declaredMethods[i3];
            if (method.getName().equals(str)) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes == 0) {
                    if (clsArr == null || clsArr.length == 0) {
                        break;
                    }
                } else if (clsArr == null) {
                    if (parameterTypes.length == 0) {
                        break;
                    }
                } else if (parameterTypes.length == clsArr.length) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= parameterTypes.length) {
                            break loop0;
                        }
                        if (!parameterTypes[i4].isAssignableFrom(clsArr[i4])) {
                            Map<Class<?>, Class<?>> map = f130456a;
                            if (!map.containsKey(parameterTypes[i4]) || !map.get(parameterTypes[i4]).equals(map.get(clsArr[i4]))) {
                                break;
                            }
                        }
                        i4++;
                    }
                } else {
                    continue;
                }
            }
            i3++;
        }
        if (method != null) {
            method.setAccessible(true);
            return method;
        }
        if (cls.getSuperclass() != null) {
            return m119220a((Class<?>) cls.getSuperclass(), str, clsArr);
        }
        throw new NoSuchMethodException();
    }

    /* JADX INFO: renamed from: a */
    public static void m119221a(Class<?> cls, String str, Object... objArr) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Class[] clsArr;
        Object[] objArr2;
        if (objArr == null || objArr.length <= 0) {
            clsArr = null;
        } else {
            clsArr = new Class[objArr.length];
            for (int i3 = 0; i3 < objArr.length; i3++) {
                Object obj = objArr[i3];
                if (obj == null || !(obj instanceof a)) {
                    clsArr[i3] = obj == null ? null : obj.getClass();
                } else {
                    clsArr[i3] = ((a) obj).f130457a;
                }
            }
        }
        Method methodM119220a = m119220a(cls, str, clsArr);
        if (objArr == null || objArr.length <= 0) {
            objArr2 = null;
        } else {
            objArr2 = new Object[objArr.length];
            for (int i4 = 0; i4 < objArr.length; i4++) {
                Object obj2 = objArr[i4];
                if (obj2 == null || !(obj2 instanceof a)) {
                    objArr2[i4] = obj2;
                } else {
                    objArr2[i4] = ((a) obj2).f130458b;
                }
            }
        }
        methodM119220a.invoke(null, objArr2);
    }

    /* JADX INFO: renamed from: a */
    public static void m119222a(String str, String str2, Object... objArr) {
        try {
            m119221a(Class.forName(str), str2, objArr);
        } catch (Exception unused) {
        }
    }
}
