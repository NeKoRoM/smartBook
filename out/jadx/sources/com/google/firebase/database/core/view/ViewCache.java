package com.google.firebase.database.core.view;

import com.google.firebase.database.snapshot.IndexedNode;
import com.google.firebase.database.snapshot.Node;

/* JADX INFO: loaded from: classes12.dex */
public class ViewCache {

    /* JADX INFO: renamed from: a */
    private final CacheNode f90725a;

    /* JADX INFO: renamed from: b */
    private final CacheNode f90726b;

    public ViewCache(CacheNode cacheNode, CacheNode cacheNode2) {
        this.f90725a = cacheNode;
        this.f90726b = cacheNode2;
    }

    /* JADX INFO: renamed from: a */
    public Node m84707a() {
        if (this.f90725a.m84641f()) {
            return this.f90725a.m84637b();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public Node m84708b() {
        if (this.f90726b.m84641f()) {
            return this.f90726b.m84637b();
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public CacheNode m84709c() {
        return this.f90725a;
    }

    /* JADX INFO: renamed from: d */
    public CacheNode m84710d() {
        return this.f90726b;
    }

    /* JADX INFO: renamed from: e */
    public ViewCache m84711e(IndexedNode indexedNode, boolean z2, boolean z3) {
        return new ViewCache(new CacheNode(indexedNode, z2, z3), this.f90726b);
    }

    /* JADX INFO: renamed from: f */
    public ViewCache m84712f(IndexedNode indexedNode, boolean z2, boolean z3) {
        return new ViewCache(this.f90725a, new CacheNode(indexedNode, z2, z3));
    }
}
