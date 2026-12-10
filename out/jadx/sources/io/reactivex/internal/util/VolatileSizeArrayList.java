package io.reactivex.internal.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes11.dex */
public final class VolatileSizeArrayList<T> extends AtomicInteger implements List<T>, RandomAccess {

    /* JADX INFO: renamed from: b */
    final ArrayList f175069b;

    @Override // java.util.List
    public void add(int i3, Object obj) {
        this.f175069b.add(i3, obj);
        lazySet(this.f175069b.size());
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(Object obj) {
        boolean zAdd = this.f175069b.add(obj);
        lazySet(this.f175069b.size());
        return zAdd;
    }

    @Override // java.util.List
    public boolean addAll(int i3, Collection collection) {
        boolean zAddAll = this.f175069b.addAll(i3, collection);
        lazySet(this.f175069b.size());
        return zAddAll;
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection collection) {
        boolean zAddAll = this.f175069b.addAll(collection);
        lazySet(this.f175069b.size());
        return zAddAll;
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        this.f175069b.clear();
        lazySet(0);
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object obj) {
        return this.f175069b.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection collection) {
        return this.f175069b.containsAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public boolean equals(Object obj) {
        return obj instanceof VolatileSizeArrayList ? this.f175069b.equals(((VolatileSizeArrayList) obj).f175069b) : this.f175069b.equals(obj);
    }

    @Override // java.util.List
    public Object get(int i3) {
        return this.f175069b.get(i3);
    }

    @Override // java.util.List, java.util.Collection
    public int hashCode() {
        return this.f175069b.hashCode();
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        return this.f175069b.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return get() == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return this.f175069b.iterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        return this.f175069b.lastIndexOf(obj);
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return this.f175069b.listIterator();
    }

    @Override // java.util.List
    public ListIterator listIterator(int i3) {
        return this.f175069b.listIterator(i3);
    }

    @Override // java.util.List
    public Object remove(int i3) {
        Object objRemove = this.f175069b.remove(i3);
        lazySet(this.f175069b.size());
        return objRemove;
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        boolean zRemove = this.f175069b.remove(obj);
        lazySet(this.f175069b.size());
        return zRemove;
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection collection) {
        boolean zRemoveAll = this.f175069b.removeAll(collection);
        lazySet(this.f175069b.size());
        return zRemoveAll;
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection collection) {
        boolean zRetainAll = this.f175069b.retainAll(collection);
        lazySet(this.f175069b.size());
        return zRetainAll;
    }

    @Override // java.util.List
    public Object set(int i3, Object obj) {
        return this.f175069b.set(i3, obj);
    }

    @Override // java.util.List, java.util.Collection
    public int size() {
        return get();
    }

    @Override // java.util.List
    public List subList(int i3, int i4) {
        return this.f175069b.subList(i3, i4);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return this.f175069b.toArray();
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return this.f175069b.toArray(objArr);
    }

    @Override // java.util.concurrent.atomic.AtomicInteger
    public String toString() {
        return this.f175069b.toString();
    }
}
