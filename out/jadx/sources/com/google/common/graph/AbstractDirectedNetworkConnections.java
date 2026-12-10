package com.google.common.graph;

import com.google.common.collect.Iterables;
import com.google.common.collect.Iterators;
import com.google.common.collect.Sets;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.math.IntMath;
import java.util.AbstractSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes11.dex */
@ElementTypesAreNonnullByDefault
abstract class AbstractDirectedNetworkConnections<N, E> implements NetworkConnections<N, E> {

    /* JADX INFO: renamed from: a */
    final Map f87513a;

    /* JADX INFO: renamed from: b */
    final Map f87514b;

    /* JADX INFO: renamed from: c */
    private int f87515c;

    /* JADX INFO: renamed from: com.google.common.graph.AbstractDirectedNetworkConnections$1 */
    /* JADX INFO: loaded from: classes2.dex */
    class C112821 extends AbstractSet<Object> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AbstractDirectedNetworkConnections f87516b;

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public UnmodifiableIterator iterator() {
            return Iterators.m80422N((this.f87516b.f87515c == 0 ? Iterables.m80388d(this.f87516b.f87513a.keySet(), this.f87516b.f87514b.keySet()) : Sets.m80997o(this.f87516b.f87513a.keySet(), this.f87516b.f87514b.keySet())).iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f87516b.f87513a.containsKey(obj) || this.f87516b.f87514b.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return IntMath.m81583j(this.f87516b.f87513a.size(), this.f87516b.f87514b.size() - this.f87516b.f87515c);
        }
    }

    @Override // com.google.common.graph.NetworkConnections
    /* JADX INFO: renamed from: a */
    public Set mo81271a() {
        return Sets.m80997o(mo81283c(), mo81282b());
    }

    @Override // com.google.common.graph.NetworkConnections
    /* JADX INFO: renamed from: d */
    public Object mo81272d(Object obj) {
        Object obj2 = this.f87514b.get(obj);
        Objects.requireNonNull(obj2);
        return obj2;
    }
}
