package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes3.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
abstract class TransformedListIterator<F, T> extends TransformedIterator<F, T> implements ListIterator<T> {
    TransformedListIterator(ListIterator listIterator) {
        super(listIterator);
    }

    /* JADX INFO: renamed from: b */
    private ListIterator m81101b() {
        return Iterators.m80426d(this.f87371b);
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return m81101b().hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return m81101b().nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return mo79727a(m81101b().previous());
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return m81101b().previousIndex();
    }

    public void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
