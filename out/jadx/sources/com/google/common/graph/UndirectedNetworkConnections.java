package com.google.common.graph;

import com.google.common.collect.BiMap;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes11.dex */
@ElementTypesAreNonnullByDefault
final class UndirectedNetworkConnections<N, E> extends AbstractUndirectedNetworkConnections<N, E> {
    @Override // com.google.common.graph.NetworkConnections
    /* JADX INFO: renamed from: a */
    public Set mo81271a() {
        return Collections.unmodifiableSet(((BiMap) this.f87524a).values());
    }
}
