package com.kursx.fb2;

import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes11.dex */
public class IdElement {

    /* JADX INFO: renamed from: a */
    protected String f105002a;

    protected IdElement() {
    }

    protected IdElement(Node node) {
        NamedNodeMap attributes = node.getAttributes();
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            Node nodeItem = attributes.item(i3);
            if (nodeItem.getNodeName().equals("id")) {
                this.f105002a = nodeItem.getNodeValue();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public String mo99279b() {
        return this.f105002a;
    }
}
