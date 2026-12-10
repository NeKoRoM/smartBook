package com.google.gson.internal;

import com.google.gson.ReflectionAccessFilter;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public class ReflectionAccessFilterHelper {

    /* JADX INFO: loaded from: classes5.dex */
    private static abstract class AccessChecker {

        /* JADX INFO: renamed from: a */
        public static final AccessChecker f92760a;

        static {
            AccessChecker accessChecker;
            if (JavaVersion.m87195c()) {
                try {
                    final Method declaredMethod = AccessibleObject.class.getDeclaredMethod("canAccess", Object.class);
                    accessChecker = new AccessChecker() { // from class: com.google.gson.internal.ReflectionAccessFilterHelper.AccessChecker.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super();
                        }

                        @Override // com.google.gson.internal.ReflectionAccessFilterHelper.AccessChecker
                        /* JADX INFO: renamed from: a */
                        public boolean mo87231a(AccessibleObject accessibleObject, Object obj) {
                            try {
                                return ((Boolean) declaredMethod.invoke(accessibleObject, obj)).booleanValue();
                            } catch (Exception e3) {
                                throw new RuntimeException("Failed invoking canAccess", e3);
                            }
                        }
                    };
                } catch (NoSuchMethodException unused) {
                    accessChecker = null;
                }
            } else {
                accessChecker = null;
            }
            if (accessChecker == null) {
                accessChecker = new AccessChecker() { // from class: com.google.gson.internal.ReflectionAccessFilterHelper.AccessChecker.2
                    @Override // com.google.gson.internal.ReflectionAccessFilterHelper.AccessChecker
                    /* JADX INFO: renamed from: a */
                    public boolean mo87231a(AccessibleObject accessibleObject, Object obj) {
                        return true;
                    }
                };
            }
            f92760a = accessChecker;
        }

        private AccessChecker() {
        }

        /* JADX INFO: renamed from: a */
        public abstract boolean mo87231a(AccessibleObject accessibleObject, Object obj);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m87224a(AccessibleObject accessibleObject, Object obj) {
        return AccessChecker.f92760a.mo87231a(accessibleObject, obj);
    }

    /* JADX INFO: renamed from: b */
    public static ReflectionAccessFilter.FilterResult m87225b(List list, Class cls) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ReflectionAccessFilter.FilterResult filterResultMo87147a = ((ReflectionAccessFilter) it.next()).mo87147a(cls);
            if (filterResultMo87147a != ReflectionAccessFilter.FilterResult.INDECISIVE) {
                return filterResultMo87147a;
            }
        }
        return ReflectionAccessFilter.FilterResult.ALLOW;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m87226c(Class cls) {
        return m87227d(cls.getName());
    }

    /* JADX INFO: renamed from: d */
    private static boolean m87227d(String str) {
        return str.startsWith("android.") || str.startsWith("androidx.") || m87230g(str);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m87228e(Class cls) {
        String name = cls.getName();
        return m87227d(name) || name.startsWith("kotlin.") || name.startsWith("kotlinx.") || name.startsWith("scala.");
    }

    /* JADX INFO: renamed from: f */
    public static boolean m87229f(Class cls) {
        return m87230g(cls.getName());
    }

    /* JADX INFO: renamed from: g */
    private static boolean m87230g(String str) {
        return str.startsWith("java.") || str.startsWith("javax.");
    }
}
