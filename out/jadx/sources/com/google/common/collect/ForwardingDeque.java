package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import java.util.Deque;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
public abstract class ForwardingDeque<E> extends ForwardingQueue<E> implements Deque<E> {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.ForwardingQueue
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public abstract Deque mo79608I();

    @Override // java.util.Deque
    public void addFirst(Object obj) {
        mo80088M().addFirst(obj);
    }

    @Override // java.util.Deque
    public void addLast(Object obj) {
        mo80088M().addLast(obj);
    }

    @Override // java.util.Deque
    public Iterator descendingIterator() {
        return mo80088M().descendingIterator();
    }

    @Override // java.util.Deque
    public Object getFirst() {
        return mo80088M().getFirst();
    }

    @Override // java.util.Deque
    public Object getLast() {
        return mo80088M().getLast();
    }

    @Override // java.util.Deque
    public boolean offerFirst(Object obj) {
        return mo80088M().offerFirst(obj);
    }

    @Override // java.util.Deque
    public boolean offerLast(Object obj) {
        return mo80088M().offerLast(obj);
    }

    @Override // java.util.Deque
    public Object peekFirst() {
        return mo80088M().peekFirst();
    }

    @Override // java.util.Deque
    public Object peekLast() {
        return mo80088M().peekLast();
    }

    @Override // java.util.Deque
    public Object pollFirst() {
        return mo80088M().pollFirst();
    }

    @Override // java.util.Deque
    public Object pollLast() {
        return mo80088M().pollLast();
    }

    @Override // java.util.Deque
    public Object pop() {
        return mo80088M().pop();
    }

    @Override // java.util.Deque
    public void push(Object obj) {
        mo80088M().push(obj);
    }

    @Override // java.util.Deque
    public Object removeFirst() {
        return mo80088M().removeFirst();
    }

    @Override // java.util.Deque
    public boolean removeFirstOccurrence(Object obj) {
        return mo80088M().removeFirstOccurrence(obj);
    }

    @Override // java.util.Deque
    public Object removeLast() {
        return mo80088M().removeLast();
    }

    @Override // java.util.Deque
    public boolean removeLastOccurrence(Object obj) {
        return mo80088M().removeLastOccurrence(obj);
    }
}
