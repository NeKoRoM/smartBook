package com.google.firebase.database.snapshot;

import com.google.firebase.database.core.Path;

/* JADX INFO: loaded from: classes12.dex */
public final class PathIndex extends Index {

    /* JADX INFO: renamed from: b */
    private final Path f90856b;

    public PathIndex(Path path) {
        if (path.size() == 1 && path.m84192n().m84783k()) {
            throw new IllegalArgumentException("Can't create PathIndex with '.priority' as key. Please use PriorityIndex instead!");
        }
        this.f90856b = path;
    }

    @Override // com.google.firebase.database.snapshot.Index
    /* JADX INFO: renamed from: c */
    public String mo84838c() {
        return this.f90856b.m84195v();
    }

    @Override // com.google.firebase.database.snapshot.Index
    /* JADX INFO: renamed from: e */
    public boolean mo84840e(Node node) {
        return !node.mo84790Q(this.f90856b).isEmpty();
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && PathIndex.class == obj.getClass() && this.f90856b.equals(((PathIndex) obj).f90856b);
    }

    @Override // com.google.firebase.database.snapshot.Index
    /* JADX INFO: renamed from: f */
    public NamedNode mo84841f(ChildKey childKey, Node node) {
        return new NamedNode(childKey, EmptyNode.m84834k().mo84791W(this.f90856b, node));
    }

    @Override // com.google.firebase.database.snapshot.Index
    /* JADX INFO: renamed from: g */
    public NamedNode mo84842g() {
        return new NamedNode(ChildKey.m84776e(), EmptyNode.m84834k().mo84791W(this.f90856b, Node.f90852r8));
    }

    public int hashCode() {
        return this.f90856b.hashCode();
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public int compare(NamedNode namedNode, NamedNode namedNode2) {
        int iCompareTo = namedNode.m84867d().mo84790Q(this.f90856b).compareTo(namedNode2.m84867d().mo84790Q(this.f90856b));
        return iCompareTo == 0 ? namedNode.m84866c().compareTo(namedNode2.m84866c()) : iCompareTo;
    }
}
