package com.google.firebase.database.collection;

import java.util.Comparator;

/* JADX INFO: loaded from: classes12.dex */
public class LLRBEmptyNode<K, V> implements LLRBNode<K, V> {

    /* JADX INFO: renamed from: a */
    private static final LLRBEmptyNode f90092a = new LLRBEmptyNode();

    private LLRBEmptyNode() {
    }

    /* JADX INFO: renamed from: h */
    public static LLRBEmptyNode m83866h() {
        return f90092a;
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    /* JADX INFO: renamed from: a */
    public void mo83867a(LLRBNode.NodeVisitor nodeVisitor) {
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    /* JADX INFO: renamed from: b */
    public boolean mo83862b() {
        return false;
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    /* JADX INFO: renamed from: c */
    public LLRBNode mo83868c(Object obj, Object obj2, Comparator comparator) {
        return new LLRBRedValueNode(obj, obj2);
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    /* JADX INFO: renamed from: d */
    public LLRBNode mo83869d(Object obj, Comparator comparator) {
        return this;
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    /* JADX INFO: renamed from: e */
    public LLRBNode mo83870e(Object obj, Object obj2, LLRBNode.Color color, LLRBNode lLRBNode, LLRBNode lLRBNode2) {
        return this;
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    /* JADX INFO: renamed from: f */
    public LLRBNode mo83871f() {
        return this;
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    /* JADX INFO: renamed from: g */
    public LLRBNode mo83872g() {
        return this;
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public Object getKey() {
        return null;
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public LLRBNode getLeft() {
        return this;
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public LLRBNode getRight() {
        return this;
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public Object getValue() {
        return null;
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public boolean isEmpty() {
        return true;
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public int size() {
        return 0;
    }
}
