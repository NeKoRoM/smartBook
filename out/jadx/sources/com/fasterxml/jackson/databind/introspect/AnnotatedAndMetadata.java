package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.introspect.Annotated;

/* JADX INFO: loaded from: classes12.dex */
public class AnnotatedAndMetadata<A extends Annotated, M> {

    /* JADX INFO: renamed from: a */
    public final Annotated f70801a;

    /* JADX INFO: renamed from: b */
    public final Object f70802b;

    public AnnotatedAndMetadata(Annotated annotated, Object obj) {
        this.f70801a = annotated;
        this.f70802b = obj;
    }

    /* JADX INFO: renamed from: a */
    public static AnnotatedAndMetadata m64418a(Annotated annotated, Object obj) {
        return new AnnotatedAndMetadata(annotated, obj);
    }
}
