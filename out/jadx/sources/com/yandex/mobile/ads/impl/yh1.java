package com.yandex.mobile.ads.impl;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class yh1 {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yh1$a */
    /* JADX INFO: loaded from: classes13.dex */
    @SourceDebugExtension
    public static final class C22841a {
        private C22841a() {
        }

        public /* synthetic */ C22841a(int i3) {
            this();
        }

        @JvmStatic
        @Nullable
        /* JADX INFO: renamed from: a */
        public static Object m143250a(@Nullable Object obj, @NotNull Class clazz, @NotNull String methodName, @NotNull Class[] argumentsTypes, @NotNull Object... arguments) {
            Intrinsics.m151744j(clazz, "clazz");
            Intrinsics.m151744j(methodName, "methodName");
            Intrinsics.m151744j(argumentsTypes, "argumentsTypes");
            Intrinsics.m151744j(arguments, "arguments");
            Object objInvoke = null;
            try {
                Method methodM143253a = m143253a(clazz, methodName, argumentsTypes);
                if (methodM143253a == null) {
                    return null;
                }
                methodM143253a.setAccessible(true);
                objInvoke = methodM143253a.invoke(obj, Arrays.copyOf(arguments, arguments.length));
                methodM143253a.setAccessible(false);
                return objInvoke;
            } catch (Throwable unused) {
                Object[] args = {methodName};
                int i3 = dl0.f151601b;
                Intrinsics.m151744j(args, "args");
                return objInvoke;
            }
        }

        @JvmStatic
        @Nullable
        /* JADX INFO: renamed from: a */
        public static Object m143251a(@NotNull Object obj, @NotNull String methodName, @NotNull Object... arguments) {
            Intrinsics.m151744j(obj, "obj");
            Intrinsics.m151744j(methodName, "methodName");
            Intrinsics.m151744j(arguments, "arguments");
            Object[] objArrCopyOf = Arrays.copyOf(arguments, arguments.length);
            ArrayList arrayList = new ArrayList();
            int length = objArrCopyOf.length;
            for (int i3 = 0; i3 < length; i3++) {
                Object obj2 = objArrCopyOf[i3];
                Class<?> cls = obj2 != null ? obj2.getClass() : null;
                if (cls != null) {
                    arrayList.add(cls);
                }
            }
            return m143250a(obj, obj.getClass(), methodName, (Class[]) arrayList.toArray(new Class[0]), Arrays.copyOf(arguments, arguments.length));
        }

        @JvmStatic
        @Nullable
        /* JADX INFO: renamed from: a */
        public static Object m143252a(@NotNull String className, @NotNull Object... arguments) throws Throwable {
            Intrinsics.m151744j(className, "className");
            Intrinsics.m151744j(arguments, "arguments");
            Class<?> cls = Class.forName(className);
            Intrinsics.m151741g(cls);
            Object[] objArrCopyOf = Arrays.copyOf(arguments, arguments.length);
            ArrayList arrayList = new ArrayList(objArrCopyOf.length);
            for (Object obj : objArrCopyOf) {
                arrayList.add(obj.getClass());
            }
            Class[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
            try {
                Constructor<?> declaredConstructor = cls.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length));
                boolean zIsAccessible = declaredConstructor.isAccessible();
                if (!zIsAccessible) {
                    declaredConstructor.setAccessible(true);
                }
                Object objNewInstance = declaredConstructor.newInstance(Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
                if (zIsAccessible) {
                    return objNewInstance;
                }
                declaredConstructor.setAccessible(false);
                return objNewInstance;
            } catch (Throwable unused) {
                Object[] args = {cls.getCanonicalName(), Arrays.toString(objArrCopyOf)};
                int i3 = dl0.f151601b;
                Intrinsics.m151744j(args, "args");
                return null;
            }
        }

        @JvmStatic
        /* JADX INFO: renamed from: a */
        private static Method m143253a(Class cls, String str, Class[] clsArr) {
            while (cls != null) {
                Method[] declaredMethods = cls.getDeclaredMethods();
                Intrinsics.m151741g(declaredMethods);
                for (Method method : declaredMethods) {
                    Intrinsics.m151741g(method);
                    Class<?>[] clsArr2 = (Class[]) Arrays.copyOf(clsArr, clsArr.length);
                    if (Intrinsics.m151739e(str, method.getName())) {
                        Class<?>[] parameterTypes = method.getParameterTypes();
                        if (parameterTypes.length == clsArr2.length) {
                            int length = parameterTypes.length;
                            for (int i3 = 0; i3 < length; i3++) {
                                if (parameterTypes[i3].isAssignableFrom(clsArr2[i3])) {
                                }
                            }
                            return method;
                        }
                        continue;
                    }
                }
                cls = cls.getSuperclass();
            }
            return null;
        }

        /* JADX INFO: renamed from: a */
        public static final Class[] m143254a(Object... objArr) {
            ArrayList arrayList = new ArrayList();
            int length = objArr.length;
            for (int i3 = 0; i3 < length; i3++) {
                Object obj = objArr[i3];
                Class<?> cls = obj != null ? obj.getClass() : null;
                if (cls != null) {
                    arrayList.add(cls);
                }
            }
            return (Class[]) arrayList.toArray(new Class[0]);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static Object m143249a(@NotNull Class clazz, @NotNull String methodName, @NotNull Object... arguments) {
        Intrinsics.m151744j(clazz, "clazz");
        Intrinsics.m151744j(methodName, "methodName");
        Intrinsics.m151744j(arguments, "arguments");
        return C22841a.m143250a(null, clazz, methodName, C22841a.m143254a(Arrays.copyOf(arguments, arguments.length)), Arrays.copyOf(arguments, arguments.length));
    }
}
