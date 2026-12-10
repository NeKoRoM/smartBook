package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
abstract class CollectionFuture<V, C> extends AggregateFuture<V, C> {

    /* JADX INFO: renamed from: p */
    private List f88424p;

    /* JADX INFO: loaded from: classes8.dex */
    static final class ListFuture<V> extends CollectionFuture<V, List<V>> {
    }

    /* JADX INFO: loaded from: classes8.dex */
    private static final class Present<V> {
    }

    @Override // com.google.common.util.concurrent.AggregateFuture
    /* JADX INFO: renamed from: F */
    void mo82010F(AggregateFuture.ReleaseResourcesReason releaseResourcesReason) {
        super.mo82010F(releaseResourcesReason);
        this.f88424p = null;
    }
}
