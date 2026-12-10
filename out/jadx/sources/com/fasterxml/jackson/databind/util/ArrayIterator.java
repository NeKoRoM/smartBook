package com.fasterxml.jackson.databind.util;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes8.dex */
public class ArrayIterator<T> implements Iterator<T>, Iterable<T> {

    /* JADX INFO: renamed from: b */
    private final Object[] f71506b;

    /* JADX INFO: renamed from: c */
    private int f71507c = 0;

    public ArrayIterator(Object[] objArr) {
        this.f71506b = objArr;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f71507c < this.f71506b.length;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i3 = this.f71507c;
        Object[] objArr = this.f71506b;
        if (i3 >= objArr.length) {
            throw new NoSuchElementException();
        }
        this.f71507c = i3 + 1;
        return objArr[i3];
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }
}
