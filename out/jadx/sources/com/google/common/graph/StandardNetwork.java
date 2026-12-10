package com.google.common.graph;

import com.google.common.base.Preconditions;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes11.dex */
@ElementTypesAreNonnullByDefault
class StandardNetwork<N, E> extends AbstractNetwork<N, E> {

    /* JADX INFO: renamed from: a */
    private final boolean f87594a;

    /* JADX INFO: renamed from: b */
    private final boolean f87595b;

    /* JADX INFO: renamed from: c */
    private final boolean f87596c;

    /* JADX INFO: renamed from: d */
    final MapIteratorCache f87597d;

    /* JADX INFO: renamed from: e */
    final MapIteratorCache f87598e;

    @Override // com.google.common.graph.AbstractNetwork, com.google.common.graph.SuccessorsFunction
    /* JADX INFO: renamed from: a */
    public Set mo81254a(Object obj) {
        return m81360p(obj).mo81282b();
    }

    @Override // com.google.common.graph.Network
    /* JADX INFO: renamed from: b */
    public boolean mo81333b() {
        return this.f87594a;
    }

    @Override // com.google.common.graph.Network
    /* JADX INFO: renamed from: c */
    public Set mo81334c() {
        return this.f87597d.m81354g();
    }

    @Override // com.google.common.graph.Network
    /* JADX INFO: renamed from: d */
    public Set mo81335d() {
        return this.f87598e.m81354g();
    }

    @Override // com.google.common.graph.Network
    /* JADX INFO: renamed from: e */
    public Set mo81336e(Object obj) {
        return m81360p(obj).mo81283c();
    }

    @Override // com.google.common.graph.Network
    /* JADX INFO: renamed from: f */
    public boolean mo81337f() {
        return this.f87596c;
    }

    @Override // com.google.common.graph.Network
    /* JADX INFO: renamed from: g */
    public Set mo81338g(Object obj) {
        return m81360p(obj).mo81271a();
    }

    @Override // com.google.common.graph.Network
    /* JADX INFO: renamed from: l */
    public boolean mo81339l() {
        return this.f87595b;
    }

    @Override // com.google.common.graph.Network
    /* JADX INFO: renamed from: n */
    public EndpointPair mo81340n(Object obj) {
        Object objM81361q = m81361q(obj);
        NetworkConnections networkConnections = (NetworkConnections) this.f87597d.mo81351d(objM81361q);
        Objects.requireNonNull(networkConnections);
        return EndpointPair.m81318h(this, objM81361q, networkConnections.mo81272d(obj));
    }

    /* JADX INFO: renamed from: p */
    final NetworkConnections m81360p(Object obj) {
        NetworkConnections networkConnections = (NetworkConnections) this.f87597d.mo81351d(obj);
        if (networkConnections != null) {
            return networkConnections;
        }
        Preconditions.m79303q(obj);
        throw new IllegalArgumentException(String.format("Node %s is not an element of this graph.", obj));
    }

    /* JADX INFO: renamed from: q */
    final Object m81361q(Object obj) {
        Object objMo81351d = this.f87598e.mo81351d(obj);
        if (objMo81351d != null) {
            return objMo81351d;
        }
        Preconditions.m79303q(obj);
        throw new IllegalArgumentException(String.format("Edge %s is not an element of this graph.", obj));
    }
}
