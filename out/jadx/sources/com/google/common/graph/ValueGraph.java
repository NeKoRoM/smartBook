package com.google.common.graph;

import com.google.common.annotations.Beta;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@Beta
@ElementTypesAreNonnullByDefault
public interface ValueGraph<N, V> extends BaseGraph<N> {
    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.SuccessorsFunction
    /* JADX INFO: renamed from: a */
    Set mo81254a(Object obj);

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    /* JADX INFO: renamed from: b */
    boolean mo81275b();

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    /* JADX INFO: renamed from: c */
    Set mo81276c();

    @Override // com.google.common.graph.BaseGraph
    /* JADX INFO: renamed from: d */
    Set mo81255d();

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    /* JADX INFO: renamed from: e */
    Set mo81277e(Object obj);

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    /* JADX INFO: renamed from: f */
    boolean mo81278f();

    @Override // com.google.common.graph.BaseGraph
    /* JADX INFO: renamed from: g */
    Set mo81279g(Object obj);

    @Override // com.google.common.graph.BaseGraph
    /* JADX INFO: renamed from: h */
    int mo81256h(Object obj);

    @Override // com.google.common.graph.BaseGraph
    /* JADX INFO: renamed from: i */
    int mo81257i(Object obj);

    @Override // com.google.common.graph.BaseGraph
    /* JADX INFO: renamed from: j */
    int mo81258j(Object obj);

    /* JADX INFO: renamed from: m */
    Object mo81342m(Object obj, Object obj2, Object obj3);
}
