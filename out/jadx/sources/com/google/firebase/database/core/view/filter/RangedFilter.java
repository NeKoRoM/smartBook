package com.google.firebase.database.core.view.filter;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.view.QueryParams;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.EmptyNode;
import com.google.firebase.database.snapshot.Index;
import com.google.firebase.database.snapshot.IndexedNode;
import com.google.firebase.database.snapshot.NamedNode;
import com.google.firebase.database.snapshot.Node;
import com.google.firebase.database.snapshot.PriorityUtilities;

/* JADX INFO: loaded from: classes3.dex */
public class RangedFilter implements NodeFilter {

    /* JADX INFO: renamed from: a */
    private final IndexedFilter f90741a;

    /* JADX INFO: renamed from: b */
    private final Index f90742b;

    /* JADX INFO: renamed from: c */
    private final NamedNode f90743c;

    /* JADX INFO: renamed from: d */
    private final NamedNode f90744d;

    public RangedFilter(QueryParams queryParams) {
        this.f90741a = new IndexedFilter(queryParams.m84673b());
        this.f90742b = queryParams.m84673b();
        this.f90743c = m84735i(queryParams);
        this.f90744d = m84734g(queryParams);
    }

    /* JADX INFO: renamed from: g */
    private static NamedNode m84734g(QueryParams queryParams) {
        if (!queryParams.m84681j()) {
            return queryParams.m84673b().mo84842g();
        }
        return queryParams.m84673b().mo84841f(queryParams.m84674c(), queryParams.m84675d());
    }

    /* JADX INFO: renamed from: i */
    private static NamedNode m84735i(QueryParams queryParams) {
        if (!queryParams.m84683l()) {
            return queryParams.m84673b().m84843h();
        }
        return queryParams.m84673b().mo84841f(queryParams.m84676e(), queryParams.m84677f());
    }

    @Override // com.google.firebase.database.core.view.filter.NodeFilter
    /* JADX INFO: renamed from: a */
    public NodeFilter mo84728a() {
        return this.f90741a;
    }

    @Override // com.google.firebase.database.core.view.filter.NodeFilter
    /* JADX INFO: renamed from: b */
    public IndexedNode mo84729b(IndexedNode indexedNode, ChildKey childKey, Node node, Path path, NodeFilter.CompleteChildSource completeChildSource, ChildChangeAccumulator childChangeAccumulator) {
        if (!m84738j(new NamedNode(childKey, node))) {
            node = EmptyNode.m84834k();
        }
        return this.f90741a.mo84729b(indexedNode, childKey, node, path, completeChildSource, childChangeAccumulator);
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
        if (indexedNode2.m84850h().mo84786F0()) {
            indexedNodeM84846e = IndexedNode.m84846e(EmptyNode.m84834k(), this.f90742b);
        } else {
            IndexedNode indexedNodeM84854m = indexedNode2.m84854m(PriorityUtilities.m84875a());
            for (NamedNode namedNode : indexedNode2) {
                if (!m84738j(namedNode)) {
                    indexedNodeM84854m = indexedNodeM84854m.m84853l(namedNode.m84866c(), EmptyNode.m84834k());
                }
            }
            indexedNodeM84846e = indexedNodeM84854m;
        }
        return this.f90741a.mo84732e(indexedNode, indexedNodeM84846e, childChangeAccumulator);
    }

    /* JADX INFO: renamed from: f */
    public NamedNode m84736f() {
        return this.f90744d;
    }

    @Override // com.google.firebase.database.core.view.filter.NodeFilter
    public Index getIndex() {
        return this.f90742b;
    }

    /* JADX INFO: renamed from: h */
    public NamedNode m84737h() {
        return this.f90743c;
    }

    /* JADX INFO: renamed from: j */
    public boolean m84738j(NamedNode namedNode) {
        return this.f90742b.compare(m84737h(), namedNode) <= 0 && this.f90742b.compare(namedNode, m84736f()) <= 0;
    }
}
