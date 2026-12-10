package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class LexicographicalOrdering<T> extends Ordering<Iterable<T>> implements Serializable {

    /* JADX INFO: renamed from: b */
    final Comparator f86846b;

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof LexicographicalOrdering) {
            return this.f86846b.equals(((LexicographicalOrdering) obj).f86846b);
        }
        return false;
    }

    public int hashCode() {
        return this.f86846b.hashCode() ^ 2075626741;
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public int compare(Iterable iterable, Iterable iterable2) {
        Iterator<T> it = iterable.iterator();
        Iterator<T> it2 = iterable2.iterator();
        while (it.hasNext()) {
            if (!it2.hasNext()) {
                return 1;
            }
            int iCompare = this.f86846b.compare(it.next(), it2.next());
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return it2.hasNext() ? -1 : 0;
    }

    public String toString() {
        String strValueOf = String.valueOf(this.f86846b);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 18);
        sb.append(strValueOf);
        sb.append(".lexicographical()");
        return sb.toString();
    }
}
