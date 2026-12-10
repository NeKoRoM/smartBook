package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.databind.util.ClassUtil;

/* JADX INFO: loaded from: classes3.dex */
public class UnresolvedId {

    /* JADX INFO: renamed from: a */
    private final Object f70477a;

    /* JADX INFO: renamed from: b */
    private final JsonLocation f70478b;

    /* JADX INFO: renamed from: c */
    private final Class f70479c;

    public UnresolvedId(Object obj, Class cls, JsonLocation jsonLocation) {
        this.f70477a = obj;
        this.f70479c = cls;
        this.f70478b = jsonLocation;
    }

    public String toString() {
        return String.format("Object id [%s] (for %s) at %s", this.f70477a, ClassUtil.m65505X(this.f70479c), this.f70478b);
    }
}
