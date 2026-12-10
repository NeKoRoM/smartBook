package com.google.common.graph;

import com.google.common.annotations.Beta;
import com.google.errorprone.annotations.DoNotMock;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
@DoNotMock
@Beta
@ElementTypesAreNonnullByDefault
public interface Graph<N> extends BaseGraph<N> {
    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.SuccessorsFunction
    /* JADX INFO: renamed from: a */
    Set mo81254a(Object obj);

    /* JADX INFO: renamed from: b */
    boolean mo81275b();

    /* JADX INFO: renamed from: c */
    Set mo81276c();

    @Override // com.google.common.graph.BaseGraph
    /* JADX INFO: renamed from: d */
    Set mo81255d();

    /* JADX INFO: renamed from: e */
    Set mo81277e(Object obj);

    /* JADX INFO: renamed from: f */
    boolean mo81278f();

    @Override // com.google.common.graph.BaseGraph
    /* JADX INFO: renamed from: h */
    int mo81256h(Object obj);

    @Override // com.google.common.graph.BaseGraph
    /* JADX INFO: renamed from: i */
    int mo81257i(Object obj);

    @Override // com.google.common.graph.BaseGraph
    /* JADX INFO: renamed from: k */
    Set mo81259k(Object obj);
}
