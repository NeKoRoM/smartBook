package com.fasterxml.jackson.databind.node;

/* JADX INFO: loaded from: classes14.dex */
public abstract class NumericNode extends ValueNode {
    protected NumericNode() {
    }

    /* JADX INFO: renamed from: D */
    public abstract boolean mo64873D();

    /* JADX INFO: renamed from: E */
    public abstract boolean mo64874E();

    /* JADX INFO: renamed from: F */
    public abstract int mo64875F();

    /* JADX INFO: renamed from: G */
    public boolean mo64883G() {
        return false;
    }

    /* JADX INFO: renamed from: H */
    public abstract long mo64876H();

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: s */
    public final JsonNodeType mo63166s() {
        return JsonNodeType.NUMBER;
    }
}
