package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes11.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class PairwiseEquivalence<E, T extends E> extends Equivalence<Iterable<T>> implements Serializable {

    /* JADX INFO: renamed from: b */
    final Equivalence f86035b;

    public boolean equals(Object obj) {
        if (obj instanceof PairwiseEquivalence) {
            return this.f86035b.equals(((PairwiseEquivalence) obj).f86035b);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.base.Equivalence
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public boolean mo79226a(Iterable iterable, Iterable iterable2) {
        Iterator it = iterable.iterator();
        Iterator it2 = iterable2.iterator();
        while (it.hasNext() && it2.hasNext()) {
            if (!this.f86035b.m79228d(it.next(), it2.next())) {
                return false;
            }
        }
        return (it.hasNext() || it2.hasNext()) ? false : true;
    }

    public int hashCode() {
        return this.f86035b.hashCode() ^ 1185147655;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.base.Equivalence
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public int mo79227b(Iterable iterable) {
        Iterator it = iterable.iterator();
        int iM79229e = 78721;
        while (it.hasNext()) {
            iM79229e = (iM79229e * 24943) + this.f86035b.m79229e(it.next());
        }
        return iM79229e;
    }

    public String toString() {
        String strValueOf = String.valueOf(this.f86035b);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 11);
        sb.append(strValueOf);
        sb.append(".pairwise()");
        return sb.toString();
    }
}
