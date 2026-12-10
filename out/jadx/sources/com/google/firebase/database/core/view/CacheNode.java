package com.google.firebase.database.core.view;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.IndexedNode;
import com.google.firebase.database.snapshot.Node;

/* JADX INFO: loaded from: classes8.dex */
public class CacheNode {

    /* JADX INFO: renamed from: a */
    private final IndexedNode f90675a;

    /* JADX INFO: renamed from: b */
    private final boolean f90676b;

    /* JADX INFO: renamed from: c */
    private final boolean f90677c;

    public CacheNode(IndexedNode indexedNode, boolean z2, boolean z3) {
        this.f90675a = indexedNode;
        this.f90676b = z2;
        this.f90677c = z3;
    }

    /* JADX INFO: renamed from: a */
    public IndexedNode m84636a() {
        return this.f90675a;
    }

    /* JADX INFO: renamed from: b */
    public Node m84637b() {
        return this.f90675a.m84850h();
    }

    /* JADX INFO: renamed from: c */
    public boolean m84638c(ChildKey childKey) {
        return (m84641f() && !this.f90677c) || this.f90675a.m84850h().mo84800m1(childKey);
    }

    /* JADX INFO: renamed from: d */
    public boolean m84639d(Path path) {
        if (path.isEmpty()) {
            return m84641f() && !this.f90677c;
        }
        return m84638c(path.m84192n());
    }

    /* JADX INFO: renamed from: e */
    public boolean m84640e() {
        return this.f90677c;
    }

    /* JADX INFO: renamed from: f */
    public boolean m84641f() {
        return this.f90676b;
    }
}
