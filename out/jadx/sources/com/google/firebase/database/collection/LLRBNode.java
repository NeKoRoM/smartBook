package com.google.firebase.database.collection;

import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
public interface LLRBNode<K, V> {

    /* JADX INFO: loaded from: classes4.dex */
    public enum Color {
        RED,
        BLACK
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static abstract class NodeVisitor<K, V> implements ShortCircuitingNodeVisitor<K, V> {
        /* JADX INFO: renamed from: a */
        public abstract void mo83873a(Object obj, Object obj2);
    }

    /* JADX INFO: loaded from: classes10.dex */
    public interface ShortCircuitingNodeVisitor<K, V> {
    }

    /* JADX INFO: renamed from: a */
    void mo83867a(NodeVisitor nodeVisitor);

    /* JADX INFO: renamed from: b */
    boolean mo83862b();

    /* JADX INFO: renamed from: c */
    LLRBNode mo83868c(Object obj, Object obj2, Comparator comparator);

    /* JADX INFO: renamed from: d */
    LLRBNode mo83869d(Object obj, Comparator comparator);

    /* JADX INFO: renamed from: e */
    LLRBNode mo83870e(Object obj, Object obj2, Color color, LLRBNode lLRBNode, LLRBNode lLRBNode2);

    /* JADX INFO: renamed from: f */
    LLRBNode mo83871f();

    /* JADX INFO: renamed from: g */
    LLRBNode mo83872g();

    Object getKey();

    LLRBNode getLeft();

    LLRBNode getRight();

    Object getValue();

    boolean isEmpty();

    int size();
}
