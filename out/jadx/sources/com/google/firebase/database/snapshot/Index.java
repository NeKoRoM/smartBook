package com.google.firebase.database.snapshot;

import com.google.firebase.database.core.Path;
import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Index implements Comparator<NamedNode> {
    /* JADX INFO: renamed from: b */
    public static Index m84836b(String str) {
        if (str.equals(".value")) {
            return ValueIndex.m84883j();
        }
        if (str.equals(".key")) {
            return KeyIndex.m84855j();
        }
        if (str.equals(".priority")) {
            throw new IllegalStateException("queryDefinition shouldn't ever be .priority since it's the default");
        }
        return new PathIndex(new Path(str));
    }

    /* JADX INFO: renamed from: a */
    public int m84837a(NamedNode namedNode, NamedNode namedNode2, boolean z2) {
        return z2 ? compare(namedNode2, namedNode) : compare(namedNode, namedNode2);
    }

    /* JADX INFO: renamed from: c */
    public abstract String mo84838c();

    /* JADX INFO: renamed from: d */
    public boolean m84839d(Node node, Node node2) {
        return compare(new NamedNode(ChildKey.m84777g(), node), new NamedNode(ChildKey.m84777g(), node2)) != 0;
    }

    /* JADX INFO: renamed from: e */
    public abstract boolean mo84840e(Node node);

    /* JADX INFO: renamed from: f */
    public abstract NamedNode mo84841f(ChildKey childKey, Node node);

    /* JADX INFO: renamed from: g */
    public abstract NamedNode mo84842g();

    /* JADX INFO: renamed from: h */
    public NamedNode m84843h() {
        return NamedNode.m84865b();
    }
}
