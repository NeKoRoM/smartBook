package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.text.TextUtils;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
public class UZM {

    /* JADX INFO: renamed from: Sg */
    private static Map<String, Method> f64628Sg = new HashMap();
    public static final Class<?>[] YFl;

    /* JADX INFO: renamed from: tN */
    private static final HashMap<Class<?>, Class<?>> f64629tN;

    static {
        HashMap<Class<?>, Class<?>> map = new HashMap<>();
        f64629tN = map;
        map.put(Boolean.TYPE, Boolean.class);
        map.put(Byte.TYPE, Byte.class);
        map.put(Character.TYPE, Character.class);
        map.put(Short.TYPE, Short.class);
        map.put(Integer.TYPE, Integer.class);
        map.put(Long.TYPE, Long.class);
        map.put(Double.TYPE, Double.class);
        map.put(Float.TYPE, Float.class);
        map.put(Void.TYPE, Void.class);
        YFl = new Class[0];
    }

    /* JADX INFO: renamed from: Sg */
    private static String m57481Sg(Class<?> cls, String str, Class<?>... clsArr) {
        StringBuilder sb = new StringBuilder();
        sb.append(cls.toString());
        sb.append("#");
        sb.append(str);
        sb.append("#");
        sb.append(cls.getClassLoader() != null ? Integer.valueOf(cls.getClassLoader().hashCode()) : "");
        if (clsArr == null || clsArr.length <= 0) {
            sb.append(Void.class.toString());
        } else {
            for (Class<?> cls2 : clsArr) {
                sb.append(cls2.toString());
                sb.append("#");
            }
        }
        return sb.toString();
    }

    public static int YFl(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    public static int YFl(Context context, float f3) {
        return (int) ((f3 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static Object YFl(Object obj, String str, Object... objArr) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        return YFl(obj, str, objArr, YFl(objArr));
    }

    public static Object YFl(Object obj, String str, Object[] objArr, Class<?>[] clsArr) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        Method methodYFl = YFl(obj.getClass(), str, clsArr);
        if (methodYFl != null) {
            return methodYFl.invoke(obj, objArr);
        }
        throw new NoSuchMethodException(str);
    }

    public static Method YFl(Class<?> cls, String str, Class<?>... clsArr) {
        Method declaredMethod;
        String strM57481Sg = m57481Sg(cls, str, clsArr);
        synchronized (f64628Sg) {
            declaredMethod = f64628Sg.get(strM57481Sg);
        }
        if (declaredMethod != null) {
            if (!declaredMethod.isAccessible()) {
                declaredMethod.setAccessible(true);
            }
            return declaredMethod;
        }
        while (cls != null) {
            try {
                declaredMethod = cls.getDeclaredMethod(str, clsArr);
            } catch (NoSuchMethodException unused) {
            }
            if (declaredMethod == null) {
                try {
                    for (Method method : cls.getDeclaredMethods()) {
                        if (method != null && TextUtils.equals(method.getName(), str)) {
                            Class<?>[] parameterTypes = method.getParameterTypes();
                            if (clsArr != null && parameterTypes != null && clsArr.length == parameterTypes.length) {
                                boolean z2 = true;
                                for (int i3 = 0; i3 < clsArr.length; i3++) {
                                    if (!YFl(clsArr[i3], parameterTypes[i3])) {
                                        z2 = false;
                                    }
                                }
                                if (z2) {
                                    declaredMethod = method;
                                }
                            }
                        }
                    }
                } catch (Throwable unused2) {
                }
            }
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                synchronized (f64628Sg) {
                    f64628Sg.put(strM57481Sg, declaredMethod);
                }
                return declaredMethod;
            }
            cls = cls.getSuperclass();
        }
        return null;
    }

    public static boolean YFl(Class<?> cls, Class<?> cls2) {
        if (cls2 == null) {
            return false;
        }
        if (cls == null) {
            return !cls2.isPrimitive();
        }
        if (cls.isPrimitive() && !cls2.isPrimitive()) {
            cls = f64629tN.get(cls);
        }
        if (cls2.isPrimitive() && !cls.isPrimitive()) {
            cls2 = f64629tN.get(cls2);
        }
        return cls2.isAssignableFrom(cls);
    }

    public static Class<?>[] YFl(Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            return YFl;
        }
        Class<?>[] clsArr = new Class[objArr.length];
        for (int i3 = 0; i3 < objArr.length; i3++) {
            Object obj = objArr[i3];
            clsArr[i3] = obj == null ? null : obj.getClass();
        }
        return clsArr;
    }
}
