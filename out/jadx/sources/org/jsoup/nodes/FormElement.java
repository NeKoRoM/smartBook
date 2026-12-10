package org.jsoup.nodes;

import org.jsoup.parser.Tag;
import org.jsoup.select.Elements;

/* JADX INFO: loaded from: classes5.dex */
public class FormElement extends Element {

    /* JADX INFO: renamed from: m */
    private final Elements f186609m;

    public FormElement(Tag tag, String str, Attributes attributes) {
        super(tag, str, attributes);
        this.f186609m = new Elements();
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: R */
    protected void mo164324R(Node node) {
        super.mo164324R(node);
        this.f186609m.remove(node);
    }

    /* JADX INFO: renamed from: o1 */
    public FormElement m164325o1(Element element) {
        this.f186609m.add(element);
        return this;
    }

    @Override // org.jsoup.nodes.Element
    /* JADX INFO: renamed from: p1, reason: merged with bridge method [inline-methods] */
    public FormElement mo164202r0() {
        return (FormElement) super.mo164202r0();
    }
}
