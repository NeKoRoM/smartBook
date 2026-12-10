package com.kursx.fb2;

import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes3.dex */
public class Xmlns {

    /* JADX INFO: renamed from: a */
    protected String f105059a;

    /* JADX INFO: renamed from: b */
    protected String f105060b;

    Xmlns(Node node) {
        this.f105059a = node.getNodeName();
        this.f105060b = node.getNodeValue();
    }
}
