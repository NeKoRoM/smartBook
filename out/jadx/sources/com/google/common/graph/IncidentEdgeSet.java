package com.google.common.graph;

import java.util.AbstractSet;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
@ElementTypesAreNonnullByDefault
abstract class IncidentEdgeSet<N> extends AbstractSet<EndpointPair<N>> {

    /* JADX INFO: renamed from: b */
    final Object f87578b;

    /* JADX INFO: renamed from: c */
    final BaseGraph f87579c;

    IncidentEdgeSet(BaseGraph baseGraph, Object obj) {
        this.f87579c = baseGraph;
        this.f87578b = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (!(obj instanceof EndpointPair)) {
            return false;
        }
        EndpointPair endpointPair = (EndpointPair) obj;
        if (this.f87579c.mo81275b()) {
            if (!endpointPair.mo81322b()) {
                return false;
            }
            Object objMo81326k = endpointPair.mo81326k();
            Object objMo81327l = endpointPair.mo81327l();
            return (this.f87578b.equals(objMo81326k) && this.f87579c.mo81254a(this.f87578b).contains(objMo81327l)) || (this.f87578b.equals(objMo81327l) && this.f87579c.mo81277e(this.f87578b).contains(objMo81326k));
        }
        if (endpointPair.mo81322b()) {
            return false;
        }
        Set setMo81279g = this.f87579c.mo81279g(this.f87578b);
        Object objM81324e = endpointPair.m81324e();
        Object objM81325f = endpointPair.m81325f();
        return (this.f87578b.equals(objM81325f) && setMo81279g.contains(objM81324e)) || (this.f87578b.equals(objM81324e) && setMo81279g.contains(objM81325f));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f87579c.mo81275b() ? (this.f87579c.mo81256h(this.f87578b) + this.f87579c.mo81257i(this.f87578b)) - (this.f87579c.mo81254a(this.f87578b).contains(this.f87578b) ? 1 : 0) : this.f87579c.mo81279g(this.f87578b).size();
    }
}
