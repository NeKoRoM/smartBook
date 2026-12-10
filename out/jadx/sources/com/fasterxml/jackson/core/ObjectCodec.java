package com.fasterxml.jackson.core;

/* JADX INFO: loaded from: classes.dex */
public abstract class ObjectCodec extends TreeCodec implements Versioned {
    protected ObjectCodec() {
    }

    /* JADX INFO: renamed from: a */
    public abstract TreeNode mo62076a(JsonParser jsonParser);

    /* JADX INFO: renamed from: b */
    public abstract Object mo62077b(TreeNode treeNode, Class cls);

    /* JADX INFO: renamed from: c */
    public abstract void mo62078c(JsonGenerator jsonGenerator, Object obj);
}
