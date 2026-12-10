package com.google.android.gms.internal.mlkit_language_id_bundled;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes10.dex */
abstract class zbe extends zbl {
    private final int zba;
    private int zbb;

    protected zbe(int i3, int i4) {
        zbc.zbb(i4, i3, "index");
        this.zba = i3;
        this.zbb = i4;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.zbb < this.zba;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.zbb > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i3 = this.zbb;
        this.zbb = i3 + 1;
        return zba(i3);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.zbb;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i3 = this.zbb - 1;
        this.zbb = i3;
        return zba(i3);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.zbb - 1;
    }

    protected abstract Object zba(int i3);
}
