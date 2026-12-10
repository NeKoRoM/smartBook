package com.google.firebase.database.snapshot;

/* JADX INFO: loaded from: classes11.dex */
public class ValueIndex extends Index {

    /* JADX INFO: renamed from: b */
    private static final ValueIndex f90863b = new ValueIndex();

    private ValueIndex() {
    }

    /* JADX INFO: renamed from: j */
    public static ValueIndex m84883j() {
        return f90863b;
    }

    @Override // com.google.firebase.database.snapshot.Index
    /* JADX INFO: renamed from: c */
    public String mo84838c() {
        return ".value";
    }

    @Override // com.google.firebase.database.snapshot.Index
    /* JADX INFO: renamed from: e */
    public boolean mo84840e(Node node) {
        return true;
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        return obj instanceof ValueIndex;
    }

    @Override // com.google.firebase.database.snapshot.Index
    /* JADX INFO: renamed from: f */
    public NamedNode mo84841f(ChildKey childKey, Node node) {
        return new NamedNode(childKey, node);
    }

    @Override // com.google.firebase.database.snapshot.Index
    /* JADX INFO: renamed from: g */
    public NamedNode mo84842g() {
        return new NamedNode(ChildKey.m84776e(), Node.f90852r8);
    }

    public int hashCode() {
        return 4;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public int compare(NamedNode namedNode, NamedNode namedNode2) {
        int iCompareTo = namedNode.m84867d().compareTo(namedNode2.m84867d());
        return iCompareTo == 0 ? namedNode.m84866c().compareTo(namedNode2.m84866c()) : iCompareTo;
    }

    public String toString() {
        return "ValueIndex";
    }
}
