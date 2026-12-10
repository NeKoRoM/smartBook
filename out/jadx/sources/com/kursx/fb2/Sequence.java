package com.kursx.fb2;

import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes2.dex */
public class Sequence {

    /* JADX INFO: renamed from: a */
    protected String f105039a;

    /* JADX INFO: renamed from: b */
    protected String f105040b;

    Sequence(Node node) {
        NamedNodeMap attributes = node.getAttributes();
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            Node nodeItem = attributes.item(i3);
            if (nodeItem.getNodeName().equals("name")) {
                this.f105039a = nodeItem.getNodeValue();
            } else if (nodeItem.getNodeName().equals("number")) {
                this.f105040b = nodeItem.getNodeValue();
            }
        }
    }
}
