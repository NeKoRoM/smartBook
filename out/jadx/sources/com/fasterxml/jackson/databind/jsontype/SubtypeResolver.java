package com.fasterxml.jackson.databind.jsontype;

import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.introspect.AnnotatedClass;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public abstract class SubtypeResolver {
    /* JADX INFO: renamed from: a */
    public Collection m64773a(AnnotatedClass annotatedClass, MapperConfig mapperConfig, AnnotationIntrospector annotationIntrospector) {
        return mo64775c(mapperConfig, annotatedClass);
    }

    /* JADX INFO: renamed from: b */
    public Collection m64774b(AnnotatedMember annotatedMember, MapperConfig mapperConfig, AnnotationIntrospector annotationIntrospector, JavaType javaType) {
        return mo64776d(mapperConfig, annotatedMember, javaType);
    }

    /* JADX INFO: renamed from: c */
    public Collection mo64775c(MapperConfig mapperConfig, AnnotatedClass annotatedClass) {
        return m64773a(annotatedClass, mapperConfig, mapperConfig.m63508g());
    }

    /* JADX INFO: renamed from: d */
    public Collection mo64776d(MapperConfig mapperConfig, AnnotatedMember annotatedMember, JavaType javaType) {
        return m64774b(annotatedMember, mapperConfig, mapperConfig.m63508g(), javaType);
    }

    /* JADX INFO: renamed from: e */
    public Collection mo64777e(MapperConfig mapperConfig, AnnotatedClass annotatedClass) {
        return m64773a(annotatedClass, mapperConfig, mapperConfig.m63508g());
    }

    /* JADX INFO: renamed from: f */
    public Collection mo64778f(MapperConfig mapperConfig, AnnotatedMember annotatedMember, JavaType javaType) {
        return m64774b(annotatedMember, mapperConfig, mapperConfig.m63508g(), javaType);
    }

    /* JADX INFO: renamed from: g */
    public abstract void mo64779g(NamedType... namedTypeArr);
}
