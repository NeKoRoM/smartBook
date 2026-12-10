package com.google.firebase.database.collection;

/* JADX INFO: loaded from: classes2.dex */
public class LLRBRedValueNode<K, V> extends LLRBValueNode<K, V> {
    LLRBRedValueNode(Object obj, Object obj2) {
        super(obj, obj2, LLRBEmptyNode.m83866h(), LLRBEmptyNode.m83866h());
    }

    LLRBRedValueNode(Object obj, Object obj2, LLRBNode lLRBNode, LLRBNode lLRBNode2) {
        super(obj, obj2, lLRBNode, lLRBNode2);
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    /* JADX INFO: renamed from: b */
    public boolean mo83862b() {
        return true;
    }

    @Override // com.google.firebase.database.collection.LLRBValueNode
    /* JADX INFO: renamed from: j */
    protected LLRBValueNode mo83863j(Object obj, Object obj2, LLRBNode lLRBNode, LLRBNode lLRBNode2) {
        if (obj == null) {
            obj = getKey();
        }
        if (obj2 == null) {
            obj2 = getValue();
        }
        if (lLRBNode == null) {
            lLRBNode = getLeft();
        }
        if (lLRBNode2 == null) {
            lLRBNode2 = getRight();
        }
        return new LLRBRedValueNode(obj, obj2, lLRBNode, lLRBNode2);
    }

    @Override // com.google.firebase.database.collection.LLRBValueNode
    /* JADX INFO: renamed from: l */
    protected LLRBNode.Color mo83864l() {
        return LLRBNode.Color.RED;
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public int size() {
        return getLeft().size() + 1 + getRight().size();
    }
}
