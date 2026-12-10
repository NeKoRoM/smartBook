package com.google.firebase.database.collection;

import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class ImmutableSortedSet<T> implements Iterable<T> {

    /* JADX INFO: renamed from: b */
    private final ImmutableSortedMap f90089b;

    /* JADX INFO: loaded from: classes14.dex */
    private static class WrappedEntryIterator<T> implements Iterator<T> {

        /* JADX INFO: renamed from: b */
        final Iterator f90090b;

        public WrappedEntryIterator(Iterator it) {
            this.f90090b = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f90090b.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return ((Map.Entry) this.f90090b.next()).getKey();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f90090b.remove();
        }
    }

    private ImmutableSortedSet(ImmutableSortedMap immutableSortedMap) {
        this.f90089b = immutableSortedMap;
    }

    public ImmutableSortedSet(List list, Comparator comparator) {
        this.f90089b = ImmutableSortedMap.Builder.m83849b(list, Collections.emptyMap(), ImmutableSortedMap.Builder.m83852e(), comparator);
    }

    /* JADX INFO: renamed from: M0 */
    public Iterator m83856M0() {
        return new WrappedEntryIterator(this.f90089b.mo83837M0());
    }

    /* JADX INFO: renamed from: b */
    public Object m83857b() {
        return this.f90089b.mo83841e();
    }

    /* JADX INFO: renamed from: d */
    public Object m83858d() {
        return this.f90089b.mo83842f();
    }

    /* JADX INFO: renamed from: e */
    public Object m83859e(Object obj) {
        return this.f90089b.mo83843g(obj);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ImmutableSortedSet) {
            return this.f90089b.equals(((ImmutableSortedSet) obj).f90089b);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public ImmutableSortedSet m83860f(Object obj) {
        return new ImmutableSortedSet(this.f90089b.mo83845j(obj, null));
    }

    /* JADX INFO: renamed from: g */
    public ImmutableSortedSet m83861g(Object obj) {
        ImmutableSortedMap immutableSortedMapMo83846k = this.f90089b.mo83846k(obj);
        return immutableSortedMapMo83846k == this.f90089b ? this : new ImmutableSortedSet(immutableSortedMapMo83846k);
    }

    public int hashCode() {
        return this.f90089b.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new WrappedEntryIterator(this.f90089b.iterator());
    }
}
