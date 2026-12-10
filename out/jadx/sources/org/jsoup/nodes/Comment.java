package org.jsoup.nodes;

import java.io.IOException;
import org.jsoup.parser.ParseSettings;
import org.jsoup.parser.Parser;

/* JADX INFO: loaded from: classes11.dex */
public class Comment extends LeafNode {
    public Comment(String str) {
        this.f186610f = str;
    }

    /* JADX INFO: renamed from: j0 */
    private static boolean m164189j0(String str) {
        return str.length() > 1 && (str.startsWith("!") || str.startsWith("?"));
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: C */
    public String mo164183C() {
        return "#comment";
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e  */
    /* JADX WARN: Code duplicated, block: B:12:0x0024  */
    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: I */
    void mo164184I(Appendable appendable, int i3, Document.OutputSettings outputSettings) throws IOException {
        if (outputSettings.m164221o()) {
            if (m164361y()) {
                Node node = this.f186612b;
                if ((node instanceof Element) && ((Element) node).m164276h1().m164591m()) {
                    m164360x(appendable, i3, outputSettings);
                } else if (outputSettings.m164218l()) {
                    m164360x(appendable, i3, outputSettings);
                }
            } else if (outputSettings.m164218l()) {
                m164360x(appendable, i3, outputSettings);
            }
        }
        appendable.append("<!--").append(m164192h0()).append("-->");
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: J */
    void mo164185J(Appendable appendable, int i3, Document.OutputSettings outputSettings) {
    }

    /* JADX INFO: renamed from: f0 */
    public XmlDeclaration m164190f0() {
        String strM164192h0 = m164192h0();
        String strSubstring = strM164192h0.substring(1, strM164192h0.length() - 1);
        if (m164189j0(strSubstring)) {
            return null;
        }
        Document documentM164564h = Parser.m164557d().m164566j(ParseSettings.f186747d).m164564h("<" + strSubstring + ">", mo164271f());
        if (documentM164564h.m164199o1().m164290p0() <= 0) {
            return null;
        }
        Element elementM164286n0 = documentM164564h.m164199o1().m164286n0(0);
        XmlDeclaration xmlDeclaration = new XmlDeclaration(NodeUtils.m164368b(documentM164564h).m164565i().m164554d(elementM164286n0.m164278i1()), strM164192h0.startsWith("!"));
        xmlDeclaration.mo164269e().m164168f(elementM164286n0.mo164269e());
        return xmlDeclaration;
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
    public Comment mo164202r0() {
        return (Comment) super.mo164202r0();
    }

    /* JADX INFO: renamed from: h0 */
    public String m164192h0() {
        return m164330c0();
    }

    /* JADX INFO: renamed from: i0 */
    public boolean m164193i0() {
        return m164189j0(m164192h0());
    }

    @Override // org.jsoup.nodes.Node
    public String toString() {
        return mo164197G();
    }
}
