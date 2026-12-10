package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.math.IntMath;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.BitSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes3.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Sets {

    /* JADX INFO: renamed from: com.google.common.collect.Sets$4 */
    /* JADX INFO: loaded from: classes2.dex */
    class C112124 extends SetView<Object> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Set f87248b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Set f87249c;

        @Override // com.google.common.collect.Sets.SetView, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: b */
        public UnmodifiableIterator iterator() {
            final Iterator it = this.f87248b.iterator();
            final Iterator it2 = this.f87249c.iterator();
            return new AbstractIterator<Object>() { // from class: com.google.common.collect.Sets.4.1
                @Override // com.google.common.collect.AbstractIterator
                /* JADX INFO: renamed from: a */
                public Object mo79611a() {
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (!C112124.this.f87249c.contains(next)) {
                            return next;
                        }
                    }
                    while (it2.hasNext()) {
                        Object next2 = it2.next();
                        if (!C112124.this.f87248b.contains(next2)) {
                            return next2;
                        }
                    }
                    return m79612b();
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f87249c.contains(obj) ^ this.f87248b.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return this.f87248b.equals(this.f87249c);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            Iterator it = this.f87248b.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                if (!this.f87249c.contains(it.next())) {
                    i3++;
                }
            }
            Iterator it2 = this.f87249c.iterator();
            while (it2.hasNext()) {
                if (!this.f87248b.contains(it2.next())) {
                    i3++;
                }
            }
            return i3;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.Sets$5 */
    /* JADX INFO: loaded from: classes9.dex */
    class C112135 extends AbstractSet<Set<Object>> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f87253b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ImmutableMap f87254c;

        /* JADX INFO: renamed from: com.google.common.collect.Sets$5$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes.dex */
        class AnonymousClass1 extends AbstractIterator<Set<Object>> {

            /* JADX INFO: renamed from: d */
            final BitSet f87255d;

            AnonymousClass1() {
                this.f87255d = new BitSet(C112135.this.f87254c.size());
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.AbstractIterator
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Set mo79611a() {
                if (this.f87255d.isEmpty()) {
                    this.f87255d.set(0, C112135.this.f87253b);
                } else {
                    int iNextSetBit = this.f87255d.nextSetBit(0);
                    int iNextClearBit = this.f87255d.nextClearBit(iNextSetBit);
                    if (iNextClearBit == C112135.this.f87254c.size()) {
                        return (Set) m79612b();
                    }
                    int i3 = (iNextClearBit - iNextSetBit) - 1;
                    this.f87255d.set(0, i3);
                    this.f87255d.clear(i3, iNextClearBit);
                    this.f87255d.set(iNextClearBit);
                }
                final BitSet bitSet = (BitSet) this.f87255d.clone();
                return new AbstractSet<Object>() { // from class: com.google.common.collect.Sets.5.1.1
                    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                    public boolean contains(Object obj) {
                        Integer num = (Integer) C112135.this.f87254c.get(obj);
                        return num != null && bitSet.get(num.intValue());
                    }

                    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                    public Iterator iterator() {
                        return new AbstractIterator<Object>() { // from class: com.google.common.collect.Sets.5.1.1.1

                            /* JADX INFO: renamed from: d */
                            int f87259d = -1;

                            @Override // com.google.common.collect.AbstractIterator
                            /* JADX INFO: renamed from: a */
                            protected Object mo79611a() {
                                int iNextSetBit2 = bitSet.nextSetBit(this.f87259d + 1);
                                this.f87259d = iNextSetBit2;
                                return iNextSetBit2 == -1 ? m79612b() : C112135.this.f87254c.keySet().mo80015b().get(this.f87259d);
                            }
                        };
                    }

                    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                    public int size() {
                        return C112135.this.f87253b;
                    }
                };
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Set)) {
                return false;
            }
            Set set = (Set) obj;
            return set.size() == this.f87253b && this.f87254c.keySet().containsAll(set);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new AnonymousClass1();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return IntMath.m81574a(this.f87254c.size(), this.f87253b);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            String strValueOf = String.valueOf(this.f87254c.keySet());
            int i3 = this.f87253b;
            StringBuilder sb = new StringBuilder(strValueOf.length() + 32);
            sb.append("Sets.combinations(");
            sb.append(strValueOf);
            sb.append(", ");
            sb.append(i3);
            sb.append(")");
            return sb.toString();
        }
    }

    private static final class CartesianSet<E> extends ForwardingCollection<List<E>> implements Set<List<E>> {

        /* JADX INFO: renamed from: b */
        private final transient ImmutableList f87261b;

        /* JADX INFO: renamed from: c */
        private final transient CartesianList f87262c;

        /* JADX INFO: renamed from: com.google.common.collect.Sets$CartesianSet$1 */
        /* JADX INFO: loaded from: classes8.dex */
        class C112141 extends ImmutableList<List<Object>> {

            /* JADX INFO: renamed from: d */
            final /* synthetic */ ImmutableList f87263d;

            @Override // java.util.List
            /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
            public List get(int i3) {
                return ((ImmutableSet) this.f87263d.get(i3)).mo80015b();
            }

            @Override // com.google.common.collect.ImmutableCollection
            /* JADX INFO: renamed from: j */
            boolean mo79766j() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return this.f87263d.size();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public Collection mo80088M() {
            return this.f87262c;
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof List)) {
                return false;
            }
            List list = (List) obj;
            if (list.size() != this.f87261b.size()) {
                return false;
            }
            Iterator<E> it = list.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                if (!((ImmutableSet) this.f87261b.get(i3)).contains(it.next())) {
                    return false;
                }
                i3++;
            }
            return true;
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return obj instanceof CartesianSet ? this.f87261b.equals(((CartesianSet) obj).f87261b) : super.equals(obj);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            int i3 = 1;
            int size = size() - 1;
            for (int i4 = 0; i4 < this.f87261b.size(); i4++) {
                size = ~(~(size * 31));
            }
            UnmodifiableIterator it = this.f87261b.iterator();
            while (it.hasNext()) {
                Set set = (Set) it.next();
                i3 = ~(~((i3 * 31) + ((size() / set.size()) * set.hashCode())));
            }
            return ~(~(i3 + size));
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @GwtIncompatible
    static class DescendingSet<E> extends ForwardingNavigableSet<E> {

        /* JADX INFO: renamed from: b */
        private final NavigableSet f87264b;

        /* JADX INFO: renamed from: S */
        private static Ordering m81002S(Comparator comparator) {
            return Ordering.m80902b(comparator).mo79730m();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.ForwardingNavigableSet, com.google.common.collect.ForwardingSortedSet
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public NavigableSet mo80088M() {
            return this.f87264b;
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
        public Object ceiling(Object obj) {
            return this.f87264b.floor(obj);
        }

        @Override // com.google.common.collect.ForwardingSortedSet, java.util.SortedSet
        public Comparator comparator() {
            Comparator<? super E> comparator = this.f87264b.comparator();
            return comparator == null ? Ordering.m80903f().mo79730m() : m81002S(comparator);
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
        public Iterator descendingIterator() {
            return this.f87264b.iterator();
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
        public NavigableSet descendingSet() {
            return this.f87264b;
        }

        @Override // com.google.common.collect.ForwardingSortedSet, java.util.SortedSet
        public Object first() {
            return this.f87264b.last();
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
        public Object floor(Object obj) {
            return this.f87264b.ceiling(obj);
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
        public NavigableSet headSet(Object obj, boolean z2) {
            return this.f87264b.tailSet(obj, z2).descendingSet();
        }

        @Override // com.google.common.collect.ForwardingSortedSet, java.util.SortedSet
        public SortedSet headSet(Object obj) {
            return m80090O(obj);
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
        public Object higher(Object obj) {
            return this.f87264b.lower(obj);
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return this.f87264b.descendingIterator();
        }

        @Override // com.google.common.collect.ForwardingSortedSet, java.util.SortedSet
        public Object last() {
            return this.f87264b.first();
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
        public Object lower(Object obj) {
            return this.f87264b.higher(obj);
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
        public Object pollFirst() {
            return this.f87264b.pollLast();
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
        public Object pollLast() {
            return this.f87264b.pollFirst();
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
        public NavigableSet subSet(Object obj, boolean z2, Object obj2, boolean z3) {
            return this.f87264b.subSet(obj2, z3, obj, z2).descendingSet();
        }

        @Override // com.google.common.collect.ForwardingSortedSet, java.util.SortedSet
        public SortedSet subSet(Object obj, Object obj2) {
            return m80091P(obj, obj2);
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
        public NavigableSet tailSet(Object obj, boolean z2) {
            return this.f87264b.headSet(obj, z2).descendingSet();
        }

        @Override // com.google.common.collect.ForwardingSortedSet, java.util.SortedSet
        public SortedSet tailSet(Object obj) {
            return m80092R(obj);
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return m80073F();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public Object[] toArray(Object[] objArr) {
            return m80074G(objArr);
        }

        @Override // com.google.common.collect.ForwardingObject
        public String toString() {
            return m80075H();
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @GwtIncompatible
    private static class FilteredNavigableSet<E> extends FilteredSortedSet<E> implements NavigableSet<E> {
        FilteredNavigableSet(NavigableSet navigableSet, Predicate predicate) {
            super(navigableSet, predicate);
        }

        /* JADX INFO: renamed from: b */
        NavigableSet m81003b() {
            return (NavigableSet) this.f86475b;
        }

        @Override // java.util.NavigableSet
        public Object ceiling(Object obj) {
            return Iterables.m80391g(m81003b().tailSet(obj, true), this.f86476c, null);
        }

        @Override // java.util.NavigableSet
        public Iterator descendingIterator() {
            return Iterators.m80438p(m81003b().descendingIterator(), this.f86476c);
        }

        @Override // java.util.NavigableSet
        public NavigableSet descendingSet() {
            return Sets.m80985c(m81003b().descendingSet(), this.f86476c);
        }

        @Override // java.util.NavigableSet
        public Object floor(Object obj) {
            return Iterators.m80440r(m81003b().headSet(obj, true).descendingIterator(), this.f86476c, null);
        }

        @Override // java.util.NavigableSet
        public NavigableSet headSet(Object obj, boolean z2) {
            return Sets.m80985c(m81003b().headSet(obj, z2), this.f86476c);
        }

        @Override // java.util.NavigableSet
        public Object higher(Object obj) {
            return Iterables.m80391g(m81003b().tailSet(obj, false), this.f86476c, null);
        }

        @Override // com.google.common.collect.Sets.FilteredSortedSet, java.util.SortedSet
        public Object last() {
            return Iterators.m80439q(m81003b().descendingIterator(), this.f86476c);
        }

        @Override // java.util.NavigableSet
        public Object lower(Object obj) {
            return Iterators.m80440r(m81003b().headSet(obj, false).descendingIterator(), this.f86476c, null);
        }

        @Override // java.util.NavigableSet
        public Object pollFirst() {
            return Iterables.m80397m(m81003b(), this.f86476c);
        }

        @Override // java.util.NavigableSet
        public Object pollLast() {
            return Iterables.m80397m(m81003b().descendingSet(), this.f86476c);
        }

        @Override // java.util.NavigableSet
        public NavigableSet subSet(Object obj, boolean z2, Object obj2, boolean z3) {
            return Sets.m80985c(m81003b().subSet(obj, z2, obj2, z3), this.f86476c);
        }

        @Override // java.util.NavigableSet
        public NavigableSet tailSet(Object obj, boolean z2) {
            return Sets.m80985c(m81003b().tailSet(obj, z2), this.f86476c);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    private static class FilteredSet<E> extends Collections2.FilteredCollection<E> implements Set<E> {
        FilteredSet(Set set, Predicate predicate) {
            super(set, predicate);
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return Sets.m80984b(this, obj);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return Sets.m80988f(this);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private static class FilteredSortedSet<E> extends FilteredSet<E> implements SortedSet<E> {
        FilteredSortedSet(SortedSet sortedSet, Predicate predicate) {
            super(sortedSet, predicate);
        }

        @Override // java.util.SortedSet
        public Comparator comparator() {
            return ((SortedSet) this.f86475b).comparator();
        }

        @Override // java.util.SortedSet
        public Object first() {
            return Iterators.m80439q(this.f86475b.iterator(), this.f86476c);
        }

        @Override // java.util.SortedSet
        public SortedSet headSet(Object obj) {
            return new FilteredSortedSet(((SortedSet) this.f86475b).headSet(obj), this.f86476c);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v2, types: [java.util.SortedSet] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        public Object last() {
            ?? HeadSet = (SortedSet) this.f86475b;
            while (true) {
                Object objLast = HeadSet.last();
                if (this.f86476c.apply(objLast)) {
                    return objLast;
                }
                HeadSet = HeadSet.headSet(objLast);
            }
        }

        @Override // java.util.SortedSet
        public SortedSet subSet(Object obj, Object obj2) {
            return new FilteredSortedSet(((SortedSet) this.f86475b).subSet(obj, obj2), this.f86476c);
        }

        @Override // java.util.SortedSet
        public SortedSet tailSet(Object obj) {
            return new FilteredSortedSet(((SortedSet) this.f86475b).tailSet(obj), this.f86476c);
        }
    }

    static abstract class ImprovedAbstractSet<E> extends AbstractSet<E> {
        ImprovedAbstractSet() {
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection collection) {
            return Sets.m80995m(this, collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection collection) {
            return super.retainAll((Collection) Preconditions.m79303q(collection));
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static final class PowerSet<E> extends AbstractSet<Set<E>> {

        /* JADX INFO: renamed from: b */
        final ImmutableMap f87265b;

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Set)) {
                return false;
            }
            return this.f87265b.keySet().containsAll((Set) obj);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return obj instanceof PowerSet ? this.f87265b.keySet().equals(((PowerSet) obj).f87265b.keySet()) : super.equals(obj);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return this.f87265b.keySet().hashCode() << (this.f87265b.size() - 1);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new AbstractIndexedListIterator<Set<E>>(size()) { // from class: com.google.common.collect.Sets.PowerSet.1
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.common.collect.AbstractIndexedListIterator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public Set mo79609a(int i3) {
                    return new SubSet(PowerSet.this.f87265b, i3);
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return 1 << this.f87265b.size();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            String strValueOf = String.valueOf(this.f87265b);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 10);
            sb.append("powerSet(");
            sb.append(strValueOf);
            sb.append(")");
            return sb.toString();
        }
    }

    public static abstract class SetView<E> extends AbstractSet<E> {
        private SetView() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean addAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: b */
        public abstract UnmodifiableIterator iterator();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean removeAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean retainAll(Collection collection) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static final class SubSet<E> extends AbstractSet<E> {

        /* JADX INFO: renamed from: b */
        private final ImmutableMap f87267b;

        /* JADX INFO: renamed from: c */
        private final int f87268c;

        SubSet(ImmutableMap immutableMap, int i3) {
            this.f87267b = immutableMap;
            this.f87268c = i3;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Integer num = (Integer) this.f87267b.get(obj);
            if (num != null) {
                if (((1 << num.intValue()) & this.f87268c) != 0) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new UnmodifiableIterator<E>() { // from class: com.google.common.collect.Sets.SubSet.1

                /* JADX INFO: renamed from: b */
                final ImmutableList f87269b;

                /* JADX INFO: renamed from: c */
                int f87270c;

                {
                    this.f87269b = SubSet.this.f87267b.keySet().mo80015b();
                    this.f87270c = SubSet.this.f87268c;
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return this.f87270c != 0;
                }

                @Override // java.util.Iterator
                public Object next() {
                    int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(this.f87270c);
                    if (iNumberOfTrailingZeros == 32) {
                        throw new NoSuchElementException();
                    }
                    this.f87270c &= ~(1 << iNumberOfTrailingZeros);
                    return this.f87269b.get(iNumberOfTrailingZeros);
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return Integer.bitCount(this.f87268c);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static final class UnmodifiableNavigableSet<E> extends ForwardingSortedSet<E> implements NavigableSet<E>, Serializable {

        /* JADX INFO: renamed from: b */
        private final NavigableSet f87272b;

        /* JADX INFO: renamed from: c */
        private final SortedSet f87273c;

        /* JADX INFO: renamed from: d */
        private transient UnmodifiableNavigableSet f87274d;

        UnmodifiableNavigableSet(NavigableSet navigableSet) {
            this.f87272b = (NavigableSet) Preconditions.m79303q(navigableSet);
            this.f87273c = Collections.unmodifiableSortedSet(navigableSet);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.ForwardingSortedSet, com.google.common.collect.ForwardingSet
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public SortedSet mo80088M() {
            return this.f87273c;
        }

        @Override // java.util.NavigableSet
        public Object ceiling(Object obj) {
            return this.f87272b.ceiling(obj);
        }

        @Override // java.util.NavigableSet
        public Iterator descendingIterator() {
            return Iterators.m80422N(this.f87272b.descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet descendingSet() {
            UnmodifiableNavigableSet unmodifiableNavigableSet = this.f87274d;
            if (unmodifiableNavigableSet != null) {
                return unmodifiableNavigableSet;
            }
            UnmodifiableNavigableSet unmodifiableNavigableSet2 = new UnmodifiableNavigableSet(this.f87272b.descendingSet());
            this.f87274d = unmodifiableNavigableSet2;
            unmodifiableNavigableSet2.f87274d = this;
            return unmodifiableNavigableSet2;
        }

        @Override // java.util.NavigableSet
        public Object floor(Object obj) {
            return this.f87272b.floor(obj);
        }

        @Override // java.util.NavigableSet
        public NavigableSet headSet(Object obj, boolean z2) {
            return Sets.m80998p(this.f87272b.headSet(obj, z2));
        }

        @Override // java.util.NavigableSet
        public Object higher(Object obj) {
            return this.f87272b.higher(obj);
        }

        @Override // java.util.NavigableSet
        public Object lower(Object obj) {
            return this.f87272b.lower(obj);
        }

        @Override // java.util.NavigableSet
        public Object pollFirst() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.NavigableSet
        public Object pollLast() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.NavigableSet
        public NavigableSet subSet(Object obj, boolean z2, Object obj2, boolean z3) {
            return Sets.m80998p(this.f87272b.subSet(obj, z2, obj2, z3));
        }

        @Override // java.util.NavigableSet
        public NavigableSet tailSet(Object obj, boolean z2) {
            return Sets.m80998p(this.f87272b.tailSet(obj, z2));
        }
    }

    /* JADX INFO: renamed from: a */
    public static SetView m80983a(final Set set, final Set set2) {
        Preconditions.m79304r(set, "set1");
        Preconditions.m79304r(set2, "set2");
        return new SetView<Object>() { // from class: com.google.common.collect.Sets.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.google.common.collect.Sets.SetView, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            /* JADX INFO: renamed from: b */
            public UnmodifiableIterator iterator() {
                return new AbstractIterator<Object>() { // from class: com.google.common.collect.Sets.3.1

                    /* JADX INFO: renamed from: d */
                    final Iterator f87246d;

                    {
                        this.f87246d = set.iterator();
                    }

                    @Override // com.google.common.collect.AbstractIterator
                    /* JADX INFO: renamed from: a */
                    protected Object mo79611a() {
                        while (this.f87246d.hasNext()) {
                            Object next = this.f87246d.next();
                            if (!set2.contains(next)) {
                                return next;
                            }
                        }
                        return m79612b();
                    }
                };
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return set.contains(obj) && !set2.contains(obj);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean isEmpty() {
                return set2.containsAll(set);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                Iterator it = set.iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    if (!set2.contains(it.next())) {
                        i3++;
                    }
                }
                return i3;
            }
        };
    }

    /* JADX INFO: renamed from: b */
    static boolean m80984b(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                return set.size() == set2.size() && set.containsAll(set2);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static NavigableSet m80985c(NavigableSet navigableSet, Predicate predicate) {
        if (!(navigableSet instanceof FilteredSet)) {
            return new FilteredNavigableSet((NavigableSet) Preconditions.m79303q(navigableSet), (Predicate) Preconditions.m79303q(predicate));
        }
        FilteredSet filteredSet = (FilteredSet) navigableSet;
        return new FilteredNavigableSet((NavigableSet) filteredSet.f86475b, Predicates.m79315c(filteredSet.f86476c, predicate));
    }

    /* JADX INFO: renamed from: d */
    public static Set m80986d(Set set, Predicate predicate) {
        if (set instanceof SortedSet) {
            return m80987e((SortedSet) set, predicate);
        }
        if (!(set instanceof FilteredSet)) {
            return new FilteredSet((Set) Preconditions.m79303q(set), (Predicate) Preconditions.m79303q(predicate));
        }
        FilteredSet filteredSet = (FilteredSet) set;
        return new FilteredSet((Set) filteredSet.f86475b, Predicates.m79315c(filteredSet.f86476c, predicate));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public static SortedSet m80987e(SortedSet sortedSet, Predicate predicate) {
        if (!(sortedSet instanceof FilteredSet)) {
            return new FilteredSortedSet((SortedSet) Preconditions.m79303q(sortedSet), (Predicate) Preconditions.m79303q(predicate));
        }
        FilteredSet filteredSet = (FilteredSet) sortedSet;
        return new FilteredSortedSet((SortedSet) filteredSet.f86475b, Predicates.m79315c(filteredSet.f86476c, predicate));
    }

    /* JADX INFO: renamed from: f */
    static int m80988f(Set set) {
        Iterator it = set.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i3 = ~(~(i3 + (next != null ? next.hashCode() : 0)));
        }
        return i3;
    }

    /* JADX INFO: renamed from: g */
    public static SetView m80989g(final Set set, final Set set2) {
        Preconditions.m79304r(set, "set1");
        Preconditions.m79304r(set2, "set2");
        return new SetView<Object>() { // from class: com.google.common.collect.Sets.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.google.common.collect.Sets.SetView, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            /* JADX INFO: renamed from: b */
            public UnmodifiableIterator iterator() {
                return new AbstractIterator<Object>() { // from class: com.google.common.collect.Sets.2.1

                    /* JADX INFO: renamed from: d */
                    final Iterator f87242d;

                    {
                        this.f87242d = set.iterator();
                    }

                    @Override // com.google.common.collect.AbstractIterator
                    /* JADX INFO: renamed from: a */
                    protected Object mo79611a() {
                        while (this.f87242d.hasNext()) {
                            Object next = this.f87242d.next();
                            if (set2.contains(next)) {
                                return next;
                            }
                        }
                        return m79612b();
                    }
                };
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return set.contains(obj) && set2.contains(obj);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean containsAll(Collection collection) {
                return set.containsAll(collection) && set2.containsAll(collection);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean isEmpty() {
                return Collections.disjoint(set2, set);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                Iterator it = set.iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    if (set2.contains(it.next())) {
                        i3++;
                    }
                }
                return i3;
            }
        };
    }

    /* JADX INFO: renamed from: h */
    public static HashSet m80990h() {
        return new HashSet();
    }

    /* JADX INFO: renamed from: i */
    public static HashSet m80991i(int i3) {
        return new HashSet(Maps.m80699m(i3));
    }

    /* JADX INFO: renamed from: j */
    public static Set m80992j() {
        return Collections.newSetFromMap(Maps.m80661C());
    }

    /* JADX INFO: renamed from: k */
    public static LinkedHashSet m80993k() {
        return new LinkedHashSet();
    }

    /* JADX INFO: renamed from: l */
    public static LinkedHashSet m80994l(Iterable iterable) {
        if (iterable instanceof Collection) {
            return new LinkedHashSet((Collection) iterable);
        }
        LinkedHashSet linkedHashSetM80993k = m80993k();
        Iterables.m80385a(linkedHashSetM80993k, iterable);
        return linkedHashSetM80993k;
    }

    /* JADX INFO: renamed from: m */
    static boolean m80995m(Set set, Collection collection) {
        Preconditions.m79303q(collection);
        if (collection instanceof Multiset) {
            collection = ((Multiset) collection).mo79697i();
        }
        return (!(collection instanceof Set) || collection.size() <= set.size()) ? m80996n(set, collection.iterator()) : Iterators.m80415G(set.iterator(), collection);
    }

    /* JADX INFO: renamed from: n */
    static boolean m80996n(Set set, Iterator it) {
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= set.remove(it.next());
        }
        return zRemove;
    }

    /* JADX INFO: renamed from: o */
    public static SetView m80997o(final Set set, final Set set2) {
        Preconditions.m79304r(set, "set1");
        Preconditions.m79304r(set2, "set2");
        return new SetView<Object>() { // from class: com.google.common.collect.Sets.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.google.common.collect.Sets.SetView, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public UnmodifiableIterator iterator() {
                return new AbstractIterator<Object>() { // from class: com.google.common.collect.Sets.1.1

                    /* JADX INFO: renamed from: d */
                    final Iterator f87237d;

                    /* JADX INFO: renamed from: f */
                    final Iterator f87238f;

                    {
                        this.f87237d = set.iterator();
                        this.f87238f = set2.iterator();
                    }

                    @Override // com.google.common.collect.AbstractIterator
                    /* JADX INFO: renamed from: a */
                    protected Object mo79611a() {
                        if (this.f87237d.hasNext()) {
                            return this.f87237d.next();
                        }
                        while (this.f87238f.hasNext()) {
                            Object next = this.f87238f.next();
                            if (!set.contains(next)) {
                                return next;
                            }
                        }
                        return m79612b();
                    }
                };
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return set.contains(obj) || set2.contains(obj);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean isEmpty() {
                return set.isEmpty() && set2.isEmpty();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                int size = set.size();
                Iterator it = set2.iterator();
                while (it.hasNext()) {
                    if (!set.contains(it.next())) {
                        size++;
                    }
                }
                return size;
            }
        };
    }

    /* JADX INFO: renamed from: p */
    public static NavigableSet m80998p(NavigableSet navigableSet) {
        return ((navigableSet instanceof ImmutableCollection) || (navigableSet instanceof UnmodifiableNavigableSet)) ? navigableSet : new UnmodifiableNavigableSet(navigableSet);
    }
}
