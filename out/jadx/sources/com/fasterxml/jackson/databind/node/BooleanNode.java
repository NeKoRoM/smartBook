package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.json.mediationsdk.metadata.C13781a;

/* JADX INFO: loaded from: classes2.dex */
public class BooleanNode extends ValueNode {

    /* JADX INFO: renamed from: c */
    public static final BooleanNode f71122c = new BooleanNode(true);

    /* JADX INFO: renamed from: d */
    public static final BooleanNode f71123d = new BooleanNode(false);

    /* JADX INFO: renamed from: b */
    private final boolean f71124b;

    protected BooleanNode(boolean z2) {
        this.f71124b = z2;
    }

    /* JADX INFO: renamed from: D */
    public static BooleanNode m64878D() {
        return f71123d;
    }

    /* JADX INFO: renamed from: E */
    public static BooleanNode m64879E() {
        return f71122c;
    }

    @Override // com.fasterxml.jackson.databind.node.ValueNode, com.fasterxml.jackson.core.TreeNode
    /* JADX INFO: renamed from: d */
    public JsonToken mo62097d() {
        return this.f71124b ? JsonToken.VALUE_TRUE : JsonToken.VALUE_FALSE;
    }

    @Override // com.fasterxml.jackson.databind.node.BaseJsonNode, com.fasterxml.jackson.databind.JsonSerializable
    /* JADX INFO: renamed from: e */
    public final void mo63174e(JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        jsonGenerator.mo61951l0(this.f71124b);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj != null && (obj instanceof BooleanNode) && this.f71124b == ((BooleanNode) obj).f71124b;
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: g */
    public String mo63159g() {
        return this.f71124b ? C13781a.f101796g : "false";
    }

    public int hashCode() {
        return this.f71124b ? 3 : 1;
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: s */
    public JsonNodeType mo63166s() {
        return JsonNodeType.BOOLEAN;
    }
}
