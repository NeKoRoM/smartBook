package com.google.firebase.database.snapshot;

import com.google.firebase.database.core.utilities.Utilities;

/* JADX INFO: loaded from: classes14.dex */
public class DoubleNode extends LeafNode<DoubleNode> {

    /* JADX INFO: renamed from: d */
    private final Double f90832d;

    public DoubleNode(Double d3, Node node) {
        super(node);
        this.f90832d = d3;
    }

    @Override // com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: Y */
    public String mo84769Y(Node.HashVersion hashVersion) {
        return (m84859g(hashVersion) + "number:") + Utilities.m84584c(this.f90832d.doubleValue());
    }

    @Override // com.google.firebase.database.snapshot.LeafNode
    /* JADX INFO: renamed from: e */
    protected LeafNode.LeafType mo84771e() {
        return LeafNode.LeafType.Number;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DoubleNode)) {
            return false;
        }
        DoubleNode doubleNode = (DoubleNode) obj;
        return this.f90832d.equals(doubleNode.f90832d) && this.f90839b.equals(doubleNode.f90839b);
    }

    @Override // com.google.firebase.database.snapshot.Node
    public Object getValue() {
        return this.f90832d;
    }

    public int hashCode() {
        return this.f90832d.hashCode() + this.f90839b.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.firebase.database.snapshot.LeafNode
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public int mo84770a(DoubleNode doubleNode) {
        return this.f90832d.compareTo(doubleNode.f90832d);
    }

    @Override // com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public DoubleNode mo84768V0(Node node) {
        Utilities.m84587f(PriorityUtilities.m84876b(node));
        return new DoubleNode(this.f90832d, node);
    }
}
