package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.io.Serializable;

/* JADX INFO: loaded from: classes8.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class ReverseNaturalOrdering extends Ordering<Comparable<?>> implements Serializable {

    /* JADX INFO: renamed from: b */
    static final ReverseNaturalOrdering f87232b = new ReverseNaturalOrdering();

    private ReverseNaturalOrdering() {
    }

    @Override // com.google.common.collect.Ordering
    /* JADX INFO: renamed from: m */
    public Ordering mo79730m() {
        return Ordering.m80903f();
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public int compare(Comparable comparable, Comparable comparable2) {
        Preconditions.m79303q(comparable);
        if (comparable == comparable2) {
            return 0;
        }
        return comparable2.compareTo(comparable);
    }

    @Override // com.google.common.collect.Ordering
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Comparable mo80905d(Comparable comparable, Comparable comparable2) {
        return (Comparable) NaturalOrdering.f87149d.mo80906e(comparable, comparable2);
    }

    @Override // com.google.common.collect.Ordering
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Comparable mo80906e(Comparable comparable, Comparable comparable2) {
        return (Comparable) NaturalOrdering.f87149d.mo80905d(comparable, comparable2);
    }

    public String toString() {
        return "Ordering.natural().reverse()";
    }
}
