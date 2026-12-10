package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import com.fasterxml.jackson.databind.annotation.NoClass;
import java.io.Closeable;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes13.dex */
public final class ClassUtil {

    /* JADX INFO: renamed from: a */
    private static final Class f71510a = Object.class;

    /* JADX INFO: renamed from: b */
    private static final Annotation[] f71511b = new Annotation[0];

    /* JADX INFO: renamed from: c */
    private static final Ctor[] f71512c = new Ctor[0];

    /* JADX INFO: renamed from: d */
    private static final Iterator f71513d = Collections.emptyIterator();

    /* JADX INFO: loaded from: classes.dex */
    public static final class Ctor {

        /* JADX INFO: renamed from: a */
        public final Constructor f71514a;

        /* JADX INFO: renamed from: b */
        private transient Annotation[] f71515b;

        /* JADX INFO: renamed from: c */
        private transient Annotation[][] f71516c;

        /* JADX INFO: renamed from: d */
        private int f71517d = -1;

        public Ctor(Constructor constructor) {
            this.f71514a = constructor;
        }

        /* JADX INFO: renamed from: a */
        public Constructor m65549a() {
            return this.f71514a;
        }

        /* JADX INFO: renamed from: b */
        public Annotation[] m65550b() {
            Annotation[] annotationArr = this.f71515b;
            if (annotationArr != null) {
                return annotationArr;
            }
            Annotation[] declaredAnnotations = this.f71514a.getDeclaredAnnotations();
            this.f71515b = declaredAnnotations;
            return declaredAnnotations;
        }

        /* JADX INFO: renamed from: c */
        public Class m65551c() {
            return this.f71514a.getDeclaringClass();
        }

        /* JADX INFO: renamed from: d */
        public int m65552d() {
            int i3 = this.f71517d;
            if (i3 >= 0) {
                return i3;
            }
            int length = this.f71514a.getParameterTypes().length;
            this.f71517d = length;
            return length;
        }

        /* JADX INFO: renamed from: e */
        public Annotation[][] m65553e() {
            Annotation[][] annotationArr = this.f71516c;
            if (annotationArr != null) {
                return annotationArr;
            }
            Annotation[][] parameterAnnotations = this.f71514a.getParameterAnnotations();
            this.f71516c = parameterAnnotations;
            return parameterAnnotations;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static class EnumTypeLocator {

        /* JADX INFO: renamed from: e */
        static final EnumTypeLocator f71518e = new EnumTypeLocator();

        /* JADX INFO: renamed from: a */
        private final Field f71519a;

        /* JADX INFO: renamed from: b */
        private final Field f71520b;

        /* JADX INFO: renamed from: c */
        private final String f71521c;

        /* JADX INFO: renamed from: d */
        private final String f71522d;

        private EnumTypeLocator() {
            String string;
            Field fieldM65555d;
            String string2;
            Field fieldM65555d2 = null;
            try {
                fieldM65555d = m65555d(EnumSet.class, "elementType", Class.class);
                string = null;
            } catch (Exception e3) {
                string = e3.toString();
                fieldM65555d = null;
            }
            this.f71519a = fieldM65555d;
            this.f71521c = string;
            try {
                fieldM65555d2 = m65555d(EnumMap.class, "keyType", Class.class);
                string2 = null;
            } catch (Exception e4) {
                string2 = e4.toString();
            }
            this.f71520b = fieldM65555d2;
            this.f71522d = string2;
        }

        /* JADX INFO: renamed from: c */
        private Object m65554c(Object obj, Field field) {
            try {
                return field.get(obj);
            } catch (Exception e3) {
                throw new IllegalArgumentException(e3);
            }
        }

        /* JADX INFO: renamed from: d */
        private static Field m65555d(Class cls, String str, Class cls2) {
            for (Field field : cls.getDeclaredFields()) {
                if (str.equals(field.getName()) && field.getType() == cls2) {
                    field.setAccessible(true);
                    return field;
                }
            }
            throw new IllegalStateException(String.format("No field named '%s' in class '%s'", str, cls.getName()));
        }

        /* JADX INFO: renamed from: a */
        public Class m65556a(EnumMap enumMap) {
            Field field = this.f71520b;
            if (field != null) {
                return (Class) m65554c(enumMap, field);
            }
            throw new IllegalStateException("Cannot figure out type parameter for `EnumMap` (odd JDK platform?), problem: " + this.f71522d);
        }

        /* JADX INFO: renamed from: b */
        public Class m65557b(EnumSet enumSet) {
            Field field = this.f71519a;
            if (field != null) {
                return (Class) m65554c(enumSet, field);
            }
            throw new IllegalStateException("Cannot figure out type parameter for `EnumSet` (odd JDK platform?), problem: " + this.f71521c);
        }
    }

    /* JADX INFO: renamed from: A */
    public static Ctor[] m65482A(Class cls) {
        if (cls.isInterface() || m65499R(cls)) {
            return f71512c;
        }
        Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
        int length = declaredConstructors.length;
        Ctor[] ctorArr = new Ctor[length];
        for (int i3 = 0; i3 < length; i3++) {
            ctorArr[i3] = new Ctor(declaredConstructors[i3]);
        }
        return ctorArr;
    }

    /* JADX INFO: renamed from: B */
    public static Class m65483B(Class cls) {
        if (m65499R(cls)) {
            return null;
        }
        return cls.getEnclosingClass();
    }

    /* JADX INFO: renamed from: C */
    public static Type[] m65484C(Class cls) {
        return cls.getGenericInterfaces();
    }

    /* JADX INFO: renamed from: D */
    public static Type m65485D(Class cls) {
        return cls.getGenericSuperclass();
    }

    /* JADX INFO: renamed from: E */
    public static Class m65486E(Class cls) {
        if (!Modifier.isStatic(cls.getModifiers())) {
            try {
                if (m65490I(cls)) {
                    return null;
                }
                return m65483B(cls);
            } catch (SecurityException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: F */
    public static Throwable m65487F(Throwable th) {
        while (th.getCause() != null) {
            th = th.getCause();
        }
        return th;
    }

    /* JADX INFO: renamed from: G */
    public static String m65488G(JavaType javaType) {
        if (javaType == null) {
            return "[null]";
        }
        StringBuilder sb = new StringBuilder(80);
        sb.append('`');
        sb.append(javaType.mo62773d());
        sb.append('`');
        return sb.toString();
    }

    /* JADX INFO: renamed from: H */
    public static boolean m65489H(Object obj, Class cls) {
        return obj != null && obj.getClass() == cls;
    }

    /* JADX INFO: renamed from: I */
    public static boolean m65490I(Class cls) {
        return (m65499R(cls) || cls.getEnclosingMethod() == null) ? false : true;
    }

    /* JADX INFO: renamed from: J */
    public static boolean m65491J(Class cls) {
        return cls == Void.class || cls == Void.TYPE || cls == NoClass.class;
    }

    /* JADX INFO: renamed from: K */
    public static boolean m65492K(Class cls) {
        return (cls.getModifiers() & 1536) == 0;
    }

    /* JADX INFO: renamed from: L */
    public static boolean m65493L(Class cls) {
        return Enum.class.isAssignableFrom(cls);
    }

    /* JADX INFO: renamed from: M */
    public static boolean m65494M(Class cls) {
        String name = cls.getName();
        return name.startsWith("java.") || name.startsWith("javax.");
    }

    /* JADX INFO: renamed from: N */
    public static boolean m65495N(Class cls) {
        return cls.getAnnotation(JacksonStdImpl.class) != null;
    }

    /* JADX INFO: renamed from: O */
    public static boolean m65496O(Object obj) {
        return obj == null || m65495N(obj.getClass());
    }

    /* JADX INFO: renamed from: P */
    public static String m65497P(Class cls, boolean z2) {
        try {
            boolean zIsStatic = Modifier.isStatic(cls.getModifiers());
            if (!zIsStatic && m65490I(cls)) {
                return "local/anonymous";
            }
            if (z2 || zIsStatic || m65483B(cls) == null) {
                return null;
            }
            return "non-static member class";
        } catch (NullPointerException | SecurityException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: Q */
    public static boolean m65498Q(Class cls) {
        return (Modifier.isStatic(cls.getModifiers()) || m65483B(cls) == null) ? false : true;
    }

    /* JADX INFO: renamed from: R */
    public static boolean m65499R(Class cls) {
        return cls == f71510a || cls.isPrimitive();
    }

    /* JADX INFO: renamed from: S */
    public static boolean m65500S(Class cls) {
        String name = cls.getName();
        return name.startsWith("net.sf.cglib.proxy.") || name.startsWith("org.hibernate.proxy.");
    }

    /* JADX INFO: renamed from: T */
    public static boolean m65501T(Class cls) {
        Class superclass = cls.getSuperclass();
        return superclass != null && "com.android.tools.r8.RecordTag".equals(superclass.getName());
    }

    /* JADX INFO: renamed from: U */
    public static String m65502U(PropertyName propertyName) {
        return propertyName == null ? "[null]" : m65514d(propertyName.m63331c());
    }

    /* JADX INFO: renamed from: V */
    public static String m65503V(String str) {
        return str == null ? "[null]" : m65514d(str);
    }

    /* JADX INFO: renamed from: W */
    public static String m65504W(Named named) {
        return named == null ? "[null]" : m65514d(named.getName());
    }

    /* JADX INFO: renamed from: X */
    public static String m65505X(Class cls) {
        if (cls == null) {
            return "[null]";
        }
        int i3 = 0;
        while (cls.isArray()) {
            i3++;
            cls = cls.getComponentType();
        }
        String simpleName = cls.isPrimitive() ? cls.getSimpleName() : cls.getName();
        if (i3 > 0) {
            StringBuilder sb = new StringBuilder(simpleName);
            do {
                sb.append(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
                i3--;
            } while (i3 > 0);
            simpleName = sb.toString();
        }
        return m65516e(simpleName);
    }

    /* JADX INFO: renamed from: Y */
    public static Object m65506Y(Object obj, Object obj2) {
        return obj == null ? obj2 : obj;
    }

    /* JADX INFO: renamed from: Z */
    public static String m65507Z(String str) {
        return str == null ? "" : str;
    }

    /* JADX INFO: renamed from: a */
    private static void m65508a(Class cls, Class cls2, Collection collection, boolean z2) {
        if (cls == cls2 || cls == null || cls == Object.class) {
            return;
        }
        if (z2) {
            if (collection.contains(cls)) {
                return;
            } else {
                collection.add(cls);
            }
        }
        for (Class cls3 : m65512c(cls)) {
            m65508a(cls3, cls2, collection, true);
        }
        m65508a(cls.getSuperclass(), cls2, collection, true);
    }

    /* JADX INFO: renamed from: a0 */
    public static String m65509a0(Object obj) {
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    /* JADX INFO: renamed from: b */
    private static Method[] m65510b(Class cls, Throwable th) {
        throw new IllegalArgumentException(String.format("Failed on call to `getDeclaredMethods()` on class `%s`, problem: (%s) %s", cls.getName(), th.getClass().getName(), th.getMessage()), th);
    }

    /* JADX INFO: renamed from: b0 */
    public static Class m65511b0(Class cls) {
        if (cls.isPrimitive()) {
            return cls;
        }
        if (cls == Integer.class) {
            return Integer.TYPE;
        }
        if (cls == Long.class) {
            return Long.TYPE;
        }
        if (cls == Boolean.class) {
            return Boolean.TYPE;
        }
        if (cls == Double.class) {
            return Double.TYPE;
        }
        if (cls == Float.class) {
            return Float.TYPE;
        }
        if (cls == Byte.class) {
            return Byte.TYPE;
        }
        if (cls == Short.class) {
            return Short.TYPE;
        }
        if (cls == Character.class) {
            return Character.TYPE;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    private static Class[] m65512c(Class cls) {
        return cls.getInterfaces();
    }

    /* JADX INFO: renamed from: c0 */
    public static String m65513c0(Object obj, String str) {
        return obj == null ? str : String.format("\"%s\"", obj);
    }

    /* JADX INFO: renamed from: d */
    public static String m65514d(String str) {
        if (str == null) {
            return "[null]";
        }
        StringBuilder sb = new StringBuilder(str.length() + 2);
        sb.append('\'');
        sb.append(str);
        sb.append('\'');
        return sb.toString();
    }

    /* JADX INFO: renamed from: d0 */
    public static Class m65515d0(JavaType javaType) {
        if (javaType == null) {
            return null;
        }
        return javaType.m63133s();
    }

    /* JADX INFO: renamed from: e */
    public static String m65516e(String str) {
        if (str == null) {
            return "[null]";
        }
        StringBuilder sb = new StringBuilder(str.length() + 2);
        sb.append('`');
        sb.append(str);
        sb.append('`');
        return sb.toString();
    }

    /* JADX INFO: renamed from: e0 */
    public static void m65517e0(Throwable th) {
        m65519f0(th, th.getMessage());
    }

    /* JADX INFO: renamed from: f */
    public static String m65518f(Class cls) {
        if (cls.isAnnotation()) {
            return "annotation";
        }
        if (cls.isArray()) {
            return "array";
        }
        if (Enum.class.isAssignableFrom(cls)) {
            return "enum";
        }
        if (cls.isPrimitive()) {
            return "primitive";
        }
        return null;
    }

    /* JADX INFO: renamed from: f0 */
    public static void m65519f0(Throwable th, String str) {
        m65527j0(th);
        m65523h0(th);
        throw new IllegalArgumentException(str, th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public static void m65520g(Member member, boolean z2) {
        AccessibleObject accessibleObject = (AccessibleObject) member;
        try {
            Class<?> declaringClass = member.getDeclaringClass();
            if (Modifier.isPublic(member.getModifiers()) && Modifier.isPublic(declaringClass.getModifiers()) && (!z2 || m65494M(declaringClass))) {
                return;
            }
            accessibleObject.setAccessible(true);
        } catch (SecurityException e3) {
            if (accessibleObject.isAccessible()) {
                return;
            }
            throw new IllegalArgumentException("Cannot access " + member + " (from class " + member.getDeclaringClass().getName() + "; failed to set access: " + e3.getMessage());
        } catch (RuntimeException e4) {
            if (!"InaccessibleObjectException".equals(e4.getClass().getSimpleName())) {
                throw e4;
            }
            throw new IllegalArgumentException(String.format("Failed to call `setAccess()` on %s '%s' (of class %s) due to `%s`, problem: %s", member.getClass().getSimpleName(), member.getName(), m65505X(member.getDeclaringClass()), e4.getClass().getName(), e4.getMessage()), e4);
        }
    }

    /* JADX INFO: renamed from: g0 */
    public static Object m65521g0(DeserializationContext deserializationContext, IOException iOException) throws JsonMappingException {
        if (iOException instanceof JsonMappingException) {
            throw ((JsonMappingException) iOException);
        }
        throw JsonMappingException.m63145n(deserializationContext, iOException.getMessage()).m63154r(iOException);
    }

    /* JADX INFO: renamed from: h */
    public static String m65522h(Object obj) {
        if (obj == null) {
            return "[null]";
        }
        return m65505X(obj instanceof Class ? (Class) obj : obj.getClass());
    }

    /* JADX INFO: renamed from: h0 */
    public static Throwable m65523h0(Throwable th) {
        if (th instanceof Error) {
            throw ((Error) th);
        }
        return th;
    }

    /* JADX INFO: renamed from: i */
    public static Class m65524i(Object obj) {
        if (obj == null) {
            return null;
        }
        return obj.getClass();
    }

    /* JADX INFO: renamed from: i0 */
    public static Throwable m65525i0(Throwable th) throws IOException {
        if (th instanceof IOException) {
            throw ((IOException) th);
        }
        return th;
    }

    /* JADX INFO: renamed from: j */
    public static void m65526j(JsonGenerator jsonGenerator, Closeable closeable, Exception exc) throws IOException {
        if (jsonGenerator != null) {
            jsonGenerator.mo61947k(JsonGenerator.Feature.AUTO_CLOSE_JSON_CONTENT);
            try {
                jsonGenerator.close();
            } catch (Exception e3) {
                exc.addSuppressed(e3);
            }
        }
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e4) {
                exc.addSuppressed(e4);
            }
        }
        m65525i0(exc);
        m65527j0(exc);
        throw new RuntimeException(exc);
    }

    /* JADX INFO: renamed from: j0 */
    public static Throwable m65527j0(Throwable th) {
        if (th instanceof RuntimeException) {
            throw ((RuntimeException) th);
        }
        return th;
    }

    /* JADX INFO: renamed from: k */
    public static void m65528k(JsonGenerator jsonGenerator, Exception exc) throws IOException {
        jsonGenerator.mo61947k(JsonGenerator.Feature.AUTO_CLOSE_JSON_CONTENT);
        try {
            jsonGenerator.close();
        } catch (Exception e3) {
            exc.addSuppressed(e3);
        }
        m65525i0(exc);
        m65527j0(exc);
        throw new RuntimeException(exc);
    }

    /* JADX INFO: renamed from: k0 */
    public static Throwable m65529k0(Throwable th) {
        return m65525i0(m65487F(th));
    }

    /* JADX INFO: renamed from: l */
    public static Object m65530l(Class cls, boolean z2) {
        Constructor constructorM65539q = m65539q(cls, z2);
        if (constructorM65539q == null) {
            throw new IllegalArgumentException("Class " + cls.getName() + " has no default (no arg) constructor");
        }
        try {
            return constructorM65539q.newInstance(null);
        } catch (Exception e3) {
            m65533m0(e3, "Failed to instantiate class " + cls.getName() + ", problem: " + e3.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: l0 */
    public static void m65531l0(Throwable th) {
        m65517e0(m65487F(th));
    }

    /* JADX INFO: renamed from: m */
    public static Object m65532m(Class cls) {
        if (cls == Integer.TYPE) {
            return 0;
        }
        if (cls == Long.TYPE) {
            return 0L;
        }
        if (cls == Boolean.TYPE) {
            return Boolean.FALSE;
        }
        if (cls == Double.TYPE) {
            return Double.valueOf(0.0d);
        }
        if (cls == Float.TYPE) {
            return Float.valueOf(0.0f);
        }
        if (cls == Byte.TYPE) {
            return (byte) 0;
        }
        if (cls == Short.TYPE) {
            return (short) 0;
        }
        if (cls == Character.TYPE) {
            return (char) 0;
        }
        throw new IllegalArgumentException("Class " + cls.getName() + " is not a primitive type");
    }

    /* JADX INFO: renamed from: m0 */
    public static void m65533m0(Throwable th, String str) {
        m65519f0(m65487F(th), str);
    }

    /* JADX INFO: renamed from: n */
    public static Iterator m65534n() {
        return f71513d;
    }

    /* JADX INFO: renamed from: n0 */
    public static void m65535n0(Class cls, Object obj, String str) {
        if (obj.getClass() != cls) {
            throw new IllegalStateException(String.format("Sub-class %s (of class %s) must override method '%s'", obj.getClass().getName(), cls.getName(), str));
        }
    }

    /* JADX INFO: renamed from: o */
    public static String m65536o(Throwable th) {
        if (th instanceof JacksonException) {
            return ((JacksonException) th).mo61868b();
        }
        return (!(th instanceof InvocationTargetException) || th.getCause() == null) ? th.getMessage() : th.getCause().getMessage();
    }

    /* JADX INFO: renamed from: o0 */
    public static Class m65537o0(Class cls) {
        if (cls == Integer.TYPE) {
            return Integer.class;
        }
        if (cls == Long.TYPE) {
            return Long.class;
        }
        if (cls == Boolean.TYPE) {
            return Boolean.class;
        }
        if (cls == Double.TYPE) {
            return Double.class;
        }
        if (cls == Float.TYPE) {
            return Float.class;
        }
        if (cls == Byte.TYPE) {
            return Byte.class;
        }
        if (cls == Short.TYPE) {
            return Short.class;
        }
        if (cls == Character.TYPE) {
            return Character.class;
        }
        throw new IllegalArgumentException("Class " + cls.getName() + " is not a primitive type");
    }

    /* JADX INFO: renamed from: p */
    public static Annotation[] m65538p(Class cls) {
        return m65499R(cls) ? f71511b : cls.getDeclaredAnnotations();
    }

    /* JADX INFO: renamed from: q */
    public static Constructor m65539q(Class cls, boolean z2) {
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(null);
            if (z2) {
                m65520g(declaredConstructor, z2);
            } else if (!Modifier.isPublic(declaredConstructor.getModifiers())) {
                throw new IllegalArgumentException("Default constructor for " + cls.getName() + " is not accessible (non-public?): not allowed to try modify access via Reflection: cannot instantiate type");
            }
            return declaredConstructor;
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (Exception e3) {
            m65533m0(e3, "Failed to find default constructor of class " + cls.getName() + ", problem: " + e3.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: r */
    public static Class m65540r(Class cls) {
        return cls.getSuperclass() != Enum.class ? cls.getSuperclass() : cls;
    }

    /* JADX INFO: renamed from: s */
    public static Class m65541s(Enum r2) {
        return r2.getDeclaringClass();
    }

    /* JADX INFO: renamed from: t */
    public static Class m65542t(EnumMap enumMap) {
        return !enumMap.isEmpty() ? m65541s((Enum) enumMap.keySet().iterator().next()) : EnumTypeLocator.f71518e.m65556a(enumMap);
    }

    /* JADX INFO: renamed from: u */
    public static Class m65543u(EnumSet enumSet) {
        return !enumSet.isEmpty() ? m65541s((Enum) enumSet.iterator().next()) : EnumTypeLocator.f71518e.m65557b(enumSet);
    }

    /* JADX INFO: renamed from: v */
    public static Enum m65544v(Class cls, Class cls2) {
        for (Field field : cls.getDeclaredFields()) {
            if (field.isEnumConstant() && field.getAnnotation(cls2) != null) {
                String name = field.getName();
                for (Enum r8 : (Enum[]) cls.getEnumConstants()) {
                    if (name.equals(r8.name())) {
                        return r8;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: w */
    public static List m65545w(Class cls, Class cls2, boolean z2) {
        if (cls == null || cls == cls2 || cls == Object.class) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(8);
        m65508a(cls, cls2, arrayList, z2);
        return arrayList;
    }

    /* JADX INFO: renamed from: x */
    public static List m65546x(Class cls, Class cls2, boolean z2) {
        ArrayList arrayList = new ArrayList(8);
        if (cls != null && cls != cls2) {
            if (z2) {
                arrayList.add(cls);
            }
            while (true) {
                cls = cls.getSuperclass();
                if (cls == null || cls == cls2) {
                    break;
                }
                arrayList.add(cls);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: y */
    public static String m65547y(Object obj) {
        if (obj == null) {
            return "unknown";
        }
        return m65505X(obj instanceof Class ? (Class) obj : obj.getClass());
    }

    /* JADX INFO: renamed from: z */
    public static Method[] m65548z(Class cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e3) {
            ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
            if (contextClassLoader == null) {
                return m65510b(cls, e3);
            }
            try {
                try {
                    return contextClassLoader.loadClass(cls.getName()).getDeclaredMethods();
                } catch (Throwable th) {
                    return m65510b(cls, th);
                }
            } catch (ClassNotFoundException e4) {
                e3.addSuppressed(e4);
                return m65510b(cls, e3);
            }
        } catch (Throwable th2) {
            return m65510b(cls, th2);
        }
    }
}
