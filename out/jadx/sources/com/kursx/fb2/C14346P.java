package com.kursx.fb2;

import com.kursx.fb2.child.TitleChild;
import com.kursx.fb2.fonts.C14348A;
import com.kursx.fb2.fonts.Emphasis;
import com.kursx.fb2.fonts.StrikeThrough;
import com.kursx.fb2.fonts.Strong;
import com.kursx.fb2.type.PType;
import java.util.ArrayList;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* JADX INFO: renamed from: com.kursx.fb2.P */
/* JADX INFO: loaded from: classes13.dex */
public class C14346P implements PType, TitleChild, SectionChild {

    /* JADX INFO: renamed from: a */
    protected String f105006a;

    /* JADX INFO: renamed from: b */
    protected ArrayList f105007b;

    /* JADX INFO: renamed from: c */
    protected ArrayList f105008c;

    /* JADX INFO: renamed from: d */
    protected ArrayList f105009d;

    /* JADX INFO: renamed from: e */
    protected ArrayList f105010e;

    /* JADX INFO: renamed from: f */
    protected ArrayList f105011f;

    public C14346P(Image image) {
        if (this.f105007b == null) {
            this.f105007b = new ArrayList();
        }
        this.f105007b.add(image);
    }

    public C14346P(String str) {
        this.f105006a = str;
    }

    public C14346P(Node node) {
        this.f105006a = node.getTextContent();
        NodeList childNodes = node.getChildNodes();
        int i3 = 0;
        for (int i4 = 0; i4 < childNodes.getLength(); i4++) {
            Node nodeItem = childNodes.item(i4);
            int length = nodeItem.getTextContent() != null ? nodeItem.getTextContent().length() : 0;
            String nodeName = nodeItem.getNodeName();
            nodeName.hashCode();
            switch (nodeName) {
                case "strikethrough":
                    if (this.f105010e == null) {
                        this.f105010e = new ArrayList();
                    }
                    this.f105010e.add(new StrikeThrough(i3, i3 + length));
                    break;
                case "strong":
                    if (this.f105009d == null) {
                        this.f105009d = new ArrayList();
                    }
                    this.f105009d.add(new Strong(i3, i3 + length));
                    break;
                case "a":
                    if (this.f105011f == null) {
                        this.f105011f = new ArrayList();
                    }
                    this.f105011f.add(new C14348A(i3, i3 + length, nodeItem));
                    break;
                case "img":
                    if (this.f105007b == null) {
                        this.f105007b = new ArrayList();
                    }
                    Image image = new Image();
                    image.m99299c(nodeItem.getAttributes().getNamedItem("src").getNodeValue());
                    this.f105007b.add(image);
                    break;
                case "image":
                    if (this.f105007b == null) {
                        this.f105007b = new ArrayList();
                    }
                    this.f105007b.add(new Image(nodeItem));
                    break;
                case "emphasis":
                    if (this.f105008c == null) {
                        this.f105008c = new ArrayList();
                    }
                    this.f105008c.add(new Emphasis(i3, i3 + length));
                    break;
            }
            i3 += length;
        }
    }

    @Override // com.kursx.fb2.Tag
    /* JADX INFO: renamed from: a */
    public String mo99277a() {
        String str = this.f105006a;
        return str == null ? "" : str;
    }

    /* JADX INFO: renamed from: b */
    public ArrayList m99300b() {
        ArrayList arrayList = this.f105011f;
        return arrayList == null ? new ArrayList() : arrayList;
    }

    /* JADX INFO: renamed from: c */
    public ArrayList m99301c() {
        ArrayList arrayList = this.f105008c;
        return arrayList == null ? new ArrayList() : arrayList;
    }

    /* JADX INFO: renamed from: d */
    public ArrayList m99302d() {
        ArrayList arrayList = this.f105007b;
        return arrayList == null ? new ArrayList() : arrayList;
    }

    /* JADX INFO: renamed from: e */
    public ArrayList m99303e() {
        ArrayList arrayList = this.f105009d;
        return arrayList == null ? new ArrayList() : arrayList;
    }
}
