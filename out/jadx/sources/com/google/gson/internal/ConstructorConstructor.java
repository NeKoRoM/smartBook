package com.google.gson.internal;

import com.google.gson.InstanceCreator;
import com.google.gson.JsonIOException;
import com.google.gson.ReflectionAccessFilter;
import com.google.gson.internal.reflect.ReflectionHelper;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;

/* JADX INFO: loaded from: classes.dex */
public final class ConstructorConstructor {

    /* JADX INFO: renamed from: a */
    private final Map f92695a;

    /* JADX INFO: renamed from: b */
    private final boolean f92696b;

    /* JADX INFO: renamed from: c */
    private final List f92697c;

    public ConstructorConstructor(Map map, boolean z2, List list) {
        this.f92695a = map;
        this.f92696b = z2;
        this.f92697c = list;
    }

    /* JADX INFO: renamed from: a */
    static String m87178a(Class cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: " + cls.getName();
        }
        if (!Modifier.isAbstract(modifiers)) {
            return null;
        }
        return "Abstract classes can't be instantiated! Adjust the R8 configuration or register an InstanceCreator or a TypeAdapter for this type. Class name: " + cls.getName() + "\nSee " + TroubleshootingGuide.m87236a("r8-abstract-class");
    }

    /* JADX INFO: renamed from: c */
    private static ObjectConstructor m87179c(Class cls, ReflectionAccessFilter.FilterResult filterResult) {
        final String strM87413p;
        if (Modifier.isAbstract(cls.getModifiers())) {
            return null;
        }
        try {
            final Constructor declaredConstructor = cls.getDeclaredConstructor(null);
            ReflectionAccessFilter.FilterResult filterResult2 = ReflectionAccessFilter.FilterResult.ALLOW;
            if (filterResult == filterResult2 || (ReflectionAccessFilterHelper.m87224a(declaredConstructor, null) && (filterResult != ReflectionAccessFilter.FilterResult.BLOCK_ALL || Modifier.isPublic(declaredConstructor.getModifiers())))) {
                return (filterResult != filterResult2 || (strM87413p = ReflectionHelper.m87413p(declaredConstructor)) == null) ? new ObjectConstructor<Object>() { // from class: com.google.gson.internal.ConstructorConstructor.9
                    @Override // com.google.gson.internal.ObjectConstructor
                    /* JADX INFO: renamed from: a */
                    public Object mo87184a() {
                        try {
                            return declaredConstructor.newInstance(null);
                        } catch (IllegalAccessException e3) {
                            throw ReflectionHelper.m87402e(e3);
                        } catch (InstantiationException e4) {
                            throw new RuntimeException("Failed to invoke constructor '" + ReflectionHelper.m87400c(declaredConstructor) + "' with no args", e4);
                        } catch (InvocationTargetException e5) {
                            throw new RuntimeException("Failed to invoke constructor '" + ReflectionHelper.m87400c(declaredConstructor) + "' with no args", e5.getCause());
                        }
                    }
                } : new ObjectConstructor<Object>() { // from class: com.google.gson.internal.ConstructorConstructor.8
                    @Override // com.google.gson.internal.ObjectConstructor
                    /* JADX INFO: renamed from: a */
                    public Object mo87184a() {
                        throw new JsonIOException(strM87413p);
                    }
                };
            }
            final String str = "Unable to invoke no-args constructor of " + cls + "; constructor is not accessible and ReflectionAccessFilter does not permit making it accessible. Register an InstanceCreator or a TypeAdapter for this type, change the visibility of the constructor or adjust the access filter.";
            return new ObjectConstructor<Object>() { // from class: com.google.gson.internal.ConstructorConstructor.7
                @Override // com.google.gson.internal.ObjectConstructor
                /* JADX INFO: renamed from: a */
                public Object mo87184a() {
                    throw new JsonIOException(str);
                }
            };
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    private static ObjectConstructor m87180d(Type type, Class cls) {
        if (Collection.class.isAssignableFrom(cls)) {
            if (SortedSet.class.isAssignableFrom(cls)) {
                return new ObjectConstructor<Object>() { // from class: com.google.gson.internal.ConstructorConstructor.10
                    @Override // com.google.gson.internal.ObjectConstructor
                    /* JADX INFO: renamed from: a */
                    public Object mo87184a() {
                        return new TreeSet();
                    }
                };
            }
            if (Set.class.isAssignableFrom(cls)) {
                return new ObjectConstructor<Object>() { // from class: com.google.gson.internal.ConstructorConstructor.11
                    @Override // com.google.gson.internal.ObjectConstructor
                    /* JADX INFO: renamed from: a */
                    public Object mo87184a() {
                        return new LinkedHashSet();
                    }
                };
            }
            return Queue.class.isAssignableFrom(cls) ? new ObjectConstructor<Object>() { // from class: com.google.gson.internal.ConstructorConstructor.12
                @Override // com.google.gson.internal.ObjectConstructor
                /* JADX INFO: renamed from: a */
                public Object mo87184a() {
                    return new ArrayDeque();
                }
            } : new ObjectConstructor<Object>() { // from class: com.google.gson.internal.ConstructorConstructor.13
                @Override // com.google.gson.internal.ObjectConstructor
                /* JADX INFO: renamed from: a */
                public Object mo87184a() {
                    return new ArrayList();
                }
            };
        }
        if (!Map.class.isAssignableFrom(cls)) {
            return null;
        }
        if (ConcurrentNavigableMap.class.isAssignableFrom(cls)) {
            return new ObjectConstructor<Object>() { // from class: com.google.gson.internal.ConstructorConstructor.14
                @Override // com.google.gson.internal.ObjectConstructor
                /* JADX INFO: renamed from: a */
                public Object mo87184a() {
                    return new ConcurrentSkipListMap();
                }
            };
        }
        if (ConcurrentMap.class.isAssignableFrom(cls)) {
            return new ObjectConstructor<Object>() { // from class: com.google.gson.internal.ConstructorConstructor.15
                @Override // com.google.gson.internal.ObjectConstructor
                /* JADX INFO: renamed from: a */
                public Object mo87184a() {
                    return new ConcurrentHashMap();
                }
            };
        }
        if (SortedMap.class.isAssignableFrom(cls)) {
            return new ObjectConstructor<Object>() { // from class: com.google.gson.internal.ConstructorConstructor.16
                @Override // com.google.gson.internal.ObjectConstructor
                /* JADX INFO: renamed from: a */
                public Object mo87184a() {
                    return new TreeMap();
                }
            };
        }
        return (!(type instanceof ParameterizedType) || String.class.isAssignableFrom(TypeToken.m87427b(((ParameterizedType) type).getActualTypeArguments()[0]).m87431c())) ? new ObjectConstructor<Object>() { // from class: com.google.gson.internal.ConstructorConstructor.18
            @Override // com.google.gson.internal.ObjectConstructor
            /* JADX INFO: renamed from: a */
            public Object mo87184a() {
                return new LinkedTreeMap();
            }
        } : new ObjectConstructor<Object>() { // from class: com.google.gson.internal.ConstructorConstructor.17
            @Override // com.google.gson.internal.ObjectConstructor
            /* JADX INFO: renamed from: a */
            public Object mo87184a() {
                return new LinkedHashMap();
            }
        };
    }

    /* JADX INFO: renamed from: e */
    private static ObjectConstructor m87181e(final Type type, Class cls) {
        if (EnumSet.class.isAssignableFrom(cls)) {
            return new ObjectConstructor<Object>() { // from class: com.google.gson.internal.ConstructorConstructor.5
                @Override // com.google.gson.internal.ObjectConstructor
                /* JADX INFO: renamed from: a */
                public Object mo87184a() {
                    Type type2 = type;
                    if (!(type2 instanceof ParameterizedType)) {
                        throw new JsonIOException("Invalid EnumSet type: " + type.toString());
                    }
                    Type type3 = ((ParameterizedType) type2).getActualTypeArguments()[0];
                    if (type3 instanceof Class) {
                        return EnumSet.noneOf((Class) type3);
                    }
                    throw new JsonIOException("Invalid EnumSet type: " + type.toString());
                }
            };
        }
        if (cls == EnumMap.class) {
            return new ObjectConstructor<Object>() { // from class: com.google.gson.internal.ConstructorConstructor.6
                @Override // com.google.gson.internal.ObjectConstructor
                /* JADX INFO: renamed from: a */
                public Object mo87184a() {
                    Type type2 = type;
                    if (!(type2 instanceof ParameterizedType)) {
                        throw new JsonIOException("Invalid EnumMap type: " + type.toString());
                    }
                    Type type3 = ((ParameterizedType) type2).getActualTypeArguments()[0];
                    if (type3 instanceof Class) {
                        return new EnumMap((Class) type3);
                    }
                    throw new JsonIOException("Invalid EnumMap type: " + type.toString());
                }
            };
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    private ObjectConstructor m87182f(final Class cls) {
        if (this.f92696b) {
            return new ObjectConstructor<Object>() { // from class: com.google.gson.internal.ConstructorConstructor.19
                @Override // com.google.gson.internal.ObjectConstructor
                /* JADX INFO: renamed from: a */
                public Object mo87184a() {
                    try {
                        return UnsafeAllocator.f92766a.mo87240d(cls);
                    } catch (Exception e3) {
                        throw new RuntimeException("Unable to create instance of " + cls + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", e3);
                    }
                }
            };
        }
        final String str = "Unable to create instance of " + cls + "; usage of JDK Unsafe is disabled. Registering an InstanceCreator or a TypeAdapter for this type, adding a no-args constructor, or enabling usage of JDK Unsafe may fix this problem.";
        if (cls.getDeclaredConstructors().length == 0) {
            str = str + " Or adjust your R8 configuration to keep the no-args constructor of the class.";
        }
        return new ObjectConstructor<Object>() { // from class: com.google.gson.internal.ConstructorConstructor.20
            @Override // com.google.gson.internal.ObjectConstructor
            /* JADX INFO: renamed from: a */
            public Object mo87184a() {
                throw new JsonIOException(str);
            }
        };
    }

    /* JADX INFO: renamed from: b */
    public ObjectConstructor m87183b(TypeToken typeToken) {
        final Type typeM87432d = typeToken.m87432d();
        Class clsM87431c = typeToken.m87431c();
        final InstanceCreator instanceCreator = (InstanceCreator) this.f92695a.get(typeM87432d);
        if (instanceCreator != null) {
            return new ObjectConstructor<Object>() { // from class: com.google.gson.internal.ConstructorConstructor.1
                @Override // com.google.gson.internal.ObjectConstructor
                /* JADX INFO: renamed from: a */
                public Object mo87184a() {
                    return instanceCreator.m87115a(typeM87432d);
                }
            };
        }
        final InstanceCreator instanceCreator2 = (InstanceCreator) this.f92695a.get(clsM87431c);
        if (instanceCreator2 != null) {
            return new ObjectConstructor<Object>() { // from class: com.google.gson.internal.ConstructorConstructor.2
                @Override // com.google.gson.internal.ObjectConstructor
                /* JADX INFO: renamed from: a */
                public Object mo87184a() {
                    return instanceCreator2.m87115a(typeM87432d);
                }
            };
        }
        ObjectConstructor objectConstructorM87181e = m87181e(typeM87432d, clsM87431c);
        if (objectConstructorM87181e != null) {
            return objectConstructorM87181e;
        }
        ReflectionAccessFilter.FilterResult filterResultM87225b = ReflectionAccessFilterHelper.m87225b(this.f92697c, clsM87431c);
        ObjectConstructor objectConstructorM87179c = m87179c(clsM87431c, filterResultM87225b);
        if (objectConstructorM87179c != null) {
            return objectConstructorM87179c;
        }
        ObjectConstructor objectConstructorM87180d = m87180d(typeM87432d, clsM87431c);
        if (objectConstructorM87180d != null) {
            return objectConstructorM87180d;
        }
        final String strM87178a = m87178a(clsM87431c);
        if (strM87178a != null) {
            return new ObjectConstructor<Object>() { // from class: com.google.gson.internal.ConstructorConstructor.3
                @Override // com.google.gson.internal.ObjectConstructor
                /* JADX INFO: renamed from: a */
                public Object mo87184a() {
                    throw new JsonIOException(strM87178a);
                }
            };
        }
        if (filterResultM87225b == ReflectionAccessFilter.FilterResult.ALLOW) {
            return m87182f(clsM87431c);
        }
        final String str = "Unable to create instance of " + clsM87431c + "; ReflectionAccessFilter does not permit using reflection or Unsafe. Register an InstanceCreator or a TypeAdapter for this type or adjust the access filter to allow using reflection.";
        return new ObjectConstructor<Object>() { // from class: com.google.gson.internal.ConstructorConstructor.4
            @Override // com.google.gson.internal.ObjectConstructor
            /* JADX INFO: renamed from: a */
            public Object mo87184a() {
                throw new JsonIOException(str);
            }
        };
    }

    public String toString() {
        return this.f92695a.toString();
    }
}
