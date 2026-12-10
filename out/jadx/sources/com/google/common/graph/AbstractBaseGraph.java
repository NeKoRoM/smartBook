package com.google.common.graph;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterators;
import com.google.common.collect.Sets;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.math.IntMath;
import com.google.common.primitives.Ints;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@ElementTypesAreNonnullByDefault
abstract class AbstractBaseGraph<N> implements BaseGraph<N> {

    /* JADX INFO: renamed from: com.google.common.graph.AbstractBaseGraph$2 */
    /* JADX INFO: loaded from: classes8.dex */
    class C112812 extends IncidentEdgeSet<N> {
        C112812(AbstractBaseGraph abstractBaseGraph, BaseGraph baseGraph, Object obj) {
            super(baseGraph, obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public /* synthetic */ EndpointPair m81266f(Object obj) {
            return EndpointPair.m81319j(obj, this.f87578b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public /* synthetic */ EndpointPair m81267g(Object obj) {
            return EndpointPair.m81319j(this.f87578b, obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h */
        public /* synthetic */ EndpointPair m81268h(Object obj) {
            return EndpointPair.m81320m(this.f87578b, obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public UnmodifiableIterator iterator() {
            return this.f87579c.mo81275b() ? Iterators.m80422N(Iterators.m80429g(Iterators.m80421M(this.f87579c.mo81277e(this.f87578b).iterator(), new Function() { // from class: com.google.common.graph.a
                @Override // com.google.common.base.Function
                public final Object apply(Object obj) {
                    return this.f87628b.m81266f(obj);
                }
            }), Iterators.m80421M(Sets.m80983a(this.f87579c.mo81254a(this.f87578b), ImmutableSet.m80299B(this.f87578b)).iterator(), new Function() { // from class: com.google.common.graph.b
                @Override // com.google.common.base.Function
                public final Object apply(Object obj) {
                    return this.f87629b.m81267g(obj);
                }
            }))) : Iterators.m80422N(Iterators.m80421M(this.f87579c.mo81279g(this.f87578b).iterator(), new Function() { // from class: com.google.common.graph.c
                @Override // com.google.common.base.Function
                public final Object apply(Object obj) {
                    return this.f87630b.m81268h(obj);
                }
            }));
        }
    }

    @Override // com.google.common.graph.SuccessorsFunction
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ Iterable mo81254a(Object obj) {
        return mo81254a(obj);
    }

    @Override // com.google.common.graph.BaseGraph
    /* JADX INFO: renamed from: d */
    public Set mo81255d() {
        return new AbstractSet<EndpointPair<N>>() { // from class: com.google.common.graph.AbstractBaseGraph.1
            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public UnmodifiableIterator iterator() {
                return EndpointPairIterator.m81328e(AbstractBaseGraph.this);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                if (!(obj instanceof EndpointPair)) {
                    return false;
                }
                EndpointPair endpointPair = (EndpointPair) obj;
                return AbstractBaseGraph.this.m81261p(endpointPair) && AbstractBaseGraph.this.mo81276c().contains(endpointPair.m81324e()) && AbstractBaseGraph.this.mo81254a(endpointPair.m81324e()).contains(endpointPair.m81325f());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                throw new UnsupportedOperationException();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return Ints.m81719m(AbstractBaseGraph.this.mo81260o());
            }
        };
    }

    @Override // com.google.common.graph.BaseGraph
    /* JADX INFO: renamed from: h */
    public int mo81256h(Object obj) {
        return mo81275b() ? mo81277e(obj).size() : mo81258j(obj);
    }

    @Override // com.google.common.graph.BaseGraph
    /* JADX INFO: renamed from: i */
    public int mo81257i(Object obj) {
        return mo81275b() ? mo81254a(obj).size() : mo81258j(obj);
    }

    @Override // com.google.common.graph.BaseGraph
    /* JADX INFO: renamed from: j */
    public int mo81258j(Object obj) {
        if (mo81275b()) {
            return IntMath.m81583j(mo81277e(obj).size(), mo81254a(obj).size());
        }
        Set setMo81279g = mo81279g(obj);
        return IntMath.m81583j(setMo81279g.size(), (mo81278f() && setMo81279g.contains(obj)) ? 1 : 0);
    }

    @Override // com.google.common.graph.BaseGraph
    /* JADX INFO: renamed from: k */
    public Set mo81259k(Object obj) {
        Preconditions.m79303q(obj);
        Preconditions.m79296j(mo81276c().contains(obj), "Node %s is not an element of this graph.", obj);
        return new C112812(this, this, obj);
    }

    /* JADX INFO: renamed from: o */
    protected long mo81260o() {
        Iterator it = mo81276c().iterator();
        long jMo81258j = 0;
        while (it.hasNext()) {
            jMo81258j += (long) mo81258j(it.next());
        }
        Preconditions.m79309w((1 & jMo81258j) == 0);
        return jMo81258j >>> 1;
    }

    /* JADX INFO: renamed from: p */
    protected final boolean m81261p(EndpointPair endpointPair) {
        return endpointPair.mo81322b() || !mo81275b();
    }
}
