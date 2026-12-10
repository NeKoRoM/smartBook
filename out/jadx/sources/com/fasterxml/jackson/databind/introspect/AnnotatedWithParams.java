package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.JavaType;

/* JADX INFO: loaded from: classes12.dex */
public abstract class AnnotatedWithParams extends AnnotatedMember {

    /* JADX INFO: renamed from: d */
    protected final AnnotationMap[] f70858d;

    protected AnnotatedWithParams(TypeResolutionContext typeResolutionContext, AnnotationMap annotationMap, AnnotationMap[] annotationMapArr) {
        super(typeResolutionContext, annotationMap);
        this.f70858d = annotationMapArr;
    }

    /* JADX INFO: renamed from: r */
    public abstract Object mo64455r();

    /* JADX INFO: renamed from: s */
    public abstract Object mo64456s(Object[] objArr);

    /* JADX INFO: renamed from: t */
    public abstract Object mo64457t(Object obj);

    /* JADX INFO: renamed from: u */
    public final AnnotatedParameter m64502u(int i3) {
        return new AnnotatedParameter(this, mo64459x(i3), this.f70845b, m64503v(i3), i3);
    }

    /* JADX INFO: renamed from: v */
    public final AnnotationMap m64503v(int i3) {
        AnnotationMap[] annotationMapArr = this.f70858d;
        if (annotationMapArr == null || i3 < 0 || i3 >= annotationMapArr.length) {
            return null;
        }
        return annotationMapArr[i3];
    }

    /* JADX INFO: renamed from: w */
    public abstract int mo64458w();

    /* JADX INFO: renamed from: x */
    public abstract JavaType mo64459x(int i3);

    /* JADX INFO: renamed from: y */
    public abstract Class mo64460y(int i3);

    /* JADX INFO: renamed from: z */
    protected AnnotatedParameter m64504z(int i3, AnnotationMap annotationMap) {
        this.f70858d[i3] = annotationMap;
        return m64502u(i3);
    }
}
