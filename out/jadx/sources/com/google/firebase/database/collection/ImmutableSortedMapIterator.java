package com.google.firebase.database.collection;

import java.util.AbstractMap;
import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.EmptyStackException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public class ImmutableSortedMapIterator<K, V> implements Iterator<Map.Entry<K, V>> {

    /* JADX INFO: renamed from: b */
    private final ArrayDeque f90087b = new ArrayDeque();

    /* JADX INFO: renamed from: c */
    private final boolean f90088c;

    ImmutableSortedMapIterator(LLRBNode lLRBNode, Object obj, Comparator comparator, boolean z2) {
        this.f90088c = z2;
        while (!lLRBNode.isEmpty()) {
            int iCompare = obj != null ? z2 ? comparator.compare(obj, lLRBNode.getKey()) : comparator.compare(lLRBNode.getKey(), obj) : 1;
            if (iCompare < 0) {
                lLRBNode = z2 ? lLRBNode.getLeft() : lLRBNode.getRight();
            } else if (iCompare == 0) {
                this.f90087b.push((LLRBValueNode) lLRBNode);
                return;
            } else {
                this.f90087b.push((LLRBValueNode) lLRBNode);
                lLRBNode = z2 ? lLRBNode.getRight() : lLRBNode.getLeft();
            }
        }
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Map.Entry next() {
        try {
            LLRBValueNode lLRBValueNode = (LLRBValueNode) this.f90087b.pop();
            AbstractMap.SimpleEntry simpleEntry = new AbstractMap.SimpleEntry(lLRBValueNode.getKey(), lLRBValueNode.getValue());
            if (this.f90088c) {
                for (LLRBNode left = lLRBValueNode.getLeft(); !left.isEmpty(); left = left.getRight()) {
                    this.f90087b.push((LLRBValueNode) left);
                }
            } else {
                for (LLRBNode right = lLRBValueNode.getRight(); !right.isEmpty(); right = right.getLeft()) {
                    this.f90087b.push((LLRBValueNode) right);
                }
            }
            return simpleEntry;
        } catch (EmptyStackException unused) {
            throw new NoSuchElementException();
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f90087b.size() > 0;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("remove called on immutable collection");
    }
}
