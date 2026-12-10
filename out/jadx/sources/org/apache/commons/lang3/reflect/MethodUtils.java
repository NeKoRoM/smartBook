package org.apache.commons.lang3.reflect;

import com.json.C14170v8;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.ClassUtils;
import org.apache.commons.lang3.Validate;

/* JADX INFO: loaded from: classes9.dex */
public class MethodUtils {

    /* JADX INFO: renamed from: a */
    private static final Comparator f185697a = Comparator.comparing(new C25763m());

    /* JADX INFO: renamed from: f */
    private static int m163359f(Class[] clsArr, Class[] clsArr2) {
        if (!ClassUtils.m163066h(clsArr, clsArr2, true)) {
            return -1;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < clsArr.length; i4++) {
            Class cls = clsArr[i4];
            Class cls2 = clsArr2[i4];
            if (cls != null && !cls.equals(cls2)) {
                i3 = (!ClassUtils.m163065g(cls, cls2, true) || ClassUtils.m163065g(cls, cls2, false)) ? i3 + 2 : i3 + 1;
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: g */
    public static Method m163360g(Class cls, String str, Class... clsArr) {
        try {
            return m163361h(cls.getMethod(str, clsArr));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public static Method m163361h(Method method) {
        if (!MemberUtils.m163345f(method)) {
            return null;
        }
        Class<?> declaringClass = method.getDeclaringClass();
        if (Modifier.isPublic(declaringClass.getModifiers())) {
            return method;
        }
        String name = method.getName();
        Class<?>[] parameterTypes = method.getParameterTypes();
        Method methodM163362i = m163362i(declaringClass, name, parameterTypes);
        return methodM163362i == null ? m163363j(declaringClass, name, parameterTypes) : methodM163362i;
    }

    /* JADX INFO: renamed from: i */
    private static Method m163362i(Class cls, String str, Class... clsArr) {
        while (cls != null) {
            for (Class<?> cls2 : cls.getInterfaces()) {
                if (Modifier.isPublic(cls2.getModifiers())) {
                    try {
                        return cls2.getDeclaredMethod(str, clsArr);
                    } catch (NoSuchMethodException unused) {
                        Method methodM163362i = m163362i(cls2, str, clsArr);
                        if (methodM163362i != null) {
                            return methodM163362i;
                        }
                    }
                }
            }
            cls = cls.getSuperclass();
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    private static Method m163363j(Class cls, String str, Class... clsArr) {
        for (Class superclass = cls.getSuperclass(); superclass != null; superclass = superclass.getSuperclass()) {
            if (Modifier.isPublic(superclass.getModifiers())) {
                try {
                    return superclass.getMethod(str, clsArr);
                } catch (NoSuchMethodException unused) {
                    return null;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public static Method m163364k(Class cls, String str, Class... clsArr) {
        try {
            Method method = cls.getMethod(str, clsArr);
            MemberUtils.m163349j(method);
            return method;
        } catch (NoSuchMethodException unused) {
            Method[] methods = cls.getMethods();
            ArrayList arrayList = new ArrayList();
            for (Method method2 : methods) {
                if (method2.getName().equals(str) && MemberUtils.m163347h(method2, clsArr)) {
                    arrayList.add(method2);
                }
            }
            arrayList.sort(f185697a);
            Iterator it = arrayList.iterator();
            Method method3 = null;
            while (it.hasNext()) {
                Method methodM163361h = m163361h((Method) it.next());
                if (methodM163361h != null && (method3 == null || MemberUtils.m163340a(methodM163361h, method3, clsArr) < 0)) {
                    method3 = methodM163361h;
                }
            }
            if (method3 != null) {
                MemberUtils.m163349j(method3);
            }
            if (method3 != null && method3.isVarArgs() && method3.getParameterTypes().length > 0 && clsArr.length > 0) {
                Class<?>[] parameterTypes = method3.getParameterTypes();
                String name = ClassUtils.m163068j(parameterTypes[parameterTypes.length - 1].getComponentType()).getName();
                Class cls2 = clsArr[clsArr.length - 1];
                String name2 = cls2 == null ? null : cls2.getName();
                String name3 = cls2 == null ? null : cls2.getSuperclass().getName();
                if (name2 != null && name3 != null && !name.equals(name2) && !name.equals(name3)) {
                    return null;
                }
            }
            return method3;
        }
    }

    /* JADX INFO: renamed from: l */
    public static Method m163365l(Class cls, final String str, final Class... clsArr) {
        Validate.m163128p(cls, "cls", new Object[0]);
        Validate.m163124l(str, "methodName", new Object[0]);
        final List<Method> list = (List) Arrays.stream(cls.getDeclaredMethods()).filter(new Predicate() { // from class: org.apache.commons.lang3.reflect.k
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return MethodUtils.m163371r(str, (Method) obj);
            }
        }).collect(Collectors.toList());
        Stream streamFilter = ClassUtils.m163061c(cls).stream().map(new Function() { // from class: org.apache.commons.lang3.reflect.d
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((Class) obj).getDeclaredMethods();
            }
        }).flatMap(new Function() { // from class: org.apache.commons.lang3.reflect.e
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Arrays.stream((Method[]) obj);
            }
        }).filter(new Predicate() { // from class: org.apache.commons.lang3.reflect.g
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return MethodUtils.m163372s(str, (Method) obj);
            }
        });
        list.getClass();
        streamFilter.forEach(new Consumer() { // from class: org.apache.commons.lang3.reflect.h
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                list.add((Method) obj);
            }
        });
        for (Method method : list) {
            if (Arrays.deepEquals(method.getParameterTypes(), clsArr)) {
                return method;
            }
        }
        final TreeMap treeMap = new TreeMap();
        list.stream().filter(new Predicate() { // from class: org.apache.commons.lang3.reflect.i
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return MethodUtils.m163373t(clsArr, (Method) obj);
            }
        }).forEach(new Consumer() { // from class: org.apache.commons.lang3.reflect.j
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                MethodUtils.m163374u(clsArr, treeMap, (Method) obj);
            }
        });
        if (treeMap.isEmpty()) {
            return null;
        }
        List list2 = (List) treeMap.values().iterator().next();
        if (list2.size() == 1) {
            return (Method) list2.get(0);
        }
        throw new IllegalStateException(String.format("Found multiple candidates for method %s on class %s : %s", str + ((String) Arrays.stream(clsArr).map(new Function() { // from class: org.apache.commons.lang3.reflect.l
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return String.valueOf((Class) obj);
            }
        }).collect(Collectors.joining(StringUtils.COMMA, "(", ")"))), cls.getName(), list2.stream().map(new C25763m()).collect(Collectors.joining(StringUtils.COMMA, C14170v8.i.f104246d, C14170v8.i.f104248e))));
    }

    /* JADX INFO: renamed from: m */
    static Object[] m163366m(Object[] objArr, Class[] clsArr) {
        if (objArr.length == clsArr.length && (objArr[objArr.length - 1] == null || objArr[objArr.length - 1].getClass().equals(clsArr[clsArr.length - 1]))) {
            return objArr;
        }
        Object[] objArr2 = new Object[clsArr.length];
        System.arraycopy(objArr, 0, objArr2, 0, clsArr.length - 1);
        Class<?> componentType = clsArr[clsArr.length - 1].getComponentType();
        int length = (objArr.length - clsArr.length) + 1;
        Object objNewInstance = Array.newInstance((Class<?>) ClassUtils.m163068j(componentType), length);
        System.arraycopy(objArr, clsArr.length - 1, objNewInstance, 0, length);
        if (componentType.isPrimitive()) {
            objNewInstance = ArrayUtils.m163010A(objNewInstance);
        }
        objArr2[clsArr.length - 1] = objNewInstance;
        return objArr2;
    }

    /* JADX INFO: renamed from: n */
    public static Object m163367n(Object obj, String str) {
        return m163369p(obj, str, ArrayUtils.f185289r, null);
    }

    /* JADX INFO: renamed from: o */
    public static Object m163368o(Object obj, String str, Object... objArr) {
        Object[] objArrM163034p = ArrayUtils.m163034p(objArr);
        return m163369p(obj, str, objArrM163034p, ClassUtils.m163069k(objArrM163034p));
    }

    /* JADX INFO: renamed from: p */
    public static Object m163369p(Object obj, String str, Object[] objArr, Class[] clsArr) {
        return m163370q(obj, false, str, objArr, clsArr);
    }

    /* JADX INFO: renamed from: q */
    public static Object m163370q(Object obj, boolean z2, String str, Object[] objArr, Class[] clsArr) throws NoSuchMethodException {
        Method methodM163364k;
        String str2;
        Class[] clsArrM163033o = ArrayUtils.m163033o(clsArr);
        Object[] objArrM163034p = ArrayUtils.m163034p(objArr);
        if (z2) {
            methodM163364k = m163365l(obj.getClass(), str, clsArrM163033o);
            if (methodM163364k != null && !methodM163364k.isAccessible()) {
                methodM163364k.setAccessible(true);
            }
            str2 = "No such method: ";
        } else {
            methodM163364k = m163364k(obj.getClass(), str, clsArrM163033o);
            str2 = "No such accessible method: ";
        }
        if (methodM163364k != null) {
            return methodM163364k.invoke(obj, m163376w(methodM163364k, objArrM163034p));
        }
        throw new NoSuchMethodException(str2 + str + "() on object: " + obj.getClass().getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static /* synthetic */ boolean m163371r(String str, Method method) {
        return method.getName().equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static /* synthetic */ boolean m163372s(String str, Method method) {
        return method.getName().equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static /* synthetic */ boolean m163373t(Class[] clsArr, Method method) {
        return ClassUtils.m163066h(clsArr, method.getParameterTypes(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m163374u(Class[] clsArr, TreeMap treeMap, Method method) {
        ((List) treeMap.computeIfAbsent(Integer.valueOf(m163359f(clsArr, method.getParameterTypes())), new Function() { // from class: org.apache.commons.lang3.reflect.f
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MethodUtils.m163375v((Integer) obj);
            }
        })).add(method);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static /* synthetic */ List m163375v(Integer num) {
        return new ArrayList();
    }

    /* JADX INFO: renamed from: w */
    private static Object[] m163376w(Method method, Object[] objArr) {
        return method.isVarArgs() ? m163366m(objArr, method.getParameterTypes()) : objArr;
    }
}
