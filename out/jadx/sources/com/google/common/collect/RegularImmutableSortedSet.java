package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class RegularImmutableSortedSet<E> extends ImmutableSortedSet<E> {

    /* JADX INFO: renamed from: h */
    static final RegularImmutableSortedSet f87228h = new RegularImmutableSortedSet(ImmutableList.m80208z(), Ordering.m80903f());

    /* JADX INFO: renamed from: g */
    final transient ImmutableList f87229g;

    RegularImmutableSortedSet(ImmutableList immutableList, Comparator comparator) {
        super(comparator);
        this.f87229g = immutableList;
    }

    /* JADX INFO: renamed from: o0 */
    private int m80972o0(Object obj) {
        return Collections.binarySearch(this.f87229g, obj, m80976p0());
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    /* JADX INFO: renamed from: M */
    ImmutableSortedSet mo79921M() {
        Comparator comparatorReverseOrder = Collections.reverseOrder(this.f86789d);
        return isEmpty() ? ImmutableSortedSet.m80367P(comparatorReverseOrder) : new RegularImmutableSortedSet(this.f87229g.mo80209F(), comparatorReverseOrder);
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    /* JADX INFO: renamed from: N */
    public UnmodifiableIterator descendingIterator() {
        return this.f87229g.mo80209F().iterator();
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    /* JADX INFO: renamed from: T */
    ImmutableSortedSet mo79924T(Object obj, boolean z2) {
        return m80973g0(0, m80974m0(obj, z2));
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    /* JADX INFO: renamed from: Z */
    ImmutableSortedSet mo79927Z(Object obj, boolean z2, Object obj2, boolean z3) {
        return mo79930d0(obj, z2).mo79924T(obj2, z3);
    }

    @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
    /* JADX INFO: renamed from: b */
    public ImmutableList mo80015b() {
        return this.f87229g;
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    public Object ceiling(Object obj) {
        int iM80975n0 = m80975n0(obj, true);
        if (iM80975n0 == size()) {
            return null;
        }
        return this.f87229g.get(iM80975n0);
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            return m80972o0(obj) >= 0;
        } catch (ClassCastException unused) {
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        if (collection instanceof Multiset) {
            collection = ((Multiset) collection).mo79697i();
        }
        if (!SortedIterables.m81008b(comparator(), collection) || collection.size() <= 1) {
            return super.containsAll(collection);
        }
        UnmodifiableIterator it = iterator();
        Iterator<E> it2 = collection.iterator();
        if (!it.hasNext()) {
            return false;
        }
        E next = it2.next();
        E next2 = it.next();
        while (true) {
            try {
                int iM80370e0 = m80370e0(next2, next);
                if (iM80370e0 < 0) {
                    if (!it.hasNext()) {
                        return false;
                    }
                    next2 = it.next();
                } else if (iM80370e0 == 0) {
                    if (!it2.hasNext()) {
                        return true;
                    }
                    next = it2.next();
                } else if (iM80370e0 > 0) {
                    return false;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* JADX INFO: renamed from: d */
    int mo80181d(Object[] objArr, int i3) {
        return this.f87229g.mo80181d(objArr, i3);
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    /* JADX INFO: renamed from: d0 */
    ImmutableSortedSet mo79930d0(Object obj, boolean z2) {
        return m80973g0(m80975n0(obj, z2), size());
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* JADX INFO: renamed from: e */
    Object[] mo80182e() {
        return this.f87229g.mo80182e();
    }

    @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        if (size() != set.size()) {
            return false;
        }
        if (isEmpty()) {
            return true;
        }
        if (!SortedIterables.m81008b(this.f86789d, set)) {
            return containsAll(set);
        }
        Iterator<E> it = set.iterator();
        try {
            UnmodifiableIterator it2 = iterator();
            while (it2.hasNext()) {
                E next = it2.next();
                E next2 = it.next();
                if (next2 == null || m80370e0(next, next2) != 0) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NoSuchElementException unused) {
            return false;
        }
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* JADX INFO: renamed from: f */
    int mo80183f() {
        return this.f87229g.mo80183f();
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.SortedSet
    public Object first() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.f87229g.get(0);
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    public Object floor(Object obj) {
        int iM80974m0 = m80974m0(obj, true) - 1;
        if (iM80974m0 == -1) {
            return null;
        }
        return this.f87229g.get(iM80974m0);
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* JADX INFO: renamed from: g */
    int mo80184g() {
        return this.f87229g.mo80184g();
    }

    /* JADX INFO: renamed from: g0 */
    RegularImmutableSortedSet m80973g0(int i3, int i4) {
        if (i3 == 0 && i4 == size()) {
            return this;
        }
        return i3 < i4 ? new RegularImmutableSortedSet(this.f87229g.subList(i3, i4), this.f86789d) : ImmutableSortedSet.m80367P(this.f86789d);
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    public Object higher(Object obj) {
        int iM80975n0 = m80975n0(obj, false);
        if (iM80975n0 == size()) {
            return null;
        }
        return this.f87229g.get(iM80975n0);
    }

    int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        try {
            int iBinarySearch = Collections.binarySearch(this.f87229g, obj, m80976p0());
            if (iBinarySearch >= 0) {
                return iBinarySearch;
            }
            return -1;
        } catch (ClassCastException unused) {
            return -1;
        }
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* JADX INFO: renamed from: j */
    boolean mo79766j() {
        return this.f87229g.mo79766j();
    }

    @Override // com.google.common.collect.ImmutableSortedSet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    /* JADX INFO: renamed from: k */
    public UnmodifiableIterator iterator() {
        return this.f87229g.iterator();
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.SortedSet
    public Object last() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.f87229g.get(size() - 1);
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    public Object lower(Object obj) {
        int iM80974m0 = m80974m0(obj, false) - 1;
        if (iM80974m0 == -1) {
            return null;
        }
        return this.f87229g.get(iM80974m0);
    }

    /* JADX INFO: renamed from: m0 */
    int m80974m0(Object obj, boolean z2) {
        int iBinarySearch = Collections.binarySearch(this.f87229g, Preconditions.m79303q(obj), comparator());
        if (iBinarySearch >= 0) {
            return z2 ? iBinarySearch + 1 : iBinarySearch;
        }
        return ~iBinarySearch;
    }

    /* JADX INFO: renamed from: n0 */
    int m80975n0(Object obj, boolean z2) {
        int iBinarySearch = Collections.binarySearch(this.f87229g, Preconditions.m79303q(obj), comparator());
        if (iBinarySearch >= 0) {
            return z2 ? iBinarySearch : iBinarySearch + 1;
        }
        return ~iBinarySearch;
    }

    /* JADX INFO: renamed from: p0 */
    Comparator m80976p0() {
        return this.f86789d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f87229g.size();
    }
}
