package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.Member;

/* JADX INFO: loaded from: classes10.dex */
public abstract class AnnotatedMember extends Annotated implements Serializable {

    /* JADX INFO: renamed from: b */
    protected final transient TypeResolutionContext f70845b;

    /* JADX INFO: renamed from: c */
    protected final transient AnnotationMap f70846c;

    protected AnnotatedMember(TypeResolutionContext typeResolutionContext, AnnotationMap annotationMap) {
        this.f70845b = typeResolutionContext;
        this.f70846c = annotationMap;
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    /* JADX INFO: renamed from: c */
    public final Annotation mo64413c(Class cls) {
        AnnotationMap annotationMap = this.f70846c;
        if (annotationMap == null) {
            return null;
        }
        return annotationMap.mo64511a(cls);
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    /* JADX INFO: renamed from: f */
    public final boolean mo64416f(Class cls) {
        AnnotationMap annotationMap = this.f70846c;
        if (annotationMap == null) {
            return false;
        }
        return annotationMap.mo64513c(cls);
    }

    @Override // com.fasterxml.jackson.databind.introspect.Annotated
    /* JADX INFO: renamed from: g */
    public boolean mo64417g(Class[] clsArr) {
        AnnotationMap annotationMap = this.f70846c;
        if (annotationMap == null) {
            return false;
        }
        return annotationMap.mo64512b(clsArr);
    }

    /* JADX INFO: renamed from: i */
    public final void m64483i(boolean z2) {
        Member memberMo64451n = mo64451n();
        if (memberMo64451n != null) {
            ClassUtil.m65520g(memberMo64451n, z2);
        }
    }

    /* JADX INFO: renamed from: j */
    public AnnotationMap m64484j() {
        return this.f70846c;
    }

    /* JADX INFO: renamed from: k */
    public abstract Class mo64450k();

    /* JADX INFO: renamed from: m */
    public String mo64485m() {
        return mo64450k().getName() + "#" + getName();
    }

    /* JADX INFO: renamed from: n */
    public abstract Member mo64451n();

    /* JADX INFO: renamed from: o */
    public abstract Object mo64452o(Object obj);

    /* JADX INFO: renamed from: p */
    public abstract void mo64453p(Object obj, Object obj2);

    /* JADX INFO: renamed from: q */
    public abstract Annotated mo64454q(AnnotationMap annotationMap);
}
