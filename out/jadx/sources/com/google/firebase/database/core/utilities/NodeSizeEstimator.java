package com.google.firebase.database.core.utilities;

import com.google.firebase.database.snapshot.BooleanNode;
import com.google.firebase.database.snapshot.ChildrenNode;
import com.google.firebase.database.snapshot.DoubleNode;
import com.google.firebase.database.snapshot.LeafNode;
import com.google.firebase.database.snapshot.LongNode;
import com.google.firebase.database.snapshot.NamedNode;
import com.google.firebase.database.snapshot.Node;
import com.google.firebase.database.snapshot.StringNode;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class NodeSizeEstimator {
    /* JADX INFO: renamed from: a */
    private static long m84561a(LeafNode leafNode) {
        long length = 8;
        if (!(leafNode instanceof DoubleNode) && !(leafNode instanceof LongNode)) {
            if (leafNode instanceof BooleanNode) {
                length = 4;
            } else {
                if (!(leafNode instanceof StringNode)) {
                    throw new IllegalArgumentException("Unknown leaf node type: " + leafNode.getClass());
                }
                length = ((long) ((String) leafNode.getValue()).length()) + 2;
            }
        }
        return leafNode.mo84788K().isEmpty() ? length : length + 24 + m84561a((LeafNode) leafNode.mo84788K());
    }

    /* JADX INFO: renamed from: b */
    public static long m84562b(Node node) {
        if (node.isEmpty()) {
            return 4L;
        }
        if (node.mo84786F0()) {
            return m84561a((LeafNode) node);
        }
        Utilities.m84588g(node instanceof ChildrenNode, "Unexpected node type: " + node.getClass());
        long length = 1;
        for (NamedNode namedNode : node) {
            length = length + ((long) namedNode.m84866c().m84779b().length()) + 4 + m84562b(namedNode.m84867d());
        }
        return !node.mo84788K().isEmpty() ? length + 12 + m84561a((LeafNode) node.mo84788K()) : length;
    }

    /* JADX INFO: renamed from: c */
    public static int m84563c(Node node) {
        int iM84563c = 0;
        if (node.isEmpty()) {
            return 0;
        }
        if (node.mo84786F0()) {
            return 1;
        }
        Utilities.m84588g(node instanceof ChildrenNode, "Unexpected node type: " + node.getClass());
        Iterator<NamedNode> it = node.iterator();
        while (it.hasNext()) {
            iM84563c += m84563c(it.next().m84867d());
        }
        return iM84563c;
    }
}
