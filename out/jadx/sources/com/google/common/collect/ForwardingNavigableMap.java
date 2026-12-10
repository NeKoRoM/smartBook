package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes13.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
public abstract class ForwardingNavigableMap<K, V> extends ForwardingSortedMap<K, V> implements NavigableMap<K, V> {

    /* JADX INFO: loaded from: classes4.dex */
    @Beta
    protected class StandardDescendingMap extends Maps.DescendingMap<K, V> {

        /* JADX INFO: renamed from: f */
        final /* synthetic */ ForwardingNavigableMap f86624f;

        @Override // com.google.common.collect.Maps.DescendingMap
        /* JADX INFO: renamed from: H */
        protected Iterator mo79701H() {
            return new Iterator<Map.Entry<K, V>>() { // from class: com.google.common.collect.ForwardingNavigableMap.StandardDescendingMap.1

                /* JADX INFO: renamed from: b */
                private Map.Entry f86625b = null;

                /* JADX INFO: renamed from: c */
                private Map.Entry f86626c;

                {
                    this.f86626c = StandardDescendingMap.this.mo79702I().lastEntry();
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Iterator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public Map.Entry next() {
                    Map.Entry entry = this.f86626c;
                    if (entry == null) {
                        throw new NoSuchElementException();
                    }
                    this.f86625b = entry;
                    this.f86626c = StandardDescendingMap.this.mo79702I().lowerEntry(this.f86626c.getKey());
                    return entry;
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return this.f86626c != null;
                }

                @Override // java.util.Iterator
                public void remove() {
                    if (this.f86625b == null) {
                        throw new IllegalStateException("no calls to next() since the last call to remove()");
                    }
                    StandardDescendingMap.this.mo79702I().remove(this.f86625b.getKey());
                    this.f86625b = null;
                }
            };
        }

        @Override // com.google.common.collect.Maps.DescendingMap
        /* JADX INFO: renamed from: I */
        NavigableMap mo79702I() {
            return this.f86624f;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @Beta
    protected class StandardNavigableKeySet extends Maps.NavigableKeySet<K, V> {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.ForwardingSortedMap
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public abstract NavigableMap mo80088M();

    @Override // java.util.NavigableMap
    public Map.Entry ceilingEntry(Object obj) {
        return mo80088M().ceilingEntry(obj);
    }

    @Override // java.util.NavigableMap
    public Object ceilingKey(Object obj) {
        return mo80088M().ceilingKey(obj);
    }

    @Override // java.util.NavigableMap
    public NavigableSet descendingKeySet() {
        return mo80088M().descendingKeySet();
    }

    @Override // java.util.NavigableMap
    public NavigableMap descendingMap() {
        return mo80088M().descendingMap();
    }

    @Override // java.util.NavigableMap
    public Map.Entry firstEntry() {
        return mo80088M().firstEntry();
    }

    @Override // java.util.NavigableMap
    public Map.Entry floorEntry(Object obj) {
        return mo80088M().floorEntry(obj);
    }

    @Override // java.util.NavigableMap
    public Object floorKey(Object obj) {
        return mo80088M().floorKey(obj);
    }

    @Override // java.util.NavigableMap
    public NavigableMap headMap(Object obj, boolean z2) {
        return mo80088M().headMap(obj, z2);
    }

    @Override // java.util.NavigableMap
    public Map.Entry higherEntry(Object obj) {
        return mo80088M().higherEntry(obj);
    }

    @Override // java.util.NavigableMap
    public Object higherKey(Object obj) {
        return mo80088M().higherKey(obj);
    }

    @Override // java.util.NavigableMap
    public Map.Entry lastEntry() {
        return mo80088M().lastEntry();
    }

    @Override // java.util.NavigableMap
    public Map.Entry lowerEntry(Object obj) {
        return mo80088M().lowerEntry(obj);
    }

    @Override // java.util.NavigableMap
    public Object lowerKey(Object obj) {
        return mo80088M().lowerKey(obj);
    }

    @Override // java.util.NavigableMap
    public NavigableSet navigableKeySet() {
        return mo80088M().navigableKeySet();
    }

    @Override // java.util.NavigableMap
    public Map.Entry pollFirstEntry() {
        return mo80088M().pollFirstEntry();
    }

    @Override // java.util.NavigableMap
    public Map.Entry pollLastEntry() {
        return mo80088M().pollLastEntry();
    }

    @Override // java.util.NavigableMap
    public NavigableMap subMap(Object obj, boolean z2, Object obj2, boolean z3) {
        return mo80088M().subMap(obj, z2, obj2, z3);
    }

    @Override // java.util.NavigableMap
    public NavigableMap tailMap(Object obj, boolean z2) {
        return mo80088M().tailMap(obj, z2);
    }
}
