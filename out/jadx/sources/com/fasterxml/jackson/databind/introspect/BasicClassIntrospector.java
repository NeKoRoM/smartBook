package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.type.SimpleType;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.Serializable;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class BasicClassIntrospector extends ClassIntrospector implements Serializable {

    /* JADX INFO: renamed from: b */
    private static final Class f70883b = Object.class;

    /* JADX INFO: renamed from: c */
    private static final Class f70884c = String.class;

    /* JADX INFO: renamed from: d */
    private static final Class f70885d = JsonNode.class;

    /* JADX INFO: renamed from: f */
    protected static final BasicBeanDescription f70886f = BasicBeanDescription.m64522J(null, SimpleType.m65387d0(String.class), AnnotatedClassResolver.m64440h(String.class));

    /* JADX INFO: renamed from: g */
    protected static final BasicBeanDescription f70887g;

    /* JADX INFO: renamed from: h */
    protected static final BasicBeanDescription f70888h;

    /* JADX INFO: renamed from: i */
    protected static final BasicBeanDescription f70889i;

    /* JADX INFO: renamed from: j */
    protected static final BasicBeanDescription f70890j;

    static {
        Class cls = Boolean.TYPE;
        f70887g = BasicBeanDescription.m64522J(null, SimpleType.m65387d0(cls), AnnotatedClassResolver.m64440h(cls));
        Class cls2 = Integer.TYPE;
        f70888h = BasicBeanDescription.m64522J(null, SimpleType.m65387d0(cls2), AnnotatedClassResolver.m64440h(cls2));
        Class cls3 = Long.TYPE;
        f70889i = BasicBeanDescription.m64522J(null, SimpleType.m65387d0(cls3), AnnotatedClassResolver.m64440h(cls3));
        f70890j = BasicBeanDescription.m64522J(null, SimpleType.m65387d0(Object.class), AnnotatedClassResolver.m64440h(Object.class));
    }

    /* JADX INFO: renamed from: f */
    protected BasicBeanDescription m64537f(MapperConfig mapperConfig, JavaType javaType) {
        if (m64539i(javaType)) {
            return BasicBeanDescription.m64522J(mapperConfig, javaType, m64540j(mapperConfig, javaType, mapperConfig));
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    protected BasicBeanDescription m64538g(MapperConfig mapperConfig, JavaType javaType) {
        Class<?> clsM63133s = javaType.m63133s();
        if (clsM63133s.isPrimitive()) {
            if (clsM63133s == Integer.TYPE) {
                return f70888h;
            }
            if (clsM63133s == Long.TYPE) {
                return f70889i;
            }
            if (clsM63133s == Boolean.TYPE) {
                return f70887g;
            }
            return null;
        }
        if (!ClassUtil.m65494M(clsM63133s)) {
            if (f70885d.isAssignableFrom(clsM63133s)) {
                return BasicBeanDescription.m64522J(mapperConfig, javaType, AnnotatedClassResolver.m64440h(clsM63133s));
            }
            return null;
        }
        if (clsM63133s == f70883b) {
            return f70890j;
        }
        if (clsM63133s == f70884c) {
            return f70886f;
        }
        if (clsM63133s == Integer.class) {
            return f70888h;
        }
        if (clsM63133s == Long.class) {
            return f70889i;
        }
        if (clsM63133s == Boolean.class) {
            return f70887g;
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    protected boolean m64539i(JavaType javaType) {
        if (javaType.mo63101F() && !javaType.mo63098C()) {
            Class clsM63133s = javaType.m63133s();
            if (ClassUtil.m65494M(clsM63133s) && (Collection.class.isAssignableFrom(clsM63133s) || Map.class.isAssignableFrom(clsM63133s))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    protected AnnotatedClass m64540j(MapperConfig mapperConfig, JavaType javaType, ClassIntrospector.MixInResolver mixInResolver) {
        return AnnotatedClassResolver.m64441i(mapperConfig, javaType, mixInResolver);
    }

    /* JADX INFO: renamed from: k */
    protected POJOPropertiesCollector m64541k(MapperConfig mapperConfig, JavaType javaType, ClassIntrospector.MixInResolver mixInResolver, boolean z2) {
        AnnotatedClass annotatedClassM64540j = m64540j(mapperConfig, javaType, mixInResolver);
        return m64543n(mapperConfig, annotatedClassM64540j, javaType, z2, javaType.m63109N() ? mapperConfig.m63507f().mo64411c(mapperConfig, annotatedClassM64540j) : mapperConfig.m63507f().mo64410b(mapperConfig, annotatedClassM64540j));
    }

    /* JADX INFO: renamed from: m */
    protected POJOPropertiesCollector m64542m(MapperConfig mapperConfig, JavaType javaType, ClassIntrospector.MixInResolver mixInResolver, BeanDescription beanDescription, boolean z2) {
        AnnotatedClass annotatedClassM64540j = m64540j(mapperConfig, javaType, mixInResolver);
        return m64543n(mapperConfig, annotatedClassM64540j, javaType, z2, mapperConfig.m63507f().mo64409a(mapperConfig, annotatedClassM64540j, beanDescription));
    }

    /* JADX INFO: renamed from: n */
    protected POJOPropertiesCollector m64543n(MapperConfig mapperConfig, AnnotatedClass annotatedClass, JavaType javaType, boolean z2, AccessorNamingStrategy accessorNamingStrategy) {
        return new POJOPropertiesCollector(mapperConfig, z2, javaType, annotatedClass, accessorNamingStrategy);
    }

    @Override // com.fasterxml.jackson.databind.introspect.ClassIntrospector
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public BasicBeanDescription mo64532a(MapperConfig mapperConfig, JavaType javaType, ClassIntrospector.MixInResolver mixInResolver) {
        BasicBeanDescription basicBeanDescriptionM64538g = m64538g(mapperConfig, javaType);
        return basicBeanDescriptionM64538g == null ? BasicBeanDescription.m64522J(mapperConfig, javaType, m64540j(mapperConfig, javaType, mixInResolver)) : basicBeanDescriptionM64538g;
    }

    @Override // com.fasterxml.jackson.databind.introspect.ClassIntrospector
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public BasicBeanDescription mo64533b(DeserializationConfig deserializationConfig, JavaType javaType, ClassIntrospector.MixInResolver mixInResolver) {
        BasicBeanDescription basicBeanDescriptionM64538g = m64538g(deserializationConfig, javaType);
        if (basicBeanDescriptionM64538g != null) {
            return basicBeanDescriptionM64538g;
        }
        BasicBeanDescription basicBeanDescriptionM64537f = m64537f(deserializationConfig, javaType);
        return basicBeanDescriptionM64537f == null ? BasicBeanDescription.m64521I(m64541k(deserializationConfig, javaType, mixInResolver, false)) : basicBeanDescriptionM64537f;
    }

    @Override // com.fasterxml.jackson.databind.introspect.ClassIntrospector
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public BasicBeanDescription mo64534c(DeserializationConfig deserializationConfig, JavaType javaType, ClassIntrospector.MixInResolver mixInResolver) {
        BasicBeanDescription basicBeanDescriptionM64538g = m64538g(deserializationConfig, javaType);
        if (basicBeanDescriptionM64538g != null) {
            return basicBeanDescriptionM64538g;
        }
        BasicBeanDescription basicBeanDescriptionM64537f = m64537f(deserializationConfig, javaType);
        return basicBeanDescriptionM64537f == null ? BasicBeanDescription.m64521I(m64541k(deserializationConfig, javaType, mixInResolver, false)) : basicBeanDescriptionM64537f;
    }

    @Override // com.fasterxml.jackson.databind.introspect.ClassIntrospector
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public BasicBeanDescription mo64535d(DeserializationConfig deserializationConfig, JavaType javaType, ClassIntrospector.MixInResolver mixInResolver, BeanDescription beanDescription) {
        return BasicBeanDescription.m64521I(m64542m(deserializationConfig, javaType, mixInResolver, beanDescription, false));
    }

    @Override // com.fasterxml.jackson.databind.introspect.ClassIntrospector
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public BasicBeanDescription mo64536e(SerializationConfig serializationConfig, JavaType javaType, ClassIntrospector.MixInResolver mixInResolver) {
        BasicBeanDescription basicBeanDescriptionM64538g = m64538g(serializationConfig, javaType);
        if (basicBeanDescriptionM64538g != null) {
            return basicBeanDescriptionM64538g;
        }
        BasicBeanDescription basicBeanDescriptionM64537f = m64537f(serializationConfig, javaType);
        return basicBeanDescriptionM64537f == null ? BasicBeanDescription.m64523K(m64541k(serializationConfig, javaType, mixInResolver, true)) : basicBeanDescriptionM64537f;
    }
}
