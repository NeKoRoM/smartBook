package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.json.C14170v8;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: classes14.dex */
public final class AnnotatedField extends AnnotatedMember implements Serializable {

    /* JADX INFO: renamed from: d */
    protected final transient Field f70838d;

    private static final class Serialization implements Serializable {
    }

    public AnnotatedField(TypeResolutionContext typeResolutionContext, Field field, AnnotationMap annotationMap) {
        super(typeResolutionContext, annotationMap);
        this.f70838d = field;
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    /* JADX INFO: renamed from: d */
    public Class mo64414d() {
        return this.f70838d.getType();
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    /* JADX INFO: renamed from: e */
    public JavaType mo64415e() {
        return this.f70845b.mo64422a(this.f70838d.getGenericType());
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!ClassUtil.m65489H(obj, AnnotatedField.class)) {
            return false;
        }
        Field field = ((AnnotatedField) obj).f70838d;
        if (field == null) {
            return this.f70838d == null;
        }
        return field.equals(this.f70838d);
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    public String getName() {
        return this.f70838d.getName();
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    public int hashCode() {
        return this.f70838d.getName().hashCode();
    }

    @Override // com.fasterxml.jackson.databind.introspect.AnnotatedMember
    /* JADX INFO: renamed from: k */
    public Class mo64450k() {
        return this.f70838d.getDeclaringClass();
    }

    @Override // com.fasterxml.jackson.databind.introspect.AnnotatedMember
    /* JADX INFO: renamed from: n */
    public Member mo64451n() {
        return this.f70838d;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AnnotatedMember
    /* JADX INFO: renamed from: o */
    public Object mo64452o(Object obj) {
        try {
            return this.f70838d.get(obj);
        } catch (IllegalAccessException e3) {
            throw new IllegalArgumentException("Failed to getValue() for field " + mo64485m() + ": " + e3.getMessage(), e3);
        }
    }

    @Override // com.fasterxml.jackson.databind.introspect.AnnotatedMember
    /* JADX INFO: renamed from: p */
    public void mo64453p(Object obj, Object obj2) {
        try {
            this.f70838d.set(obj, obj2);
        } catch (IllegalAccessException e3) {
            throw new IllegalArgumentException("Failed to setValue() for field " + mo64485m() + ": " + e3.getMessage(), e3);
        }
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Field mo64412b() {
        return this.f70838d;
    }

    /* JADX INFO: renamed from: s */
    public int m64474s() {
        return this.f70838d.getModifiers();
    }

    /* JADX INFO: renamed from: t */
    public boolean m64475t() {
        return Modifier.isTransient(m64474s());
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    public String toString() {
        return "[field " + mo64485m() + C14170v8.i.f104248e;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AnnotatedMember
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public AnnotatedField mo64454q(AnnotationMap annotationMap) {
        return new AnnotatedField(this.f70845b, this.f70838d, annotationMap);
    }
}
