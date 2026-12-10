package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.UnmodifiableIterator;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@ElementTypesAreNonnullByDefault
class MapIteratorCache<K, V> {

    /* JADX INFO: renamed from: a */
    private final Map f87580a;

    /* JADX INFO: renamed from: b */
    private volatile transient Map.Entry f87581b;

    /* JADX INFO: renamed from: c */
    final boolean m81350c(Object obj) {
        return mo81352e(obj) != null || this.f87580a.containsKey(obj);
    }

    /* JADX INFO: renamed from: d */
    Object mo81351d(Object obj) {
        Preconditions.m79303q(obj);
        Object objMo81352e = mo81352e(obj);
        return objMo81352e == null ? m81353f(obj) : objMo81352e;
    }

    /* JADX INFO: renamed from: e */
    Object mo81352e(Object obj) {
        Map.Entry entry = this.f87581b;
        if (entry == null || entry.getKey() != obj) {
            return null;
        }
        return entry.getValue();
    }

    /* JADX INFO: renamed from: f */
    final Object m81353f(Object obj) {
        Preconditions.m79303q(obj);
        return this.f87580a.get(obj);
    }

    /* JADX INFO: renamed from: g */
    final Set m81354g() {
        return new AbstractSet<K>() { // from class: com.google.common.graph.MapIteratorCache.1
            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public UnmodifiableIterator iterator() {
                final Iterator<Map.Entry<K, V>> it = MapIteratorCache.this.f87580a.entrySet().iterator();
                return new UnmodifiableIterator<K>() { // from class: com.google.common.graph.MapIteratorCache.1.1
                    @Override // java.util.Iterator
                    public boolean hasNext() {
                        return it.hasNext();
                    }

                    @Override // java.util.Iterator
                    public Object next() {
                        Map.Entry entry = (Map.Entry) it.next();
                        MapIteratorCache.this.f87581b = entry;
                        return entry.getKey();
                    }
                };
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return MapIteratorCache.this.m81350c(obj);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return MapIteratorCache.this.f87580a.size();
            }
        };
    }
}
