package org.jsoup.nodes;

import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import org.jsoup.internal.StringUtil;

/* JADX INFO: loaded from: classes13.dex */
public class TextNode extends LeafNode {
    public TextNode(String str) {
        this.f186610f = str;
    }

    /* JADX INFO: renamed from: i0 */
    static boolean m164375i0(StringBuilder sb) {
        return sb.length() != 0 && sb.charAt(sb.length() - 1) == ' ';
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: C */
    public String mo164183C() {
        return "#text";
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: I */
    void mo164184I(Appendable appendable, int i3, Document.OutputSettings outputSettings) {
        boolean z2;
        boolean z3;
        boolean zM164221o = outputSettings.m164221o();
        Node node = this.f186612b;
        Element element = node instanceof Element ? (Element) node : null;
        boolean z4 = zM164221o && !Element.m164235X0(node);
        boolean z5 = element != null && (element.m164276h1().m164593o() || element.m164276h1().m164591m());
        if (z4) {
            boolean z6 = (z5 && this.f186613c == 0) || (this.f186612b instanceof Document);
            boolean z7 = z5 && m164335B() == null;
            Node nodeM164335B = m164335B();
            Node nodeM164341O = m164341O();
            boolean zM164377h0 = m164377h0();
            if ((((nodeM164335B instanceof Element) && ((Element) nodeM164335B).m164270e1(outputSettings)) || (((nodeM164335B instanceof TextNode) && ((TextNode) nodeM164335B).m164377h0()) || ((nodeM164341O instanceof Element) && (((Element) nodeM164341O).m164255K0() || nodeM164341O.m164334A(TtmlNode.TAG_BR))))) && zM164377h0) {
                return;
            }
            if ((nodeM164341O == null && element != null && element.m164276h1().m164591m() && !zM164377h0) || ((outputSettings.m164218l() && m164350a0().size() > 0 && !zM164377h0) || (nodeM164341O != null && nodeM164341O.m164334A(TtmlNode.TAG_BR)))) {
                m164360x(appendable, i3, outputSettings);
            }
            z2 = z6;
            z3 = z7;
        } else {
            z2 = false;
            z3 = false;
        }
        Entities.m164307e(appendable, m164330c0(), outputSettings, false, z4, z2, z3);
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: J */
    void mo164185J(Appendable appendable, int i3, Document.OutputSettings outputSettings) {
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public TextNode mo164202r0() {
        return (TextNode) super.mo164202r0();
    }

    /* JADX INFO: renamed from: g0 */
    public String m164376g0() {
        return m164330c0();
    }

    /* JADX INFO: renamed from: h0 */
    public boolean m164377h0() {
        return StringUtil.m164120f(m164330c0());
    }

    @Override // org.jsoup.nodes.Node
    public String toString() {
        return mo164197G();
    }
}
