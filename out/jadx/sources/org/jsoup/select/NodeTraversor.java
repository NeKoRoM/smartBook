package org.jsoup.select;

import org.jsoup.helper.Validate;
import org.jsoup.nodes.Node;

/* JADX INFO: loaded from: classes3.dex */
public class NodeTraversor {
    /* JADX INFO: renamed from: a */
    public static void m164769a(NodeVisitor nodeVisitor, Node node) {
        Validate.m164101i(nodeVisitor);
        Validate.m164101i(node);
        Node nodeM164354i = node;
        int i3 = 0;
        while (nodeM164354i != null) {
            Node nodeM164340N = nodeM164354i.m164340N();
            int iMo164282l = nodeM164340N != null ? nodeM164340N.mo164282l() : 0;
            Node nodeM164335B = nodeM164354i.m164335B();
            nodeVisitor.mo164109b(nodeM164354i, i3);
            if (nodeM164340N != null && !nodeM164354i.m164359w()) {
                if (iMo164282l == nodeM164340N.mo164282l()) {
                    nodeM164354i = nodeM164340N.m164354i(nodeM164354i.m164349Z());
                } else if (nodeM164335B == null) {
                    i3--;
                    nodeM164354i = nodeM164340N;
                } else {
                    nodeM164354i = nodeM164335B;
                }
            }
            if (nodeM164354i.mo164282l() > 0) {
                nodeM164354i = nodeM164354i.m164354i(0);
                i3++;
            } else {
                while (nodeM164354i.m164335B() == null && i3 > 0) {
                    nodeVisitor.mo164108a(nodeM164354i, i3);
                    nodeM164354i = nodeM164354i.m164340N();
                    i3--;
                }
                nodeVisitor.mo164108a(nodeM164354i, i3);
                if (nodeM164354i == node) {
                    return;
                } else {
                    nodeM164354i = nodeM164354i.m164335B();
                }
            }
        }
    }
}
