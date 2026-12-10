package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes13.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class CartesianList<E> extends AbstractList<List<E>> implements RandomAccess {

    /* JADX INFO: renamed from: b */
    private final transient ImmutableList f86471b;

    /* JADX INFO: renamed from: c */
    private final transient int[] f86472c;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public int m79764e(int i3, int i4) {
        return (i3 / this.f86472c[i4 + 1]) % ((List) this.f86471b.get(i4)).size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        if (!(obj instanceof List)) {
            return false;
        }
        List list = (List) obj;
        if (list.size() != this.f86471b.size()) {
            return false;
        }
        Iterator<E> it = list.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            if (!((List) this.f86471b.get(i3)).contains(it.next())) {
                return false;
            }
            i3++;
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public ImmutableList get(final int i3) {
        Preconditions.m79301o(i3, size());
        return new ImmutableList<E>() { // from class: com.google.common.collect.CartesianList.1
            @Override // java.util.List
            public Object get(int i4) {
                Preconditions.m79301o(i4, size());
                return ((List) CartesianList.this.f86471b.get(i4)).get(CartesianList.this.m79764e(i3, i4));
            }

            @Override // com.google.common.collect.ImmutableCollection
            /* JADX INFO: renamed from: j */
            boolean mo79766j() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return CartesianList.this.f86471b.size();
            }
        };
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof List)) {
            return -1;
        }
        List list = (List) obj;
        if (list.size() != this.f86471b.size()) {
            return -1;
        }
        ListIterator<E> listIterator = list.listIterator();
        int i3 = 0;
        while (listIterator.hasNext()) {
            int iNextIndex = listIterator.nextIndex();
            int iIndexOf = ((List) this.f86471b.get(iNextIndex)).indexOf(listIterator.next());
            if (iIndexOf == -1) {
                return -1;
            }
            i3 += iIndexOf * this.f86472c[iNextIndex + 1];
        }
        return i3;
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        if (!(obj instanceof List)) {
            return -1;
        }
        List list = (List) obj;
        if (list.size() != this.f86471b.size()) {
            return -1;
        }
        ListIterator<E> listIterator = list.listIterator();
        int i3 = 0;
        while (listIterator.hasNext()) {
            int iNextIndex = listIterator.nextIndex();
            int iLastIndexOf = ((List) this.f86471b.get(iNextIndex)).lastIndexOf(listIterator.next());
            if (iLastIndexOf == -1) {
                return -1;
            }
            i3 += iLastIndexOf * this.f86472c[iNextIndex + 1];
        }
        return i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f86472c[0];
    }
}
