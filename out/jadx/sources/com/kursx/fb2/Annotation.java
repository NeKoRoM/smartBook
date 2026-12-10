package com.kursx.fb2;

import com.kursx.fb2.type.AnnotationType;
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import p368f0.AbstractC23040a;

/* JADX INFO: loaded from: classes7.dex */
public class Annotation extends IdElement implements AnnotationType, SectionChild {

    /* JADX INFO: renamed from: b */
    protected String f104965b;

    /* JADX INFO: renamed from: c */
    protected ArrayList f104966c;

    Annotation(Node node) {
        super(node);
        NamedNodeMap attributes = node.getAttributes();
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            Node nodeItem = attributes.item(i3);
            if (nodeItem.getNodeName().equals("xml:lang")) {
                this.f104965b = nodeItem.getNodeValue();
            }
        }
        NodeList childNodes = node.getChildNodes();
        for (int i4 = 0; i4 < childNodes.getLength(); i4++) {
            Node nodeItem2 = childNodes.item(i4);
            if (this.f104966c == null) {
                this.f104966c = new ArrayList();
            }
            String nodeName = nodeItem2.getNodeName();
            nodeName.hashCode();
            switch (nodeName) {
                case "subtitle":
                    this.f104966c.add(new Subtitle(nodeItem2));
                    break;
                case "empty-line":
                    this.f104966c.add(new EmptyLine());
                    break;
                case "p":
                    this.f104966c.add(new C14346P(nodeItem2));
                    break;
                case "cite":
                    this.f104966c.add(new Cite(nodeItem2));
                    break;
                case "poem":
                    this.f104966c.add(new Poem(nodeItem2));
                    break;
                case "table":
                    this.f104966c.add(new Table());
                    break;
            }
        }
    }

    @Override // com.kursx.fb2.Tag
    /* JADX INFO: renamed from: a */
    public String mo99277a() {
        ArrayList arrayList = this.f104966c;
        if (arrayList == null) {
            return null;
        }
        return AbstractC23040a.m143828a(arrayList, "\n");
    }

    /* JADX INFO: renamed from: c */
    public List m99278c() {
        return this.f104966c;
    }
}
