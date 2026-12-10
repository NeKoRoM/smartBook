package org.jsoup.nodes;

import java.io.IOException;
import org.jsoup.helper.Validate;
import org.jsoup.internal.StringUtil;

/* JADX INFO: loaded from: classes4.dex */
public class DocumentType extends LeafNode {
    public DocumentType(String str, String str2, String str3) {
        Validate.m164101i(str);
        Validate.m164101i(str2);
        Validate.m164101i(str3);
        mo164331d("name", str);
        mo164331d("publicId", str2);
        mo164331d("systemId", str3);
        m164227h0();
    }

    /* JADX INFO: renamed from: f0 */
    private boolean m164226f0(String str) {
        return !StringUtil.m164120f(mo164329c(str));
    }

    /* JADX INFO: renamed from: h0 */
    private void m164227h0() {
        if (m164226f0("publicId")) {
            mo164331d("pubSysKey", "PUBLIC");
        } else if (m164226f0("systemId")) {
            mo164331d("pubSysKey", "SYSTEM");
        }
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: C */
    public String mo164183C() {
        return "#doctype";
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: I */
    void mo164184I(Appendable appendable, int i3, Document.OutputSettings outputSettings) throws IOException {
        if (this.f186613c > 0 && outputSettings.m164221o()) {
            appendable.append('\n');
        }
        if (outputSettings.m164222p() != Document.OutputSettings.Syntax.html || m164226f0("publicId") || m164226f0("systemId")) {
            appendable.append("<!DOCTYPE");
        } else {
            appendable.append("<!doctype");
        }
        if (m164226f0("name")) {
            appendable.append(" ").append(mo164329c("name"));
        }
        if (m164226f0("pubSysKey")) {
            appendable.append(" ").append(mo164329c("pubSysKey"));
        }
        if (m164226f0("publicId")) {
            appendable.append(" \"").append(mo164329c("publicId")).append('\"');
        }
        if (m164226f0("systemId")) {
            appendable.append(" \"").append(mo164329c("systemId")).append('\"');
        }
        appendable.append('>');
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: J */
    void mo164185J(Appendable appendable, int i3, Document.OutputSettings outputSettings) {
    }

    /* JADX INFO: renamed from: g0 */
    public void m164228g0(String str) {
        if (str != null) {
            mo164331d("pubSysKey", str);
        }
    }
}
