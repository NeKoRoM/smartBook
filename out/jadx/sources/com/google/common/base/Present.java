package com.google.common.base;

import com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes7.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class Present<T> extends Optional<T> {

    /* JADX INFO: renamed from: b */
    private final Object f86053b;

    Present(Object obj) {
        this.f86053b = obj;
    }

    @Override // com.google.common.base.Optional
    /* JADX INFO: renamed from: b */
    public Object mo79157b() {
        return this.f86053b;
    }

    @Override // com.google.common.base.Optional
    /* JADX INFO: renamed from: c */
    public boolean mo79158c() {
        return true;
    }

    @Override // com.google.common.base.Optional
    /* JADX INFO: renamed from: e */
    public Object mo79159e(Object obj) {
        Preconditions.m79304r(obj, "use Optional.orNull() instead of Optional.or(null)");
        return this.f86053b;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Present) {
            return this.f86053b.equals(((Present) obj).f86053b);
        }
        return false;
    }

    @Override // com.google.common.base.Optional
    /* JADX INFO: renamed from: f */
    public Object mo79160f() {
        return this.f86053b;
    }

    public int hashCode() {
        return this.f86053b.hashCode() + 1502476572;
    }

    public String toString() {
        String strValueOf = String.valueOf(this.f86053b);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 13);
        sb.append("Optional.of(");
        sb.append(strValueOf);
        sb.append(")");
        return sb.toString();
    }
}
