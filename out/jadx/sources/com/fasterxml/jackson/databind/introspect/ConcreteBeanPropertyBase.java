package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.PropertyMetadata;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import java.io.Serializable;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ConcreteBeanPropertyBase implements BeanProperty, Serializable {

    /* JADX INFO: renamed from: b */
    protected final PropertyMetadata f70895b;

    /* JADX INFO: renamed from: c */
    protected transient List f70896c;

    protected ConcreteBeanPropertyBase(PropertyMetadata propertyMetadata) {
        this.f70895b = propertyMetadata == null ? PropertyMetadata.f70161l : propertyMetadata;
    }

    protected ConcreteBeanPropertyBase(ConcreteBeanPropertyBase concreteBeanPropertyBase) {
        this.f70895b = concreteBeanPropertyBase.f70895b;
    }

    @Override // com.fasterxml.jackson.databind.BeanProperty
    /* JADX INFO: renamed from: c */
    public JsonFormat.Value mo62969c(MapperConfig mapperConfig, Class cls) {
        AnnotatedMember annotatedMemberMo62967a;
        JsonFormat.Value valueMo63516q = mapperConfig.mo63516q(cls);
        AnnotationIntrospector annotationIntrospectorM63508g = mapperConfig.m63508g();
        JsonFormat.Value valueMo62918s = (annotationIntrospectorM63508g == null || (annotatedMemberMo62967a = mo62967a()) == null) ? null : annotationIntrospectorM63508g.mo62918s(annotatedMemberMo62967a);
        if (valueMo63516q == null) {
            return valueMo62918s == null ? BeanProperty.f69983o8 : valueMo62918s;
        }
        return valueMo62918s == null ? valueMo63516q : valueMo63516q.m61781t(valueMo62918s);
    }

    @Override // com.fasterxml.jackson.databind.BeanProperty
    /* JADX INFO: renamed from: d */
    public JsonInclude.Value mo62970d(MapperConfig mapperConfig, Class cls) {
        AnnotationIntrospector annotationIntrospectorM63508g = mapperConfig.m63508g();
        AnnotatedMember annotatedMemberMo62967a = mo62967a();
        if (annotatedMemberMo62967a == null) {
            return mapperConfig.mo63517r(cls);
        }
        JsonInclude.Value valueMo63513n = mapperConfig.mo63513n(cls, annotatedMemberMo62967a.mo64414d());
        if (annotationIntrospectorM63508g == null) {
            return valueMo63513n;
        }
        JsonInclude.Value valueMo62873O = annotationIntrospectorM63508g.mo62873O(annotatedMemberMo62967a);
        return valueMo63513n == null ? valueMo62873O : valueMo63513n.m61806o(valueMo62873O);
    }

    /* JADX INFO: renamed from: e */
    public List m64584e(MapperConfig mapperConfig) {
        AnnotatedMember annotatedMemberMo62967a;
        List listEmptyList = this.f70896c;
        if (listEmptyList == null) {
            AnnotationIntrospector annotationIntrospectorM63508g = mapperConfig.m63508g();
            if (annotationIntrospectorM63508g != null && (annotatedMemberMo62967a = mo62967a()) != null) {
                listEmptyList = annotationIntrospectorM63508g.mo62867I(annotatedMemberMo62967a);
            }
            if (listEmptyList == null) {
                listEmptyList = Collections.emptyList();
            }
            this.f70896c = listEmptyList;
        }
        return listEmptyList;
    }

    /* JADX INFO: renamed from: f */
    public boolean m64585f() {
        return this.f70895b.m63322g();
    }

    @Override // com.fasterxml.jackson.databind.BeanProperty
    public PropertyMetadata getMetadata() {
        return this.f70895b;
    }
}
