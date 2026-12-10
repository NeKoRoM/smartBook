package com.google.common.graph;

import com.google.common.base.Function;
import com.google.common.collect.Iterators;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes12.dex */
@ElementTypesAreNonnullByDefault
final class UndirectedGraphConnections<N, V> implements GraphConnections<N, V> {

    /* JADX INFO: renamed from: a */
    private final Map f87623a;

    /* JADX INFO: renamed from: com.google.common.graph.UndirectedGraphConnections$1 */
    /* JADX INFO: loaded from: classes9.dex */
    static /* synthetic */ class C113121 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f87624a;

        static {
            int[] iArr = new int[ElementOrder.Type.values().length];
            f87624a = iArr;
            try {
                iArr[ElementOrder.Type.UNORDERED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f87624a[ElementOrder.Type.STABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // com.google.common.graph.GraphConnections
    /* JADX INFO: renamed from: a */
    public Set mo81300a() {
        return Collections.unmodifiableSet(this.f87623a.keySet());
    }

    @Override // com.google.common.graph.GraphConnections
    /* JADX INFO: renamed from: b */
    public Set mo81301b() {
        return mo81300a();
    }

    @Override // com.google.common.graph.GraphConnections
    /* JADX INFO: renamed from: c */
    public Set mo81302c() {
        return mo81300a();
    }

    @Override // com.google.common.graph.GraphConnections
    /* JADX INFO: renamed from: d */
    public Object mo81303d(Object obj) {
        return this.f87623a.get(obj);
    }

    @Override // com.google.common.graph.GraphConnections
    /* JADX INFO: renamed from: e */
    public Iterator mo81304e(final Object obj) {
        return Iterators.m80421M(this.f87623a.keySet().iterator(), new Function() { // from class: com.google.common.graph.j
            @Override // com.google.common.base.Function
            public final Object apply(Object obj2) {
                return EndpointPair.m81320m(obj, obj2);
            }
        });
    }
}
