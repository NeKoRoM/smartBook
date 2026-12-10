package com.google.firebase.database.core;

import com.google.firebase.database.core.view.CacheNode;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.Index;
import com.google.firebase.database.snapshot.NamedNode;
import com.google.firebase.database.snapshot.Node;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class WriteTreeRef {

    /* JADX INFO: renamed from: a */
    private final Path f90560a;

    /* JADX INFO: renamed from: b */
    private final WriteTree f90561b;

    public WriteTreeRef(Path path, WriteTree writeTree) {
        this.f90560a = path;
        this.f90561b = writeTree;
    }

    /* JADX INFO: renamed from: a */
    public Node m84441a(ChildKey childKey, CacheNode cacheNode) {
        return this.f90561b.m84429c(this.f90560a, childKey, cacheNode);
    }

    /* JADX INFO: renamed from: b */
    public Node m84442b(Node node) {
        return m84443c(node, Collections.emptyList());
    }

    /* JADX INFO: renamed from: c */
    public Node m84443c(Node node, List list) {
        return m84444d(node, list, false);
    }

    /* JADX INFO: renamed from: d */
    public Node m84444d(Node node, List list, boolean z2) {
        return this.f90561b.m84430d(this.f90560a, node, list, z2);
    }

    /* JADX INFO: renamed from: e */
    public Node m84445e(Node node) {
        return this.f90561b.m84431e(this.f90560a, node);
    }

    /* JADX INFO: renamed from: f */
    public Node m84446f(Path path, Node node, Node node2) {
        return this.f90561b.m84432f(this.f90560a, path, node, node2);
    }

    /* JADX INFO: renamed from: g */
    public NamedNode m84447g(Node node, NamedNode namedNode, boolean z2, Index index) {
        return this.f90561b.m84433g(this.f90560a, node, namedNode, z2, index);
    }

    /* JADX INFO: renamed from: h */
    public WriteTreeRef m84448h(ChildKey childKey) {
        return new WriteTreeRef(this.f90560a.m84188h(childKey), this.f90561b);
    }

    /* JADX INFO: renamed from: i */
    public Node m84449i(Path path) {
        return this.f90561b.m84438o(this.f90560a.m84187g(path));
    }
}
