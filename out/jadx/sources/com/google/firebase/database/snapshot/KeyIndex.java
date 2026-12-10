package com.google.firebase.database.snapshot;

import com.google.firebase.database.core.utilities.Utilities;

/* JADX INFO: loaded from: classes2.dex */
public class KeyIndex extends Index {

    /* JADX INFO: renamed from: b */
    private static final KeyIndex f90838b = new KeyIndex();

    private KeyIndex() {
    }

    /* JADX INFO: renamed from: j */
    public static KeyIndex m84855j() {
        return f90838b;
    }

    @Override // com.google.firebase.database.snapshot.Index
    /* JADX INFO: renamed from: c */
    public String mo84838c() {
        return ".key";
    }

    @Override // com.google.firebase.database.snapshot.Index
    /* JADX INFO: renamed from: e */
    public boolean mo84840e(Node node) {
        return true;
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        return obj instanceof KeyIndex;
    }

    @Override // com.google.firebase.database.snapshot.Index
    /* JADX INFO: renamed from: f */
    public NamedNode mo84841f(ChildKey childKey, Node node) {
        Utilities.m84587f(node instanceof StringNode);
        return new NamedNode(ChildKey.m84775d((String) node.getValue()), EmptyNode.m84834k());
    }

    @Override // com.google.firebase.database.snapshot.Index
    /* JADX INFO: renamed from: g */
    public NamedNode mo84842g() {
        return NamedNode.m84864a();
    }

    public int hashCode() {
        return 37;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public int compare(NamedNode namedNode, NamedNode namedNode2) {
        return namedNode.m84866c().compareTo(namedNode2.m84866c());
    }

    public String toString() {
        return "KeyIndex";
    }
}
