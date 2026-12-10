package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.deser.std.StdDelegatingDeserializer;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.Converter;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes12.dex */
public abstract class JavaUtilCollectionsDeserializers {

    /* JADX INFO: loaded from: classes6.dex */
    private static class JavaUtilCollectionsConverter implements Converter<Object, Object> {

        /* JADX INFO: renamed from: a */
        private final JavaType f70536a;

        /* JADX INFO: renamed from: b */
        private final int f70537b;

        JavaUtilCollectionsConverter(int i3, JavaType javaType) {
            this.f70536a = javaType;
            this.f70537b = i3;
        }

        /* JADX INFO: renamed from: c */
        private void m63983c(int i3) {
            if (i3 == 1) {
                return;
            }
            throw new IllegalArgumentException("Can not deserialize Singleton container from " + i3 + " entries");
        }

        @Override // com.fasterxml.jackson.databind.util.Converter
        /* JADX INFO: renamed from: a */
        public JavaType mo63984a(TypeFactory typeFactory) {
            return this.f70536a;
        }

        @Override // com.fasterxml.jackson.databind.util.Converter
        /* JADX INFO: renamed from: b */
        public JavaType mo63985b(TypeFactory typeFactory) {
            return this.f70536a;
        }

        @Override // com.fasterxml.jackson.databind.util.Converter
        public Object convert(Object obj) {
            if (obj == null) {
                return null;
            }
            switch (this.f70537b) {
                case 1:
                    Set set = (Set) obj;
                    m63983c(set.size());
                    return Collections.singleton(set.iterator().next());
                case 2:
                    List list = (List) obj;
                    m63983c(list.size());
                    return Collections.singletonList(list.get(0));
                case 3:
                    Map map = (Map) obj;
                    m63983c(map.size());
                    Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
                    return Collections.singletonMap(entry.getKey(), entry.getValue());
                case 4:
                    return Collections.unmodifiableSet((Set) obj);
                case 5:
                    return Collections.unmodifiableList((List) obj);
                case 6:
                    return Collections.unmodifiableMap((Map) obj);
                case 7:
                    return Collections.synchronizedSet((Set) obj);
                case 8:
                    return Collections.synchronizedCollection((Collection) obj);
                case 9:
                    return Collections.synchronizedList((List) obj);
                case 10:
                    return Collections.synchronizedMap((Map) obj);
                default:
                    return obj;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m63974a(String str) {
        if (str.startsWith("Singleton")) {
            return str.substring(9);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private static String m63975b(String str) {
        if (str.startsWith("Synchronized")) {
            return str.substring(12);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    private static String m63976c(String str) {
        if (str.startsWith("Unmodifiable")) {
            return str.substring(12);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    private static String m63977d(String str) {
        if (str.startsWith("java.util.Arrays$")) {
            return str.substring(17);
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    private static String m63978e(String str) {
        if (str.startsWith("java.util.ImmutableCollections$")) {
            return str.substring(31);
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    private static String m63979f(String str) {
        if (str.startsWith("java.util.Collections$")) {
            return str.substring(22);
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    static JavaUtilCollectionsConverter m63980g(int i3, JavaType javaType, Class cls) {
        return new JavaUtilCollectionsConverter(i3, javaType.mo63125j(cls));
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008c  */
    /* JADX INFO: renamed from: h */
    public static JsonDeserializer m63981h(DeserializationContext deserializationContext, JavaType javaType) {
        JavaUtilCollectionsConverter javaUtilCollectionsConverterM63980g;
        String name = javaType.m63133s().getName();
        if (!name.startsWith("java.util.")) {
            return null;
        }
        String strM63979f = m63979f(name);
        if (strM63979f == null) {
            String strM63977d = m63977d(name);
            if (strM63977d != null) {
                if (strM63977d.contains("List")) {
                    return new StdDelegatingDeserializer(m63980g(11, javaType, List.class));
                }
                return null;
            }
            String strM63978e = m63978e(name);
            if (strM63978e != null) {
                if (strM63978e.contains("List")) {
                    return new StdDelegatingDeserializer(m63980g(11, javaType, List.class));
                }
                if (strM63978e.contains("Set")) {
                    return new StdDelegatingDeserializer(m63980g(4, javaType, Set.class));
                }
            }
            return null;
        }
        String strM63976c = m63976c(strM63979f);
        if (strM63976c == null) {
            String strM63974a = m63974a(strM63979f);
            if (strM63974a == null) {
                String strM63975b = m63975b(strM63979f);
                if (strM63975b == null) {
                    javaUtilCollectionsConverterM63980g = null;
                } else if (strM63975b.endsWith("Set")) {
                    javaUtilCollectionsConverterM63980g = m63980g(7, javaType, Set.class);
                } else if (strM63975b.endsWith("List")) {
                    javaUtilCollectionsConverterM63980g = m63980g(9, javaType, List.class);
                } else if (strM63975b.endsWith("Collection")) {
                    javaUtilCollectionsConverterM63980g = m63980g(8, javaType, Collection.class);
                } else {
                    javaUtilCollectionsConverterM63980g = null;
                }
            } else if (strM63974a.endsWith("Set")) {
                javaUtilCollectionsConverterM63980g = m63980g(1, javaType, Set.class);
            } else if (strM63974a.endsWith("List")) {
                javaUtilCollectionsConverterM63980g = m63980g(2, javaType, List.class);
            } else {
                javaUtilCollectionsConverterM63980g = null;
            }
        } else if (strM63976c.endsWith("Set")) {
            javaUtilCollectionsConverterM63980g = m63980g(4, javaType, Set.class);
        } else if (strM63976c.endsWith("List")) {
            javaUtilCollectionsConverterM63980g = m63980g(5, javaType, List.class);
        } else {
            javaUtilCollectionsConverterM63980g = null;
        }
        if (javaUtilCollectionsConverterM63980g == null) {
            return null;
        }
        return new StdDelegatingDeserializer(javaUtilCollectionsConverterM63980g);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    /* JADX INFO: renamed from: i */
    public static JsonDeserializer m63982i(DeserializationContext deserializationContext, JavaType javaType) {
        JavaUtilCollectionsConverter javaUtilCollectionsConverterM63980g;
        String name = javaType.m63133s().getName();
        String strM63979f = m63979f(name);
        if (strM63979f != null) {
            String strM63976c = m63976c(strM63979f);
            if (strM63976c == null) {
                String strM63974a = m63974a(strM63979f);
                if (strM63974a == null) {
                    String strM63975b = m63975b(strM63979f);
                    if (strM63975b == null || !strM63975b.contains("Map")) {
                        javaUtilCollectionsConverterM63980g = null;
                    } else {
                        javaUtilCollectionsConverterM63980g = m63980g(10, javaType, Map.class);
                    }
                } else if (strM63974a.contains("Map")) {
                    javaUtilCollectionsConverterM63980g = m63980g(3, javaType, Map.class);
                } else {
                    javaUtilCollectionsConverterM63980g = null;
                }
            } else if (strM63976c.contains("Map")) {
                javaUtilCollectionsConverterM63980g = m63980g(6, javaType, Map.class);
            } else {
                javaUtilCollectionsConverterM63980g = null;
            }
        } else {
            String strM63978e = m63978e(name);
            if (strM63978e == null || !strM63978e.contains("Map")) {
                javaUtilCollectionsConverterM63980g = null;
            } else {
                javaUtilCollectionsConverterM63980g = m63980g(6, javaType, Map.class);
            }
        }
        if (javaUtilCollectionsConverterM63980g == null) {
            return null;
        }
        return new StdDelegatingDeserializer(javaUtilCollectionsConverterM63980g);
    }
}
