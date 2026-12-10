package com.google.firebase.database.snapshot;

import com.google.firebase.database.core.utilities.Utilities;

/* JADX INFO: loaded from: classes11.dex */
public class LongNode extends LeafNode<LongNode> {

    /* JADX INFO: renamed from: d */
    private final long f90847d;

    public LongNode(Long l2, Node node) {
        super(node);
        this.f90847d = l2.longValue();
    }

    @Override // com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: Y */
    public String mo84769Y(Node.HashVersion hashVersion) {
        return (m84859g(hashVersion) + "number:") + Utilities.m84584c(this.f90847d);
    }

    @Override // com.google.firebase.database.snapshot.LeafNode
    /* JADX INFO: renamed from: e */
    protected LeafNode.LeafType mo84771e() {
        return LeafNode.LeafType.Number;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof LongNode)) {
            return false;
        }
        LongNode longNode = (LongNode) obj;
        return this.f90847d == longNode.f90847d && this.f90839b.equals(longNode.f90839b);
    }

    @Override // com.google.firebase.database.snapshot.Node
    public Object getValue() {
        return Long.valueOf(this.f90847d);
    }

    public int hashCode() {
        long j3 = this.f90847d;
        return ((int) (j3 ^ (j3 >>> 32))) + this.f90839b.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.firebase.database.snapshot.LeafNode
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public int mo84770a(LongNode longNode) {
        return Utilities.m84583b(this.f90847d, longNode.f90847d);
    }

    @Override // com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public LongNode mo84768V0(Node node) {
        return new LongNode(Long.valueOf(this.f90847d), node);
    }
}
