package com.google.common.graph;

import com.google.common.annotations.Beta;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
@Beta
@ElementTypesAreNonnullByDefault
public abstract class AbstractGraph<N> extends AbstractBaseGraph<N> implements Graph<N> {
    @Override // com.google.common.graph.AbstractBaseGraph, com.google.common.graph.SuccessorsFunction
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ Iterable mo81254a(Object obj) {
        return mo81254a(obj);
    }

    @Override // com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
    /* JADX INFO: renamed from: d */
    public /* bridge */ /* synthetic */ Set mo81255d() {
        return super.mo81255d();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Graph)) {
            return false;
        }
        Graph graph = (Graph) obj;
        return mo81275b() == graph.mo81275b() && mo81276c().equals(graph.mo81276c()) && mo81255d().equals(graph.mo81255d());
    }

    @Override // com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
    /* JADX INFO: renamed from: h */
    public /* bridge */ /* synthetic */ int mo81256h(Object obj) {
        return super.mo81256h(obj);
    }

    public final int hashCode() {
        return mo81255d().hashCode();
    }

    @Override // com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
    /* JADX INFO: renamed from: i */
    public /* bridge */ /* synthetic */ int mo81257i(Object obj) {
        return super.mo81257i(obj);
    }

    @Override // com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
    /* JADX INFO: renamed from: j */
    public /* bridge */ /* synthetic */ int mo81258j(Object obj) {
        return super.mo81258j(obj);
    }

    @Override // com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
    /* JADX INFO: renamed from: k */
    public /* bridge */ /* synthetic */ Set mo81259k(Object obj) {
        return super.mo81259k(obj);
    }

    public String toString() {
        boolean zMo81275b = mo81275b();
        boolean zMo81278f = mo81278f();
        String strValueOf = String.valueOf(mo81276c());
        String strValueOf2 = String.valueOf(mo81255d());
        StringBuilder sb = new StringBuilder(strValueOf.length() + 59 + strValueOf2.length());
        sb.append("isDirected: ");
        sb.append(zMo81275b);
        sb.append(", allowsSelfLoops: ");
        sb.append(zMo81278f);
        sb.append(", nodes: ");
        sb.append(strValueOf);
        sb.append(", edges: ");
        sb.append(strValueOf2);
        return sb.toString();
    }
}
