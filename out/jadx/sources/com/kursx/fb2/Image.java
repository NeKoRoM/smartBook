package com.kursx.fb2;

import com.kursx.fb2.child.BodyChild;
import com.kursx.fb2.type.ImageType;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes13.dex */
public class Image implements ImageType, BodyChild, SectionChild {

    /* JADX INFO: renamed from: a */
    protected String f105003a;

    /* JADX INFO: renamed from: b */
    protected String f105004b;

    public Image() {
    }

    Image(Node node) {
        NamedNodeMap attributes = node.getAttributes();
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            Node nodeItem = attributes.item(i3);
            if (nodeItem.getNodeName().endsWith(":type")) {
                this.f105003a = nodeItem.getNodeValue();
            } else if (nodeItem.getNodeName().endsWith(":href")) {
                this.f105004b = nodeItem.getNodeValue();
            }
        }
    }

    @Override // com.kursx.fb2.Tag
    /* JADX INFO: renamed from: a */
    public String mo99277a() {
        return null;
    }

    /* JADX INFO: renamed from: b */
    public String m99298b() {
        return this.f105004b;
    }

    /* JADX INFO: renamed from: c */
    public void m99299c(String str) {
        this.f105004b = str;
    }
}
