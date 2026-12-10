package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.PropertyMetadata;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.introspect.AnnotatedField;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import com.fasterxml.jackson.databind.introspect.AnnotatedParameter;
import com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition;
import com.fasterxml.jackson.databind.type.TypeFactory;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes9.dex */
public class SimpleBeanPropertyDefinition extends BeanPropertyDefinition {

    /* JADX INFO: renamed from: c */
    protected final AnnotationIntrospector f71570c;

    /* JADX INFO: renamed from: d */
    protected final AnnotatedMember f71571d;

    /* JADX INFO: renamed from: f */
    protected final PropertyMetadata f71572f;

    /* JADX INFO: renamed from: g */
    protected final PropertyName f71573g;

    /* JADX INFO: renamed from: h */
    protected final JsonInclude.Value f71574h;

    protected SimpleBeanPropertyDefinition(AnnotationIntrospector annotationIntrospector, AnnotatedMember annotatedMember, PropertyName propertyName, PropertyMetadata propertyMetadata, JsonInclude.Value value) {
        this.f71570c = annotationIntrospector;
        this.f71571d = annotatedMember;
        this.f71573g = propertyName;
        this.f71572f = propertyMetadata == null ? PropertyMetadata.f70160k : propertyMetadata;
        this.f71574h = value;
    }

    /* JADX INFO: renamed from: H */
    public static SimpleBeanPropertyDefinition m65629H(MapperConfig mapperConfig, AnnotatedMember annotatedMember, PropertyName propertyName) {
        return m65631L(mapperConfig, annotatedMember, propertyName, null, BeanPropertyDefinition.f70891b);
    }

    /* JADX INFO: renamed from: I */
    public static SimpleBeanPropertyDefinition m65630I(MapperConfig mapperConfig, AnnotatedMember annotatedMember, PropertyName propertyName, PropertyMetadata propertyMetadata, JsonInclude.Include include) {
        return new SimpleBeanPropertyDefinition(mapperConfig.m63508g(), annotatedMember, propertyName, propertyMetadata, (include == null || include == JsonInclude.Include.USE_DEFAULTS) ? BeanPropertyDefinition.f70891b : JsonInclude.Value.m61794a(include, null));
    }

    /* JADX INFO: renamed from: L */
    public static SimpleBeanPropertyDefinition m65631L(MapperConfig mapperConfig, AnnotatedMember annotatedMember, PropertyName propertyName, PropertyMetadata propertyMetadata, JsonInclude.Value value) {
        return new SimpleBeanPropertyDefinition(mapperConfig.m63508g(), annotatedMember, propertyName, propertyMetadata, value);
    }

    @Override // com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition
    /* JADX INFO: renamed from: A */
    public boolean mo64549A() {
        return this.f71571d instanceof AnnotatedParameter;
    }

    @Override // com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition
    /* JADX INFO: renamed from: B */
    public boolean mo64550B() {
        return this.f71571d instanceof AnnotatedField;
    }

    @Override // com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition
    /* JADX INFO: renamed from: C */
    public boolean mo64551C(PropertyName propertyName) {
        return this.f71573g.equals(propertyName);
    }

    @Override // com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition
    /* JADX INFO: renamed from: D */
    public boolean mo64552D() {
        return mo64574x() != null;
    }

    @Override // com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition
    /* JADX INFO: renamed from: E */
    public boolean mo64553E() {
        return false;
    }

    @Override // com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition
    /* JADX INFO: renamed from: F */
    public boolean mo64554F() {
        return false;
    }

    @Override // com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition
    /* JADX INFO: renamed from: b */
    public PropertyName mo64556b() {
        return this.f71573g;
    }

    @Override // com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition
    public PropertyMetadata getMetadata() {
        return this.f71572f;
    }

    @Override // com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition, com.fasterxml.jackson.databind.util.Named
    public String getName() {
        return this.f71573g.m63331c();
    }

    @Override // com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition
    /* JADX INFO: renamed from: h */
    public JsonInclude.Value mo64559h() {
        return this.f71574h;
    }

    @Override // com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition
    /* JADX INFO: renamed from: n */
    public AnnotatedParameter mo64565n() {
        AnnotatedMember annotatedMember = this.f71571d;
        if (annotatedMember instanceof AnnotatedParameter) {
            return (AnnotatedParameter) annotatedMember;
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition
    /* JADX INFO: renamed from: p */
    public Iterator mo64566p() {
        AnnotatedParameter annotatedParameterMo64565n = mo64565n();
        return annotatedParameterMo64565n == null ? ClassUtil.m65534n() : Collections.singleton(annotatedParameterMo64565n).iterator();
    }

    @Override // com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition
    /* JADX INFO: renamed from: q */
    public AnnotatedField mo64567q() {
        AnnotatedMember annotatedMember = this.f71571d;
        if (annotatedMember instanceof AnnotatedField) {
            return (AnnotatedField) annotatedMember;
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition
    /* JADX INFO: renamed from: r */
    public AnnotatedMethod mo64568r() {
        AnnotatedMember annotatedMember = this.f71571d;
        if ((annotatedMember instanceof AnnotatedMethod) && ((AnnotatedMethod) annotatedMember).mo64458w() == 0) {
            return (AnnotatedMethod) this.f71571d;
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition
    /* JADX INFO: renamed from: u */
    public AnnotatedMember mo64571u() {
        return this.f71571d;
    }

    @Override // com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition
    /* JADX INFO: renamed from: v */
    public JavaType mo64572v() {
        AnnotatedMember annotatedMember = this.f71571d;
        return annotatedMember == null ? TypeFactory.m65410R() : annotatedMember.mo64415e();
    }

    @Override // com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition
    /* JADX INFO: renamed from: w */
    public Class mo64573w() {
        AnnotatedMember annotatedMember = this.f71571d;
        return annotatedMember == null ? Object.class : annotatedMember.mo64414d();
    }

    @Override // com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition
    /* JADX INFO: renamed from: x */
    public AnnotatedMethod mo64574x() {
        AnnotatedMember annotatedMember = this.f71571d;
        if ((annotatedMember instanceof AnnotatedMethod) && ((AnnotatedMethod) annotatedMember).mo64458w() == 1) {
            return (AnnotatedMethod) this.f71571d;
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition
    /* JADX INFO: renamed from: y */
    public PropertyName mo64575y() {
        AnnotatedMember annotatedMember;
        AnnotationIntrospector annotationIntrospector = this.f71570c;
        if (annotationIntrospector == null || (annotatedMember = this.f71571d) == null) {
            return null;
        }
        return annotationIntrospector.mo62902j0(annotatedMember);
    }
}
