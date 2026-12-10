package com.google.firebase.database.snapshot;

import com.google.firebase.database.core.utilities.Utilities;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DeferredValueNode extends LeafNode<DeferredValueNode> {

    /* JADX INFO: renamed from: d */
    private Map f90831d;

    public DeferredValueNode(Map map, Node node) {
        super(node);
        this.f90831d = map;
    }

    @Override // com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: Y */
    public String mo84769Y(Node.HashVersion hashVersion) {
        return m84859g(hashVersion) + "deferredValue:" + this.f90831d;
    }

    @Override // com.google.firebase.database.snapshot.LeafNode
    /* JADX INFO: renamed from: e */
    protected LeafNode.LeafType mo84771e() {
        return LeafNode.LeafType.DeferredValue;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DeferredValueNode)) {
            return false;
        }
        DeferredValueNode deferredValueNode = (DeferredValueNode) obj;
        return this.f90831d.equals(deferredValueNode.f90831d) && this.f90839b.equals(deferredValueNode.f90839b);
    }

    @Override // com.google.firebase.database.snapshot.Node
    public Object getValue() {
        return this.f90831d;
    }

    public int hashCode() {
        return this.f90831d.hashCode() + this.f90839b.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.firebase.database.snapshot.LeafNode
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public int mo84770a(DeferredValueNode deferredValueNode) {
        return 0;
    }

    @Override // com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public DeferredValueNode mo84768V0(Node node) {
        Utilities.m84587f(PriorityUtilities.m84876b(node));
        return new DeferredValueNode(this.f90831d, node);
    }
}
