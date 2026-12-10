package com.google.common.graph;

import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
@ElementTypesAreNonnullByDefault
abstract class ForwardingNetwork<N, E> extends AbstractNetwork<N, E> {
    @Override // com.google.common.graph.AbstractNetwork, com.google.common.graph.SuccessorsFunction
    /* JADX INFO: renamed from: a */
    public Set mo81254a(Object obj) {
        return mo81341p().mo81254a(obj);
    }

    @Override // com.google.common.graph.Network
    /* JADX INFO: renamed from: b */
    public boolean mo81333b() {
        return mo81341p().mo81333b();
    }

    @Override // com.google.common.graph.Network
    /* JADX INFO: renamed from: c */
    public Set mo81334c() {
        return mo81341p().mo81334c();
    }

    @Override // com.google.common.graph.Network
    /* JADX INFO: renamed from: d */
    public Set mo81335d() {
        return mo81341p().mo81335d();
    }

    @Override // com.google.common.graph.Network
    /* JADX INFO: renamed from: e */
    public Set mo81336e(Object obj) {
        return mo81341p().mo81336e(obj);
    }

    @Override // com.google.common.graph.Network
    /* JADX INFO: renamed from: f */
    public boolean mo81337f() {
        return mo81341p().mo81337f();
    }

    @Override // com.google.common.graph.Network
    /* JADX INFO: renamed from: g */
    public Set mo81338g(Object obj) {
        return mo81341p().mo81338g(obj);
    }

    @Override // com.google.common.graph.Network
    /* JADX INFO: renamed from: l */
    public boolean mo81339l() {
        return mo81341p().mo81339l();
    }

    @Override // com.google.common.graph.Network
    /* JADX INFO: renamed from: n */
    public EndpointPair mo81340n(Object obj) {
        return mo81341p().mo81340n(obj);
    }

    /* JADX INFO: renamed from: p */
    abstract Network mo81341p();
}
