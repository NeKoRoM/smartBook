package com.yandex.mobile.ads.impl;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.j */
/* JADX INFO: loaded from: classes10.dex */
abstract class AbstractC21825j<E> extends a12<E> {

    /* JADX INFO: renamed from: b */
    private final int f153981b;

    /* JADX INFO: renamed from: c */
    private int f153982c;

    protected AbstractC21825j(int i3, int i4) {
        ud1.m141399b(i4, i3);
        this.f153981b = i3;
        this.f153982c = i4;
    }

    /* JADX INFO: renamed from: a */
    protected abstract E mo137632a(int i3);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f153982c < this.f153981b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f153982c > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final E next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i3 = this.f153982c;
        this.f153982c = i3 + 1;
        return mo137632a(i3);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f153982c;
    }

    @Override // java.util.ListIterator
    public final E previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i3 = this.f153982c - 1;
        this.f153982c = i3;
        return mo137632a(i3);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f153982c - 1;
    }
}
