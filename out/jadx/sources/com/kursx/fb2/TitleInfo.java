package com.kursx.fb2;

import com.kursx.fb2.child.DescriptionChild;
import java.util.ArrayList;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* JADX INFO: loaded from: classes14.dex */
public class TitleInfo implements DescriptionChild {

    /* JADX INFO: renamed from: c */
    protected String f105050c;

    /* JADX INFO: renamed from: d */
    protected String f105051d;

    /* JADX INFO: renamed from: e */
    protected String f105052e;

    /* JADX INFO: renamed from: f */
    protected String f105053f;

    /* JADX INFO: renamed from: i */
    protected Annotation f105056i;

    /* JADX INFO: renamed from: k */
    protected Sequence f105058k;

    /* JADX INFO: renamed from: a */
    protected ArrayList f105048a = new ArrayList();

    /* JADX INFO: renamed from: b */
    protected ArrayList f105049b = new ArrayList();

    /* JADX INFO: renamed from: g */
    protected ArrayList f105054g = new ArrayList();

    /* JADX INFO: renamed from: h */
    protected ArrayList f105055h = new ArrayList();

    /* JADX INFO: renamed from: j */
    protected ArrayList f105057j = new ArrayList();

    TitleInfo(Document document) {
        NodeList elementsByTagName = document.getElementsByTagName("title-info");
        for (int i3 = 0; i3 < elementsByTagName.getLength(); i3++) {
            NodeList childNodes = elementsByTagName.item(i3).getChildNodes();
            for (int i4 = 0; i4 < childNodes.getLength(); i4++) {
                Node nodeItem = childNodes.item(i4);
                String nodeName = nodeItem.getNodeName();
                nodeName.hashCode();
                switch (nodeName) {
                    case "translator":
                        this.f105055h.add(new Person(nodeItem));
                        break;
                    case "annotation":
                        this.f105056i = new Annotation(nodeItem);
                        break;
                    case "author":
                        this.f105054g.add(new Person(nodeItem));
                        break;
                    case "src-lang":
                        this.f105053f = nodeItem.getTextContent();
                        break;
                    case "date":
                        this.f105051d = nodeItem.getTextContent();
                        break;
                    case "lang":
                        this.f105052e = nodeItem.getTextContent();
                        break;
                    case "genre":
                        this.f105048a.add(nodeItem.getTextContent());
                        break;
                    case "keywords":
                        this.f105049b.add(nodeItem.getTextContent());
                        break;
                    case "book-title":
                        this.f105050c = nodeItem.getTextContent();
                        break;
                    case "sequence":
                        this.f105058k = new Sequence(nodeItem);
                        break;
                    case "coverpage":
                        NodeList childNodes2 = nodeItem.getChildNodes();
                        for (int i5 = 0; i5 < childNodes2.getLength(); i5++) {
                            if (childNodes2.item(i5).getNodeName().equals("image")) {
                                this.f105057j.add(new Image(childNodes2.item(i5)));
                            }
                        }
                        break;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public Annotation m99321a() {
        return this.f105056i;
    }

    /* JADX INFO: renamed from: b */
    public ArrayList m99322b() {
        return this.f105054g;
    }

    /* JADX INFO: renamed from: c */
    public String m99323c() {
        return this.f105050c;
    }

    /* JADX INFO: renamed from: d */
    public ArrayList m99324d() {
        return this.f105057j;
    }

    /* JADX INFO: renamed from: e */
    public String m99325e() {
        return this.f105052e;
    }

    /* JADX INFO: renamed from: f */
    public ArrayList m99326f() {
        return this.f105055h;
    }
}
