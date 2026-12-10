package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
abstract class AbstractMultiset<E> extends AbstractCollection<E> implements Multiset<E> {

    /* JADX INFO: renamed from: b */
    private transient Set f86427b;

    /* JADX INFO: renamed from: c */
    private transient Set f86428c;

    /* JADX INFO: loaded from: classes10.dex */
    class ElementSet extends Multisets.ElementSet<E> {
        ElementSet() {
        }

        @Override // com.google.common.collect.Multisets.ElementSet
        /* JADX INFO: renamed from: g */
        Multiset mo79698g() {
            return AbstractMultiset.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return AbstractMultiset.this.mo79682f();
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    class EntrySet extends Multisets.EntrySet<E> {
        EntrySet() {
        }

        @Override // com.google.common.collect.Multisets.EntrySet
        /* JADX INFO: renamed from: g */
        Multiset mo79699g() {
            return AbstractMultiset.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return AbstractMultiset.this.mo79683g();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return AbstractMultiset.this.mo79681e();
        }
    }

    AbstractMultiset() {
    }

    /* JADX INFO: renamed from: X0 */
    public int mo79680X0(Object obj, int i3) {
        return Multisets.m80834m(this, obj, i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        mo79686q(obj, 1);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        return Multisets.m80824c(this, collection);
    }

    /* JADX INFO: renamed from: b */
    Set mo79695b() {
        return new ElementSet();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
    public boolean contains(Object obj) {
        return mo79679R1(obj) > 0;
    }

    /* JADX INFO: renamed from: d */
    Set mo79696d() {
        return new EntrySet();
    }

    /* JADX INFO: renamed from: e */
    abstract int mo79681e();

    @Override // com.google.common.collect.Multiset
    public Set entrySet() {
        Set set = this.f86428c;
        if (set != null) {
            return set;
        }
        Set setMo79696d = mo79696d();
        this.f86428c = setMo79696d;
        return setMo79696d;
    }

    @Override // java.util.Collection, com.google.common.collect.Multiset
    public final boolean equals(Object obj) {
        return Multisets.m80827f(this, obj);
    }

    /* JADX INFO: renamed from: f */
    abstract Iterator mo79682f();

    /* JADX INFO: renamed from: g */
    abstract Iterator mo79683g();

    @Override // java.util.Collection, com.google.common.collect.Multiset
    public final int hashCode() {
        return entrySet().hashCode();
    }

    @Override // com.google.common.collect.Multiset
    /* JADX INFO: renamed from: i */
    public Set mo79697i() {
        Set set = this.f86427b;
        if (set != null) {
            return set;
        }
        Set setMo79695b = mo79695b();
        this.f86427b = setMo79695b;
        return setMo79695b;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return entrySet().isEmpty();
    }

    /* JADX INFO: renamed from: q */
    public int mo79686q(Object obj, int i3) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: r0 */
    public boolean mo79687r0(Object obj, int i3, int i4) {
        return Multisets.m80835n(this, obj, i3, i4);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
    public final boolean remove(Object obj) {
        return mo79688w1(obj, 1) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        return Multisets.m80832k(this, collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return Multisets.m80833l(this, collection);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return entrySet().toString();
    }

    /* JADX INFO: renamed from: w1 */
    public int mo79688w1(Object obj, int i3) {
        throw new UnsupportedOperationException();
    }
}
