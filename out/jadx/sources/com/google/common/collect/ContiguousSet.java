package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.lang.Comparable;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: loaded from: classes14.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ContiguousSet<C extends Comparable> extends ImmutableSortedSet<C> {

    /* JADX INFO: renamed from: g */
    final DiscreteDomain f86545g;

    ContiguousSet(DiscreteDomain discreteDomain) {
        super(Ordering.m80903f());
        this.f86545g = discreteDomain;
    }

    /* JADX INFO: renamed from: g0 */
    public static ContiguousSet m79920g0(Range range, DiscreteDomain discreteDomain) {
        Preconditions.m79303q(range);
        Preconditions.m79303q(discreteDomain);
        try {
            Range rangeM80943p = !range.m80941n() ? range.m80943p(Range.m80923c(discreteDomain.mo79993c())) : range;
            if (!range.m80942o()) {
                rangeM80943p = rangeM80943p.m80943p(Range.m80924d(discreteDomain.mo79992b()));
            }
            if (!rangeM80943p.m80945r()) {
                Comparable comparableMo79952p = range.f87173b.mo79952p(discreteDomain);
                Objects.requireNonNull(comparableMo79952p);
                Comparable comparableMo79950m = range.f87174c.mo79950m(discreteDomain);
                Objects.requireNonNull(comparableMo79950m);
                if (Range.m80925f(comparableMo79952p, comparableMo79950m) <= 0) {
                    return new RegularContiguousSet(rangeM80943p, discreteDomain);
                }
            }
            return new EmptyContiguousSet(discreteDomain);
        } catch (NoSuchElementException e3) {
            throw new IllegalArgumentException(e3);
        }
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    /* JADX INFO: renamed from: M */
    ImmutableSortedSet mo79921M() {
        return new DescendingImmutableSortedSet(this);
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet, java.util.SortedSet
    /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
    public ContiguousSet headSet(Comparable comparable) {
        return mo79924T((Comparable) Preconditions.m79303q(comparable), false);
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
    public ContiguousSet headSet(Comparable comparable, boolean z2) {
        return mo79924T((Comparable) Preconditions.m79303q(comparable), z2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.ImmutableSortedSet
    /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
    public abstract ContiguousSet mo79924T(Comparable comparable, boolean z2);

    /* JADX INFO: renamed from: p0 */
    public abstract Range mo79934p0();

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet, java.util.SortedSet
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
    public ContiguousSet subSet(Comparable comparable, Comparable comparable2) {
        Preconditions.m79303q(comparable);
        Preconditions.m79303q(comparable2);
        Preconditions.m79290d(comparator().compare(comparable, comparable2) <= 0);
        return mo79927Z(comparable, true, comparable2, false);
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    public ContiguousSet subSet(Comparable comparable, boolean z2, Comparable comparable2, boolean z3) {
        Preconditions.m79303q(comparable);
        Preconditions.m79303q(comparable2);
        Preconditions.m79290d(comparator().compare(comparable, comparable2) <= 0);
        return mo79927Z(comparable, z2, comparable2, z3);
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return mo79934p0().toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.ImmutableSortedSet
    /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
    public abstract ContiguousSet mo79927Z(Comparable comparable, boolean z2, Comparable comparable2, boolean z3);

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet, java.util.SortedSet
    /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
    public ContiguousSet tailSet(Comparable comparable) {
        return mo79930d0((Comparable) Preconditions.m79303q(comparable), true);
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    /* JADX INFO: renamed from: w0, reason: merged with bridge method [inline-methods] */
    public ContiguousSet tailSet(Comparable comparable, boolean z2) {
        return mo79930d0((Comparable) Preconditions.m79303q(comparable), z2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.ImmutableSortedSet
    /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
    public abstract ContiguousSet mo79930d0(Comparable comparable, boolean z2);
}
