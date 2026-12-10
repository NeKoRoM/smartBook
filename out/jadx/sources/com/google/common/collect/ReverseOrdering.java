package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class ReverseOrdering<T> extends Ordering<T> implements Serializable {

    /* JADX INFO: renamed from: b */
    final Ordering f87233b;

    ReverseOrdering(Ordering ordering) {
        this.f87233b = (Ordering) Preconditions.m79303q(ordering);
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return this.f87233b.compare(obj2, obj);
    }

    @Override // com.google.common.collect.Ordering
    /* JADX INFO: renamed from: d */
    public Object mo80905d(Object obj, Object obj2) {
        return this.f87233b.mo80906e(obj, obj2);
    }

    @Override // com.google.common.collect.Ordering
    /* JADX INFO: renamed from: e */
    public Object mo80906e(Object obj, Object obj2) {
        return this.f87233b.mo80905d(obj, obj2);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ReverseOrdering) {
            return this.f87233b.equals(((ReverseOrdering) obj).f87233b);
        }
        return false;
    }

    public int hashCode() {
        return -this.f87233b.hashCode();
    }

    @Override // com.google.common.collect.Ordering
    /* JADX INFO: renamed from: m */
    public Ordering mo79730m() {
        return this.f87233b;
    }

    public String toString() {
        String strValueOf = String.valueOf(this.f87233b);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 10);
        sb.append(strValueOf);
        sb.append(".reverse()");
        return sb.toString();
    }
}
