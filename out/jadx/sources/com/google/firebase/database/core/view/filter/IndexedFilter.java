package com.google.firebase.database.core.view.filter;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.core.view.Change;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.Index;
import com.google.firebase.database.snapshot.IndexedNode;
import com.google.firebase.database.snapshot.NamedNode;
import com.google.firebase.database.snapshot.Node;

/* JADX INFO: loaded from: classes5.dex */
public class IndexedFilter implements NodeFilter {

    /* JADX INFO: renamed from: a */
    private final Index f90736a;

    public IndexedFilter(Index index) {
        this.f90736a = index;
    }

    @Override // com.google.firebase.database.core.view.filter.NodeFilter
    /* JADX INFO: renamed from: a */
    public NodeFilter mo84728a() {
        return this;
    }

    @Override // com.google.firebase.database.core.view.filter.NodeFilter
    /* JADX INFO: renamed from: b */
    public IndexedNode mo84729b(IndexedNode indexedNode, ChildKey childKey, Node node, Path path, NodeFilter.CompleteChildSource completeChildSource, ChildChangeAccumulator childChangeAccumulator) {
        Utilities.m84588g(indexedNode.m84852k(this.f90736a), "The index must match the filter");
        Node nodeM84850h = indexedNode.m84850h();
        Node nodeMo84793b0 = nodeM84850h.mo84793b0(childKey);
        if (nodeMo84793b0.mo84790Q(path).equals(node.mo84790Q(path)) && nodeMo84793b0.isEmpty() == node.isEmpty()) {
            return indexedNode;
        }
        if (childChangeAccumulator != null) {
            if (node.isEmpty()) {
                if (nodeM84850h.mo84800m1(childKey)) {
                    childChangeAccumulator.m84727b(Change.m84650h(childKey, nodeMo84793b0));
                } else {
                    Utilities.m84588g(nodeM84850h.mo84786F0(), "A child remove without an old child only makes sense on a leaf node");
                }
            } else if (nodeMo84793b0.isEmpty()) {
                childChangeAccumulator.m84727b(Change.m84645c(childKey, node));
            } else {
                childChangeAccumulator.m84727b(Change.m84647e(childKey, node, nodeMo84793b0));
            }
        }
        return (nodeM84850h.mo84786F0() && node.isEmpty()) ? indexedNode : indexedNode.m84853l(childKey, node);
    }

    @Override // com.google.firebase.database.core.view.filter.NodeFilter
    /* JADX INFO: renamed from: c */
    public IndexedNode mo84730c(IndexedNode indexedNode, Node node) {
        return indexedNode.m84850h().isEmpty() ? indexedNode : indexedNode.m84854m(node);
    }

    @Override // com.google.firebase.database.core.view.filter.NodeFilter
    /* JADX INFO: renamed from: d */
    public boolean mo84731d() {
        return false;
    }

    @Override // com.google.firebase.database.core.view.filter.NodeFilter
    /* JADX INFO: renamed from: e */
    public IndexedNode mo84732e(IndexedNode indexedNode, IndexedNode indexedNode2, ChildChangeAccumulator childChangeAccumulator) {
        Utilities.m84588g(indexedNode2.m84852k(this.f90736a), "Can't use IndexedNode that doesn't have filter's index");
        if (childChangeAccumulator != null) {
            for (NamedNode namedNode : indexedNode.m84850h()) {
                if (!indexedNode2.m84850h().mo84800m1(namedNode.m84866c())) {
                    childChangeAccumulator.m84727b(Change.m84650h(namedNode.m84866c(), namedNode.m84867d()));
                }
            }
            if (!indexedNode2.m84850h().mo84786F0()) {
                for (NamedNode namedNode2 : indexedNode2.m84850h()) {
                    if (indexedNode.m84850h().mo84800m1(namedNode2.m84866c())) {
                        Node nodeMo84793b0 = indexedNode.m84850h().mo84793b0(namedNode2.m84866c());
                        if (!nodeMo84793b0.equals(namedNode2.m84867d())) {
                            childChangeAccumulator.m84727b(Change.m84647e(namedNode2.m84866c(), namedNode2.m84867d(), nodeMo84793b0));
                        }
                    } else {
                        childChangeAccumulator.m84727b(Change.m84645c(namedNode2.m84866c(), namedNode2.m84867d()));
                    }
                }
            }
        }
        return indexedNode2;
    }

    @Override // com.google.firebase.database.core.view.filter.NodeFilter
    public Index getIndex() {
        return this.f90736a;
    }
}
