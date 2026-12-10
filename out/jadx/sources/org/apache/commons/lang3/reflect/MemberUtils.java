package org.apache.commons.lang3.reflect;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import org.apache.commons.lang3.ClassUtils;

/* JADX INFO: loaded from: classes13.dex */
abstract class MemberUtils {

    /* JADX INFO: renamed from: a */
    private static final Class[] f185694a = {Byte.TYPE, Short.TYPE, Character.TYPE, Integer.TYPE, Long.TYPE, Float.TYPE, Double.TYPE};

    /* JADX INFO: loaded from: classes3.dex */
    private static final class Executable {

        /* JADX INFO: renamed from: a */
        private final Class[] f185695a;

        /* JADX INFO: renamed from: b */
        private final boolean f185696b;

        private Executable(Method method) {
            this.f185695a = method.getParameterTypes();
            this.f185696b = method.isVarArgs();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static Executable m163351d(Method method) {
            return new Executable(method);
        }

        /* JADX INFO: renamed from: b */
        public Class[] m163352b() {
            return this.f185695a;
        }

        /* JADX INFO: renamed from: c */
        public boolean m163353c() {
            return this.f185696b;
        }
    }

    /* JADX INFO: renamed from: a */
    static int m163340a(Method method, Method method2, Class[] clsArr) {
        return m163341b(Executable.m163351d(method), Executable.m163351d(method2), clsArr);
    }

    /* JADX INFO: renamed from: b */
    private static int m163341b(Executable executable, Executable executable2, Class[] clsArr) {
        return Float.compare(m163344e(clsArr, executable), m163344e(clsArr, executable2));
    }

    /* JADX INFO: renamed from: c */
    private static float m163342c(Class cls, Class cls2) {
        if (cls2.isPrimitive()) {
            return m163343d(cls, cls2);
        }
        float f3 = 0.0f;
        while (cls != null && !cls2.equals(cls)) {
            if (cls2.isInterface() && ClassUtils.m163064f(cls, cls2)) {
                f3 += 0.25f;
                break;
            }
            f3 += 1.0f;
            cls = cls.getSuperclass();
        }
        return cls == null ? f3 + 1.5f : f3;
    }

    /* JADX INFO: renamed from: d */
    private static float m163343d(Class cls, Class cls2) {
        float f3;
        if (cls == null) {
            return 1.5f;
        }
        if (cls.isPrimitive()) {
            f3 = 0.0f;
        } else {
            cls = ClassUtils.m163070l(cls);
            f3 = 0.1f;
        }
        int i3 = 0;
        while (cls != cls2) {
            Class[] clsArr = f185694a;
            if (i3 >= clsArr.length) {
                break;
            }
            if (cls == clsArr[i3]) {
                f3 += 0.1f;
                if (i3 < clsArr.length - 1) {
                    cls = clsArr[i3 + 1];
                }
            }
            i3++;
        }
        return f3;
    }

    /* JADX INFO: renamed from: e */
    private static float m163344e(Class[] clsArr, Executable executable) {
        float fM163342c;
        Class[] clsArrM163352b = executable.m163352b();
        boolean zM163353c = executable.m163353c();
        int length = clsArrM163352b.length;
        if (zM163353c) {
            length--;
        }
        long j3 = length;
        if (clsArr.length < j3) {
            return Float.MAX_VALUE;
        }
        boolean z2 = false;
        float fM163342c2 = 0.0f;
        for (int i3 = 0; i3 < j3; i3++) {
            fM163342c2 += m163342c(clsArr[i3], clsArrM163352b[i3]);
        }
        if (!zM163353c) {
            return fM163342c2;
        }
        boolean z3 = clsArr.length < clsArrM163352b.length;
        if (clsArr.length == clsArrM163352b.length && clsArr[clsArr.length - 1] != null && clsArr[clsArr.length - 1].isArray()) {
            z2 = true;
        }
        Class<?> componentType = clsArrM163352b[clsArrM163352b.length - 1].getComponentType();
        if (z3) {
            fM163342c = m163342c(componentType, Object.class);
        } else {
            if (!z2) {
                for (int length2 = clsArrM163352b.length - 1; length2 < clsArr.length; length2++) {
                    fM163342c2 += m163342c(clsArr[length2], componentType) + 0.001f;
                }
                return fM163342c2;
            }
            fM163342c = m163342c(clsArr[clsArr.length - 1].getComponentType(), componentType);
        }
        return fM163342c2 + fM163342c + 0.001f;
    }

    /* JADX INFO: renamed from: f */
    static boolean m163345f(Member member) {
        return (member == null || !Modifier.isPublic(member.getModifiers()) || member.isSynthetic()) ? false : true;
    }

    /* JADX INFO: renamed from: g */
    private static boolean m163346g(Executable executable, Class[] clsArr) {
        Class[] clsArrM163352b = executable.m163352b();
        if (ClassUtils.m163066h(clsArr, clsArrM163352b, true)) {
            return true;
        }
        if (!executable.m163353c()) {
            return false;
        }
        int i3 = 0;
        while (i3 < clsArrM163352b.length - 1 && i3 < clsArr.length) {
            if (!ClassUtils.m163065g(clsArr[i3], clsArrM163352b[i3], true)) {
                return false;
            }
            i3++;
        }
        Class<?> componentType = clsArrM163352b[clsArrM163352b.length - 1].getComponentType();
        while (i3 < clsArr.length) {
            if (!ClassUtils.m163065g(clsArr[i3], componentType, true)) {
                return false;
            }
            i3++;
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    static boolean m163347h(Method method, Class[] clsArr) {
        return m163346g(Executable.m163351d(method), clsArr);
    }

    /* JADX INFO: renamed from: i */
    static boolean m163348i(int i3) {
        return (i3 & 7) == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    static boolean m163349j(AccessibleObject accessibleObject) {
        if (accessibleObject != 0 && !accessibleObject.isAccessible()) {
            Member member = (Member) accessibleObject;
            if (!accessibleObject.isAccessible() && Modifier.isPublic(member.getModifiers()) && m163348i(member.getDeclaringClass().getModifiers())) {
                try {
                    accessibleObject.setAccessible(true);
                    return true;
                } catch (SecurityException unused) {
                }
            }
        }
        return false;
    }
}
