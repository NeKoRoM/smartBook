package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class NaturalOrdering extends Ordering<Comparable<?>> implements Serializable {

    /* JADX INFO: renamed from: d */
    static final NaturalOrdering f87149d = new NaturalOrdering();

    /* JADX INFO: renamed from: b */
    private transient Ordering f87150b;

    /* JADX INFO: renamed from: c */
    private transient Ordering f87151c;

    private NaturalOrdering() {
    }

    @Override // com.google.common.collect.Ordering
    /* JADX INFO: renamed from: g */
    public Ordering mo80851g() {
        Ordering ordering = this.f87150b;
        if (ordering != null) {
            return ordering;
        }
        Ordering orderingMo80851g = super.mo80851g();
        this.f87150b = orderingMo80851g;
        return orderingMo80851g;
    }

    @Override // com.google.common.collect.Ordering
    /* JADX INFO: renamed from: i */
    public Ordering mo80852i() {
        Ordering ordering = this.f87151c;
        if (ordering != null) {
            return ordering;
        }
        Ordering orderingMo80852i = super.mo80852i();
        this.f87151c = orderingMo80852i;
        return orderingMo80852i;
    }

    @Override // com.google.common.collect.Ordering
    /* JADX INFO: renamed from: m */
    public Ordering mo79730m() {
        return ReverseNaturalOrdering.f87232b;
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public int compare(Comparable comparable, Comparable comparable2) {
        Preconditions.m79303q(comparable);
        Preconditions.m79303q(comparable2);
        return comparable.compareTo(comparable2);
    }

    public String toString() {
        return "Ordering.natural()";
    }
}
