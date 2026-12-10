package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.annotation.JacksonInject;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.introspect.AnnotatedParameter;
import com.fasterxml.jackson.databind.introspect.AnnotatedWithParams;
import com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition;

/* JADX INFO: loaded from: classes2.dex */
public final class CreatorCandidate {

    /* JADX INFO: renamed from: a */
    protected final AnnotationIntrospector f70497a;

    /* JADX INFO: renamed from: b */
    protected final AnnotatedWithParams f70498b;

    /* JADX INFO: renamed from: c */
    protected final int f70499c;

    /* JADX INFO: renamed from: d */
    protected final Param[] f70500d;

    public static final class Param {

        /* JADX INFO: renamed from: a */
        public final AnnotatedParameter f70501a;

        /* JADX INFO: renamed from: b */
        public final BeanPropertyDefinition f70502b;

        /* JADX INFO: renamed from: c */
        public final JacksonInject.Value f70503c;

        public Param(AnnotatedParameter annotatedParameter, BeanPropertyDefinition beanPropertyDefinition, JacksonInject.Value value) {
            this.f70501a = annotatedParameter;
            this.f70502b = beanPropertyDefinition;
            this.f70503c = value;
        }
    }

    protected CreatorCandidate(AnnotationIntrospector annotationIntrospector, AnnotatedWithParams annotatedWithParams, Param[] paramArr, int i3) {
        this.f70497a = annotationIntrospector;
        this.f70498b = annotatedWithParams;
        this.f70500d = paramArr;
        this.f70499c = i3;
    }

    /* JADX INFO: renamed from: a */
    public static CreatorCandidate m63925a(AnnotationIntrospector annotationIntrospector, AnnotatedWithParams annotatedWithParams, BeanPropertyDefinition[] beanPropertyDefinitionArr) {
        int iMo64458w = annotatedWithParams.mo64458w();
        Param[] paramArr = new Param[iMo64458w];
        for (int i3 = 0; i3 < iMo64458w; i3++) {
            AnnotatedParameter annotatedParameterM64502u = annotatedWithParams.m64502u(i3);
            paramArr[i3] = new Param(annotatedParameterM64502u, beanPropertyDefinitionArr == null ? null : beanPropertyDefinitionArr[i3], annotationIntrospector.mo62922u(annotatedParameterM64502u));
        }
        return new CreatorCandidate(annotationIntrospector, annotatedWithParams, paramArr, iMo64458w);
    }

    /* JADX INFO: renamed from: b */
    public AnnotatedWithParams m63926b() {
        return this.f70498b;
    }

    /* JADX INFO: renamed from: c */
    public PropertyName m63927c(int i3) {
        BeanPropertyDefinition beanPropertyDefinition = this.f70500d[i3].f70502b;
        if (beanPropertyDefinition == null || !beanPropertyDefinition.mo64554F()) {
            return null;
        }
        return beanPropertyDefinition.mo64556b();
    }

    /* JADX INFO: renamed from: d */
    public PropertyName m63928d(int i3) {
        String strMo62920t = this.f70497a.mo62920t(this.f70500d[i3].f70501a);
        if (strMo62920t == null || strMo62920t.isEmpty()) {
            return null;
        }
        return PropertyName.m63329a(strMo62920t);
    }

    /* JADX INFO: renamed from: e */
    public int m63929e() {
        int i3 = -1;
        for (int i4 = 0; i4 < this.f70499c; i4++) {
            if (this.f70500d[i4].f70503c == null) {
                if (i3 >= 0) {
                    return -1;
                }
                i3 = i4;
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: f */
    public JacksonInject.Value m63930f(int i3) {
        return this.f70500d[i3].f70503c;
    }

    /* JADX INFO: renamed from: g */
    public int m63931g() {
        return this.f70499c;
    }

    /* JADX INFO: renamed from: h */
    public PropertyName m63932h(int i3) {
        BeanPropertyDefinition beanPropertyDefinition = this.f70500d[i3].f70502b;
        if (beanPropertyDefinition != null) {
            return beanPropertyDefinition.mo64556b();
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public AnnotatedParameter m63933i(int i3) {
        return this.f70500d[i3].f70501a;
    }

    /* JADX INFO: renamed from: j */
    public BeanPropertyDefinition m63934j(int i3) {
        return this.f70500d[i3].f70502b;
    }

    public String toString() {
        return this.f70498b.toString();
    }
}
