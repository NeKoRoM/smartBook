package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.json.C14170v8;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes9.dex */
public final class AnnotatedMethod extends AnnotatedWithParams implements Serializable {

    /* JADX INFO: renamed from: f */
    protected final transient Method f70847f;

    /* JADX INFO: renamed from: g */
    protected Class[] f70848g;

    /* JADX INFO: loaded from: classes8.dex */
    private static final class Serialization implements Serializable {
    }

    public AnnotatedMethod(TypeResolutionContext typeResolutionContext, Method method, AnnotationMap annotationMap, AnnotationMap[] annotationMapArr) {
        super(typeResolutionContext, annotationMap, annotationMapArr);
        if (method == null) {
            throw new IllegalArgumentException("Cannot construct AnnotatedMethod with null Method");
        }
        this.f70847f = method;
    }

    /* JADX INFO: renamed from: A */
    public final Object m64486A(Object obj, Object... objArr) {
        return this.f70847f.invoke(obj, objArr);
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public Method mo64412b() {
        return this.f70847f;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AnnotatedMember
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public Method mo64451n() {
        return this.f70847f;
    }

    /* JADX INFO: renamed from: D */
    public Class[] m64489D() {
        if (this.f70848g == null) {
            this.f70848g = this.f70847f.getParameterTypes();
        }
        return this.f70848g;
    }

    /* JADX INFO: renamed from: E */
    public Class m64490E() {
        return this.f70847f.getReturnType();
    }

    @Override // com.fasterxml.jackson.databind.introspect.AnnotatedMember
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public AnnotatedMethod mo64454q(AnnotationMap annotationMap) {
        return new AnnotatedMethod(this.f70845b, this.f70847f, annotationMap, this.f70858d);
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    /* JADX INFO: renamed from: d */
    public Class mo64414d() {
        return this.f70847f.getReturnType();
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    /* JADX INFO: renamed from: e */
    public JavaType mo64415e() {
        return this.f70845b.mo64422a(this.f70847f.getGenericReturnType());
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!ClassUtil.m65489H(obj, AnnotatedMethod.class)) {
            return false;
        }
        Method method = ((AnnotatedMethod) obj).f70847f;
        if (method == null) {
            return this.f70847f == null;
        }
        return method.equals(this.f70847f);
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    public String getName() {
        return this.f70847f.getName();
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    public int hashCode() {
        return this.f70847f.getName().hashCode();
    }

    @Override // com.fasterxml.jackson.databind.introspect.AnnotatedMember
    /* JADX INFO: renamed from: k */
    public Class mo64450k() {
        return this.f70847f.getDeclaringClass();
    }

    @Override // com.fasterxml.jackson.databind.introspect.AnnotatedMember
    /* JADX INFO: renamed from: m */
    public String mo64485m() {
        String strMo64485m = super.mo64485m();
        int iMo64458w = mo64458w();
        if (iMo64458w == 0) {
            return strMo64485m + "()";
        }
        if (iMo64458w != 1) {
            return String.format("%s(%d params)", super.mo64485m(), Integer.valueOf(mo64458w()));
        }
        return strMo64485m + "(" + mo64460y(0).getName() + ")";
    }

    @Override // com.fasterxml.jackson.databind.introspect.AnnotatedMember
    /* JADX INFO: renamed from: o */
    public Object mo64452o(Object obj) {
        try {
            return this.f70847f.invoke(obj, null);
        } catch (IllegalAccessException | InvocationTargetException e3) {
            throw new IllegalArgumentException("Failed to getValue() with method " + mo64485m() + ": " + ClassUtil.m65536o(e3), e3);
        }
    }

    @Override // com.fasterxml.jackson.databind.introspect.AnnotatedMember
    /* JADX INFO: renamed from: p */
    public void mo64453p(Object obj, Object obj2) {
        try {
            this.f70847f.invoke(obj, obj2);
        } catch (IllegalAccessException | InvocationTargetException e3) {
            throw new IllegalArgumentException("Failed to setValue() with method " + mo64485m() + ": " + ClassUtil.m65536o(e3), e3);
        }
    }

    @Override // com.fasterxml.jackson.databind.introspect.AnnotatedWithParams
    /* JADX INFO: renamed from: r */
    public final Object mo64455r() {
        return this.f70847f.invoke(null, null);
    }

    @Override // com.fasterxml.jackson.databind.introspect.AnnotatedWithParams
    /* JADX INFO: renamed from: s */
    public final Object mo64456s(Object[] objArr) {
        return this.f70847f.invoke(null, objArr);
    }

    @Override // com.fasterxml.jackson.databind.introspect.AnnotatedWithParams
    /* JADX INFO: renamed from: t */
    public final Object mo64457t(Object obj) {
        return this.f70847f.invoke(null, obj);
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    public String toString() {
        return "[method " + mo64485m() + C14170v8.i.f104248e;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AnnotatedWithParams
    /* JADX INFO: renamed from: w */
    public int mo64458w() {
        return m64489D().length;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AnnotatedWithParams
    /* JADX INFO: renamed from: x */
    public JavaType mo64459x(int i3) {
        Type[] genericParameterTypes = this.f70847f.getGenericParameterTypes();
        if (i3 >= genericParameterTypes.length) {
            return null;
        }
        return this.f70845b.mo64422a(genericParameterTypes[i3]);
    }

    @Override // com.fasterxml.jackson.databind.introspect.AnnotatedWithParams
    /* JADX INFO: renamed from: y */
    public Class mo64460y(int i3) {
        Class[] clsArrM64489D = m64489D();
        if (i3 >= clsArrM64489D.length) {
            return null;
        }
        return clsArrM64489D[i3];
    }
}
