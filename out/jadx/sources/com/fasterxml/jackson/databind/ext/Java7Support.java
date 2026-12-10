package com.fasterxml.jackson.databind.ext;

import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.introspect.Annotated;
import com.fasterxml.jackson.databind.introspect.AnnotatedParameter;
import com.fasterxml.jackson.databind.util.ClassUtil;

/* JADX INFO: loaded from: classes4.dex */
public abstract class Java7Support {

    /* JADX INFO: renamed from: a */
    private static final Java7Support f70793a;

    static {
        Java7Support java7Support;
        try {
            java7Support = (Java7Support) ClassUtil.m65530l(Java7SupportImpl.class, false);
        } catch (Throwable unused) {
            java7Support = null;
        }
        f70793a = java7Support;
    }

    /* JADX INFO: renamed from: d */
    public static Java7Support m64388d() {
        return f70793a;
    }

    /* JADX INFO: renamed from: a */
    public abstract PropertyName mo64389a(AnnotatedParameter annotatedParameter);

    /* JADX INFO: renamed from: b */
    public abstract Boolean mo64390b(Annotated annotated);

    /* JADX INFO: renamed from: c */
    public abstract Boolean mo64391c(Annotated annotated);
}
