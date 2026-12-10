package com.pgl.ssdk;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.pgl.ssdk.J */
/* JADX INFO: loaded from: classes2.dex */
public final class C18299J {

    /* JADX INFO: renamed from: a */
    private static Method f130459a;

    /* JADX INFO: renamed from: b */
    private static Method f130460b;

    /* JADX INFO: renamed from: c */
    private static Method f130461c;

    static {
        try {
            f130459a = Class.class.getDeclaredMethod("forName", String.class);
            f130460b = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
            f130461c = Class.class.getDeclaredMethod("getDeclaredField", String.class);
        } catch (NoSuchMethodException | NullPointerException unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m119223a(Object obj, Class cls, String str, Object obj2) {
        Field field;
        try {
            if (m119225a()) {
                try {
                    field = (Field) f130461c.invoke(cls, str);
                    try {
                        field.setAccessible(true);
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    field = null;
                }
            } else {
                field = null;
            }
            if (field == null) {
                return null;
            }
            field.setAccessible(true);
            return field.get(null);
        } catch (Throwable unused3) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m119224a(Object obj, Class cls, String str, Class[] clsArr, Object... objArr) {
        Method method;
        try {
            if (m119225a()) {
                try {
                    method = (Method) f130460b.invoke(cls, str, clsArr);
                    try {
                        method.setAccessible(true);
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    method = null;
                }
            } else {
                method = null;
            }
            if (method != null) {
                return method.invoke(obj, objArr);
            }
            return null;
        } catch (Throwable unused3) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m119225a() {
        return (f130459a == null || f130460b == null || f130461c == null) ? false : true;
    }
}
