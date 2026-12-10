package com.google.common.graph;

import com.google.common.annotations.Beta;
import com.google.errorprone.annotations.Immutable;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@Immutable
@Beta
@ElementTypesAreNonnullByDefault
public class ImmutableGraph<N> extends ForwardingGraph<N> {

    /* JADX INFO: renamed from: a */
    private final BaseGraph f87577a;

    public static class Builder<N> {
    }

    @Override // com.google.common.graph.ForwardingGraph, com.google.common.graph.AbstractGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.SuccessorsFunction
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ Set mo81254a(Object obj) {
        return super.mo81254a(obj);
    }

    @Override // com.google.common.graph.ForwardingGraph, com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ boolean mo81275b() {
        return super.mo81275b();
    }

    @Override // com.google.common.graph.ForwardingGraph, com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    /* JADX INFO: renamed from: c */
    public /* bridge */ /* synthetic */ Set mo81276c() {
        return super.mo81276c();
    }

    @Override // com.google.common.graph.ForwardingGraph, com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    /* JADX INFO: renamed from: e */
    public /* bridge */ /* synthetic */ Set mo81277e(Object obj) {
        return super.mo81277e(obj);
    }

    @Override // com.google.common.graph.ForwardingGraph, com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    /* JADX INFO: renamed from: f */
    public /* bridge */ /* synthetic */ boolean mo81278f() {
        return super.mo81278f();
    }

    @Override // com.google.common.graph.ForwardingGraph, com.google.common.graph.BaseGraph
    /* JADX INFO: renamed from: g */
    public /* bridge */ /* synthetic */ Set mo81279g(Object obj) {
        return super.mo81279g(obj);
    }

    @Override // com.google.common.graph.ForwardingGraph, com.google.common.graph.AbstractGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
    /* JADX INFO: renamed from: h */
    public /* bridge */ /* synthetic */ int mo81256h(Object obj) {
        return super.mo81256h(obj);
    }

    @Override // com.google.common.graph.ForwardingGraph, com.google.common.graph.AbstractGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
    /* JADX INFO: renamed from: i */
    public /* bridge */ /* synthetic */ int mo81257i(Object obj) {
        return super.mo81257i(obj);
    }

    @Override // com.google.common.graph.ForwardingGraph, com.google.common.graph.AbstractGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
    /* JADX INFO: renamed from: j */
    public /* bridge */ /* synthetic */ int mo81258j(Object obj) {
        return super.mo81258j(obj);
    }

    @Override // com.google.common.graph.ForwardingGraph, com.google.common.graph.AbstractGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
    /* JADX INFO: renamed from: k */
    public /* bridge */ /* synthetic */ Set mo81259k(Object obj) {
        return super.mo81259k(obj);
    }

    @Override // com.google.common.graph.ForwardingGraph
    /* JADX INFO: renamed from: q */
    BaseGraph mo81332q() {
        return this.f87577a;
    }
}
