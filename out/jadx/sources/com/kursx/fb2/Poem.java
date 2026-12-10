package com.kursx.fb2;

import com.kursx.fb2.child.PoemChild;
import com.kursx.fb2.type.PoemType;
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import p368f0.AbstractC23040a;

/* JADX INFO: loaded from: classes5.dex */
public class Poem implements PoemType, SectionChild {

    /* JADX INFO: renamed from: a */
    private String f105019a;

    /* JADX INFO: renamed from: b */
    private String f105020b;

    /* JADX INFO: renamed from: c */
    protected Title f105021c;

    /* JADX INFO: renamed from: d */
    protected ArrayList f105022d;

    /* JADX INFO: renamed from: e */
    protected ArrayList f105023e;

    /* JADX INFO: renamed from: f */
    protected ArrayList f105024f = new ArrayList();

    /* JADX INFO: renamed from: g */
    protected Date f105025g;

    Poem(Node node) {
        NamedNodeMap attributes = node.getAttributes();
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            Node nodeItem = attributes.item(i3);
            if (nodeItem.getNodeName().equals("id")) {
                this.f105019a = nodeItem.getNodeValue();
            } else if (nodeItem.getNodeName().equals("xml:lang")) {
                this.f105020b = nodeItem.getNodeValue();
            }
        }
        NodeList childNodes = node.getChildNodes();
        for (int i4 = 0; i4 < childNodes.getLength(); i4++) {
            Node nodeItem2 = childNodes.item(i4);
            String nodeName = nodeItem2.getNodeName();
            nodeName.hashCode();
            switch (nodeName) {
                case "subtitle":
                    this.f105024f.add(new Subtitle(nodeItem2));
                    break;
                case "stanza":
                    this.f105024f.add(new Stanza(nodeItem2));
                    break;
                case "epigraph":
                    if (this.f105022d == null) {
                        this.f105022d = new ArrayList();
                    }
                    this.f105022d.add(new Epigraph(nodeItem2));
                    break;
                case "date":
                    this.f105025g = new Date(nodeItem2);
                    break;
                case "title":
                    this.f105021c = new Title(nodeItem2);
                    break;
                case "text-author":
                    if (this.f105023e == null) {
                        this.f105023e = new ArrayList();
                    }
                    this.f105023e.add(new TextAuthor(nodeItem2));
                    break;
            }
        }
    }

    @Override // com.kursx.fb2.Tag
    /* JADX INFO: renamed from: a */
    public String mo99277a() {
        ArrayList arrayList = new ArrayList();
        Title title = this.f105021c;
        if (title != null) {
            arrayList.add(title);
        }
        ArrayList arrayList2 = this.f105022d;
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
        }
        for (PoemChild poemChild : this.f105024f) {
            if (poemChild instanceof Stanza) {
                arrayList.addAll(((Stanza) poemChild).m99319b());
            } else {
                arrayList.add(poemChild);
            }
        }
        ArrayList arrayList3 = this.f105023e;
        if (arrayList3 != null) {
            arrayList.addAll(arrayList3);
        }
        Date date = this.f105025g;
        if (date != null) {
            arrayList.add(date);
        }
        return AbstractC23040a.m143828a(arrayList, "\n");
    }

    /* JADX INFO: renamed from: b */
    public List m99305b() {
        ArrayList arrayList = new ArrayList();
        Title title = this.f105021c;
        if (title != null) {
            arrayList.add(title);
        }
        ArrayList arrayList2 = this.f105022d;
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
        }
        arrayList.addAll(this.f105024f);
        ArrayList arrayList3 = this.f105023e;
        if (arrayList3 != null) {
            arrayList.addAll(arrayList3);
        }
        Date date = this.f105025g;
        if (date != null) {
            arrayList.add(date);
        }
        return arrayList;
    }
}
