package com.google.common.graph;

import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@ElementTypesAreNonnullByDefault
interface BaseGraph<N> extends SuccessorsFunction<N>, PredecessorsFunction<N> {
    @Override // com.google.common.graph.SuccessorsFunction
    /* JADX INFO: renamed from: a */
    Set mo81254a(Object obj);

    /* JADX INFO: renamed from: b */
    boolean mo81275b();

    /* JADX INFO: renamed from: c */
    Set mo81276c();

    /* JADX INFO: renamed from: d */
    Set mo81255d();

    /* JADX INFO: renamed from: e */
    Set mo81277e(Object obj);

    /* JADX INFO: renamed from: f */
    boolean mo81278f();

    /* JADX INFO: renamed from: g */
    Set mo81279g(Object obj);

    /* JADX INFO: renamed from: h */
    int mo81256h(Object obj);

    /* JADX INFO: renamed from: i */
    int mo81257i(Object obj);

    /* JADX INFO: renamed from: j */
    int mo81258j(Object obj);

    /* JADX INFO: renamed from: k */
    Set mo81259k(Object obj);
}
