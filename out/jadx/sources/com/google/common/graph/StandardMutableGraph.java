package com.google.common.graph;

/* JADX INFO: loaded from: classes6.dex */
@ElementTypesAreNonnullByDefault
final class StandardMutableGraph<N> extends ForwardingGraph<N> implements MutableGraph<N> {

    /* JADX INFO: renamed from: a */
    private final MutableValueGraph f87593a;

    @Override // com.google.common.graph.ForwardingGraph
    /* JADX INFO: renamed from: q */
    BaseGraph mo81332q() {
        return this.f87593a;
    }
}
