package com.kursx.fb2;

import com.kursx.fb2.type.BodyType;
import java.util.ArrayList;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* JADX INFO: loaded from: classes13.dex */
public class Body implements BodyType {

    /* JADX INFO: renamed from: a */
    protected String f104969a;

    /* JADX INFO: renamed from: b */
    protected Title f104970b;

    /* JADX INFO: renamed from: c */
    protected Image f104971c;

    /* JADX INFO: renamed from: d */
    protected ArrayList f104972d = new ArrayList();

    /* JADX INFO: renamed from: e */
    protected ArrayList f104973e;

    public Body(Node node) {
        NamedNodeMap attributes = node.getAttributes();
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            Node nodeItem = attributes.item(i3);
            if (nodeItem.getNodeName().equals("xml:lang")) {
                this.f104969a = nodeItem.getNodeValue();
            }
        }
        NodeList childNodes = node.getChildNodes();
        for (int i4 = 0; i4 < childNodes.getLength(); i4++) {
            Node nodeItem2 = childNodes.item(i4);
            String nodeName = nodeItem2.getNodeName();
            nodeName.hashCode();
            switch (nodeName) {
                case "epigraph":
                    if (this.f104973e == null) {
                        this.f104973e = new ArrayList();
                    }
                    this.f104973e.add(new Epigraph(nodeItem2));
                    break;
                case "image":
                    this.f104971c = new Image(nodeItem2);
                    break;
                case "title":
                    this.f104970b = new Title(nodeItem2);
                    break;
                case "section":
                    this.f104972d.add(new Section(nodeItem2));
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public ArrayList m99281a() {
        return this.f104972d;
    }
}
