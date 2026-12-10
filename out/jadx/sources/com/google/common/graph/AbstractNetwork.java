package com.google.common.graph;

import com.google.common.annotations.Beta;
import com.google.common.base.Function;
import com.google.common.base.Predicate;
import com.google.common.collect.Iterators;
import com.google.common.collect.Maps;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
@Beta
@ElementTypesAreNonnullByDefault
public abstract class AbstractNetwork<N, E> implements Network<N, E> {

    /* JADX INFO: renamed from: com.google.common.graph.AbstractNetwork$1 */
    /* JADX INFO: loaded from: classes3.dex */
    class C112831 extends AbstractGraph<Object> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractNetwork f87517a;

        @Override // com.google.common.graph.AbstractGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.SuccessorsFunction
        /* JADX INFO: renamed from: a */
        public Set mo81254a(Object obj) {
            return this.f87517a.mo81254a(obj);
        }

        @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
        /* JADX INFO: renamed from: b */
        public boolean mo81275b() {
            return this.f87517a.mo81333b();
        }

        @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
        /* JADX INFO: renamed from: c */
        public Set mo81276c() {
            return this.f87517a.mo81334c();
        }

        @Override // com.google.common.graph.AbstractGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
        /* JADX INFO: renamed from: d */
        public Set mo81255d() {
            return this.f87517a.mo81339l() ? super.mo81255d() : new AbstractSet<EndpointPair<Object>>() { // from class: com.google.common.graph.AbstractNetwork.1.1
                @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean contains(Object obj) {
                    if (!(obj instanceof EndpointPair)) {
                        return false;
                    }
                    EndpointPair endpointPair = (EndpointPair) obj;
                    return C112831.this.m81261p(endpointPair) && C112831.this.mo81276c().contains(endpointPair.m81324e()) && C112831.this.mo81254a(endpointPair.m81324e()).contains(endpointPair.m81325f());
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                public Iterator iterator() {
                    return Iterators.m80421M(C112831.this.f87517a.mo81335d().iterator(), new Function<Object, EndpointPair<Object>>() { // from class: com.google.common.graph.AbstractNetwork.1.1.1
                        @Override // com.google.common.base.Function
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public EndpointPair apply(Object obj) {
                            return C112831.this.f87517a.mo81340n(obj);
                        }
                    });
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                public int size() {
                    return C112831.this.f87517a.mo81335d().size();
                }
            };
        }

        @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
        /* JADX INFO: renamed from: e */
        public Set mo81277e(Object obj) {
            return this.f87517a.mo81336e(obj);
        }

        @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
        /* JADX INFO: renamed from: f */
        public boolean mo81278f() {
            return this.f87517a.mo81337f();
        }

        @Override // com.google.common.graph.BaseGraph
        /* JADX INFO: renamed from: g */
        public Set mo81279g(Object obj) {
            return this.f87517a.mo81338g(obj);
        }
    }

    /* JADX INFO: renamed from: com.google.common.graph.AbstractNetwork$2 */
    /* JADX INFO: loaded from: classes2.dex */
    class C112842 implements Predicate<Object> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Object f87520b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Object f87521c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ AbstractNetwork f87522d;

        @Override // com.google.common.base.Predicate
        public boolean apply(Object obj) {
            return this.f87522d.mo81340n(obj).m81321a(this.f87520b).equals(this.f87521c);
        }
    }

    /* JADX INFO: renamed from: o */
    private static Map m81274o(final Network network) {
        return Maps.m80694h(network.mo81335d(), new Function<Object, EndpointPair<Object>>() { // from class: com.google.common.graph.AbstractNetwork.3
            @Override // com.google.common.base.Function
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public EndpointPair apply(Object obj) {
                return network.mo81340n(obj);
            }
        });
    }

    @Override // com.google.common.graph.SuccessorsFunction
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ Iterable mo81254a(Object obj) {
        return mo81254a(obj);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Network)) {
            return false;
        }
        Network network = (Network) obj;
        return mo81333b() == network.mo81333b() && mo81334c().equals(network.mo81334c()) && m81274o(this).equals(m81274o(network));
    }

    public final int hashCode() {
        return m81274o(this).hashCode();
    }

    public String toString() {
        boolean zMo81333b = mo81333b();
        boolean zMo81339l = mo81339l();
        boolean zMo81337f = mo81337f();
        String strValueOf = String.valueOf(mo81334c());
        String strValueOf2 = String.valueOf(m81274o(this));
        StringBuilder sb = new StringBuilder(strValueOf.length() + 87 + strValueOf2.length());
        sb.append("isDirected: ");
        sb.append(zMo81333b);
        sb.append(", allowsParallelEdges: ");
        sb.append(zMo81339l);
        sb.append(", allowsSelfLoops: ");
        sb.append(zMo81337f);
        sb.append(", nodes: ");
        sb.append(strValueOf);
        sb.append(", edges: ");
        sb.append(strValueOf2);
        return sb.toString();
    }
}
