package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.PropertyMetadata;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.Named;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public abstract class BeanPropertyDefinition implements Named {

    /* JADX INFO: renamed from: b */
    protected static final JsonInclude.Value f70891b = JsonInclude.Value.m61796c();

    /* JADX INFO: renamed from: A */
    public abstract boolean mo64549A();

    /* JADX INFO: renamed from: B */
    public abstract boolean mo64550B();

    /* JADX INFO: renamed from: C */
    public boolean mo64551C(PropertyName propertyName) {
        return mo64556b().equals(propertyName);
    }

    /* JADX INFO: renamed from: D */
    public abstract boolean mo64552D();

    /* JADX INFO: renamed from: E */
    public abstract boolean mo64553E();

    /* JADX INFO: renamed from: F */
    public boolean mo64554F() {
        return mo64553E();
    }

    /* JADX INFO: renamed from: G */
    public boolean mo64555G() {
        return false;
    }

    /* JADX INFO: renamed from: b */
    public abstract PropertyName mo64556b();

    /* JADX INFO: renamed from: e */
    public boolean mo64557e() {
        return m64569s() != null;
    }

    /* JADX INFO: renamed from: g */
    public boolean mo64558g() {
        return m64564m() != null;
    }

    public abstract PropertyMetadata getMetadata();

    @Override // com.fasterxml.jackson.databind.util.Named
    public abstract String getName();

    /* JADX INFO: renamed from: h */
    public abstract JsonInclude.Value mo64559h();

    /* JADX INFO: renamed from: i */
    public ObjectIdInfo mo64560i() {
        return null;
    }

    /* JADX INFO: renamed from: j */
    public String m64561j() {
        AnnotationIntrospector.ReferenceProperty referencePropertyMo64562k = mo64562k();
        if (referencePropertyMo64562k == null) {
            return null;
        }
        return referencePropertyMo64562k.m62935b();
    }

    /* JADX INFO: renamed from: k */
    public AnnotationIntrospector.ReferenceProperty mo64562k() {
        return null;
    }

    /* JADX INFO: renamed from: l */
    public Class[] mo64563l() {
        return null;
    }

    /* JADX INFO: renamed from: m */
    public AnnotatedMember m64564m() {
        AnnotatedMethod annotatedMethodMo64568r = mo64568r();
        return annotatedMethodMo64568r == null ? mo64567q() : annotatedMethodMo64568r;
    }

    /* JADX INFO: renamed from: n */
    public abstract AnnotatedParameter mo64565n();

    /* JADX INFO: renamed from: p */
    public Iterator mo64566p() {
        return ClassUtil.m65534n();
    }

    /* JADX INFO: renamed from: q */
    public abstract AnnotatedField mo64567q();

    /* JADX INFO: renamed from: r */
    public abstract AnnotatedMethod mo64568r();

    /* JADX INFO: renamed from: s */
    public AnnotatedMember m64569s() {
        AnnotatedParameter annotatedParameterMo64565n = mo64565n();
        if (annotatedParameterMo64565n != null) {
            return annotatedParameterMo64565n;
        }
        AnnotatedMethod annotatedMethodMo64574x = mo64574x();
        return annotatedMethodMo64574x == null ? mo64567q() : annotatedMethodMo64574x;
    }

    /* JADX INFO: renamed from: t */
    public AnnotatedMember m64570t() {
        AnnotatedMethod annotatedMethodMo64574x = mo64574x();
        return annotatedMethodMo64574x == null ? mo64567q() : annotatedMethodMo64574x;
    }

    /* JADX INFO: renamed from: u */
    public abstract AnnotatedMember mo64571u();

    /* JADX INFO: renamed from: v */
    public abstract JavaType mo64572v();

    /* JADX INFO: renamed from: w */
    public abstract Class mo64573w();

    /* JADX INFO: renamed from: x */
    public abstract AnnotatedMethod mo64574x();

    /* JADX INFO: renamed from: y */
    public abstract PropertyName mo64575y();
}
