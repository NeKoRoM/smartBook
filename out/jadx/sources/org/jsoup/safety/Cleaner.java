package org.jsoup.safety;

import org.jsoup.nodes.Attribute;
import org.jsoup.nodes.Attributes;
import org.jsoup.nodes.DataNode;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.nodes.TextNode;
import org.jsoup.select.NodeVisitor;

/* JADX INFO: loaded from: classes6.dex */
public class Cleaner {

    /* JADX INFO: renamed from: a */
    private final Safelist f186921a;

    /* JADX INFO: loaded from: classes14.dex */
    private final class CleaningVisitor implements NodeVisitor {

        /* JADX INFO: renamed from: a */
        private int f186922a;

        /* JADX INFO: renamed from: b */
        private final Element f186923b;

        /* JADX INFO: renamed from: c */
        private Element f186924c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Cleaner f186925d;

        @Override // org.jsoup.select.NodeVisitor
        /* JADX INFO: renamed from: a */
        public void mo164108a(Node node, int i3) {
            if ((node instanceof Element) && this.f186925d.f186921a.m164741c(node.mo164250F())) {
                this.f186924c = this.f186924c.mo164256L();
            }
        }

        @Override // org.jsoup.select.NodeVisitor
        /* JADX INFO: renamed from: b */
        public void mo164109b(Node node, int i3) {
            if (!(node instanceof Element)) {
                if (node instanceof TextNode) {
                    this.f186924c.m164273g0(new TextNode(((TextNode) node).m164376g0()));
                    return;
                } else if (!(node instanceof DataNode) || !this.f186925d.f186921a.m164741c(node.mo164256L().mo164250F())) {
                    this.f186922a++;
                    return;
                } else {
                    this.f186924c.m164273g0(new DataNode(((DataNode) node).m164195g0()));
                    return;
                }
            }
            Element element = (Element) node;
            if (!this.f186925d.f186921a.m164741c(element.mo164250F())) {
                if (node != this.f186923b) {
                    this.f186922a++;
                }
            } else {
                ElementMeta elementMetaM164736c = this.f186925d.m164736c(element);
                Element element2 = elementMetaM164736c.f186926a;
                this.f186924c.m164273g0(element2);
                this.f186922a += elementMetaM164736c.f186927b;
                this.f186924c = element2;
            }
        }
    }

    private static class ElementMeta {

        /* JADX INFO: renamed from: a */
        Element f186926a;

        /* JADX INFO: renamed from: b */
        int f186927b;

        ElementMeta(Element element, int i3) {
            this.f186926a = element;
            this.f186927b = i3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public ElementMeta m164736c(Element element) {
        Element elementMo164198d1 = element.mo164198d1();
        String strM164278i1 = element.m164278i1();
        Attributes attributesMo164269e = elementMo164198d1.mo164269e();
        elementMo164198d1.m164292q0();
        int i3 = 0;
        for (Attribute attribute : element.mo164269e()) {
            if (this.f186921a.m164740b(strM164278i1, element, attribute)) {
                attributesMo164269e.m164161G(attribute);
            } else {
                i3++;
            }
        }
        attributesMo164269e.m164168f(this.f186921a.m164739a(strM164278i1));
        elementMo164198d1.mo164269e().m164168f(attributesMo164269e);
        return new ElementMeta(elementMo164198d1, i3);
    }
}
