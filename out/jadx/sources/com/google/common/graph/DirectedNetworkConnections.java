package com.google.common.graph;

import com.google.common.collect.BiMap;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
@ElementTypesAreNonnullByDefault
final class DirectedNetworkConnections<N, E> extends AbstractDirectedNetworkConnections<N, E> {
    @Override // com.google.common.graph.NetworkConnections
    /* JADX INFO: renamed from: b */
    public Set mo81282b() {
        return Collections.unmodifiableSet(((BiMap) this.f87514b).values());
    }

    @Override // com.google.common.graph.NetworkConnections
    /* JADX INFO: renamed from: c */
    public Set mo81283c() {
        return Collections.unmodifiableSet(((BiMap) this.f87513a).values());
    }
}
