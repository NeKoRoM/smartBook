package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Queue;

/* JADX INFO: loaded from: classes14.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ForwardingQueue<E> extends ForwardingCollection<E> implements Queue<E> {
    protected ForwardingQueue() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.ForwardingCollection
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public abstract Queue mo79608I();

    @Override // java.util.Queue
    public Object element() {
        return mo80088M().element();
    }

    public boolean offer(Object obj) {
        return mo80088M().offer(obj);
    }

    @Override // java.util.Queue
    public Object peek() {
        return mo80088M().peek();
    }

    @Override // java.util.Queue
    public Object poll() {
        return mo80088M().poll();
    }

    @Override // java.util.Queue
    public Object remove() {
        return mo80088M().remove();
    }
}
