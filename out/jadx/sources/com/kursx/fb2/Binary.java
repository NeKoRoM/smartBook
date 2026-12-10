package com.kursx.fb2;

import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes11.dex */
public class Binary extends IdElement {

    /* JADX INFO: renamed from: b */
    protected String f104967b;

    /* JADX INFO: renamed from: c */
    protected String f104968c;

    Binary(Node node) {
        super(node);
        this.f104968c = node.getTextContent();
        NamedNodeMap attributes = node.getAttributes();
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            Node nodeItem = attributes.item(i3);
            String nodeName = nodeItem.getNodeName();
            nodeName.hashCode();
            if (nodeName.equals("content-type")) {
                this.f104967b = nodeItem.getNodeValue();
            }
        }
    }

    @Override // com.kursx.fb2.IdElement
    /* JADX INFO: renamed from: b */
    public String mo99279b() {
        return super.mo99279b();
    }

    /* JADX INFO: renamed from: c */
    public String m99280c() {
        return this.f104968c;
    }
}
