package com.google.firebase.database.collection;

/* JADX INFO: loaded from: classes14.dex */
public class LLRBBlackValueNode<K, V> extends LLRBValueNode<K, V> {

    /* JADX INFO: renamed from: e */
    private int f90091e;

    LLRBBlackValueNode(Object obj, Object obj2, LLRBNode lLRBNode, LLRBNode lLRBNode2) {
        super(obj, obj2, lLRBNode, lLRBNode2);
        this.f90091e = -1;
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    /* JADX INFO: renamed from: b */
    public boolean mo83862b() {
        return false;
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
        return new LLRBBlackValueNode(obj, obj2, lLRBNode, lLRBNode2);
    }

    @Override // com.google.firebase.database.collection.LLRBValueNode
    /* JADX INFO: renamed from: l */
    protected LLRBNode.Color mo83864l() {
        return LLRBNode.Color.BLACK;
    }

    @Override // com.google.firebase.database.collection.LLRBValueNode
    /* JADX INFO: renamed from: s */
    void mo83865s(LLRBNode lLRBNode) {
        if (this.f90091e != -1) {
            throw new IllegalStateException("Can't set left after using size");
        }
        super.mo83865s(lLRBNode);
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public int size() {
        if (this.f90091e == -1) {
            this.f90091e = getLeft().size() + 1 + getRight().size();
        }
        return this.f90091e;
    }
}
