package org.jetbrains.compose.resources.vector.xmldom;

import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0010\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0016\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000f¨\u0006\u0018"}, m150671d2 = {"Lorg/jetbrains/compose/resources/vector/xmldom/NodeImpl;", "Lorg/jetbrains/compose/resources/vector/xmldom/Node;", "Lorg/w3c/dom/Node;", C13832nb.f102296q, "<init>", "(Lorg/w3c/dom/Node;)V", "", "namespaceURI", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;)Ljava/lang/String;", "a", "Lorg/w3c/dom/Node;", "h", "()Lorg/w3c/dom/Node;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "nodeName", "f", "localName", "Lorg/jetbrains/compose/resources/vector/xmldom/NodeList;", "g", "()Lorg/jetbrains/compose/resources/vector/xmldom/NodeList;", "childNodes", "e", "library_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public class NodeImpl implements Node {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final org.w3c.dom.Node n;

    public NodeImpl(org.w3c.dom.Node n2) {
        Intrinsics.m151744j(n2, "n");
        this.n = n2;
    }

    @Override // org.jetbrains.compose.resources.vector.xmldom.Node
    /* JADX INFO: renamed from: b */
    public String mo163801b() {
        String nodeName = this.n.getNodeName();
        Intrinsics.m151743i(nodeName, "getNodeName(...)");
        return nodeName;
    }

    @Override // org.jetbrains.compose.resources.vector.xmldom.Node
    /* JADX INFO: renamed from: d */
    public String mo163802d(String namespaceURI) {
        Intrinsics.m151744j(namespaceURI, "namespaceURI");
        String strLookupPrefix = this.n.lookupPrefix(namespaceURI);
        Intrinsics.m151743i(strLookupPrefix, "lookupPrefix(...)");
        return strLookupPrefix;
    }

    @Override // org.jetbrains.compose.resources.vector.xmldom.Node
    /* JADX INFO: renamed from: e */
    public String mo163803e() {
        String namespaceURI = this.n.getNamespaceURI();
        Intrinsics.m151743i(namespaceURI, "getNamespaceURI(...)");
        return namespaceURI;
    }

    @Override // org.jetbrains.compose.resources.vector.xmldom.Node
    /* JADX INFO: renamed from: f */
    public String mo163804f() {
        String localName = this.n.getLocalName();
        Intrinsics.m151743i(localName, "getLocalName(...)");
        return localName;
    }

    @Override // org.jetbrains.compose.resources.vector.xmldom.Node
    /* JADX INFO: renamed from: g */
    public NodeList mo163805g() {
        return new NodeList() { // from class: org.jetbrains.compose.resources.vector.xmldom.NodeImpl$childNodes$1

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final int length;

            {
                this.length = this.f186257b.getN().getChildNodes().getLength();
            }

            @Override // org.jetbrains.compose.resources.vector.xmldom.NodeList
            /* JADX INFO: renamed from: a */
            public Node mo163807a(int i3) {
                org.w3c.dom.Node nodeItem = this.f186257b.getN().getChildNodes().item(i3);
                if (nodeItem instanceof org.w3c.dom.Element) {
                    return new ElementImpl((org.w3c.dom.Element) nodeItem);
                }
                Intrinsics.m151741g(nodeItem);
                return new NodeImpl(nodeItem);
            }

            @Override // org.jetbrains.compose.resources.vector.xmldom.NodeList
            public int getLength() {
                return this.length;
            }
        };
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final org.w3c.dom.Node getN() {
        return this.n;
    }
}
