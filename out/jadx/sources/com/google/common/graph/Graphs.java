package com.google.common.graph;

import com.google.common.annotations.Beta;
import com.google.common.base.Function;
import com.google.common.collect.Iterators;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@Beta
@ElementTypesAreNonnullByDefault
public final class Graphs {

    /* JADX INFO: loaded from: classes11.dex */
    private enum NodeVisitState {
        PENDING,
        COMPLETE
    }

    /* JADX INFO: loaded from: classes12.dex */
    private static class TransposedGraph<N> extends ForwardingGraph<N> {

        /* JADX INFO: renamed from: a */
        private final Graph f87572a;

        @Override // com.google.common.graph.ForwardingGraph, com.google.common.graph.AbstractGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.SuccessorsFunction
        /* JADX INFO: renamed from: a */
        public Set mo81254a(Object obj) {
            return mo81332q().mo81277e(obj);
        }

        @Override // com.google.common.graph.ForwardingGraph, com.google.common.graph.BaseGraph, com.google.common.graph.Graph
        /* JADX INFO: renamed from: e */
        public Set mo81277e(Object obj) {
            return mo81332q().mo81254a(obj);
        }

        @Override // com.google.common.graph.ForwardingGraph, com.google.common.graph.AbstractGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
        /* JADX INFO: renamed from: h */
        public int mo81256h(Object obj) {
            return mo81332q().mo81257i(obj);
        }

        @Override // com.google.common.graph.ForwardingGraph, com.google.common.graph.AbstractGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
        /* JADX INFO: renamed from: i */
        public int mo81257i(Object obj) {
            return mo81332q().mo81256h(obj);
        }

        @Override // com.google.common.graph.ForwardingGraph, com.google.common.graph.AbstractGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
        /* JADX INFO: renamed from: k */
        public Set mo81259k(Object obj) {
            return new IncidentEdgeSet<N>(this, obj) { // from class: com.google.common.graph.Graphs.TransposedGraph.1
                @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                public Iterator iterator() {
                    return Iterators.m80421M(TransposedGraph.this.mo81332q().mo81259k(this.f87578b).iterator(), new Function<EndpointPair<N>, EndpointPair<N>>() { // from class: com.google.common.graph.Graphs.TransposedGraph.1.1
                        @Override // com.google.common.base.Function
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public EndpointPair apply(EndpointPair endpointPair) {
                            return EndpointPair.m81317g(TransposedGraph.this.mo81332q(), endpointPair.m81325f(), endpointPair.m81324e());
                        }
                    });
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.graph.ForwardingGraph
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public Graph mo81332q() {
            return this.f87572a;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static class TransposedNetwork<N, E> extends ForwardingNetwork<N, E> {

        /* JADX INFO: renamed from: a */
        private final Network f87575a;

        @Override // com.google.common.graph.ForwardingNetwork, com.google.common.graph.AbstractNetwork, com.google.common.graph.SuccessorsFunction
        /* JADX INFO: renamed from: a */
        public Set mo81254a(Object obj) {
            return mo81341p().mo81336e(obj);
        }

        @Override // com.google.common.graph.ForwardingNetwork, com.google.common.graph.Network
        /* JADX INFO: renamed from: e */
        public Set mo81336e(Object obj) {
            return mo81341p().mo81254a(obj);
        }

        @Override // com.google.common.graph.ForwardingNetwork, com.google.common.graph.Network
        /* JADX INFO: renamed from: n */
        public EndpointPair mo81340n(Object obj) {
            EndpointPair endpointPairMo81340n = mo81341p().mo81340n(obj);
            return EndpointPair.m81318h(this.f87575a, endpointPairMo81340n.m81325f(), endpointPairMo81340n.m81324e());
        }

        @Override // com.google.common.graph.ForwardingNetwork
        /* JADX INFO: renamed from: p */
        Network mo81341p() {
            return this.f87575a;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static class TransposedValueGraph<N, V> extends ForwardingValueGraph<N, V> {

        /* JADX INFO: renamed from: a */
        private final ValueGraph f87576a;

        @Override // com.google.common.graph.ForwardingValueGraph, com.google.common.graph.AbstractValueGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.SuccessorsFunction
        /* JADX INFO: renamed from: a */
        public Set mo81254a(Object obj) {
            return mo81343r().mo81277e(obj);
        }

        @Override // com.google.common.graph.ForwardingValueGraph, com.google.common.graph.BaseGraph, com.google.common.graph.Graph
        /* JADX INFO: renamed from: e */
        public Set mo81277e(Object obj) {
            return mo81343r().mo81254a(obj);
        }

        @Override // com.google.common.graph.ForwardingValueGraph, com.google.common.graph.AbstractValueGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
        /* JADX INFO: renamed from: h */
        public int mo81256h(Object obj) {
            return mo81343r().mo81257i(obj);
        }

        @Override // com.google.common.graph.ForwardingValueGraph, com.google.common.graph.AbstractValueGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
        /* JADX INFO: renamed from: i */
        public int mo81257i(Object obj) {
            return mo81343r().mo81256h(obj);
        }

        @Override // com.google.common.graph.ForwardingValueGraph, com.google.common.graph.ValueGraph
        /* JADX INFO: renamed from: m */
        public Object mo81342m(Object obj, Object obj2, Object obj3) {
            return mo81343r().mo81342m(obj2, obj, obj3);
        }

        @Override // com.google.common.graph.ForwardingValueGraph
        /* JADX INFO: renamed from: r */
        ValueGraph mo81343r() {
            return this.f87576a;
        }
    }
}
