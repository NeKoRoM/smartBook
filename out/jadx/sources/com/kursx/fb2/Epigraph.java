package com.kursx.fb2;

import com.kursx.fb2.child.BodyChild;
import com.kursx.fb2.child.PoemChild;
import com.kursx.fb2.type.EpigraphType;
import java.util.ArrayList;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import p368f0.AbstractC23040a;

/* JADX INFO: loaded from: classes11.dex */
public class Epigraph extends IdElement implements EpigraphType, BodyChild, SectionChild, PoemChild {

    /* JADX INFO: renamed from: b */
    protected ArrayList f104995b = new ArrayList();

    /* JADX INFO: renamed from: c */
    protected ArrayList f104996c = new ArrayList();

    Epigraph(Node node) {
        NamedNodeMap attributes = node.getAttributes();
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            Node nodeItem = attributes.item(i3);
            if (nodeItem.getNodeName().equals("id")) {
                this.f105002a = nodeItem.getNodeValue();
            }
        }
        NodeList childNodes = node.getChildNodes();
        for (int i4 = 0; i4 < childNodes.getLength(); i4++) {
            Node nodeItem2 = childNodes.item(i4);
            String nodeName = nodeItem2.getNodeName();
            nodeName.hashCode();
            switch (nodeName) {
                case "p":
                    this.f104995b.add(new C14346P(nodeItem2));
                    break;
                case "cite":
                    this.f104995b.add(new Cite(nodeItem2));
                    break;
                case "poem":
                    this.f104995b.add(new Poem(nodeItem2));
                    break;
                case "text-author":
                    this.f104996c.add(new TextAuthor(nodeItem2));
                    break;
            }
        }
    }

    @Override // com.kursx.fb2.Tag
    /* JADX INFO: renamed from: a */
    public String mo99277a() {
        return AbstractC23040a.m143828a(m99286c(), "\n");
    }

    /* JADX INFO: renamed from: c */
    public ArrayList m99286c() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f104995b);
        arrayList.addAll(this.f104996c);
        return arrayList;
    }
}
