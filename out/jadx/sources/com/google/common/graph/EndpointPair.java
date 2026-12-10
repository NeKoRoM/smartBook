package com.google.common.graph;

import com.google.common.annotations.Beta;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.Iterators;
import com.google.common.collect.UnmodifiableIterator;
import com.google.errorprone.annotations.Immutable;
import com.json.C14170v8;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
@Immutable
@Beta
@ElementTypesAreNonnullByDefault
public abstract class EndpointPair<N> implements Iterable<N> {

    /* JADX INFO: renamed from: b */
    private final Object f87560b;

    /* JADX INFO: renamed from: c */
    private final Object f87561c;

    /* JADX INFO: loaded from: classes7.dex */
    private static final class Ordered<N> extends EndpointPair<N> {
        private Ordered(Object obj, Object obj2) {
            super(obj, obj2);
        }

        @Override // com.google.common.graph.EndpointPair
        /* JADX INFO: renamed from: b */
        public boolean mo81322b() {
            return true;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof EndpointPair)) {
                return false;
            }
            EndpointPair endpointPair = (EndpointPair) obj;
            return mo81322b() == endpointPair.mo81322b() && mo81326k().equals(endpointPair.mo81326k()) && mo81327l().equals(endpointPair.mo81327l());
        }

        public int hashCode() {
            return Objects.m79273b(mo81326k(), mo81327l());
        }

        @Override // com.google.common.graph.EndpointPair, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.google.common.graph.EndpointPair
        /* JADX INFO: renamed from: k */
        public Object mo81326k() {
            return m81324e();
        }

        @Override // com.google.common.graph.EndpointPair
        /* JADX INFO: renamed from: l */
        public Object mo81327l() {
            return m81325f();
        }

        public String toString() {
            String strValueOf = String.valueOf(mo81326k());
            String strValueOf2 = String.valueOf(mo81327l());
            StringBuilder sb = new StringBuilder(strValueOf.length() + 6 + strValueOf2.length());
            sb.append("<");
            sb.append(strValueOf);
            sb.append(" -> ");
            sb.append(strValueOf2);
            sb.append(">");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static final class Unordered<N> extends EndpointPair<N> {
        private Unordered(Object obj, Object obj2) {
            super(obj, obj2);
        }

        @Override // com.google.common.graph.EndpointPair
        /* JADX INFO: renamed from: b */
        public boolean mo81322b() {
            return false;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof EndpointPair)) {
                return false;
            }
            EndpointPair endpointPair = (EndpointPair) obj;
            if (mo81322b() != endpointPair.mo81322b()) {
                return false;
            }
            if (m81324e().equals(endpointPair.m81324e())) {
                return m81325f().equals(endpointPair.m81325f());
            }
            return m81324e().equals(endpointPair.m81325f()) && m81325f().equals(endpointPair.m81324e());
        }

        public int hashCode() {
            return m81324e().hashCode() + m81325f().hashCode();
        }

        @Override // com.google.common.graph.EndpointPair, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.google.common.graph.EndpointPair
        /* JADX INFO: renamed from: k */
        public Object mo81326k() {
            throw new UnsupportedOperationException("Cannot call source()/target() on a EndpointPair from an undirected graph. Consider calling adjacentNode(node) if you already have a node, or nodeU()/nodeV() if you don't.");
        }

        @Override // com.google.common.graph.EndpointPair
        /* JADX INFO: renamed from: l */
        public Object mo81327l() {
            throw new UnsupportedOperationException("Cannot call source()/target() on a EndpointPair from an undirected graph. Consider calling adjacentNode(node) if you already have a node, or nodeU()/nodeV() if you don't.");
        }

        public String toString() {
            String strValueOf = String.valueOf(m81324e());
            String strValueOf2 = String.valueOf(m81325f());
            StringBuilder sb = new StringBuilder(strValueOf.length() + 4 + strValueOf2.length());
            sb.append(C14170v8.i.f104246d);
            sb.append(strValueOf);
            sb.append(", ");
            sb.append(strValueOf2);
            sb.append(C14170v8.i.f104248e);
            return sb.toString();
        }
    }

    private EndpointPair(Object obj, Object obj2) {
        this.f87560b = Preconditions.m79303q(obj);
        this.f87561c = Preconditions.m79303q(obj2);
    }

    /* JADX INFO: renamed from: g */
    static EndpointPair m81317g(Graph graph, Object obj, Object obj2) {
        return graph.mo81275b() ? m81319j(obj, obj2) : m81320m(obj, obj2);
    }

    /* JADX INFO: renamed from: h */
    static EndpointPair m81318h(Network network, Object obj, Object obj2) {
        return network.mo81333b() ? m81319j(obj, obj2) : m81320m(obj, obj2);
    }

    /* JADX INFO: renamed from: j */
    public static EndpointPair m81319j(Object obj, Object obj2) {
        return new Ordered(obj, obj2);
    }

    /* JADX INFO: renamed from: m */
    public static EndpointPair m81320m(Object obj, Object obj2) {
        return new Unordered(obj2, obj);
    }

    /* JADX INFO: renamed from: a */
    public final Object m81321a(Object obj) {
        if (obj.equals(this.f87560b)) {
            return this.f87561c;
        }
        if (obj.equals(this.f87561c)) {
            return this.f87560b;
        }
        String strValueOf = String.valueOf(this);
        String strValueOf2 = String.valueOf(obj);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 36 + strValueOf2.length());
        sb.append("EndpointPair ");
        sb.append(strValueOf);
        sb.append(" does not contain node ");
        sb.append(strValueOf2);
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX INFO: renamed from: b */
    public abstract boolean mo81322b();

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final UnmodifiableIterator iterator() {
        return Iterators.m80441s(this.f87560b, this.f87561c);
    }

    /* JADX INFO: renamed from: e */
    public final Object m81324e() {
        return this.f87560b;
    }

    /* JADX INFO: renamed from: f */
    public final Object m81325f() {
        return this.f87561c;
    }

    /* JADX INFO: renamed from: k */
    public abstract Object mo81326k();

    /* JADX INFO: renamed from: l */
    public abstract Object mo81327l();
}
