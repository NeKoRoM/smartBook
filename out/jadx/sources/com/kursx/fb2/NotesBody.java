package com.kursx.fb2;

import com.kursx.fb2.type.NotesBodyType;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes2.dex */
public class NotesBody extends Body implements NotesBodyType {

    /* JADX INFO: renamed from: f */
    private String f105005f;

    public NotesBody(Node node) {
        super(node);
        NamedNodeMap attributes = node.getAttributes();
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            Node nodeItem = attributes.item(i3);
            if (nodeItem.getNodeName().equals("name")) {
                this.f105005f = nodeItem.getNodeValue();
            }
        }
    }

    @Override // com.kursx.fb2.type.NotesBodyType
    public String name() {
        return this.f105005f;
    }
}
