package org.jsoup.nodes;

import java.io.IOException;
import org.jsoup.helper.Validate;

/* JADX INFO: loaded from: classes2.dex */
public class XmlDeclaration extends LeafNode {

    /* JADX INFO: renamed from: g */
    private final boolean f186632g;

    public XmlDeclaration(String str, boolean z2) {
        Validate.m164101i(str);
        this.f186610f = str;
        this.f186632g = z2;
    }

    /* JADX INFO: renamed from: g0 */
    private void m164378g0(Appendable appendable, Document.OutputSettings outputSettings) throws IOException {
        for (Attribute attribute : mo164269e()) {
            String key = attribute.getKey();
            String value = attribute.getValue();
            if (!key.equals(mo164183C())) {
                appendable.append(' ');
                appendable.append(key);
                if (!value.isEmpty()) {
                    appendable.append("=\"");
                    Entities.m164307e(appendable, value, outputSettings, true, false, false, false);
                    appendable.append('\"');
                }
            }
        }
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: C */
    public String mo164183C() {
        return "#declaration";
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: I */
    void mo164184I(Appendable appendable, int i3, Document.OutputSettings outputSettings) throws IOException {
        appendable.append("<").append(this.f186632g ? "!" : "?").append(m164330c0());
        m164378g0(appendable, outputSettings);
        appendable.append(this.f186632g ? "!" : "?").append(">");
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: J */
    void mo164185J(Appendable appendable, int i3, Document.OutputSettings outputSettings) {
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public XmlDeclaration mo164202r0() {
        return (XmlDeclaration) super.mo164202r0();
    }

    @Override // org.jsoup.nodes.Node
    public String toString() {
        return mo164197G();
    }
}
