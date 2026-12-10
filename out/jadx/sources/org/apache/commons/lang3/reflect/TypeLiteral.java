package org.apache.commons.lang3.reflect;

import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class TypeLiteral<T> implements Typed<T> {

    /* JADX INFO: renamed from: c */
    private static final TypeVariable f185698c = TypeLiteral.class.getTypeParameters()[0];

    /* JADX INFO: renamed from: a */
    public final Type f185699a;

    /* JADX INFO: renamed from: b */
    private final String f185700b;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof TypeLiteral) {
            return TypeUtils.m163398j(this.f185699a, ((TypeLiteral) obj).f185699a);
        }
        return false;
    }

    public int hashCode() {
        return this.f185699a.hashCode() | 592;
    }

    public String toString() {
        return this.f185700b;
    }
}
