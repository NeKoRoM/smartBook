package com.google.common.graph;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.AbstractIterator;
import com.google.common.collect.Iterators;
import com.google.common.collect.UnmodifiableIterator;
import java.util.AbstractSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes8.dex */
@ElementTypesAreNonnullByDefault
final class DirectedGraphConnections<N, V> implements GraphConnections<N, V> {

    /* JADX INFO: renamed from: e */
    private static final Object f87527e = new Object();

    /* JADX INFO: renamed from: a */
    private final Map f87528a;

    /* JADX INFO: renamed from: b */
    private final List f87529b;

    /* JADX INFO: renamed from: c */
    private int f87530c;

    /* JADX INFO: renamed from: d */
    private int f87531d;

    /* JADX INFO: renamed from: com.google.common.graph.DirectedGraphConnections$5 */
    /* JADX INFO: loaded from: classes5.dex */
    static /* synthetic */ class C112925 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f87543a;

        static {
            int[] iArr = new int[ElementOrder.Type.values().length];
            f87543a = iArr;
            try {
                iArr[ElementOrder.Type.UNORDERED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f87543a[ElementOrder.Type.STABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes5.dex */
    static abstract class NodeConnection<N> {

        /* JADX INFO: renamed from: a */
        final Object f87544a;

        static final class Pred<N> extends NodeConnection<N> {
            public boolean equals(Object obj) {
                if (obj instanceof Pred) {
                    return this.f87544a.equals(((Pred) obj).f87544a);
                }
                return false;
            }

            public int hashCode() {
                return Pred.class.hashCode() + this.f87544a.hashCode();
            }
        }

        /* JADX INFO: loaded from: classes8.dex */
        static final class Succ<N> extends NodeConnection<N> {
            public boolean equals(Object obj) {
                if (obj instanceof Succ) {
                    return this.f87544a.equals(((Succ) obj).f87544a);
                }
                return false;
            }

            public int hashCode() {
                return Succ.class.hashCode() + this.f87544a.hashCode();
            }
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static final class PredAndSucc {

        /* JADX INFO: renamed from: a */
        private final Object f87545a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static boolean m81295o(Object obj) {
        return obj == f87527e || (obj instanceof PredAndSucc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static boolean m81296p(Object obj) {
        return (obj == f87527e || obj == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static /* synthetic */ EndpointPair m81297q(Object obj, Object obj2) {
        return EndpointPair.m81319j(obj2, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static /* synthetic */ EndpointPair m81299s(Object obj, NodeConnection nodeConnection) {
        return nodeConnection instanceof NodeConnection.Succ ? EndpointPair.m81319j(obj, nodeConnection.f87544a) : EndpointPair.m81319j(nodeConnection.f87544a, obj);
    }

    @Override // com.google.common.graph.GraphConnections
    /* JADX INFO: renamed from: a */
    public Set mo81300a() {
        return this.f87529b == null ? Collections.unmodifiableSet(this.f87528a.keySet()) : new AbstractSet<N>() { // from class: com.google.common.graph.DirectedGraphConnections.1
            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public UnmodifiableIterator iterator() {
                final Iterator it = DirectedGraphConnections.this.f87529b.iterator();
                final HashSet hashSet = new HashSet();
                return new AbstractIterator<N>(this) { // from class: com.google.common.graph.DirectedGraphConnections.1.1
                    @Override // com.google.common.collect.AbstractIterator
                    /* JADX INFO: renamed from: a */
                    protected Object mo79611a() {
                        while (it.hasNext()) {
                            NodeConnection nodeConnection = (NodeConnection) it.next();
                            if (hashSet.add(nodeConnection.f87544a)) {
                                return nodeConnection.f87544a;
                            }
                        }
                        return m79612b();
                    }
                };
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return DirectedGraphConnections.this.f87528a.containsKey(obj);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return DirectedGraphConnections.this.f87528a.size();
            }
        };
    }

    @Override // com.google.common.graph.GraphConnections
    /* JADX INFO: renamed from: b */
    public Set mo81301b() {
        return new AbstractSet<N>() { // from class: com.google.common.graph.DirectedGraphConnections.3
            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public UnmodifiableIterator iterator() {
                if (DirectedGraphConnections.this.f87529b == null) {
                    final Iterator it = DirectedGraphConnections.this.f87528a.entrySet().iterator();
                    return new AbstractIterator<N>(this) { // from class: com.google.common.graph.DirectedGraphConnections.3.1
                        @Override // com.google.common.collect.AbstractIterator
                        /* JADX INFO: renamed from: a */
                        protected Object mo79611a() {
                            while (it.hasNext()) {
                                Map.Entry entry = (Map.Entry) it.next();
                                if (DirectedGraphConnections.m81296p(entry.getValue())) {
                                    return entry.getKey();
                                }
                            }
                            return m79612b();
                        }
                    };
                }
                final Iterator it2 = DirectedGraphConnections.this.f87529b.iterator();
                return new AbstractIterator<N>(this) { // from class: com.google.common.graph.DirectedGraphConnections.3.2
                    @Override // com.google.common.collect.AbstractIterator
                    /* JADX INFO: renamed from: a */
                    protected Object mo79611a() {
                        while (it2.hasNext()) {
                            NodeConnection nodeConnection = (NodeConnection) it2.next();
                            if (nodeConnection instanceof NodeConnection.Succ) {
                                return nodeConnection.f87544a;
                            }
                        }
                        return m79612b();
                    }
                };
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return DirectedGraphConnections.m81296p(DirectedGraphConnections.this.f87528a.get(obj));
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return DirectedGraphConnections.this.f87531d;
            }
        };
    }

    @Override // com.google.common.graph.GraphConnections
    /* JADX INFO: renamed from: c */
    public Set mo81302c() {
        return new AbstractSet<N>() { // from class: com.google.common.graph.DirectedGraphConnections.2
            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public UnmodifiableIterator iterator() {
                if (DirectedGraphConnections.this.f87529b == null) {
                    final Iterator it = DirectedGraphConnections.this.f87528a.entrySet().iterator();
                    return new AbstractIterator<N>(this) { // from class: com.google.common.graph.DirectedGraphConnections.2.1
                        @Override // com.google.common.collect.AbstractIterator
                        /* JADX INFO: renamed from: a */
                        protected Object mo79611a() {
                            while (it.hasNext()) {
                                Map.Entry entry = (Map.Entry) it.next();
                                if (DirectedGraphConnections.m81295o(entry.getValue())) {
                                    return entry.getKey();
                                }
                            }
                            return m79612b();
                        }
                    };
                }
                final Iterator it2 = DirectedGraphConnections.this.f87529b.iterator();
                return new AbstractIterator<N>(this) { // from class: com.google.common.graph.DirectedGraphConnections.2.2
                    @Override // com.google.common.collect.AbstractIterator
                    /* JADX INFO: renamed from: a */
                    protected Object mo79611a() {
                        while (it2.hasNext()) {
                            NodeConnection nodeConnection = (NodeConnection) it2.next();
                            if (nodeConnection instanceof NodeConnection.Pred) {
                                return nodeConnection.f87544a;
                            }
                        }
                        return m79612b();
                    }
                };
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return DirectedGraphConnections.m81295o(DirectedGraphConnections.this.f87528a.get(obj));
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return DirectedGraphConnections.this.f87530c;
            }
        };
    }

    @Override // com.google.common.graph.GraphConnections
    /* JADX INFO: renamed from: d */
    public Object mo81303d(Object obj) {
        Preconditions.m79303q(obj);
        Object obj2 = this.f87528a.get(obj);
        if (obj2 == f87527e) {
            return null;
        }
        return obj2 instanceof PredAndSucc ? ((PredAndSucc) obj2).f87545a : obj2;
    }

    @Override // com.google.common.graph.GraphConnections
    /* JADX INFO: renamed from: e */
    public Iterator mo81304e(final Object obj) {
        Preconditions.m79303q(obj);
        List list = this.f87529b;
        final Iterator itM80429g = list == null ? Iterators.m80429g(Iterators.m80421M(mo81302c().iterator(), new Function() { // from class: com.google.common.graph.e
            @Override // com.google.common.base.Function
            public final Object apply(Object obj2) {
                return DirectedGraphConnections.m81297q(obj, obj2);
            }
        }), Iterators.m80421M(mo81301b().iterator(), new Function() { // from class: com.google.common.graph.f
            @Override // com.google.common.base.Function
            public final Object apply(Object obj2) {
                return EndpointPair.m81319j(obj, obj2);
            }
        })) : Iterators.m80421M(list.iterator(), new Function() { // from class: com.google.common.graph.g
            @Override // com.google.common.base.Function
            public final Object apply(Object obj2) {
                return DirectedGraphConnections.m81299s(obj, (DirectedGraphConnections.NodeConnection) obj2);
            }
        });
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        return new AbstractIterator<EndpointPair<N>>(this) { // from class: com.google.common.graph.DirectedGraphConnections.4
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.AbstractIterator
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public EndpointPair mo79611a() {
                while (itM80429g.hasNext()) {
                    EndpointPair endpointPair = (EndpointPair) itM80429g.next();
                    if (!endpointPair.m81324e().equals(endpointPair.m81325f()) || !atomicBoolean.getAndSet(true)) {
                        return endpointPair;
                    }
                }
                return (EndpointPair) m79612b();
            }
        };
    }
}
