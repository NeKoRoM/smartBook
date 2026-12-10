package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.AbstractIterator;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Sets;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
abstract class EndpointPairIterator<N> extends AbstractIterator<EndpointPair<N>> {

    /* JADX INFO: renamed from: d */
    private final BaseGraph f87562d;

    /* JADX INFO: renamed from: f */
    private final Iterator f87563f;

    /* JADX INFO: renamed from: g */
    Object f87564g;

    /* JADX INFO: renamed from: h */
    Iterator f87565h;

    /* JADX INFO: loaded from: classes6.dex */
    private static final class Directed<N> extends EndpointPairIterator<N> {
        private Directed(BaseGraph baseGraph) {
            super(baseGraph);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.AbstractIterator
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public EndpointPair mo79611a() {
            while (!this.f87565h.hasNext()) {
                if (!m81329d()) {
                    return (EndpointPair) m79612b();
                }
            }
            Object obj = this.f87564g;
            Objects.requireNonNull(obj);
            return EndpointPair.m81319j(obj, this.f87565h.next());
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static final class Undirected<N> extends EndpointPairIterator<N> {

        /* JADX INFO: renamed from: i */
        private Set f87566i;

        private Undirected(BaseGraph baseGraph) {
            super(baseGraph);
            this.f87566i = Sets.m80991i(baseGraph.mo81276c().size() + 1);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.AbstractIterator
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public EndpointPair mo79611a() {
            do {
                Objects.requireNonNull(this.f87566i);
                while (this.f87565h.hasNext()) {
                    Object next = this.f87565h.next();
                    if (!this.f87566i.contains(next)) {
                        Object obj = this.f87564g;
                        Objects.requireNonNull(obj);
                        return EndpointPair.m81320m(obj, next);
                    }
                }
                this.f87566i.add(this.f87564g);
            } while (m81329d());
            this.f87566i = null;
            return (EndpointPair) m79612b();
        }
    }

    private EndpointPairIterator(BaseGraph baseGraph) {
        this.f87564g = null;
        this.f87565h = ImmutableSet.m80298A().iterator();
        this.f87562d = baseGraph;
        this.f87563f = baseGraph.mo81276c().iterator();
    }

    /* JADX INFO: renamed from: e */
    static EndpointPairIterator m81328e(BaseGraph baseGraph) {
        return baseGraph.mo81275b() ? new Directed(baseGraph) : new Undirected(baseGraph);
    }

    /* JADX INFO: renamed from: d */
    final boolean m81329d() {
        Preconditions.m79309w(!this.f87565h.hasNext());
        if (!this.f87563f.hasNext()) {
            return false;
        }
        Object next = this.f87563f.next();
        this.f87564g = next;
        this.f87565h = this.f87562d.mo81254a(next).iterator();
        return true;
    }
}
