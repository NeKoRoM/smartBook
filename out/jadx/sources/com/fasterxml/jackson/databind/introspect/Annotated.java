package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.JavaType;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Annotated {
    protected Annotated() {
    }

    /* JADX INFO: renamed from: b */
    public abstract AnnotatedElement mo64412b();

    /* JADX INFO: renamed from: c */
    public abstract Annotation mo64413c(Class cls);

    /* JADX INFO: renamed from: d */
    public abstract Class mo64414d();

    /* JADX INFO: renamed from: e */
    public abstract JavaType mo64415e();

    public abstract boolean equals(Object obj);

    /* JADX INFO: renamed from: f */
    public abstract boolean mo64416f(Class cls);

    /* JADX INFO: renamed from: g */
    public abstract boolean mo64417g(Class[] clsArr);

    public abstract String getName();

    public abstract int hashCode();

    public abstract String toString();
}
