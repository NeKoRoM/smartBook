package com.google.common.graph;

import com.google.common.annotations.Beta;
import com.google.common.base.Function;
import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@Beta
@ElementTypesAreNonnullByDefault
public abstract class AbstractValueGraph<N, V> extends AbstractBaseGraph<N> implements ValueGraph<N, V> {

    /* JADX INFO: renamed from: com.google.common.graph.AbstractValueGraph$1 */
    /* JADX INFO: loaded from: classes13.dex */
    class C112861 extends AbstractGraph<Object> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractValueGraph f87525a;

        @Override // com.google.common.graph.AbstractGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.SuccessorsFunction
        /* JADX INFO: renamed from: a */
        public Set mo81254a(Object obj) {
            return this.f87525a.mo81254a(obj);
        }

        @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
        /* JADX INFO: renamed from: b */
        public boolean mo81275b() {
            return this.f87525a.mo81275b();
        }

        @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
        /* JADX INFO: renamed from: c */
        public Set mo81276c() {
            return this.f87525a.mo81276c();
        }

        @Override // com.google.common.graph.AbstractGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
        /* JADX INFO: renamed from: d */
        public Set mo81255d() {
            return this.f87525a.mo81255d();
        }

        @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
        /* JADX INFO: renamed from: e */
        public Set mo81277e(Object obj) {
            return this.f87525a.mo81277e(obj);
        }

        @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
        /* JADX INFO: renamed from: f */
        public boolean mo81278f() {
            return this.f87525a.mo81278f();
        }

        @Override // com.google.common.graph.BaseGraph
        /* JADX INFO: renamed from: g */
        public Set mo81279g(Object obj) {
            return this.f87525a.mo81279g(obj);
        }

        @Override // com.google.common.graph.AbstractGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
        /* JADX INFO: renamed from: h */
        public int mo81256h(Object obj) {
            return this.f87525a.mo81256h(obj);
        }

        @Override // com.google.common.graph.AbstractGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
        /* JADX INFO: renamed from: i */
        public int mo81257i(Object obj) {
            return this.f87525a.mo81257i(obj);
        }

        @Override // com.google.common.graph.AbstractGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
        /* JADX INFO: renamed from: j */
        public int mo81258j(Object obj) {
            return this.f87525a.mo81258j(obj);
        }
    }

    /* JADX INFO: renamed from: q */
    private static Map m81284q(final ValueGraph valueGraph) {
        return Maps.m80694h(valueGraph.mo81255d(), new Function<EndpointPair<Object>, Object>() { // from class: com.google.common.graph.AbstractValueGraph.2
            @Override // com.google.common.base.Function
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Object apply(EndpointPair endpointPair) {
                Object objMo81342m = valueGraph.mo81342m(endpointPair.m81324e(), endpointPair.m81325f(), null);
                Objects.requireNonNull(objMo81342m);
                return objMo81342m;
            }
        });
    }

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
        if (!(obj instanceof ValueGraph)) {
            return false;
        }
        ValueGraph valueGraph = (ValueGraph) obj;
        return mo81275b() == valueGraph.mo81275b() && mo81276c().equals(valueGraph.mo81276c()) && m81284q(this).equals(m81284q(valueGraph));
    }

    @Override // com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
    /* JADX INFO: renamed from: h */
    public /* bridge */ /* synthetic */ int mo81256h(Object obj) {
        return super.mo81256h(obj);
    }

    public final int hashCode() {
        return m81284q(this).hashCode();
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
        String strValueOf2 = String.valueOf(m81284q(this));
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
