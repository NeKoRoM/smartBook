package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.json.C14170v8;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Member;

/* JADX INFO: loaded from: classes12.dex */
public final class AnnotatedParameter extends AnnotatedMember {

    /* JADX INFO: renamed from: d */
    protected final AnnotatedWithParams f70855d;

    /* JADX INFO: renamed from: f */
    protected final JavaType f70856f;

    /* JADX INFO: renamed from: g */
    protected final int f70857g;

    public AnnotatedParameter(AnnotatedWithParams annotatedWithParams, JavaType javaType, TypeResolutionContext typeResolutionContext, AnnotationMap annotationMap, int i3) {
        super(typeResolutionContext, annotationMap);
        this.f70855d = annotatedWithParams;
        this.f70856f = javaType;
        this.f70857g = i3;
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    /* JADX INFO: renamed from: b */
    public AnnotatedElement mo64412b() {
        return null;
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    /* JADX INFO: renamed from: d */
    public Class mo64414d() {
        return this.f70856f.m63133s();
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    /* JADX INFO: renamed from: e */
    public JavaType mo64415e() {
        return this.f70856f;
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!ClassUtil.m65489H(obj, AnnotatedParameter.class)) {
            return false;
        }
        AnnotatedParameter annotatedParameter = (AnnotatedParameter) obj;
        return annotatedParameter.f70855d.equals(this.f70855d) && annotatedParameter.f70857g == this.f70857g;
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    public String getName() {
        return "";
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    public int hashCode() {
        return this.f70855d.hashCode() + this.f70857g;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AnnotatedMember
    /* JADX INFO: renamed from: k */
    public Class mo64450k() {
        return this.f70855d.mo64450k();
    }

    @Override // com.fasterxml.jackson.databind.introspect.AnnotatedMember
    /* JADX INFO: renamed from: n */
    public Member mo64451n() {
        return this.f70855d.mo64451n();
    }

    @Override // com.fasterxml.jackson.databind.introspect.AnnotatedMember
    /* JADX INFO: renamed from: o */
    public Object mo64452o(Object obj) {
        throw new UnsupportedOperationException("Cannot call getValue() on constructor parameter of " + mo64450k().getName());
    }

    @Override // com.fasterxml.jackson.databind.introspect.AnnotatedMember
    /* JADX INFO: renamed from: p */
    public void mo64453p(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Cannot call setValue() on constructor parameter of " + mo64450k().getName());
    }

    /* JADX INFO: renamed from: r */
    public int m64499r() {
        return this.f70857g;
    }

    /* JADX INFO: renamed from: s */
    public AnnotatedWithParams m64500s() {
        return this.f70855d;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AnnotatedMember
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public AnnotatedParameter mo64454q(AnnotationMap annotationMap) {
        return annotationMap == this.f70846c ? this : this.f70855d.m64504z(this.f70857g, annotationMap);
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    public String toString() {
        return "[parameter #" + m64499r() + ", annotations: " + this.f70846c + C14170v8.i.f104248e;
    }
}
