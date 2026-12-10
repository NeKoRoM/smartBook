package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;

/* JADX INFO: loaded from: classes13.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class NullsLastOrdering<T> extends Ordering<T> implements Serializable {

    /* JADX INFO: renamed from: b */
    final Ordering f87153b;

    NullsLastOrdering(Ordering ordering) {
        this.f87153b = ordering;
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        if (obj == obj2) {
            return 0;
        }
        if (obj == null) {
            return 1;
        }
        if (obj2 == null) {
            return -1;
        }
        return this.f87153b.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof NullsLastOrdering) {
            return this.f87153b.equals(((NullsLastOrdering) obj).f87153b);
        }
        return false;
    }

    @Override // com.google.common.collect.Ordering
    /* JADX INFO: renamed from: g */
    public Ordering mo80851g() {
        return this.f87153b.mo80851g();
    }

    public int hashCode() {
        return this.f87153b.hashCode() ^ (-921210296);
    }

    @Override // com.google.common.collect.Ordering
    /* JADX INFO: renamed from: i */
    public Ordering mo80852i() {
        return this;
    }

    @Override // com.google.common.collect.Ordering
    /* JADX INFO: renamed from: m */
    public Ordering mo79730m() {
        return this.f87153b.mo79730m().mo80851g();
    }

    public String toString() {
        String strValueOf = String.valueOf(this.f87153b);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 12);
        sb.append(strValueOf);
        sb.append(".nullsLast()");
        return sb.toString();
    }
}
