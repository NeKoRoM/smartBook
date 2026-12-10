package com.kursx.fb2;

import com.kursx.fb2.child.BodyChild;
import com.kursx.fb2.child.PoemChild;
import com.kursx.fb2.child.StanzaChild;
import com.kursx.fb2.type.TitleType;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import p368f0.AbstractC23040a;

/* JADX INFO: loaded from: classes11.dex */
public class Title implements TitleType, SectionChild, BodyChild, PoemChild, StanzaChild {

    /* JADX INFO: renamed from: a */
    private String f105046a;

    /* JADX INFO: renamed from: b */
    private ArrayList f105047b;

    public Title(String str) {
        ArrayList arrayList = new ArrayList();
        this.f105047b = arrayList;
        arrayList.add(new C14346P(str));
    }

    Title(Node node) {
        NamedNodeMap attributes = node.getAttributes();
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            Node nodeItem = attributes.item(i3);
            if (nodeItem.getNodeName().equals("xml:lang")) {
                this.f105046a = nodeItem.getNodeValue();
            }
        }
        NodeList childNodes = node.getChildNodes();
        for (int i4 = 0; i4 < childNodes.getLength(); i4++) {
            Node nodeItem2 = childNodes.item(i4);
            String nodeName = nodeItem2.getNodeName();
            nodeName.hashCode();
            if (nodeName.equals("empty-line")) {
                if (this.f105047b == null) {
                    this.f105047b = new ArrayList();
                }
                this.f105047b.add(new EmptyLine());
            } else if (nodeName.equals(TtmlNode.TAG_P)) {
                if (this.f105047b == null) {
                    this.f105047b = new ArrayList();
                }
                this.f105047b.add(new C14346P(nodeItem2));
            }
        }
    }

    @Override // com.kursx.fb2.Tag
    /* JADX INFO: renamed from: a */
    public String mo99277a() {
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractC23040a.m143829b(m99320b(), "\n"));
        sb.append("\n");
        return sb.substring(0, sb.length() - 1);
    }

    /* JADX INFO: renamed from: b */
    public List m99320b() {
        ArrayList arrayList = this.f105047b;
        return arrayList == null ? new ArrayList() : arrayList;
    }
}
