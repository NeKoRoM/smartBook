package com.google.firebase.database.snapshot;

/* JADX INFO: loaded from: classes6.dex */
public class BooleanNode extends LeafNode<BooleanNode> {

    /* JADX INFO: renamed from: d */
    private final boolean f90804d;

    public BooleanNode(Boolean bool, Node node) {
        super(node);
        this.f90804d = bool.booleanValue();
    }

    @Override // com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: Y */
    public String mo84769Y(Node.HashVersion hashVersion) {
        return m84859g(hashVersion) + "boolean:" + this.f90804d;
    }

    @Override // com.google.firebase.database.snapshot.LeafNode
    /* JADX INFO: renamed from: e */
    protected LeafNode.LeafType mo84771e() {
        return LeafNode.LeafType.Boolean;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BooleanNode)) {
            return false;
        }
        BooleanNode booleanNode = (BooleanNode) obj;
        return this.f90804d == booleanNode.f90804d && this.f90839b.equals(booleanNode.f90839b);
    }

    @Override // com.google.firebase.database.snapshot.Node
    public Object getValue() {
        return Boolean.valueOf(this.f90804d);
    }

    public int hashCode() {
        boolean z2 = this.f90804d;
        return (z2 ? 1 : 0) + this.f90839b.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.firebase.database.snapshot.LeafNode
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public int mo84770a(BooleanNode booleanNode) {
        boolean z2 = this.f90804d;
        if (z2 == booleanNode.f90804d) {
            return 0;
        }
        return z2 ? 1 : -1;
    }

    @Override // com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public BooleanNode mo84768V0(Node node) {
        return new BooleanNode(Boolean.valueOf(this.f90804d), node);
    }
}
