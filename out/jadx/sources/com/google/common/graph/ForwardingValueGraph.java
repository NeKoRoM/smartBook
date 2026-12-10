package com.google.common.graph;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@ElementTypesAreNonnullByDefault
abstract class ForwardingValueGraph<N, V> extends AbstractValueGraph<N, V> {
    @Override // com.google.common.graph.AbstractValueGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.SuccessorsFunction
    /* JADX INFO: renamed from: a */
    public Set mo81254a(Object obj) {
        return mo81343r().mo81254a(obj);
    }

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    /* JADX INFO: renamed from: b */
    public boolean mo81275b() {
        return mo81343r().mo81275b();
    }

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    /* JADX INFO: renamed from: c */
    public Set mo81276c() {
        return mo81343r().mo81276c();
    }

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    /* JADX INFO: renamed from: e */
    public Set mo81277e(Object obj) {
        return mo81343r().mo81277e(obj);
    }

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    /* JADX INFO: renamed from: f */
    public boolean mo81278f() {
        return mo81343r().mo81278f();
    }

    @Override // com.google.common.graph.BaseGraph
    /* JADX INFO: renamed from: g */
    public Set mo81279g(Object obj) {
        return mo81343r().mo81279g(obj);
    }

    @Override // com.google.common.graph.AbstractValueGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
    /* JADX INFO: renamed from: h */
    public int mo81256h(Object obj) {
        return mo81343r().mo81256h(obj);
    }

    @Override // com.google.common.graph.AbstractValueGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
    /* JADX INFO: renamed from: i */
    public int mo81257i(Object obj) {
        return mo81343r().mo81257i(obj);
    }

    @Override // com.google.common.graph.AbstractValueGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
    /* JADX INFO: renamed from: j */
    public int mo81258j(Object obj) {
        return mo81343r().mo81258j(obj);
    }

    @Override // com.google.common.graph.ValueGraph
    /* JADX INFO: renamed from: m */
    public Object mo81342m(Object obj, Object obj2, Object obj3) {
        return mo81343r().mo81342m(obj, obj2, obj3);
    }

    @Override // com.google.common.graph.AbstractBaseGraph
    /* JADX INFO: renamed from: o */
    protected long mo81260o() {
        return mo81343r().mo81255d().size();
    }

    /* JADX INFO: renamed from: r */
    abstract ValueGraph mo81343r();
}
