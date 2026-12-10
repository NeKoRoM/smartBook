package com.kursx.fb2;

import com.kursx.fb2.child.BodyChild;
import com.kursx.fb2.type.SectionType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import p368f0.AbstractC23040a;

/* JADX INFO: loaded from: classes7.dex */
public class Section extends IdElement implements BodyChild, SectionType, SectionChild {

    /* JADX INFO: renamed from: b */
    private String f105032b;

    /* JADX INFO: renamed from: c */
    private String f105033c;

    /* JADX INFO: renamed from: d */
    protected Annotation f105034d;

    /* JADX INFO: renamed from: e */
    protected ArrayList f105035e;

    /* JADX INFO: renamed from: f */
    protected ArrayList f105036f;

    /* JADX INFO: renamed from: g */
    protected ArrayList f105037g;

    /* JADX INFO: renamed from: h */
    protected Title f105038h;

    public Section() {
        this.f105037g = new ArrayList();
    }

    public Section(Node node) {
        super(node);
        this.f105037g = new ArrayList();
        m99307k(node);
    }

    /* JADX INFO: renamed from: k */
    private void m99307k(Node node) {
        NamedNodeMap attributes = node.getAttributes();
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            Node nodeItem = attributes.item(i3);
            if (nodeItem.getNodeName().equals("id")) {
                this.f105032b = nodeItem.getNodeValue();
            } else if (nodeItem.getNodeName().equals("xml:lang")) {
                this.f105033c = nodeItem.getNodeValue();
            }
        }
        NodeList childNodes = node.getChildNodes();
        for (int i4 = 0; i4 < childNodes.getLength(); i4++) {
            Node nodeItem2 = childNodes.item(i4);
            String nodeName = nodeItem2.getNodeName();
            nodeName.hashCode();
            switch (nodeName) {
                case "subtitle":
                    m99308c(new Subtitle(nodeItem2));
                    break;
                case "empty-line":
                    m99308c(new EmptyLine());
                    break;
                case "epigraph":
                    if (this.f105035e == null) {
                        this.f105035e = new ArrayList();
                    }
                    this.f105035e.add(new Epigraph(nodeItem2));
                    break;
                case "elements":
                    this.f105034d = new Annotation(nodeItem2);
                    break;
                case "p":
                    m99308c(new C14346P(nodeItem2));
                    break;
                case "div":
                    m99308c(new EmptyLine());
                    m99307k(nodeItem2);
                    break;
                case "cite":
                    m99308c(new Cite(nodeItem2));
                    break;
                case "poem":
                    m99308c(new Poem(nodeItem2));
                    break;
                case "image":
                    m99308c(new Image(nodeItem2));
                    break;
                case "title":
                    this.f105038h = new Title(nodeItem2);
                    break;
                case "section":
                    if (this.f105036f == null) {
                        this.f105036f = new ArrayList();
                    }
                    this.f105036f.add(new Section(nodeItem2));
                    break;
            }
        }
    }

    @Override // com.kursx.fb2.Tag
    /* JADX INFO: renamed from: a */
    public String mo99277a() {
        StringBuilder sb = new StringBuilder();
        Title title = this.f105038h;
        if (title != null) {
            sb.append(title.mo99277a());
            sb.append("\n");
        }
        Iterator it = this.f105037g.iterator();
        while (it.hasNext()) {
            sb.append(((SectionChild) it.next()).mo99277a());
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: c */
    public void m99308c(SectionChild sectionChild) {
        if (this.f105037g == null) {
            this.f105037g = new ArrayList();
        }
        this.f105037g.add(sectionChild);
    }

    /* JADX INFO: renamed from: d */
    public void m99309d(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.f105037g.add((SectionChild) ((Tag) it.next()));
        }
    }

    /* JADX INFO: renamed from: e */
    public List m99310e() {
        ArrayList arrayList = new ArrayList();
        Title title = this.f105038h;
        if (title != null) {
            arrayList.add(title);
        }
        Annotation annotation = this.f105034d;
        if (annotation != null) {
            arrayList.add(annotation);
        }
        ArrayList arrayList2 = this.f105035e;
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
        }
        ArrayList arrayList3 = this.f105037g;
        if (arrayList3 != null) {
            arrayList.addAll(arrayList3);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public List m99311f() {
        return new ArrayList(this.f105037g);
    }

    /* JADX INFO: renamed from: g */
    public List m99312g() {
        ArrayList arrayList = this.f105035e;
        return arrayList == null ? new ArrayList() : arrayList;
    }

    /* JADX INFO: renamed from: h */
    public List m99313h() {
        ArrayList arrayList = this.f105036f;
        return arrayList == null ? new ArrayList() : arrayList;
    }

    /* JADX INFO: renamed from: i */
    public String m99314i(String str, String str2) {
        if (this.f105038h == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractC23040a.m143829b(new ArrayList(this.f105038h.m99320b()), str));
        sb.append(str2);
        return sb.substring(0, sb.length() - str2.length());
    }

    /* JADX INFO: renamed from: j */
    public String m99315j() {
        return this.f105032b;
    }

    /* JADX INFO: renamed from: l */
    public void m99316l(Annotation annotation) {
        this.f105034d = annotation;
    }

    /* JADX INFO: renamed from: m */
    public void m99317m(ArrayList arrayList) {
        this.f105036f = arrayList;
    }

    /* JADX INFO: renamed from: n */
    public void m99318n(Title title) {
        this.f105038h = title;
    }

    public String toString() {
        String strM99314i = m99314i(". ", "\n");
        if (!m99311f().isEmpty()) {
            strM99314i = strM99314i + " p: " + this.f105037g.size();
        }
        if (!m99313h().isEmpty()) {
            strM99314i = strM99314i + " section: " + this.f105036f.size();
        }
        return strM99314i.trim();
    }
}
