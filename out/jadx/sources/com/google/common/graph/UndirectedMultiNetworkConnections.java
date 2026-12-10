package com.google.common.graph;

import com.google.common.collect.HashMultiset;
import com.google.common.collect.Multiset;
import java.lang.ref.Reference;
import java.lang.ref.SoftReference;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
@ElementTypesAreNonnullByDefault
final class UndirectedMultiNetworkConnections<N, E> extends AbstractUndirectedNetworkConnections<N, E> {

    /* JADX INFO: renamed from: b */
    private transient Reference f87625b;

    /* JADX INFO: renamed from: com.google.common.graph.UndirectedMultiNetworkConnections$1 */
    /* JADX INFO: loaded from: classes4.dex */
    class C113131 extends MultiEdgesConnecting<Object> {

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Object f87626d;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ UndirectedMultiNetworkConnections f87627f;

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f87627f.m81377f().mo79679R1(this.f87626d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public Multiset m81377f() {
        Multiset multiset = (Multiset) m81378g(this.f87625b);
        if (multiset != null) {
            return multiset;
        }
        HashMultiset hashMultisetM80155n = HashMultiset.m80155n(this.f87524a.values());
        this.f87625b = new SoftReference(hashMultisetM80155n);
        return hashMultisetM80155n;
    }

    /* JADX INFO: renamed from: g */
    private static Object m81378g(Reference reference) {
        if (reference == null) {
            return null;
        }
        return reference.get();
    }

    @Override // com.google.common.graph.NetworkConnections
    /* JADX INFO: renamed from: a */
    public Set mo81271a() {
        return Collections.unmodifiableSet(m81377f().mo79697i());
    }
}
