package com.kursx.fb2;

import com.kursx.fb2.child.PoemChild;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes3.dex */
public class TextAuthor implements Tag, PoemChild {

    /* JADX INFO: renamed from: a */
    private String f105045a;

    public TextAuthor(Node node) {
        this.f105045a = node.getTextContent();
    }

    @Override // com.kursx.fb2.Tag
    /* JADX INFO: renamed from: a */
    public String mo99277a() {
        return this.f105045a;
    }
}
