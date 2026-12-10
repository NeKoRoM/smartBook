package com.google.firebase.database.core.view.filter;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.Index;
import com.google.firebase.database.snapshot.IndexedNode;
import com.google.firebase.database.snapshot.NamedNode;
import com.google.firebase.database.snapshot.Node;

/* JADX INFO: loaded from: classes3.dex */
public interface NodeFilter {

    /* JADX INFO: loaded from: classes13.dex */
    public interface CompleteChildSource {
        /* JADX INFO: renamed from: a */
        Node mo84724a(ChildKey childKey);

        /* JADX INFO: renamed from: b */
        NamedNode mo84725b(Index index, NamedNode namedNode, boolean z2);
    }

    /* JADX INFO: renamed from: a */
    NodeFilter mo84728a();

    /* JADX INFO: renamed from: b */
    IndexedNode mo84729b(IndexedNode indexedNode, ChildKey childKey, Node node, Path path, CompleteChildSource completeChildSource, ChildChangeAccumulator childChangeAccumulator);

    /* JADX INFO: renamed from: c */
    IndexedNode mo84730c(IndexedNode indexedNode, Node node);

    /* JADX INFO: renamed from: d */
    boolean mo84731d();

    /* JADX INFO: renamed from: e */
    IndexedNode mo84732e(IndexedNode indexedNode, IndexedNode indexedNode2, ChildChangeAccumulator childChangeAccumulator);

    Index getIndex();
}
