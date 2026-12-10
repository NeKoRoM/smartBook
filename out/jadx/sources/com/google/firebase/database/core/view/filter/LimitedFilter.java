package com.google.firebase.database.core.view.filter;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.core.view.Change;
import com.google.firebase.database.core.view.QueryParams;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.EmptyNode;
import com.google.firebase.database.snapshot.Index;
import com.google.firebase.database.snapshot.IndexedNode;
import com.google.firebase.database.snapshot.NamedNode;
import com.google.firebase.database.snapshot.Node;
import com.google.firebase.database.snapshot.PriorityUtilities;
import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public class LimitedFilter implements NodeFilter {

    /* JADX INFO: renamed from: a */
    private final RangedFilter f90737a;

    /* JADX INFO: renamed from: b */
    private final Index f90738b;

    /* JADX INFO: renamed from: c */
    private final int f90739c;

    /* JADX INFO: renamed from: d */
    private final boolean f90740d;

    public LimitedFilter(QueryParams queryParams) {
        this.f90737a = new RangedFilter(queryParams);
        this.f90738b = queryParams.m84673b();
        this.f90739c = queryParams.m84678g();
        this.f90740d = !queryParams.m84685n();
    }

    /* JADX INFO: renamed from: f */
    private IndexedNode m84733f(IndexedNode indexedNode, ChildKey childKey, Node node, NodeFilter.CompleteChildSource completeChildSource, ChildChangeAccumulator childChangeAccumulator) {
        Utilities.m84587f(indexedNode.m84850h().mo84787J() == this.f90739c);
        NamedNode namedNode = new NamedNode(childKey, node);
        NamedNode namedNodeM84848f = this.f90740d ? indexedNode.m84848f() : indexedNode.m84849g();
        boolean zM84738j = this.f90737a.m84738j(namedNode);
        if (!indexedNode.m84850h().mo84800m1(childKey)) {
            if (node.isEmpty() || !zM84738j || this.f90738b.m84837a(namedNodeM84848f, namedNode, this.f90740d) < 0) {
                return indexedNode;
            }
            if (childChangeAccumulator != null) {
                childChangeAccumulator.m84727b(Change.m84650h(namedNodeM84848f.m84866c(), namedNodeM84848f.m84867d()));
                childChangeAccumulator.m84727b(Change.m84645c(childKey, node));
            }
            return indexedNode.m84853l(childKey, node).m84853l(namedNodeM84848f.m84866c(), EmptyNode.m84834k());
        }
        Node nodeMo84793b0 = indexedNode.m84850h().mo84793b0(childKey);
        NamedNode namedNodeMo84725b = completeChildSource.mo84725b(this.f90738b, namedNodeM84848f, this.f90740d);
        while (namedNodeMo84725b != null && (namedNodeMo84725b.m84866c().equals(childKey) || indexedNode.m84850h().mo84800m1(namedNodeMo84725b.m84866c()))) {
            namedNodeMo84725b = completeChildSource.mo84725b(this.f90738b, namedNodeMo84725b, this.f90740d);
        }
        int iM84837a = namedNodeMo84725b != null ? this.f90738b.m84837a(namedNodeMo84725b, namedNode, this.f90740d) : 1;
        if (zM84738j && !node.isEmpty() && iM84837a >= 0) {
            if (childChangeAccumulator != null) {
                childChangeAccumulator.m84727b(Change.m84647e(childKey, node, nodeMo84793b0));
            }
            return indexedNode.m84853l(childKey, node);
        }
        if (childChangeAccumulator != null) {
            childChangeAccumulator.m84727b(Change.m84650h(childKey, nodeMo84793b0));
        }
        IndexedNode indexedNodeM84853l = indexedNode.m84853l(childKey, EmptyNode.m84834k());
        if (namedNodeMo84725b == null || !this.f90737a.m84738j(namedNodeMo84725b)) {
            return indexedNodeM84853l;
        }
        if (childChangeAccumulator != null) {
            childChangeAccumulator.m84727b(Change.m84645c(namedNodeMo84725b.m84866c(), namedNodeMo84725b.m84867d()));
        }
        return indexedNodeM84853l.m84853l(namedNodeMo84725b.m84866c(), namedNodeMo84725b.m84867d());
    }

    @Override // com.google.firebase.database.core.view.filter.NodeFilter
    /* JADX INFO: renamed from: a */
    public NodeFilter mo84728a() {
        return this.f90737a.mo84728a();
    }

    @Override // com.google.firebase.database.core.view.filter.NodeFilter
    /* JADX INFO: renamed from: b */
    public IndexedNode mo84729b(IndexedNode indexedNode, ChildKey childKey, Node node, Path path, NodeFilter.CompleteChildSource completeChildSource, ChildChangeAccumulator childChangeAccumulator) {
        if (!this.f90737a.m84738j(new NamedNode(childKey, node))) {
            node = EmptyNode.m84834k();
        }
        Node node2 = node;
        if (indexedNode.m84850h().mo84793b0(childKey).equals(node2)) {
            return indexedNode;
        }
        return indexedNode.m84850h().mo84787J() < this.f90739c ? this.f90737a.mo84728a().mo84729b(indexedNode, childKey, node2, path, completeChildSource, childChangeAccumulator) : m84733f(indexedNode, childKey, node2, completeChildSource, childChangeAccumulator);
    }

    @Override // com.google.firebase.database.core.view.filter.NodeFilter
    /* JADX INFO: renamed from: c */
    public IndexedNode mo84730c(IndexedNode indexedNode, Node node) {
        return indexedNode;
    }

    @Override // com.google.firebase.database.core.view.filter.NodeFilter
    /* JADX INFO: renamed from: d */
    public boolean mo84731d() {
        return true;
    }

    @Override // com.google.firebase.database.core.view.filter.NodeFilter
    /* JADX INFO: renamed from: e */
    public IndexedNode mo84732e(IndexedNode indexedNode, IndexedNode indexedNode2, ChildChangeAccumulator childChangeAccumulator) {
        IndexedNode indexedNodeM84846e;
        Iterator<NamedNode> it;
        NamedNode namedNodeM84737h;
        NamedNode namedNodeM84736f;
        int i3;
        if (indexedNode2.m84850h().mo84786F0() || indexedNode2.m84850h().isEmpty()) {
            indexedNodeM84846e = IndexedNode.m84846e(EmptyNode.m84834k(), this.f90738b);
        } else {
            indexedNodeM84846e = indexedNode2.m84854m(PriorityUtilities.m84875a());
            if (this.f90740d) {
                it = indexedNode2.m84847M0();
                namedNodeM84737h = this.f90737a.m84736f();
                namedNodeM84736f = this.f90737a.m84737h();
                i3 = -1;
            } else {
                it = indexedNode2.iterator();
                namedNodeM84737h = this.f90737a.m84737h();
                namedNodeM84736f = this.f90737a.m84736f();
                i3 = 1;
            }
            boolean z2 = false;
            int i4 = 0;
            while (it.hasNext()) {
                NamedNode next = it.next();
                if (!z2 && this.f90738b.compare(namedNodeM84737h, next) * i3 <= 0) {
                    z2 = true;
                }
                if (!z2 || i4 >= this.f90739c || this.f90738b.compare(next, namedNodeM84736f) * i3 > 0) {
                    indexedNodeM84846e = indexedNodeM84846e.m84853l(next.m84866c(), EmptyNode.m84834k());
                } else {
                    i4++;
                }
            }
        }
        return this.f90737a.mo84728a().mo84732e(indexedNode, indexedNodeM84846e, childChangeAccumulator);
    }

    @Override // com.google.firebase.database.core.view.filter.NodeFilter
    public Index getIndex() {
        return this.f90738b;
    }
}
