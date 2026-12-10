package com.google.firebase.database.snapshot;

/* JADX INFO: loaded from: classes.dex */
public class PriorityIndex extends Index {

    /* JADX INFO: renamed from: b */
    private static final PriorityIndex f90857b = new PriorityIndex();

    private PriorityIndex() {
    }

    /* JADX INFO: renamed from: j */
    public static PriorityIndex m84873j() {
        return f90857b;
    }

    @Override // com.google.firebase.database.snapshot.Index
    /* JADX INFO: renamed from: c */
    public String mo84838c() {
        throw new IllegalArgumentException("Can't get query definition on priority index!");
    }

    @Override // com.google.firebase.database.snapshot.Index
    /* JADX INFO: renamed from: e */
    public boolean mo84840e(Node node) {
        return !node.mo84788K().isEmpty();
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        return obj instanceof PriorityIndex;
    }

    @Override // com.google.firebase.database.snapshot.Index
    /* JADX INFO: renamed from: f */
    public NamedNode mo84841f(ChildKey childKey, Node node) {
        return new NamedNode(childKey, new StringNode("[PRIORITY-POST]", node));
    }

    @Override // com.google.firebase.database.snapshot.Index
    /* JADX INFO: renamed from: g */
    public NamedNode mo84842g() {
        return mo84841f(ChildKey.m84776e(), Node.f90852r8);
    }

    public int hashCode() {
        return 3155577;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public int compare(NamedNode namedNode, NamedNode namedNode2) {
        return NodeUtilities.m84871c(namedNode.m84866c(), namedNode.m84867d().mo84788K(), namedNode2.m84866c(), namedNode2.m84867d().mo84788K());
    }

    public String toString() {
        return "PriorityIndex";
    }
}
