package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;

/* JADX INFO: loaded from: classes10.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class NullsFirstOrdering<T> extends Ordering<T> implements Serializable {

    /* JADX INFO: renamed from: b */
    final Ordering f87152b;

    NullsFirstOrdering(Ordering ordering) {
        this.f87152b = ordering;
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        if (obj == obj2) {
            return 0;
        }
        if (obj == null) {
            return -1;
        }
        if (obj2 == null) {
            return 1;
        }
        return this.f87152b.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof NullsFirstOrdering) {
            return this.f87152b.equals(((NullsFirstOrdering) obj).f87152b);
        }
        return false;
    }

    @Override // com.google.common.collect.Ordering
    /* JADX INFO: renamed from: g */
    public Ordering mo80851g() {
        return this;
    }

    public int hashCode() {
        return this.f87152b.hashCode() ^ 957692532;
    }

    @Override // com.google.common.collect.Ordering
    /* JADX INFO: renamed from: i */
    public Ordering mo80852i() {
        return this.f87152b.mo80852i();
    }

    @Override // com.google.common.collect.Ordering
    /* JADX INFO: renamed from: m */
    public Ordering mo79730m() {
        return this.f87152b.mo79730m().mo80852i();
    }

    public String toString() {
        String strValueOf = String.valueOf(this.f87152b);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 13);
        sb.append(strValueOf);
        sb.append(".nullsFirst()");
        return sb.toString();
    }
}
