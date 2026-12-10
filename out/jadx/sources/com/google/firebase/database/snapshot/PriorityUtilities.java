package com.google.firebase.database.snapshot;

import com.google.firebase.database.DatabaseException;
import com.google.firebase.database.core.Path;

/* JADX INFO: loaded from: classes2.dex */
public class PriorityUtilities {
    /* JADX INFO: renamed from: a */
    public static Node m84875a() {
        return EmptyNode.m84834k();
    }

    /* JADX INFO: renamed from: b */
    public static boolean m84876b(Node node) {
        return node.mo84788K().isEmpty() && (node.isEmpty() || (node instanceof DoubleNode) || (node instanceof StringNode) || (node instanceof DeferredValueNode));
    }

    /* JADX INFO: renamed from: c */
    public static Node m84877c(Path path, Object obj) {
        String str;
        Node nodeM84869a = NodeUtilities.m84869a(obj);
        if (nodeM84869a instanceof LongNode) {
            nodeM84869a = new DoubleNode(Double.valueOf(((Long) nodeM84869a.getValue()).longValue()), m84875a());
        }
        if (m84876b(nodeM84869a)) {
            return nodeM84869a;
        }
        StringBuilder sb = new StringBuilder();
        if (path != null) {
            str = "Path '" + path + "'";
        } else {
            str = "Node";
        }
        sb.append(str);
        sb.append(" contains invalid priority: Must be a string, double, ServerValue, or null");
        throw new DatabaseException(sb.toString());
    }

    /* JADX INFO: renamed from: d */
    public static Node m84878d(Object obj) {
        return m84877c(null, obj);
    }
}
