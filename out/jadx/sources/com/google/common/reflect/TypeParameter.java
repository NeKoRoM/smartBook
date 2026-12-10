package com.google.common.reflect;

import java.lang.reflect.TypeVariable;

/* JADX INFO: loaded from: classes13.dex */
@ElementTypesAreNonnullByDefault
public abstract class TypeParameter<T> extends TypeCapture<T> {

    /* JADX INFO: renamed from: b */
    final TypeVariable f88171b;

    public final boolean equals(Object obj) {
        if (obj instanceof TypeParameter) {
            return this.f88171b.equals(((TypeParameter) obj).f88171b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f88171b.hashCode();
    }

    public String toString() {
        return this.f88171b.toString();
    }
}
