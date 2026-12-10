package com.google.common.base;

import com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes14.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class Absent<T> extends Optional<T> {

    /* JADX INFO: renamed from: b */
    static final Absent f85913b = new Absent();

    private Absent() {
    }

    /* JADX INFO: renamed from: g */
    static Optional m79156g() {
        return f85913b;
    }

    @Override // com.google.common.base.Optional
    /* JADX INFO: renamed from: b */
    public Object mo79157b() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    @Override // com.google.common.base.Optional
    /* JADX INFO: renamed from: c */
    public boolean mo79158c() {
        return false;
    }

    @Override // com.google.common.base.Optional
    /* JADX INFO: renamed from: e */
    public Object mo79159e(Object obj) {
        return Preconditions.m79304r(obj, "use Optional.orNull() instead of Optional.or(null)");
    }

    public boolean equals(Object obj) {
        return obj == this;
    }

    @Override // com.google.common.base.Optional
    /* JADX INFO: renamed from: f */
    public Object mo79160f() {
        return null;
    }

    public int hashCode() {
        return 2040732332;
    }

    public String toString() {
        return "Optional.absent()";
    }
}
