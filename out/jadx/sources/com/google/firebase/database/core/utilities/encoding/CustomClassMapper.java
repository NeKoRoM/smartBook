package com.google.firebase.database.core.utilities.encoding;

import android.util.Log;
import com.google.firebase.database.DatabaseException;
import com.google.firebase.database.Exclude;
import com.google.firebase.database.IgnoreExtraProperties;
import com.google.firebase.database.PropertyName;
import com.google.firebase.database.ThrowOnExtraProperties;
import com.google.firebase.database.core.utilities.Utilities;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes14.dex */
public class CustomClassMapper {

    /* JADX INFO: renamed from: a */
    private static final ConcurrentMap f90664a = new ConcurrentHashMap();

    /* JADX INFO: loaded from: classes.dex */
    private static class BeanMapper<T> {

        /* JADX INFO: renamed from: a */
        private final Class f90665a;

        /* JADX INFO: renamed from: b */
        private final Constructor f90666b;

        /* JADX INFO: renamed from: c */
        private final boolean f90667c;

        /* JADX INFO: renamed from: d */
        private final boolean f90668d;

        /* JADX INFO: renamed from: e */
        private final Map f90669e = new HashMap();

        /* JADX INFO: renamed from: g */
        private final Map f90671g = new HashMap();

        /* JADX INFO: renamed from: f */
        private final Map f90670f = new HashMap();

        /* JADX INFO: renamed from: h */
        private final Map f90672h = new HashMap();

        public BeanMapper(Class cls) {
            this.f90665a = cls;
            this.f90667c = cls.isAnnotationPresent(ThrowOnExtraProperties.class);
            this.f90668d = !cls.isAnnotationPresent(IgnoreExtraProperties.class);
            Constructor<T> constructor = null;
            try {
                Constructor<T> declaredConstructor = cls.getDeclaredConstructor(null);
                declaredConstructor.setAccessible(true);
                constructor = declaredConstructor;
            } catch (NoSuchMethodException unused) {
            }
            this.f90666b = constructor;
            for (Method method : cls.getMethods()) {
                if (m84630m(method)) {
                    String strM84626h = m84626h(method);
                    m84622b(strM84626h);
                    method.setAccessible(true);
                    if (this.f90670f.containsKey(strM84626h)) {
                        throw new DatabaseException("Found conflicting getters for name: " + method.getName());
                    }
                    this.f90670f.put(strM84626h, method);
                }
            }
            for (Field field : cls.getFields()) {
                if (m84629l(field)) {
                    m84622b(m84625g(field));
                }
            }
            HashMap map = new HashMap();
            Class superclass = cls;
            do {
                for (Method method2 : superclass.getDeclaredMethods()) {
                    if (m84631n(method2)) {
                        String strM84626h2 = m84626h(method2);
                        String str = (String) this.f90669e.get(strM84626h2.toLowerCase(Locale.US));
                        if (str == null) {
                            continue;
                        } else {
                            if (!str.equals(strM84626h2)) {
                                throw new DatabaseException("Found setter with invalid case-sensitive name: " + method2.getName());
                            }
                            if (method2.isBridge()) {
                                map.put(strM84626h2, method2);
                            } else {
                                Method method3 = (Method) this.f90671g.get(strM84626h2);
                                Method method4 = (Method) map.get(strM84626h2);
                                if (method3 == null) {
                                    method2.setAccessible(true);
                                    this.f90671g.put(strM84626h2, method2);
                                } else if (!m84624f(method2, method3) && (method4 == null || !m84624f(method2, method4))) {
                                    throw new DatabaseException("Found a conflicting setters with name: " + method2.getName() + " (conflicts with " + method3.getName() + " defined on " + method3.getDeclaringClass().getName() + ")");
                                }
                            }
                        }
                    }
                }
                for (Field field2 : superclass.getDeclaredFields()) {
                    String strM84625g = m84625g(field2);
                    if (this.f90669e.containsKey(strM84625g.toLowerCase(Locale.US)) && !this.f90672h.containsKey(strM84625g)) {
                        field2.setAccessible(true);
                        this.f90672h.put(strM84625g, field2);
                    }
                }
                superclass = superclass.getSuperclass();
                if (superclass == null) {
                    break;
                }
            } while (!superclass.equals(Object.class));
            if (this.f90669e.isEmpty()) {
                throw new DatabaseException("No properties to serialize found on class " + cls.getName());
            }
        }

        /* JADX INFO: renamed from: b */
        private void m84622b(String str) {
            Map map = this.f90669e;
            Locale locale = Locale.US;
            String str2 = (String) map.put(str.toLowerCase(locale), str);
            if (str2 == null || str.equals(str2)) {
                return;
            }
            throw new DatabaseException("Found two getters or fields with conflicting case sensitivity for property: " + str.toLowerCase(locale));
        }

        /* JADX INFO: renamed from: c */
        private static String m84623c(AccessibleObject accessibleObject) {
            if (accessibleObject.isAnnotationPresent(PropertyName.class)) {
                return ((PropertyName) accessibleObject.getAnnotation(PropertyName.class)).value();
            }
            return null;
        }

        /* JADX INFO: renamed from: f */
        private static boolean m84624f(Method method, Method method2) {
            Utilities.m84588g(method.getDeclaringClass().isAssignableFrom(method2.getDeclaringClass()), "Expected override from a base class");
            Class<?> returnType = method.getReturnType();
            Class cls = Void.TYPE;
            Utilities.m84588g(returnType.equals(cls), "Expected void return type");
            Utilities.m84588g(method2.getReturnType().equals(cls), "Expected void return type");
            Class<?>[] parameterTypes = method.getParameterTypes();
            Class<?>[] parameterTypes2 = method2.getParameterTypes();
            Utilities.m84588g(parameterTypes.length == 1, "Expected exactly one parameter");
            Utilities.m84588g(parameterTypes2.length == 1, "Expected exactly one parameter");
            return method.getName().equals(method2.getName()) && parameterTypes[0].equals(parameterTypes2[0]);
        }

        /* JADX INFO: renamed from: g */
        private static String m84625g(Field field) {
            String strM84623c = m84623c(field);
            return strM84623c != null ? strM84623c : field.getName();
        }

        /* JADX INFO: renamed from: h */
        private static String m84626h(Method method) {
            String strM84623c = m84623c(method);
            return strM84623c != null ? strM84623c : m84628k(method.getName());
        }

        /* JADX INFO: renamed from: i */
        private Type m84627i(Type type, Map map) {
            if (!(type instanceof TypeVariable)) {
                return type;
            }
            Type type2 = (Type) map.get(type);
            if (type2 != null) {
                return type2;
            }
            throw new IllegalStateException("Could not resolve type " + type);
        }

        /* JADX INFO: renamed from: k */
        private static String m84628k(String str) {
            String[] strArr = {"get", "set", "is"};
            String str2 = null;
            for (int i3 = 0; i3 < 3; i3++) {
                String str3 = strArr[i3];
                if (str.startsWith(str3)) {
                    str2 = str3;
                }
            }
            if (str2 == null) {
                throw new IllegalArgumentException("Unknown Bean prefix for method: " + str);
            }
            char[] charArray = str.substring(str2.length()).toCharArray();
            for (int i4 = 0; i4 < charArray.length && Character.isUpperCase(charArray[i4]); i4++) {
                charArray[i4] = Character.toLowerCase(charArray[i4]);
            }
            return new String(charArray);
        }

        /* JADX INFO: renamed from: l */
        private static boolean m84629l(Field field) {
            return (field.getDeclaringClass().equals(Object.class) || !Modifier.isPublic(field.getModifiers()) || Modifier.isStatic(field.getModifiers()) || Modifier.isTransient(field.getModifiers()) || field.isAnnotationPresent(Exclude.class)) ? false : true;
        }

        /* JADX INFO: renamed from: m */
        private static boolean m84630m(Method method) {
            return ((!method.getName().startsWith("get") && !method.getName().startsWith("is")) || method.getDeclaringClass().equals(Object.class) || !Modifier.isPublic(method.getModifiers()) || Modifier.isStatic(method.getModifiers()) || method.getReturnType().equals(Void.TYPE) || method.getParameterTypes().length != 0 || method.isBridge() || method.isAnnotationPresent(Exclude.class)) ? false : true;
        }

        /* JADX INFO: renamed from: n */
        private static boolean m84631n(Method method) {
            return method.getName().startsWith("set") && !method.getDeclaringClass().equals(Object.class) && !Modifier.isStatic(method.getModifiers()) && method.getReturnType().equals(Void.TYPE) && method.getParameterTypes().length == 1 && !method.isAnnotationPresent(Exclude.class);
        }

        /* JADX INFO: renamed from: d */
        public Object m84632d(Map map) {
            return m84633e(map, Collections.emptyMap());
        }

        /* JADX INFO: renamed from: e */
        public Object m84633e(Map map, Map map2) {
            Constructor constructor = this.f90666b;
            if (constructor == null) {
                throw new DatabaseException("Class " + this.f90665a.getName() + " does not define a no-argument constructor. If you are using ProGuard, make sure these constructors are not stripped.");
            }
            try {
                Object objNewInstance = constructor.newInstance(null);
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (this.f90671g.containsKey(str)) {
                        Method method = (Method) this.f90671g.get(str);
                        Type[] genericParameterTypes = method.getGenericParameterTypes();
                        if (genericParameterTypes.length != 1) {
                            throw new IllegalStateException("Setter does not have exactly one parameter");
                        }
                        try {
                            method.invoke(objNewInstance, CustomClassMapper.m84617o(entry.getValue(), m84627i(genericParameterTypes[0], map2)));
                        } catch (IllegalAccessException e3) {
                            throw new RuntimeException(e3);
                        } catch (InvocationTargetException e4) {
                            throw new RuntimeException(e4);
                        }
                    } else if (this.f90672h.containsKey(str)) {
                        Field field = (Field) this.f90672h.get(str);
                        try {
                            field.set(objNewInstance, CustomClassMapper.m84617o(entry.getValue(), m84627i(field.getGenericType(), map2)));
                        } catch (IllegalAccessException e5) {
                            throw new RuntimeException(e5);
                        }
                    } else {
                        String str2 = "No setter/field for " + str + " found on class " + this.f90665a.getName();
                        if (this.f90669e.containsKey(str.toLowerCase(Locale.US))) {
                            str2 = str2 + " (fields/setters are case sensitive!)";
                        }
                        if (this.f90667c) {
                            throw new DatabaseException(str2);
                        }
                        if (this.f90668d) {
                            Log.w("ClassMapper", str2);
                        }
                    }
                }
                return objNewInstance;
            } catch (IllegalAccessException e6) {
                throw new RuntimeException(e6);
            } catch (InstantiationException e7) {
                throw new RuntimeException(e7);
            } catch (InvocationTargetException e8) {
                throw new RuntimeException(e8);
            }
        }

        /* JADX INFO: renamed from: j */
        public Map m84634j(Object obj) {
            Object objInvoke;
            if (!this.f90665a.isAssignableFrom(obj.getClass())) {
                throw new IllegalArgumentException("Can't serialize object of class " + obj.getClass() + " with BeanMapper for class " + this.f90665a);
            }
            HashMap map = new HashMap();
            for (String str : this.f90669e.values()) {
                if (this.f90670f.containsKey(str)) {
                    try {
                        objInvoke = ((Method) this.f90670f.get(str)).invoke(obj, null);
                    } catch (IllegalAccessException e3) {
                        throw new RuntimeException(e3);
                    } catch (InvocationTargetException e4) {
                        throw new RuntimeException(e4);
                    }
                } else {
                    Field field = (Field) this.f90672h.get(str);
                    if (field == null) {
                        throw new IllegalStateException("Bean property without field or getter:" + str);
                    }
                    try {
                        objInvoke = field.get(obj);
                    } catch (IllegalAccessException e5) {
                        throw new RuntimeException(e5);
                    }
                }
                map.put(str, CustomClassMapper.m84620r(objInvoke));
            }
            return map;
        }
    }

    /* JADX INFO: renamed from: c */
    private static Object m84605c(Object obj, Class cls) {
        BeanMapper beanMapperM84619q = m84619q(cls);
        if (obj instanceof Map) {
            return beanMapperM84619q.m84632d(m84618p(obj));
        }
        throw new DatabaseException("Can't convert object of type " + obj.getClass().getName() + " to type " + cls.getName());
    }

    /* JADX INFO: renamed from: d */
    private static Boolean m84606d(Object obj) {
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        throw new DatabaseException("Failed to convert value of type " + obj.getClass().getName() + " to boolean");
    }

    /* JADX INFO: renamed from: e */
    private static Double m84607e(Object obj) {
        if (obj instanceof Integer) {
            return Double.valueOf(((Integer) obj).doubleValue());
        }
        if (!(obj instanceof Long)) {
            if (obj instanceof Double) {
                return (Double) obj;
            }
            throw new DatabaseException("Failed to convert a value of type " + obj.getClass().getName() + " to double");
        }
        Long l2 = (Long) obj;
        Double dValueOf = Double.valueOf(l2.doubleValue());
        if (dValueOf.longValue() == l2.longValue()) {
            return dValueOf;
        }
        throw new DatabaseException("Loss of precision while converting number to double: " + obj + ". Did you mean to use a 64-bit long instead?");
    }

    /* JADX INFO: renamed from: f */
    private static Integer m84608f(Object obj) {
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        if (!(obj instanceof Long) && !(obj instanceof Double)) {
            throw new DatabaseException("Failed to convert a value of type " + obj.getClass().getName() + " to int");
        }
        Number number = (Number) obj;
        double dDoubleValue = number.doubleValue();
        if (dDoubleValue >= -2.147483648E9d && dDoubleValue <= 2.147483647E9d) {
            return Integer.valueOf(number.intValue());
        }
        throw new DatabaseException("Numeric value out of 32-bit integer range: " + dDoubleValue + ". Did you mean to use a long or double instead of an int?");
    }

    /* JADX INFO: renamed from: g */
    private static Long m84609g(Object obj) {
        if (obj instanceof Integer) {
            return Long.valueOf(((Integer) obj).longValue());
        }
        if (obj instanceof Long) {
            return (Long) obj;
        }
        if (!(obj instanceof Double)) {
            throw new DatabaseException("Failed to convert a value of type " + obj.getClass().getName() + " to long");
        }
        Double d3 = (Double) obj;
        if (d3.doubleValue() >= -9.223372036854776E18d && d3.doubleValue() <= 9.223372036854776E18d) {
            return Long.valueOf(d3.longValue());
        }
        throw new DatabaseException("Numeric value out of 64-bit long range: " + d3 + ". Did you mean to use a double instead of a long?");
    }

    /* JADX INFO: renamed from: h */
    private static String m84610h(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        throw new DatabaseException("Failed to convert value of type " + obj.getClass().getName() + " to String");
    }

    /* JADX INFO: renamed from: i */
    public static Object m84611i(Object obj, Class cls) {
        return m84613k(obj, cls);
    }

    /* JADX INFO: renamed from: j */
    public static Object m84612j(Object obj) {
        return m84620r(obj);
    }

    /* JADX INFO: renamed from: k */
    private static Object m84613k(Object obj, Class cls) {
        if (obj == null) {
            return null;
        }
        if (cls.isPrimitive() || Number.class.isAssignableFrom(cls) || Boolean.class.isAssignableFrom(cls) || Character.class.isAssignableFrom(cls)) {
            return m84616n(obj, cls);
        }
        if (String.class.isAssignableFrom(cls)) {
            return m84610h(obj);
        }
        if (cls.isArray()) {
            throw new DatabaseException("Converting to Arrays is not supported, please use Listsinstead");
        }
        if (cls.getTypeParameters().length <= 0) {
            if (cls.equals(Object.class)) {
                return obj;
            }
            return cls.isEnum() ? m84614l(obj, cls) : m84605c(obj, cls);
        }
        throw new DatabaseException("Class " + cls.getName() + " has generic type parameters, please use GenericTypeIndicator instead");
    }

    /* JADX INFO: renamed from: l */
    private static Object m84614l(Object obj, Class cls) {
        if (!(obj instanceof String)) {
            throw new DatabaseException("Expected a String while deserializing to enum " + cls + " but got a " + obj.getClass());
        }
        String str = (String) obj;
        try {
            return Enum.valueOf(cls, str);
        } catch (IllegalArgumentException unused) {
            throw new DatabaseException("Could not find enum value of " + cls.getName() + " for value \"" + str + "\"");
        }
    }

    /* JADX INFO: renamed from: m */
    private static Object m84615m(Object obj, ParameterizedType parameterizedType) {
        Class cls = (Class) parameterizedType.getRawType();
        if (List.class.isAssignableFrom(cls)) {
            Type type = parameterizedType.getActualTypeArguments()[0];
            if (!(obj instanceof List)) {
                throw new DatabaseException("Expected a List while deserializing, but got a " + obj.getClass());
            }
            List list = (List) obj;
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(m84617o(it.next(), type));
            }
            return arrayList;
        }
        if (!Map.class.isAssignableFrom(cls)) {
            if (Collection.class.isAssignableFrom(cls)) {
                throw new DatabaseException("Collections are not supported, please use Lists instead");
            }
            Map mapM84618p = m84618p(obj);
            BeanMapper beanMapperM84619q = m84619q(cls);
            HashMap map = new HashMap();
            TypeVariable[] typeParameters = beanMapperM84619q.f90665a.getTypeParameters();
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            if (actualTypeArguments.length != typeParameters.length) {
                throw new IllegalStateException("Mismatched lengths for type variables and actual types");
            }
            for (int i3 = 0; i3 < typeParameters.length; i3++) {
                map.put(typeParameters[i3], actualTypeArguments[i3]);
            }
            return beanMapperM84619q.m84633e(mapM84618p, map);
        }
        Type type2 = parameterizedType.getActualTypeArguments()[0];
        Type type3 = parameterizedType.getActualTypeArguments()[1];
        if (!type2.equals(String.class)) {
            throw new DatabaseException("Only Maps with string keys are supported, but found Map with key type " + type2);
        }
        Map mapM84618p2 = m84618p(obj);
        HashMap map2 = new HashMap();
        for (Map.Entry entry : mapM84618p2.entrySet()) {
            map2.put((String) entry.getKey(), m84617o(entry.getValue(), type3));
        }
        return map2;
    }

    /* JADX INFO: renamed from: n */
    private static Object m84616n(Object obj, Class cls) {
        if (Integer.class.isAssignableFrom(cls) || Integer.TYPE.isAssignableFrom(cls)) {
            return m84608f(obj);
        }
        if (Boolean.class.isAssignableFrom(cls) || Boolean.TYPE.isAssignableFrom(cls)) {
            return m84606d(obj);
        }
        if (Double.class.isAssignableFrom(cls) || Double.TYPE.isAssignableFrom(cls)) {
            return m84607e(obj);
        }
        if (Long.class.isAssignableFrom(cls) || Long.TYPE.isAssignableFrom(cls)) {
            return m84609g(obj);
        }
        if (Float.class.isAssignableFrom(cls) || Float.TYPE.isAssignableFrom(cls)) {
            return Float.valueOf(m84607e(obj).floatValue());
        }
        throw new DatabaseException(String.format("Deserializing values to %s is not supported", cls.getSimpleName()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static Object m84617o(Object obj, Type type) {
        if (obj == null) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            return m84615m(obj, (ParameterizedType) type);
        }
        if (type instanceof Class) {
            return m84613k(obj, (Class) type);
        }
        if (type instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) type;
            if (wildcardType.getLowerBounds().length > 0) {
                throw new DatabaseException("Generic lower-bounded wildcard types are not supported");
            }
            Type[] upperBounds = wildcardType.getUpperBounds();
            Utilities.m84588g(upperBounds.length > 0, "Wildcard type " + type + " is not upper bounded.");
            return m84617o(obj, upperBounds[0]);
        }
        if (!(type instanceof TypeVariable)) {
            if (type instanceof GenericArrayType) {
                throw new DatabaseException("Generic Arrays are not supported, please use Lists instead");
            }
            throw new IllegalStateException("Unknown type encountered: " + type);
        }
        Type[] bounds = ((TypeVariable) type).getBounds();
        Utilities.m84588g(bounds.length > 0, "Wildcard type " + type + " is not upper bounded.");
        return m84617o(obj, bounds[0]);
    }

    /* JADX INFO: renamed from: p */
    private static Map m84618p(Object obj) {
        if (obj instanceof Map) {
            return (Map) obj;
        }
        throw new DatabaseException("Expected a Map while deserializing, but got a " + obj.getClass());
    }

    /* JADX INFO: renamed from: q */
    private static BeanMapper m84619q(Class cls) {
        ConcurrentMap concurrentMap = f90664a;
        BeanMapper beanMapper = (BeanMapper) concurrentMap.get(cls);
        if (beanMapper != null) {
            return beanMapper;
        }
        BeanMapper beanMapper2 = new BeanMapper(cls);
        concurrentMap.put(cls, beanMapper2);
        return beanMapper2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static Object m84620r(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            if ((obj instanceof Float) || (obj instanceof Double)) {
                Number number = (Number) obj;
                double dDoubleValue = number.doubleValue();
                return (dDoubleValue > 9.223372036854776E18d || dDoubleValue < -9.223372036854776E18d || Math.floor(dDoubleValue) != dDoubleValue) ? Double.valueOf(dDoubleValue) : Long.valueOf(number.longValue());
            }
            if ((obj instanceof Long) || (obj instanceof Integer)) {
                return obj;
            }
            throw new DatabaseException(String.format("Numbers of type %s are not supported, please use an int, long, float or double", obj.getClass().getSimpleName()));
        }
        if ((obj instanceof String) || (obj instanceof Boolean)) {
            return obj;
        }
        if (obj instanceof Character) {
            throw new DatabaseException("Characters are not supported, please use Strings");
        }
        if (obj instanceof Map) {
            HashMap map = new HashMap();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                Object key = entry.getKey();
                if (!(key instanceof String)) {
                    throw new DatabaseException("Maps with non-string keys are not supported");
                }
                map.put((String) key, m84620r(entry.getValue()));
            }
            return map;
        }
        if (!(obj instanceof Collection)) {
            if (obj.getClass().isArray()) {
                throw new DatabaseException("Serializing Arrays is not supported, please use Lists instead");
            }
            return obj instanceof Enum ? ((Enum) obj).name() : m84619q(obj.getClass()).m84634j(obj);
        }
        if (!(obj instanceof List)) {
            throw new DatabaseException("Serializing Collections is not supported, please use Lists instead");
        }
        List list = (List) obj;
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(m84620r(it.next()));
        }
        return arrayList;
    }
}
