package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes9.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
public abstract class ForwardingNavigableSet<E> extends ForwardingSortedSet<E> implements NavigableSet<E> {

    /* JADX INFO: loaded from: classes10.dex */
    @Beta
    protected class StandardDescendingSet extends Sets.DescendingSet<E> {
    }

    protected ForwardingNavigableSet() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.ForwardingSortedSet
    /* JADX INFO: renamed from: N */
    public abstract NavigableSet mo80088M();

    /* JADX INFO: renamed from: O */
    protected SortedSet m80090O(Object obj) {
        return headSet(obj, false);
    }

    /* JADX INFO: renamed from: P */
    protected SortedSet m80091P(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    /* JADX INFO: renamed from: R */
    protected SortedSet m80092R(Object obj) {
        return tailSet(obj, true);
    }

    @Override // java.util.NavigableSet
    public Object ceiling(Object obj) {
        return mo80088M().ceiling(obj);
    }

    @Override // java.util.NavigableSet
    public Iterator descendingIterator() {
        return mo80088M().descendingIterator();
    }

    @Override // java.util.NavigableSet
    public NavigableSet descendingSet() {
        return mo80088M().descendingSet();
    }

    @Override // java.util.NavigableSet
    public Object floor(Object obj) {
        return mo80088M().floor(obj);
    }

    @Override // java.util.NavigableSet
    public NavigableSet headSet(Object obj, boolean z2) {
        return mo80088M().headSet(obj, z2);
    }

    @Override // java.util.NavigableSet
    public Object higher(Object obj) {
        return mo80088M().higher(obj);
    }

    @Override // java.util.NavigableSet
    public Object lower(Object obj) {
        return mo80088M().lower(obj);
    }

    @Override // java.util.NavigableSet
    public Object pollFirst() {
        return mo80088M().pollFirst();
    }

    @Override // java.util.NavigableSet
    public Object pollLast() {
        return mo80088M().pollLast();
    }

    @Override // java.util.NavigableSet
    public NavigableSet subSet(Object obj, boolean z2, Object obj2, boolean z3) {
        return mo80088M().subSet(obj, z2, obj2, z3);
    }

    @Override // java.util.NavigableSet
    public NavigableSet tailSet(Object obj, boolean z2) {
        return mo80088M().tailSet(obj, z2);
    }
}
