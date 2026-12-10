package com.kursx.fb2.fonts;

import org.w3c.dom.Node;

/* JADX INFO: renamed from: com.kursx.fb2.fonts.A */
/* JADX INFO: loaded from: classes3.dex */
public class C14348A extends Font {

    /* JADX INFO: renamed from: c */
    private final String f105061c;

    /* JADX INFO: renamed from: d */
    private String f105062d;

    public C14348A(int i3, int i4, Node node) {
        super(i3, i4);
        Node namedItem = node.getAttributes().getNamedItem("l:href");
        if (namedItem != null) {
            this.f105061c = namedItem.getNodeValue();
        } else {
            this.f105061c = null;
        }
        Node namedItem2 = node.getAttributes().getNamedItem("type");
        if (namedItem2 != null) {
            this.f105062d = namedItem2.getNodeValue();
        }
    }

    /* JADX INFO: renamed from: c */
    public String m99327c() {
        return this.f105061c;
    }

    /* JADX INFO: renamed from: d */
    public boolean m99328d() {
        String str = this.f105061c;
        return (str == null || str.startsWith("#")) ? false : true;
    }

    /* JADX INFO: renamed from: e */
    public boolean m99329e() {
        String str = this.f105062d;
        return str != null && str.equals("note");
    }
}
