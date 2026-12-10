package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Comparator;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes14.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ForwardingSortedSet<E> extends ForwardingSet<E> implements SortedSet<E> {
    protected ForwardingSortedSet() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.ForwardingSet
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public abstract SortedSet mo79608I();

    @Override // java.util.SortedSet
    public Comparator comparator() {
        return mo79608I().comparator();
    }

    @Override // java.util.SortedSet
    public Object first() {
        return mo79608I().first();
    }

    @Override // java.util.SortedSet
    public SortedSet headSet(Object obj) {
        return mo79608I().headSet(obj);
    }

    @Override // java.util.SortedSet
    public Object last() {
        return mo79608I().last();
    }

    @Override // java.util.SortedSet
    public SortedSet subSet(Object obj, Object obj2) {
        return mo79608I().subSet(obj, obj2);
    }

    @Override // java.util.SortedSet
    public SortedSet tailSet(Object obj) {
        return mo79608I().tailSet(obj);
    }
}
