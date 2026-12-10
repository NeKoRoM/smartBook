package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes8.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
abstract class AbstractIndexedListIterator<E> extends UnmodifiableListIterator<E> {

    /* JADX INFO: renamed from: b */
    private final int f86368b;

    /* JADX INFO: renamed from: c */
    private int f86369c;

    protected AbstractIndexedListIterator(int i3) {
        this(i3, 0);
    }

    protected AbstractIndexedListIterator(int i3, int i4) {
        Preconditions.m79306t(i4, i3);
        this.f86368b = i3;
        this.f86369c = i4;
    }

    /* JADX INFO: renamed from: a */
    protected abstract Object mo79609a(int i3);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f86369c < this.f86368b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f86369c > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i3 = this.f86369c;
        this.f86369c = i3 + 1;
        return mo79609a(i3);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f86369c;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i3 = this.f86369c - 1;
        this.f86369c = i3;
        return mo79609a(i3);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f86369c - 1;
    }
}
