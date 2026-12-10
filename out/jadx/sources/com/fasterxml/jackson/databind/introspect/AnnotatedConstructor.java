package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes11.dex */
public final class AnnotatedConstructor extends AnnotatedWithParams {

    /* JADX INFO: renamed from: f */
    protected final Constructor f70834f;

    /* JADX INFO: loaded from: classes12.dex */
    private static final class Serialization implements Serializable {
    }

    public AnnotatedConstructor(TypeResolutionContext typeResolutionContext, Constructor constructor, AnnotationMap annotationMap, AnnotationMap[] annotationMapArr) {
        super(typeResolutionContext, annotationMap, annotationMapArr);
        if (constructor == null) {
            throw new IllegalArgumentException("Null constructor not allowed");
        }
        this.f70834f = constructor;
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public Constructor mo64412b() {
        return this.f70834f;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AnnotatedMember
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public AnnotatedConstructor mo64454q(AnnotationMap annotationMap) {
        return new AnnotatedConstructor(this.f70845b, this.f70834f, annotationMap, this.f70858d);
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    /* JADX INFO: renamed from: d */
    public Class mo64414d() {
        return this.f70834f.getDeclaringClass();
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    /* JADX INFO: renamed from: e */
    public JavaType mo64415e() {
        return this.f70845b.mo64422a(mo64414d());
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!ClassUtil.m65489H(obj, AnnotatedConstructor.class)) {
            return false;
        }
        Constructor constructor = ((AnnotatedConstructor) obj).f70834f;
        if (constructor == null) {
            return this.f70834f == null;
        }
        return constructor.equals(this.f70834f);
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    public String getName() {
        return this.f70834f.getName();
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    public int hashCode() {
        return this.f70834f.getName().hashCode();
    }

    @Override // com.fasterxml.jackson.databind.introspect.AnnotatedMember
    /* JADX INFO: renamed from: k */
    public Class mo64450k() {
        return this.f70834f.getDeclaringClass();
    }

    @Override // com.fasterxml.jackson.databind.introspect.AnnotatedMember
    /* JADX INFO: renamed from: n */
    public Member mo64451n() {
        return this.f70834f;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AnnotatedMember
    /* JADX INFO: renamed from: o */
    public Object mo64452o(Object obj) {
        throw new UnsupportedOperationException("Cannot call getValue() on constructor of " + mo64450k().getName());
    }

    @Override // com.fasterxml.jackson.databind.introspect.AnnotatedMember
    /* JADX INFO: renamed from: p */
    public void mo64453p(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Cannot call setValue() on constructor of " + mo64450k().getName());
    }

    @Override // com.fasterxml.jackson.databind.introspect.AnnotatedWithParams
    /* JADX INFO: renamed from: r */
    public final Object mo64455r() {
        return this.f70834f.newInstance(null);
    }

    @Override // com.fasterxml.jackson.databind.introspect.AnnotatedWithParams
    /* JADX INFO: renamed from: s */
    public final Object mo64456s(Object[] objArr) {
        return this.f70834f.newInstance(objArr);
    }

    @Override // com.fasterxml.jackson.databind.introspect.AnnotatedWithParams
    /* JADX INFO: renamed from: t */
    public final Object mo64457t(Object obj) {
        return this.f70834f.newInstance(obj);
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    public String toString() {
        int length = this.f70834f.getParameterTypes().length;
        return String.format("[constructor for %s (%d arg%s), annotations: %s", ClassUtil.m65505X(this.f70834f.getDeclaringClass()), Integer.valueOf(length), length == 1 ? "" : "s", this.f70846c);
    }

    @Override // com.fasterxml.jackson.databind.introspect.AnnotatedWithParams
    /* JADX INFO: renamed from: w */
    public int mo64458w() {
        return this.f70834f.getParameterTypes().length;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AnnotatedWithParams
    /* JADX INFO: renamed from: x */
    public JavaType mo64459x(int i3) {
        Type[] genericParameterTypes = this.f70834f.getGenericParameterTypes();
        if (i3 >= genericParameterTypes.length) {
            return null;
        }
        return this.f70845b.mo64422a(genericParameterTypes[i3]);
    }

    @Override // com.fasterxml.jackson.databind.introspect.AnnotatedWithParams
    /* JADX INFO: renamed from: y */
    public Class mo64460y(int i3) {
        Class<?>[] parameterTypes = this.f70834f.getParameterTypes();
        if (i3 >= parameterTypes.length) {
            return null;
        }
        return parameterTypes[i3];
    }
}
