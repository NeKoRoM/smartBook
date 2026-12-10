package org.jsoup.nodes;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public abstract class LeafNode extends Node {

    /* JADX INFO: renamed from: f */
    Object f186610f;

    /* JADX INFO: renamed from: e0 */
    private void m164327e0() {
        if (mo164298v()) {
            return;
        }
        Object obj = this.f186610f;
        Attributes attributes = new Attributes();
        this.f186610f = attributes;
        if (obj != null) {
            attributes.m164160F(mo164183C(), (String) obj);
        }
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: a */
    public String mo164328a(String str) {
        m164327e0();
        return super.mo164328a(str);
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: c */
    public String mo164329c(String str) {
        if (mo164298v()) {
            return super.mo164329c(str);
        }
        return mo164183C().equals(str) ? (String) this.f186610f : "";
    }

    /* JADX INFO: renamed from: c0 */
    String m164330c0() {
        return mo164329c(mo164183C());
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: d */
    public Node mo164331d(String str, String str2) {
        if (mo164298v() || !str.equals(mo164183C())) {
            m164327e0();
            super.mo164331d(str, str2);
        } else {
            this.f186610f = str2;
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public LeafNode mo164289p(Node node) {
        LeafNode leafNode = (LeafNode) super.mo164289p(node);
        if (mo164298v()) {
            leafNode.f186610f = ((Attributes) this.f186610f).clone();
        }
        return leafNode;
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: e */
    public final Attributes mo164269e() {
        m164327e0();
        return (Attributes) this.f186610f;
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: f */
    public String mo164271f() {
        return m164359w() ? mo164256L().mo164271f() : "";
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: l */
    public int mo164282l() {
        return 0;
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: q */
    protected void mo164291q(String str) {
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: r */
    public Node mo164293r() {
        return this;
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: s */
    protected List mo164294s() {
        return Node.f186611d;
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: v */
    protected final boolean mo164298v() {
        return this.f186610f instanceof Attributes;
    }
}
