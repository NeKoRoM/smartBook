package com.yandex.mobile.ads.impl;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import javax.annotation.CheckForNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.go */
/* JADX INFO: loaded from: classes6.dex */
class C21682go<E> extends AbstractCollection<E> {

    /* JADX INFO: renamed from: b */
    final Collection<E> f152865b;

    /* JADX INFO: renamed from: c */
    final vd1<? super E> f152866c;

    C21682go(Collection<E> collection, vd1<? super E> vd1Var) {
        this.f152865b = collection;
        this.f152866c = vd1Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(E e3) {
        if (this.f152866c.apply(e3)) {
            return this.f152865b.add(e3);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection<? extends E> collection) {
        Iterator<? extends E> it = collection.iterator();
        while (it.hasNext()) {
            if (!this.f152866c.apply(it.next())) {
                throw new IllegalArgumentException();
            }
        }
        return this.f152865b.addAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        ul0.m141475a(this.f152865b, this.f152866c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(@CheckForNull Object obj) {
        Collection<E> collection = this.f152865b;
        collection.getClass();
        try {
            if (collection.contains(obj)) {
                return this.f152866c.apply(obj);
            }
            return false;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean containsAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        Collection<E> collection = this.f152865b;
        vd1<? super E> vd1Var = this.f152866c;
        Iterator<T> it = collection.iterator();
        if (vd1Var == null) {
            throw new NullPointerException("predicate");
        }
        boolean z2 = false;
        int i3 = 0;
        while (it.hasNext()) {
            if (vd1Var.apply((Object) it.next())) {
                if (i3 == -1) {
                    break;
                }
                z2 = true;
                break;
            }
            i3++;
        }
        return !z2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<E> iterator() {
        Iterator<E> it = this.f152865b.iterator();
        vd1<? super E> vd1Var = this.f152866c;
        it.getClass();
        vd1Var.getClass();
        return new vl0(it, vd1Var);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(@CheckForNull Object obj) {
        return contains(obj) && this.f152865b.remove(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection<?> collection) {
        Iterator<E> it = this.f152865b.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            E next = it.next();
            if (this.f152866c.apply(next) && collection.contains(next)) {
                it.remove();
                z2 = true;
            }
        }
        return z2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection<?> collection) {
        Iterator<E> it = this.f152865b.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            E next = it.next();
            if (this.f152866c.apply(next) && !collection.contains(next)) {
                it.remove();
                z2 = true;
            }
        }
        return z2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        Iterator<E> it = this.f152865b.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            if (this.f152866c.apply(it.next())) {
                i3++;
            }
        }
        return i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        Iterator<E> it = iterator();
        ArrayList arrayList = new ArrayList();
        while (true) {
            AbstractC21893k abstractC21893k = (AbstractC21893k) it;
            if (!abstractC21893k.hasNext()) {
                return arrayList.toArray();
            }
            arrayList.add(abstractC21893k.next());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        Iterator<E> it = iterator();
        ArrayList arrayList = new ArrayList();
        while (true) {
            AbstractC21893k abstractC21893k = (AbstractC21893k) it;
            if (!abstractC21893k.hasNext()) {
                return (T[]) arrayList.toArray(tArr);
            }
            arrayList.add(abstractC21893k.next());
        }
    }
}
