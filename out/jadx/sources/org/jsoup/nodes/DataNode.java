package org.jsoup.nodes;

import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.IOException;

/* JADX INFO: loaded from: classes14.dex */
public class DataNode extends LeafNode {
    public DataNode(String str) {
        this.f186610f = str;
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: C */
    public String mo164183C() {
        return "#data";
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: I */
    void mo164184I(Appendable appendable, int i3, Document.OutputSettings outputSettings) throws IOException {
        String strM164195g0 = m164195g0();
        if (outputSettings.m164222p() != Document.OutputSettings.Syntax.xml || strM164195g0.contains("<![CDATA[")) {
            appendable.append(m164195g0());
            return;
        }
        if (m164339M("script")) {
            appendable.append("//<![CDATA[\n").append(strM164195g0).append("\n//]]>");
        } else if (m164339M(TtmlNode.TAG_STYLE)) {
            appendable.append("/*<![CDATA[*/\n").append(strM164195g0).append("\n/*]]>*/");
        } else {
            appendable.append("<![CDATA[").append(strM164195g0).append("]]>");
        }
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: J */
    void mo164185J(Appendable appendable, int i3, Document.OutputSettings outputSettings) {
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public DataNode mo164202r0() {
        return (DataNode) super.mo164202r0();
    }

    /* JADX INFO: renamed from: g0 */
    public String m164195g0() {
        return m164330c0();
    }

    @Override // org.jsoup.nodes.Node
    public String toString() {
        return mo164197G();
    }
}
