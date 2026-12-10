package com.kursx.fb2;

import com.kursx.fb2.child.PoemChild;
import com.kursx.fb2.type.StanzaType;
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* JADX INFO: loaded from: classes2.dex */
public class Stanza implements StanzaType, PoemChild {

    /* JADX INFO: renamed from: a */
    private String f105041a;

    /* JADX INFO: renamed from: b */
    private Title f105042b;

    /* JADX INFO: renamed from: c */
    private Subtitle f105043c;

    /* JADX INFO: renamed from: d */
    private ArrayList f105044d;

    Stanza(Node node) {
        NamedNodeMap attributes = node.getAttributes();
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            Node nodeItem = attributes.item(i3);
            if (nodeItem.getNodeName().equals("xml:lang")) {
                this.f105041a = nodeItem.getNodeValue();
            }
        }
        NodeList childNodes = node.getChildNodes();
        for (int i4 = 0; i4 < childNodes.getLength(); i4++) {
            Node nodeItem2 = childNodes.item(i4);
            String nodeName = nodeItem2.getNodeName();
            nodeName.hashCode();
            switch (nodeName) {
                case "subtitle":
                    this.f105043c = new Subtitle(nodeItem2);
                    break;
                case "v":
                    if (this.f105044d == null) {
                        this.f105044d = new ArrayList();
                    }
                    this.f105044d.add(new C14347V(nodeItem2));
                    break;
                case "title":
                    this.f105042b = new Title(nodeItem2);
                    break;
            }
        }
    }

    @Override // com.kursx.fb2.Tag
    /* JADX INFO: renamed from: a */
    public String mo99277a() {
        return null;
    }

    /* JADX INFO: renamed from: b */
    public List m99319b() {
        ArrayList arrayList = new ArrayList();
        Title title = this.f105042b;
        if (title != null) {
            arrayList.add(title);
        }
        Subtitle subtitle = this.f105043c;
        if (subtitle != null) {
            arrayList.add(subtitle);
        }
        ArrayList arrayList2 = this.f105044d;
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
        }
        return arrayList;
    }
}
