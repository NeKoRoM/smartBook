package com.google.common.graph;

import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes12.dex */
@ElementTypesAreNonnullByDefault
abstract class AbstractUndirectedNetworkConnections<N, E> implements NetworkConnections<N, E> {

    /* JADX INFO: renamed from: a */
    final Map f87524a;

    @Override // com.google.common.graph.NetworkConnections
    /* JADX INFO: renamed from: b */
    public Set mo81282b() {
        return mo81271a();
    }

    @Override // com.google.common.graph.NetworkConnections
    /* JADX INFO: renamed from: c */
    public Set mo81283c() {
        return mo81271a();
    }

    @Override // com.google.common.graph.NetworkConnections
    /* JADX INFO: renamed from: d */
    public Object mo81272d(Object obj) {
        Object obj2 = this.f87524a.get(obj);
        Objects.requireNonNull(obj2);
        return obj2;
    }
}
