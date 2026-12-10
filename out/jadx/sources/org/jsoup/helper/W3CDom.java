package org.jsoup.helper;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Stack;
import org.jsoup.nodes.Attribute;
import org.jsoup.nodes.Comment;
import org.jsoup.nodes.DataNode;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.TextNode;
import org.jsoup.select.NodeVisitor;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes6.dex */
public class W3CDom {

    /* JADX INFO: loaded from: classes5.dex */
    protected static class W3CBuilder implements NodeVisitor {

        /* JADX INFO: renamed from: a */
        private final Document f186514a;

        /* JADX INFO: renamed from: b */
        private boolean f186515b;

        /* JADX INFO: renamed from: c */
        private final Stack f186516c;

        /* JADX INFO: renamed from: d */
        private Node f186517d;

        /* JADX INFO: renamed from: e */
        private org.jsoup.nodes.Document.OutputSettings.Syntax f186518e;

        /* JADX INFO: renamed from: f */
        private final Element f186519f;

        /* JADX INFO: renamed from: c */
        private void m164105c(Node node, org.jsoup.nodes.Node node2) {
            node.setUserData("jsoupSource", node2, null);
            this.f186517d.appendChild(node);
        }

        /* JADX INFO: renamed from: d */
        private void m164106d(org.jsoup.nodes.Node node, org.w3c.dom.Element element) {
            for (Attribute attribute : node.mo164269e()) {
                String strM164134c = Attribute.m164134c(attribute.getKey(), this.f186518e);
                if (strM164134c != null) {
                    element.setAttribute(strM164134c, attribute.getValue());
                }
            }
        }

        /* JADX INFO: renamed from: e */
        private String m164107e(Element element) {
            Iterator<Attribute> it = element.mo164269e().iterator();
            while (true) {
                String strSubstring = "";
                if (!it.hasNext()) {
                    break;
                }
                Attribute next = it.next();
                String key = next.getKey();
                if (!key.equals("xmlns")) {
                    if (key.startsWith("xmlns:")) {
                        strSubstring = key.substring(6);
                    }
                }
                ((HashMap) this.f186516c.peek()).put(strSubstring, next.getValue());
            }
            int iIndexOf = element.m164278i1().indexOf(58);
            return iIndexOf > 0 ? element.m164278i1().substring(0, iIndexOf) : "";
        }

        @Override // org.jsoup.select.NodeVisitor
        /* JADX INFO: renamed from: a */
        public void mo164108a(org.jsoup.nodes.Node node, int i3) {
            if ((node instanceof Element) && (this.f186517d.getParentNode() instanceof org.w3c.dom.Element)) {
                this.f186517d = this.f186517d.getParentNode();
            }
            this.f186516c.pop();
        }

        @Override // org.jsoup.select.NodeVisitor
        /* JADX INFO: renamed from: b */
        public void mo164109b(org.jsoup.nodes.Node node, int i3) {
            this.f186516c.push(new HashMap((Map) this.f186516c.peek()));
            if (!(node instanceof Element)) {
                if (node instanceof TextNode) {
                    TextNode textNode = (TextNode) node;
                    m164105c(this.f186514a.createTextNode(textNode.m164376g0()), textNode);
                    return;
                } else if (node instanceof Comment) {
                    Comment comment = (Comment) node;
                    m164105c(this.f186514a.createComment(comment.m164192h0()), comment);
                    return;
                } else {
                    if (node instanceof DataNode) {
                        DataNode dataNode = (DataNode) node;
                        m164105c(this.f186514a.createTextNode(dataNode.m164195g0()), dataNode);
                        return;
                    }
                    return;
                }
            }
            Element element = (Element) node;
            String str = this.f186515b ? (String) ((HashMap) this.f186516c.peek()).get(m164107e(element)) : null;
            String strM164278i1 = element.m164278i1();
            if (str == null) {
                try {
                    if (strM164278i1.contains(StringUtils.PROCESS_POSTFIX_DELIMITER)) {
                        str = "";
                    }
                } catch (DOMException unused) {
                    m164105c(this.f186514a.createTextNode("<" + strM164278i1 + ">"), element);
                    return;
                }
            }
            org.w3c.dom.Element elementCreateElementNS = this.f186514a.createElementNS(str, strM164278i1);
            m164106d(element, elementCreateElementNS);
            m164105c(elementCreateElementNS, element);
            if (element == this.f186519f) {
                this.f186514a.setUserData("jsoupContextNode", elementCreateElementNS, null);
            }
            this.f186517d = elementCreateElementNS;
        }
    }
}
