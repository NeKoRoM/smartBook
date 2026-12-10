package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;

/* JADX INFO: loaded from: classes2.dex */
public final class MissingNode extends ValueNode {

    /* JADX INFO: renamed from: b */
    private static final MissingNode f71155b = new MissingNode();

    protected MissingNode() {
    }

    /* JADX INFO: renamed from: D */
    public static MissingNode m64903D() {
        return f71155b;
    }

    @Override // com.fasterxml.jackson.databind.node.ValueNode, com.fasterxml.jackson.databind.JsonSerializable
    /* JADX INFO: renamed from: a */
    public void mo63173a(JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) {
        jsonGenerator.mo61906D0();
    }

    @Override // com.fasterxml.jackson.databind.node.ValueNode, com.fasterxml.jackson.core.TreeNode
    /* JADX INFO: renamed from: d */
    public JsonToken mo62097d() {
        return JsonToken.NOT_AVAILABLE;
    }

    @Override // com.fasterxml.jackson.databind.node.BaseJsonNode, com.fasterxml.jackson.databind.JsonSerializable
    /* JADX INFO: renamed from: e */
    public final void mo63174e(JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        jsonGenerator.mo61906D0();
    }

    public boolean equals(Object obj) {
        return obj == this;
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: g */
    public String mo63159g() {
        return "";
    }

    public int hashCode() {
        return JsonNodeType.MISSING.ordinal();
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: s */
    public JsonNodeType mo63166s() {
        return JsonNodeType.MISSING;
    }

    @Override // com.fasterxml.jackson.databind.node.BaseJsonNode
    public String toString() {
        return "";
    }
}
