package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Preconditions;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.applovin.impl.c */
/* JADX INFO: loaded from: classes12.dex */
abstract class AbstractC4232c extends AbstractC4884qp {

    /* JADX INFO: renamed from: a */
    private final int f53499a;

    /* JADX INFO: renamed from: b */
    private int f53500b;

    protected AbstractC4232c(int i3, int i4) {
        Preconditions.checkPositionIndex(i4, i3);
        this.f53499a = i3;
        this.f53500b = i4;
    }

    /* JADX INFO: renamed from: a */
    protected abstract Object mo46740a(int i3);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f53500b < this.f53499a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f53500b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i3 = this.f53500b;
        this.f53500b = i3 + 1;
        return mo46740a(i3);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f53500b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i3 = this.f53500b - 1;
        this.f53500b = i3;
        return mo46740a(i3);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f53500b - 1;
    }
}
