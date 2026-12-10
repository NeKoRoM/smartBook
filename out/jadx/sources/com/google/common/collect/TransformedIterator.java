package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
abstract class TransformedIterator<F, T> implements Iterator<T> {

    /* JADX INFO: renamed from: b */
    final Iterator f87371b;

    TransformedIterator(Iterator it) {
        this.f87371b = (Iterator) Preconditions.m79303q(it);
    }

    /* JADX INFO: renamed from: a */
    abstract Object mo79727a(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f87371b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return mo79727a(this.f87371b.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f87371b.remove();
    }
}
