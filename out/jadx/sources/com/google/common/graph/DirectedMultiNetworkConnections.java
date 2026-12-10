package com.google.common.graph;

import com.google.common.collect.HashMultiset;
import com.google.common.collect.Multiset;
import java.lang.ref.Reference;
import java.lang.ref.SoftReference;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@ElementTypesAreNonnullByDefault
final class DirectedMultiNetworkConnections<N, E> extends AbstractDirectedNetworkConnections<N, E> {

    /* JADX INFO: renamed from: d */
    private transient Reference f87546d;

    /* JADX INFO: renamed from: e */
    private transient Reference f87547e;

    /* JADX INFO: renamed from: com.google.common.graph.DirectedMultiNetworkConnections$1 */
    /* JADX INFO: loaded from: classes14.dex */
    class C112931 extends MultiEdgesConnecting<Object> {

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Object f87548d;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ DirectedMultiNetworkConnections f87549f;

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f87549f.m81313i().mo79679R1(this.f87548d);
        }
    }

    /* JADX INFO: renamed from: g */
    private static Object m81311g(Reference reference) {
        if (reference == null) {
            return null;
        }
        return reference.get();
    }

    /* JADX INFO: renamed from: h */
    private Multiset m81312h() {
        Multiset multiset = (Multiset) m81311g(this.f87546d);
        if (multiset != null) {
            return multiset;
        }
        HashMultiset hashMultisetM80155n = HashMultiset.m80155n(this.f87513a.values());
        this.f87546d = new SoftReference(hashMultisetM80155n);
        return hashMultisetM80155n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public Multiset m81313i() {
        Multiset multiset = (Multiset) m81311g(this.f87547e);
        if (multiset != null) {
            return multiset;
        }
        HashMultiset hashMultisetM80155n = HashMultiset.m80155n(this.f87514b.values());
        this.f87547e = new SoftReference(hashMultisetM80155n);
        return hashMultisetM80155n;
    }

    @Override // com.google.common.graph.NetworkConnections
    /* JADX INFO: renamed from: b */
    public Set mo81282b() {
        return Collections.unmodifiableSet(m81313i().mo79697i());
    }

    @Override // com.google.common.graph.NetworkConnections
    /* JADX INFO: renamed from: c */
    public Set mo81283c() {
        return Collections.unmodifiableSet(m81312h().mo79697i());
    }
}
