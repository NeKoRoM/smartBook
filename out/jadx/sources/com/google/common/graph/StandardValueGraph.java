package com.google.common.graph;

import com.google.common.base.Preconditions;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes13.dex */
@ElementTypesAreNonnullByDefault
class StandardValueGraph<N, V> extends AbstractValueGraph<N, V> {

    /* JADX INFO: renamed from: a */
    private final boolean f87599a;

    /* JADX INFO: renamed from: b */
    private final boolean f87600b;

    /* JADX INFO: renamed from: c */
    final MapIteratorCache f87601c;

    /* JADX INFO: renamed from: d */
    long f87602d;

    /* JADX INFO: renamed from: r */
    private final GraphConnections m81362r(Object obj) {
        GraphConnections graphConnections = (GraphConnections) this.f87601c.mo81351d(obj);
        if (graphConnections != null) {
            return graphConnections;
        }
        Preconditions.m79303q(obj);
        String strValueOf = String.valueOf(obj);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 38);
        sb.append("Node ");
        sb.append(strValueOf);
        sb.append(" is not an element of this graph.");
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX INFO: renamed from: s */
    private final Object m81363s(Object obj, Object obj2, Object obj3) {
        GraphConnections graphConnections = (GraphConnections) this.f87601c.mo81351d(obj);
        Object objMo81303d = graphConnections == null ? null : graphConnections.mo81303d(obj2);
        return objMo81303d == null ? obj3 : objMo81303d;
    }

    @Override // com.google.common.graph.AbstractValueGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.SuccessorsFunction
    /* JADX INFO: renamed from: a */
    public Set mo81254a(Object obj) {
        return m81362r(obj).mo81301b();
    }

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    /* JADX INFO: renamed from: b */
    public boolean mo81275b() {
        return this.f87599a;
    }

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    /* JADX INFO: renamed from: c */
    public Set mo81276c() {
        return this.f87601c.m81354g();
    }

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    /* JADX INFO: renamed from: e */
    public Set mo81277e(Object obj) {
        return m81362r(obj).mo81302c();
    }

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    /* JADX INFO: renamed from: f */
    public boolean mo81278f() {
        return this.f87600b;
    }

    @Override // com.google.common.graph.BaseGraph
    /* JADX INFO: renamed from: g */
    public Set mo81279g(Object obj) {
        return m81362r(obj).mo81300a();
    }

    @Override // com.google.common.graph.AbstractValueGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
    /* JADX INFO: renamed from: k */
    public Set mo81259k(Object obj) {
        final GraphConnections graphConnectionsM81362r = m81362r(obj);
        return new IncidentEdgeSet<N>(this, this, obj) { // from class: com.google.common.graph.StandardValueGraph.1
            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return graphConnectionsM81362r.mo81304e(this.f87578b);
            }
        };
    }

    /* JADX INFO: renamed from: m */
    public Object mo81342m(Object obj, Object obj2, Object obj3) {
        return m81363s(Preconditions.m79303q(obj), Preconditions.m79303q(obj2), obj3);
    }

    @Override // com.google.common.graph.AbstractBaseGraph
    /* JADX INFO: renamed from: o */
    protected long mo81260o() {
        return this.f87602d;
    }
}
