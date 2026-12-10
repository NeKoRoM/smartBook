package com.google.firebase.database.core;

import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.ChildrenNode;
import com.google.firebase.database.snapshot.Node;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
class SparseSnapshotTree {

    /* JADX INFO: renamed from: a */
    private Node f90457a = null;

    /* JADX INFO: renamed from: b */
    private Map f90458b = null;

    /* JADX INFO: loaded from: classes.dex */
    public interface SparseSnapshotChildVisitor {
        /* JADX INFO: renamed from: a */
        void mo84318a(ChildKey childKey, SparseSnapshotTree sparseSnapshotTree);
    }

    /* JADX INFO: loaded from: classes3.dex */
    public interface SparseSnapshotTreeVisitor {
        /* JADX INFO: renamed from: a */
        void mo84262a(Path path, Node node);
    }

    /* JADX INFO: renamed from: a */
    public void m84314a(SparseSnapshotChildVisitor sparseSnapshotChildVisitor) {
        Map map = this.f90458b;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                sparseSnapshotChildVisitor.mo84318a((ChildKey) entry.getKey(), (SparseSnapshotTree) entry.getValue());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m84315b(final Path path, final SparseSnapshotTreeVisitor sparseSnapshotTreeVisitor) {
        Node node = this.f90457a;
        if (node != null) {
            sparseSnapshotTreeVisitor.mo84262a(path, node);
        } else {
            m84314a(new SparseSnapshotChildVisitor() { // from class: com.google.firebase.database.core.SparseSnapshotTree.2
                @Override // com.google.firebase.database.core.SparseSnapshotTree.SparseSnapshotChildVisitor
                /* JADX INFO: renamed from: a */
                public void mo84318a(ChildKey childKey, SparseSnapshotTree sparseSnapshotTree) {
                    sparseSnapshotTree.m84315b(path.m84188h(childKey), sparseSnapshotTreeVisitor);
                }
            });
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m84316c(final Path path) {
        if (path.isEmpty()) {
            this.f90457a = null;
            this.f90458b = null;
            return true;
        }
        Node node = this.f90457a;
        if (node != null) {
            if (node.mo84786F0()) {
                return false;
            }
            ChildrenNode childrenNode = (ChildrenNode) this.f90457a;
            this.f90457a = null;
            childrenNode.m84794d(new ChildrenNode.ChildVisitor() { // from class: com.google.firebase.database.core.SparseSnapshotTree.1
                @Override // com.google.firebase.database.snapshot.ChildrenNode.ChildVisitor
                /* JADX INFO: renamed from: b */
                public void mo84310b(ChildKey childKey, Node node2) {
                    SparseSnapshotTree.this.m84317d(path.m84188h(childKey), node2);
                }
            });
            return m84316c(path);
        }
        if (this.f90458b == null) {
            return true;
        }
        ChildKey childKeyM84192n = path.m84192n();
        Path pathM84194u = path.m84194u();
        if (this.f90458b.containsKey(childKeyM84192n) && ((SparseSnapshotTree) this.f90458b.get(childKeyM84192n)).m84316c(pathM84194u)) {
            this.f90458b.remove(childKeyM84192n);
        }
        if (!this.f90458b.isEmpty()) {
            return false;
        }
        this.f90458b = null;
        return true;
    }

    /* JADX INFO: renamed from: d */
    public void m84317d(Path path, Node node) {
        if (path.isEmpty()) {
            this.f90457a = node;
            this.f90458b = null;
            return;
        }
        Node node2 = this.f90457a;
        if (node2 != null) {
            this.f90457a = node2.mo84791W(path, node);
            return;
        }
        if (this.f90458b == null) {
            this.f90458b = new HashMap();
        }
        ChildKey childKeyM84192n = path.m84192n();
        if (!this.f90458b.containsKey(childKeyM84192n)) {
            this.f90458b.put(childKeyM84192n, new SparseSnapshotTree());
        }
        ((SparseSnapshotTree) this.f90458b.get(childKeyM84192n)).m84317d(path.m84194u(), node);
    }
}
