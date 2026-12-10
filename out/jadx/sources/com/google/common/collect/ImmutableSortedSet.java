package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;

/* JADX INFO: loaded from: classes6.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ImmutableSortedSet<E> extends ImmutableSortedSetFauxverideShim<E> implements NavigableSet<E>, SortedIterable<E> {

    /* JADX INFO: renamed from: d */
    final transient Comparator f86789d;

    /* JADX INFO: renamed from: f */
    transient ImmutableSortedSet f86790f;

    /* JADX INFO: loaded from: classes9.dex */
    public static final class Builder<E> extends ImmutableSet.Builder<E> {

        /* JADX INFO: renamed from: f */
        private final Comparator f86791f;

        @Override // com.google.common.collect.ImmutableSet.Builder
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public Builder mo80186a(Object obj) {
            super.mo80186a(obj);
            return this;
        }

        @Override // com.google.common.collect.ImmutableSet.Builder
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public Builder mo80316j(Object... objArr) {
            super.mo80316j(objArr);
            return this;
        }

        @Override // com.google.common.collect.ImmutableSet.Builder
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public Builder mo80317k(Iterable iterable) {
            super.mo80317k(iterable);
            return this;
        }

        @Override // com.google.common.collect.ImmutableSet.Builder
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public Builder mo80318l(Iterator it) {
            super.mo80318l(it);
            return this;
        }

        @Override // com.google.common.collect.ImmutableSet.Builder
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public ImmutableSortedSet mo80319n() {
            ImmutableSortedSet immutableSortedSetM80364H = ImmutableSortedSet.m80364H(this.f86791f, this.f86675b, this.f86674a);
            this.f86675b = immutableSortedSetM80364H.size();
            this.f86676c = true;
            return immutableSortedSetM80364H;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static class SerializedForm<E> implements Serializable {
    }

    ImmutableSortedSet(Comparator comparator) {
        this.f86789d = comparator;
    }

    /* JADX INFO: renamed from: H */
    static ImmutableSortedSet m80364H(Comparator comparator, int i3, Object... objArr) {
        if (i3 == 0) {
            return m80367P(comparator);
        }
        ObjectArrays.m80858c(objArr, i3);
        Arrays.sort(objArr, 0, i3, comparator);
        int i4 = 1;
        for (int i5 = 1; i5 < i3; i5++) {
            Object obj = objArr[i5];
            if (comparator.compare(obj, objArr[i4 - 1]) != 0) {
                objArr[i4] = obj;
                i4++;
            }
        }
        Arrays.fill(objArr, i4, i3, (Object) null);
        if (i4 < objArr.length / 2) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new RegularImmutableSortedSet(ImmutableList.m80201n(objArr, i4), comparator);
    }

    /* JADX INFO: renamed from: I */
    public static ImmutableSortedSet m80365I(Comparator comparator, Iterable iterable) {
        Preconditions.m79303q(comparator);
        if (SortedIterables.m81008b(comparator, iterable) && (iterable instanceof ImmutableSortedSet)) {
            ImmutableSortedSet immutableSortedSet = (ImmutableSortedSet) iterable;
            if (!immutableSortedSet.mo79766j()) {
                return immutableSortedSet;
            }
        }
        Object[] objArrM80402r = Iterables.m80402r(iterable);
        return m80364H(comparator, objArrM80402r.length, objArrM80402r);
    }

    /* JADX INFO: renamed from: L */
    public static ImmutableSortedSet m80366L(Comparator comparator, Collection collection) {
        return m80365I(comparator, collection);
    }

    /* JADX INFO: renamed from: P */
    static RegularImmutableSortedSet m80367P(Comparator comparator) {
        return Ordering.m80903f().equals(comparator) ? RegularImmutableSortedSet.f87228h : new RegularImmutableSortedSet(ImmutableList.m80208z(), comparator);
    }

    /* JADX INFO: renamed from: U */
    public static ImmutableSortedSet m80368U() {
        return RegularImmutableSortedSet.f87228h;
    }

    /* JADX INFO: renamed from: f0 */
    static int m80369f0(Comparator comparator, Object obj, Object obj2) {
        return comparator.compare(obj, obj2);
    }

    /* JADX INFO: renamed from: M */
    abstract ImmutableSortedSet mo79921M();

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public abstract UnmodifiableIterator descendingIterator();

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public ImmutableSortedSet descendingSet() {
        ImmutableSortedSet immutableSortedSet = this.f86790f;
        if (immutableSortedSet != null) {
            return immutableSortedSet;
        }
        ImmutableSortedSet immutableSortedSetMo79921M = mo79921M();
        this.f86790f = immutableSortedSetMo79921M;
        immutableSortedSetMo79921M.f86790f = this;
        return immutableSortedSetMo79921M;
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public ImmutableSortedSet headSet(Object obj) {
        return headSet(obj, false);
    }

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public ImmutableSortedSet headSet(Object obj, boolean z2) {
        return mo79924T(Preconditions.m79303q(obj), z2);
    }

    /* JADX INFO: renamed from: T */
    abstract ImmutableSortedSet mo79924T(Object obj, boolean z2);

    @Override // java.util.NavigableSet, java.util.SortedSet
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public ImmutableSortedSet subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public ImmutableSortedSet subSet(Object obj, boolean z2, Object obj2, boolean z3) {
        Preconditions.m79303q(obj);
        Preconditions.m79303q(obj2);
        Preconditions.m79290d(this.f86789d.compare(obj, obj2) <= 0);
        return mo79927Z(obj, z2, obj2, z3);
    }

    /* JADX INFO: renamed from: Z */
    abstract ImmutableSortedSet mo79927Z(Object obj, boolean z2, Object obj2, boolean z3);

    @Override // java.util.NavigableSet, java.util.SortedSet
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public ImmutableSortedSet tailSet(Object obj) {
        return tailSet(obj, true);
    }

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public ImmutableSortedSet tailSet(Object obj, boolean z2) {
        return mo79930d0(Preconditions.m79303q(obj), z2);
    }

    public Object ceiling(Object obj) {
        return Iterables.m80392h(tailSet(obj, true), null);
    }

    @Override // java.util.SortedSet, com.google.common.collect.SortedIterable
    public Comparator comparator() {
        return this.f86789d;
    }

    /* JADX INFO: renamed from: d0 */
    abstract ImmutableSortedSet mo79930d0(Object obj, boolean z2);

    /* JADX INFO: renamed from: e0 */
    int m80370e0(Object obj, Object obj2) {
        return m80369f0(this.f86789d, obj, obj2);
    }

    public Object first() {
        return iterator().next();
    }

    public Object floor(Object obj) {
        return Iterators.m80445w(headSet(obj, true).descendingIterator(), null);
    }

    public Object higher(Object obj) {
        return Iterables.m80392h(tailSet(obj, false), null);
    }

    @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    /* JADX INFO: renamed from: k */
    public abstract UnmodifiableIterator iterator();

    public Object last() {
        return descendingIterator().next();
    }

    public Object lower(Object obj) {
        return Iterators.m80445w(headSet(obj, false).descendingIterator(), null);
    }

    @Override // java.util.NavigableSet
    public final Object pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    public final Object pollLast() {
        throw new UnsupportedOperationException();
    }
}
