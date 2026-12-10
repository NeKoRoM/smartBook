package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.SerializerProvider;

/* JADX INFO: loaded from: classes2.dex */
public class NullNode extends ValueNode {

    /* JADX INFO: renamed from: b */
    public static final NullNode f71167b = new NullNode();

    protected NullNode() {
    }

    /* JADX INFO: renamed from: D */
    public static NullNode m64910D() {
        return f71167b;
    }

    @Override // com.fasterxml.jackson.databind.node.ValueNode, com.fasterxml.jackson.core.TreeNode
    /* JADX INFO: renamed from: d */
    public JsonToken mo62097d() {
        return JsonToken.VALUE_NULL;
    }

    @Override // com.fasterxml.jackson.databind.node.BaseJsonNode, com.fasterxml.jackson.databind.JsonSerializable
    /* JADX INFO: renamed from: e */
    public final void mo63174e(JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        serializerProvider.m63364G(jsonGenerator);
    }

    public boolean equals(Object obj) {
        return obj == this || (obj instanceof NullNode);
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: g */
    public String mo63159g() {
        return "null";
    }

    public int hashCode() {
        return JsonNodeType.NULL.ordinal();
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: s */
    public JsonNodeType mo63166s() {
        return JsonNodeType.NULL;
    }
}
