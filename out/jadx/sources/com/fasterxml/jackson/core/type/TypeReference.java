package com.fasterxml.jackson.core.type;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes9.dex */
public abstract class TypeReference<T> implements Comparable<TypeReference<T>> {

    /* JADX INFO: renamed from: b */
    protected final Type f69901b;

    protected TypeReference() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass instanceof Class) {
            throw new IllegalArgumentException("Internal error: TypeReference constructed without actual type information");
        }
        this.f69901b = ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0];
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(TypeReference typeReference) {
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public Type m62775b() {
        return this.f69901b;
    }
}
