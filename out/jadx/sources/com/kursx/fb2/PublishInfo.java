package com.kursx.fb2;

import com.kursx.fb2.child.DescriptionChild;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* JADX INFO: loaded from: classes14.dex */
public class PublishInfo implements DescriptionChild {

    /* JADX INFO: renamed from: a */
    protected String f105026a;

    /* JADX INFO: renamed from: b */
    protected String f105027b;

    /* JADX INFO: renamed from: c */
    protected String f105028c;

    /* JADX INFO: renamed from: d */
    protected String f105029d;

    /* JADX INFO: renamed from: e */
    protected String f105030e;

    /* JADX INFO: renamed from: f */
    protected Sequence f105031f;

    PublishInfo(Document document) {
        NodeList elementsByTagName = document.getElementsByTagName("publish-info");
        for (int i3 = 0; i3 < elementsByTagName.getLength(); i3++) {
            NodeList childNodes = elementsByTagName.item(i3).getChildNodes();
            for (int i4 = 0; i4 < childNodes.getLength(); i4++) {
                Node nodeItem = childNodes.item(i4);
                String nodeName = nodeItem.getNodeName();
                nodeName.hashCode();
                switch (nodeName) {
                    case "city":
                        this.f105027b = nodeItem.getTextContent();
                        break;
                    case "isbn":
                        this.f105030e = nodeItem.getTextContent();
                        break;
                    case "year":
                        this.f105028c = nodeItem.getTextContent();
                        break;
                    case "sequence":
                        this.f105031f = new Sequence(nodeItem);
                        break;
                    case "publisher":
                        this.f105029d = nodeItem.getTextContent();
                        break;
                    case "book-name":
                        this.f105026a = nodeItem.getTextContent();
                        break;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public String m99306a() {
        return this.f105026a;
    }
}
