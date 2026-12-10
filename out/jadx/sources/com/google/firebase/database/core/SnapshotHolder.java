package com.google.firebase.database.core;

import com.google.firebase.database.snapshot.EmptyNode;
import com.google.firebase.database.snapshot.Node;

/* JADX INFO: loaded from: classes14.dex */
public class SnapshotHolder {

    /* JADX INFO: renamed from: a */
    private Node f90456a;

    SnapshotHolder() {
        this.f90456a = EmptyNode.m84834k();
    }

    public SnapshotHolder(Node node) {
        this.f90456a = node;
    }

    /* JADX INFO: renamed from: a */
    public Node m84311a(Path path) {
        return this.f90456a.mo84790Q(path);
    }

    /* JADX INFO: renamed from: b */
    public Node m84312b() {
        return this.f90456a;
    }

    /* JADX INFO: renamed from: c */
    public void m84313c(Path path, Node node) {
        this.f90456a = this.f90456a.mo84791W(path, node);
    }
}
