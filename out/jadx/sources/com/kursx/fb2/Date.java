package com.kursx.fb2;

import com.kursx.fb2.child.PoemChild;
import com.kursx.fb2.type.DateType;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes2.dex */
public class Date implements DateType, PoemChild, Tag {

    /* JADX INFO: renamed from: a */
    protected String f104978a;

    /* JADX INFO: renamed from: b */
    protected String f104979b;

    Date(Node node) {
        NamedNodeMap attributes = node.getAttributes();
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            Node nodeItem = attributes.item(i3);
            if (nodeItem.getNodeName().equals("value")) {
                this.f104978a = nodeItem.getNodeValue();
            }
        }
        this.f104979b = node.getTextContent();
    }

    @Override // com.kursx.fb2.Tag
    /* JADX INFO: renamed from: a */
    public String mo99277a() {
        return this.f104979b;
    }
}
