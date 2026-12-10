package com.kursx.fb2;

import com.kursx.fb2.child.DescriptionChild;
import java.util.ArrayList;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* JADX INFO: loaded from: classes14.dex */
public class DocumentInfo implements DescriptionChild {

    /* JADX INFO: renamed from: a */
    protected ArrayList f104985a = new ArrayList();

    /* JADX INFO: renamed from: b */
    protected ArrayList f104986b;

    /* JADX INFO: renamed from: c */
    protected String f104987c;

    /* JADX INFO: renamed from: d */
    protected String f104988d;

    /* JADX INFO: renamed from: e */
    protected String f104989e;

    /* JADX INFO: renamed from: f */
    protected String f104990f;

    /* JADX INFO: renamed from: g */
    protected String f104991g;

    /* JADX INFO: renamed from: h */
    protected String f104992h;

    /* JADX INFO: renamed from: i */
    protected History f104993i;

    /* JADX INFO: renamed from: j */
    protected Date f104994j;

    DocumentInfo(Document document) {
        NodeList elementsByTagName = document.getElementsByTagName("document-info");
        for (int i3 = 0; i3 < elementsByTagName.getLength(); i3++) {
            NodeList childNodes = elementsByTagName.item(i3).getChildNodes();
            for (int i4 = 0; i4 < childNodes.getLength(); i4++) {
                Node nodeItem = childNodes.item(i4);
                String nodeName = nodeItem.getNodeName();
                nodeName.hashCode();
                switch (nodeName) {
                    case "src-ocr":
                        this.f104989e = nodeItem.getTextContent();
                        break;
                    case "src-url":
                        this.f104988d = nodeItem.getTextContent();
                        break;
                    case "author":
                        this.f104985a.add(new Person(nodeItem));
                        break;
                    case "id":
                        this.f104991g = nodeItem.getTextContent();
                        break;
                    case "date":
                        this.f104994j = new Date(nodeItem);
                        break;
                    case "email":
                        this.f104990f = nodeItem.getTextContent();
                        break;
                    case "version":
                        this.f104992h = nodeItem.getTextContent();
                        break;
                    case "history":
                        this.f104993i = new History(nodeItem);
                        break;
                    case "program-used":
                        this.f104987c = nodeItem.getTextContent();
                        break;
                    case "publisher":
                        if (this.f104986b == null) {
                            this.f104986b = new ArrayList();
                        }
                        this.f104986b.add(new Person(nodeItem));
                        break;
                }
            }
        }
    }
}
