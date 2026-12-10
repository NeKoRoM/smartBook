package com.google.common.graph;

import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
final class MapRetrievalCache<K, V> extends MapIteratorCache<K, V> {

    /* JADX INFO: renamed from: c */
    private volatile transient CacheEntry f87585c;

    /* JADX INFO: renamed from: d */
    private volatile transient CacheEntry f87586d;

    private static final class CacheEntry<K, V> {

        /* JADX INFO: renamed from: a */
        final Object f87587a;

        /* JADX INFO: renamed from: b */
        final Object f87588b;

        CacheEntry(Object obj, Object obj2) {
            this.f87587a = obj;
            this.f87588b = obj2;
        }
    }

    /* JADX INFO: renamed from: h */
    private void m81356h(CacheEntry cacheEntry) {
        this.f87586d = this.f87585c;
        this.f87585c = cacheEntry;
    }

    /* JADX INFO: renamed from: i */
    private void m81357i(Object obj, Object obj2) {
        m81356h(new CacheEntry(obj, obj2));
    }

    @Override // com.google.common.graph.MapIteratorCache
    /* JADX INFO: renamed from: d */
    Object mo81351d(Object obj) {
        Preconditions.m79303q(obj);
        Object objMo81352e = mo81352e(obj);
        if (objMo81352e != null) {
            return objMo81352e;
        }
        Object objM81353f = m81353f(obj);
        if (objM81353f != null) {
            m81357i(obj, objM81353f);
        }
        return objM81353f;
    }

    @Override // com.google.common.graph.MapIteratorCache
    /* JADX INFO: renamed from: e */
    Object mo81352e(Object obj) {
        Object objMo81352e = super.mo81352e(obj);
        if (objMo81352e != null) {
            return objMo81352e;
        }
        CacheEntry cacheEntry = this.f87585c;
        if (cacheEntry != null && cacheEntry.f87587a == obj) {
            return cacheEntry.f87588b;
        }
        CacheEntry cacheEntry2 = this.f87586d;
        if (cacheEntry2 == null || cacheEntry2.f87587a != obj) {
            return null;
        }
        m81356h(cacheEntry2);
        return cacheEntry2.f87588b;
    }
}
