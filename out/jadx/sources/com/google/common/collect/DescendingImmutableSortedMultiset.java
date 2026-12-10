package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;

/* JADX INFO: loaded from: classes3.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
final class DescendingImmutableSortedMultiset<E> extends ImmutableSortedMultiset<E> {

    /* JADX INFO: renamed from: g */
    private final transient ImmutableSortedMultiset f86570g;

    DescendingImmutableSortedMultiset(ImmutableSortedMultiset immutableSortedMultiset) {
        this.f86570g = immutableSortedMultiset;
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.SortedMultiset
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public ImmutableSortedMultiset mo79979T1(Object obj, BoundType boundType) {
        return this.f86570g.mo79985y0(obj, boundType).mo79712r();
    }

    @Override // com.google.common.collect.Multiset
    /* JADX INFO: renamed from: R1 */
    public int mo79679R1(Object obj) {
        return this.f86570g.mo79679R1(obj);
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry firstEntry() {
        return this.f86570g.lastEntry();
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* JADX INFO: renamed from: j */
    boolean mo79766j() {
        return this.f86570g.mo79766j();
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry lastEntry() {
        return this.f86570g.firstEntry();
    }

    @Override // com.google.common.collect.ImmutableMultiset
    /* JADX INFO: renamed from: s */
    Multiset.Entry mo79981s(int i3) {
        return (Multiset.Entry) this.f86570g.entrySet().mo80015b().mo80209F().get(i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
    public int size() {
        return this.f86570g.size();
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.SortedMultiset
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public ImmutableSortedMultiset mo79712r() {
        return this.f86570g;
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.ImmutableMultiset
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public ImmutableSortedSet mo79697i() {
        return this.f86570g.mo79697i().descendingSet();
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.SortedMultiset
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public ImmutableSortedMultiset mo79985y0(Object obj, BoundType boundType) {
        return this.f86570g.mo79979T1(obj, boundType).mo79712r();
    }
}
