package com.google.common.graph;

import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@ElementTypesAreNonnullByDefault
abstract class ForwardingGraph<N> extends AbstractGraph<N> {
    @Override // com.google.common.graph.AbstractGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.SuccessorsFunction
    /* JADX INFO: renamed from: a */
    public Set mo81254a(Object obj) {
        return mo81332q().mo81254a(obj);
    }

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    /* JADX INFO: renamed from: b */
    public boolean mo81275b() {
        return mo81332q().mo81275b();
    }

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    /* JADX INFO: renamed from: c */
    public Set mo81276c() {
        return mo81332q().mo81276c();
    }

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    /* JADX INFO: renamed from: e */
    public Set mo81277e(Object obj) {
        return mo81332q().mo81277e(obj);
    }

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    /* JADX INFO: renamed from: f */
    public boolean mo81278f() {
        return mo81332q().mo81278f();
    }

    @Override // com.google.common.graph.BaseGraph
    /* JADX INFO: renamed from: g */
    public Set mo81279g(Object obj) {
        return mo81332q().mo81279g(obj);
    }

    @Override // com.google.common.graph.AbstractGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
    /* JADX INFO: renamed from: h */
    public int mo81256h(Object obj) {
        return mo81332q().mo81256h(obj);
    }

    @Override // com.google.common.graph.AbstractGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
    /* JADX INFO: renamed from: i */
    public int mo81257i(Object obj) {
        return mo81332q().mo81257i(obj);
    }

    @Override // com.google.common.graph.AbstractGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
    /* JADX INFO: renamed from: j */
    public int mo81258j(Object obj) {
        return mo81332q().mo81258j(obj);
    }

    @Override // com.google.common.graph.AbstractGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
    /* JADX INFO: renamed from: k */
    public Set mo81259k(Object obj) {
        return mo81332q().mo81259k(obj);
    }

    @Override // com.google.common.graph.AbstractBaseGraph
    /* JADX INFO: renamed from: o */
    protected long mo81260o() {
        return mo81332q().mo81255d().size();
    }

    /* JADX INFO: renamed from: q */
    abstract BaseGraph mo81332q();
}
