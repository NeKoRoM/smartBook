package com.kursx.fb2;

import com.kursx.fb2.type.CiteType;
import java.util.ArrayList;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import p368f0.AbstractC23040a;

/* JADX INFO: loaded from: classes5.dex */
public class Cite implements CiteType, SectionChild, Tag {

    /* JADX INFO: renamed from: a */
    protected String f104974a;

    /* JADX INFO: renamed from: b */
    protected String f104975b;

    /* JADX INFO: renamed from: c */
    protected ArrayList f104976c;

    /* JADX INFO: renamed from: d */
    protected ArrayList f104977d;

    Cite(Node node) {
        NamedNodeMap attributes = node.getAttributes();
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            Node nodeItem = attributes.item(i3);
            if (nodeItem.getNodeName().equals("id")) {
                this.f104974a = nodeItem.getNodeValue();
            }
            if (nodeItem.getNodeName().equals("xml:lang")) {
                this.f104975b = nodeItem.getNodeValue();
            }
        }
        NodeList childNodes = node.getChildNodes();
        for (int i4 = 0; i4 < childNodes.getLength(); i4++) {
            Node nodeItem2 = childNodes.item(i4);
            String nodeName = nodeItem2.getNodeName();
            nodeName.hashCode();
            switch (nodeName) {
                case "subtitle":
                    if (this.f104976c == null) {
                        this.f104976c = new ArrayList();
                    }
                    this.f104976c.add(new Subtitle(nodeItem2));
                    break;
                case "empty-line":
                    if (this.f104976c == null) {
                        this.f104976c = new ArrayList();
                    }
                    this.f104976c.add(new EmptyLine());
                    break;
                case "p":
                    if (this.f104976c == null) {
                        this.f104976c = new ArrayList();
                    }
                    this.f104976c.add(new C14346P(nodeItem2));
                    break;
                case "poem":
                    if (this.f104976c == null) {
                        this.f104976c = new ArrayList();
                    }
                    this.f104976c.add(new Poem(nodeItem2));
                    break;
                case "text-author":
                    if (this.f104977d == null) {
                        this.f104977d = new ArrayList();
                    }
                    this.f104977d.add(new TextAuthor(nodeItem2));
                    break;
            }
        }
    }

    @Override // com.kursx.fb2.Tag
    /* JADX INFO: renamed from: a */
    public String mo99277a() {
        ArrayList arrayList = new ArrayList(m99282b());
        ArrayList arrayList2 = this.f104977d;
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
        }
        return AbstractC23040a.m143828a(arrayList, "\n");
    }

    /* JADX INFO: renamed from: b */
    public ArrayList m99282b() {
        ArrayList arrayList = this.f104976c;
        return arrayList == null ? new ArrayList() : arrayList;
    }
}
