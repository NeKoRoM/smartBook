package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes8.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ForwardingListIterator<E> extends ForwardingIterator<E> implements ListIterator<E> {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.ForwardingIterator
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public abstract ListIterator mo79608I();

    @Override // java.util.ListIterator
    public void add(Object obj) {
        mo79608I().add(obj);
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return mo79608I().hasPrevious();
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return mo79608I().nextIndex();
    }

    @Override // java.util.ListIterator
    public Object previous() {
        return mo79608I().previous();
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return mo79608I().previousIndex();
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        mo79608I().set(obj);
    }
}
