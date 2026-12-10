package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ForwardingIterator<T> extends ForwardingObject implements Iterator<T> {
    protected ForwardingIterator() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.ForwardingObject
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public abstract Iterator mo79608I();

    @Override // java.util.Iterator
    public boolean hasNext() {
        return mo79608I().hasNext();
    }

    public Object next() {
        return mo79608I().next();
    }

    public void remove() {
        mo79608I().remove();
    }
}
