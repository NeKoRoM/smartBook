package com.google.common.cache;

import com.google.common.annotations.GwtIncompatible;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public abstract class ForwardingLoadingCache<K, V> extends ForwardingCache<K, V> implements LoadingCache<K, V> {

    /* JADX INFO: loaded from: classes11.dex */
    public static abstract class SimpleForwardingLoadingCache<K, V> extends ForwardingLoadingCache<K, V> {

        /* JADX INFO: renamed from: b */
        private final LoadingCache f86204b;

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.cache.ForwardingLoadingCache, com.google.common.cache.ForwardingCache
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public final LoadingCache mo80088M() {
            return this.f86204b;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.cache.ForwardingCache
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public abstract LoadingCache mo80088M();

    @Override // com.google.common.cache.LoadingCache, com.google.common.base.Function
    public Object apply(Object obj) {
        return mo80088M().apply(obj);
    }
}
