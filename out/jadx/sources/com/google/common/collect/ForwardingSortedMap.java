package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import java.util.Comparator;
import java.util.SortedMap;

/* JADX INFO: loaded from: classes11.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ForwardingSortedMap<K, V> extends ForwardingMap<K, V> implements SortedMap<K, V> {

    /* JADX INFO: loaded from: classes3.dex */
    @Beta
    protected class StandardKeySet extends Maps.SortedKeySet<K, V> {
    }

    protected ForwardingSortedMap() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.ForwardingMap
    /* JADX INFO: renamed from: G */
    public abstract SortedMap mo80088M();

    @Override // java.util.SortedMap
    public Comparator comparator() {
        return mo80088M().comparator();
    }

    @Override // java.util.SortedMap
    public Object firstKey() {
        return mo80088M().firstKey();
    }

    @Override // java.util.SortedMap
    public SortedMap headMap(Object obj) {
        return mo80088M().headMap(obj);
    }

    @Override // java.util.SortedMap
    public Object lastKey() {
        return mo80088M().lastKey();
    }

    @Override // java.util.SortedMap
    public SortedMap subMap(Object obj, Object obj2) {
        return mo80088M().subMap(obj, obj2);
    }

    @Override // java.util.SortedMap
    public SortedMap tailMap(Object obj) {
        return mo80088M().tailMap(obj);
    }
}
