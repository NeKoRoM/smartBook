package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
abstract class DescendingMultiset<E> extends ForwardingMultiset<E> implements SortedMultiset<E> {

    /* JADX INFO: renamed from: b */
    private transient Comparator f86572b;

    /* JADX INFO: renamed from: c */
    private transient NavigableSet f86573c;

    /* JADX INFO: renamed from: d */
    private transient Set f86574d;

    DescendingMultiset() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.ForwardingCollection
    /* JADX INFO: renamed from: I */
    public Multiset mo80088M() {
        return mo79715N();
    }

    /* JADX INFO: renamed from: L */
    Set m79990L() {
        return new Multisets.EntrySet<E>() { // from class: com.google.common.collect.DescendingMultiset.1EntrySetImpl
            @Override // com.google.common.collect.Multisets.EntrySet
            /* JADX INFO: renamed from: g */
            Multiset mo79699g() {
                return DescendingMultiset.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return DescendingMultiset.this.mo79714M();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return DescendingMultiset.this.mo79715N().entrySet().size();
            }
        };
    }

    /* JADX INFO: renamed from: M */
    abstract Iterator mo79714M();

    /* JADX INFO: renamed from: N */
    abstract SortedMultiset mo79715N();

    @Override // com.google.common.collect.SortedMultiset
    /* JADX INFO: renamed from: T1 */
    public SortedMultiset mo79979T1(Object obj, BoundType boundType) {
        return mo79715N().mo79985y0(obj, boundType).mo79712r();
    }

    @Override // com.google.common.collect.SortedMultiset, com.google.common.collect.SortedIterable
    public Comparator comparator() {
        Comparator comparator = this.f86572b;
        if (comparator != null) {
            return comparator;
        }
        Ordering orderingMo79730m = Ordering.m80902b(mo79715N().comparator()).mo79730m();
        this.f86572b = orderingMo79730m;
        return orderingMo79730m;
    }

    @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.Multiset
    public Set entrySet() {
        Set set = this.f86574d;
        if (set != null) {
            return set;
        }
        Set setM79990L = m79990L();
        this.f86574d = setM79990L;
        return setM79990L;
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry firstEntry() {
        return mo79715N().lastEntry();
    }

    @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.Multiset
    /* JADX INFO: renamed from: i */
    public NavigableSet mo79697i() {
        NavigableSet navigableSet = this.f86573c;
        if (navigableSet != null) {
            return navigableSet;
        }
        SortedMultisets.NavigableElementSet navigableElementSet = new SortedMultisets.NavigableElementSet(this);
        this.f86573c = navigableElementSet;
        return navigableElementSet;
    }

    @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return Multisets.m80830i(this);
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry lastEntry() {
        return mo79715N().firstEntry();
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry pollFirstEntry() {
        return mo79715N().pollLastEntry();
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry pollLastEntry() {
        return mo79715N().pollFirstEntry();
    }

    @Override // com.google.common.collect.SortedMultiset
    /* JADX INFO: renamed from: r */
    public SortedMultiset mo79712r() {
        return mo79715N();
    }

    @Override // com.google.common.collect.SortedMultiset
    /* JADX INFO: renamed from: s1 */
    public SortedMultiset mo79713s1(Object obj, BoundType boundType, Object obj2, BoundType boundType2) {
        return mo79715N().mo79713s1(obj2, boundType2, obj, boundType).mo79712r();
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
        return entrySet().toString();
    }

    @Override // com.google.common.collect.SortedMultiset
    /* JADX INFO: renamed from: y0 */
    public SortedMultiset mo79985y0(Object obj, BoundType boundType) {
        return mo79715N().mo79979T1(obj, boundType).mo79712r();
    }
}
