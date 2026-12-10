package com.google.firebase.database.snapshot;

/* JADX INFO: loaded from: classes3.dex */
public final class NamedNode {

    /* JADX INFO: renamed from: c */
    private static final NamedNode f90848c = new NamedNode(ChildKey.m84777g(), EmptyNode.m84834k());

    /* JADX INFO: renamed from: d */
    private static final NamedNode f90849d = new NamedNode(ChildKey.m84776e(), Node.f90852r8);

    /* JADX INFO: renamed from: a */
    private final ChildKey f90850a;

    /* JADX INFO: renamed from: b */
    private final Node f90851b;

    public NamedNode(ChildKey childKey, Node node) {
        this.f90850a = childKey;
        this.f90851b = node;
    }

    /* JADX INFO: renamed from: a */
    public static NamedNode m84864a() {
        return f90849d;
    }

    /* JADX INFO: renamed from: b */
    public static NamedNode m84865b() {
        return f90848c;
    }

    /* JADX INFO: renamed from: c */
    public ChildKey m84866c() {
        return this.f90850a;
    }

    /* JADX INFO: renamed from: d */
    public Node m84867d() {
        return this.f90851b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || NamedNode.class != obj.getClass()) {
            return false;
        }
        NamedNode namedNode = (NamedNode) obj;
        return this.f90850a.equals(namedNode.f90850a) && this.f90851b.equals(namedNode.f90851b);
    }

    public int hashCode() {
        return (this.f90850a.hashCode() * 31) + this.f90851b.hashCode();
    }

    public String toString() {
        return "NamedNode{name=" + this.f90850a + ", node=" + this.f90851b + '}';
    }
}
