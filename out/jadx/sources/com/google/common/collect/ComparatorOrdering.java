package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes14.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class ComparatorOrdering<T> extends Ordering<T> implements Serializable {

    /* JADX INFO: renamed from: b */
    final Comparator f86529b;

    ComparatorOrdering(Comparator comparator) {
        this.f86529b = (Comparator) Preconditions.m79303q(comparator);
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return this.f86529b.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ComparatorOrdering) {
            return this.f86529b.equals(((ComparatorOrdering) obj).f86529b);
        }
        return false;
    }

    public int hashCode() {
        return this.f86529b.hashCode();
    }

    public String toString() {
        return this.f86529b.toString();
    }
}
