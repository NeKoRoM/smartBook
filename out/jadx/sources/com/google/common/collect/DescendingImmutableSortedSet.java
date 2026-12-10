package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;

/* JADX INFO: loaded from: classes7.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
final class DescendingImmutableSortedSet<E> extends ImmutableSortedSet<E> {

    /* JADX INFO: renamed from: g */
    private final ImmutableSortedSet f86571g;

    DescendingImmutableSortedSet(ImmutableSortedSet immutableSortedSet) {
        super(Ordering.m80902b(immutableSortedSet.comparator()).mo79730m());
        this.f86571g = immutableSortedSet;
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    /* JADX INFO: renamed from: M */
    ImmutableSortedSet mo79921M() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    /* JADX INFO: renamed from: N */
    public UnmodifiableIterator descendingIterator() {
        return this.f86571g.iterator();
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    /* JADX INFO: renamed from: O */
    public ImmutableSortedSet descendingSet() {
        return this.f86571g;
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    /* JADX INFO: renamed from: T */
    ImmutableSortedSet mo79924T(Object obj, boolean z2) {
        return this.f86571g.tailSet(obj, z2).descendingSet();
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    /* JADX INFO: renamed from: Z */
    ImmutableSortedSet mo79927Z(Object obj, boolean z2, Object obj2, boolean z3) {
        return this.f86571g.subSet(obj2, z3, obj, z2).descendingSet();
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    public Object ceiling(Object obj) {
        return this.f86571g.floor(obj);
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f86571g.contains(obj);
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    /* JADX INFO: renamed from: d0 */
    ImmutableSortedSet mo79930d0(Object obj, boolean z2) {
        return this.f86571g.headSet(obj, z2).descendingSet();
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    public Object floor(Object obj) {
        return this.f86571g.ceiling(obj);
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    public Object higher(Object obj) {
        return this.f86571g.lower(obj);
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* JADX INFO: renamed from: j */
    boolean mo79766j() {
        return this.f86571g.mo79766j();
    }

    @Override // com.google.common.collect.ImmutableSortedSet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    /* JADX INFO: renamed from: k */
    public UnmodifiableIterator iterator() {
        return this.f86571g.descendingIterator();
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    public Object lower(Object obj) {
        return this.f86571g.higher(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f86571g.size();
    }
}
