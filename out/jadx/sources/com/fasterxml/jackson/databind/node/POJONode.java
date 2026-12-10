package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.JsonSerializable;
import com.fasterxml.jackson.databind.SerializerProvider;

/* JADX INFO: loaded from: classes14.dex */
public class POJONode extends ValueNode {

    /* JADX INFO: renamed from: b */
    protected final Object f71169b;

    public POJONode(Object obj) {
        this.f71169b = obj;
    }

    /* JADX INFO: renamed from: D */
    protected boolean m64915D(POJONode pOJONode) {
        Object obj = this.f71169b;
        if (obj == null) {
            return pOJONode.f71169b == null;
        }
        return obj.equals(pOJONode.f71169b);
    }

    /* JADX INFO: renamed from: E */
    public Object m64916E() {
        return this.f71169b;
    }

    @Override // com.fasterxml.jackson.databind.node.ValueNode, com.fasterxml.jackson.core.TreeNode
    /* JADX INFO: renamed from: d */
    public JsonToken mo62097d() {
        return JsonToken.VALUE_EMBEDDED_OBJECT;
    }

    @Override // com.fasterxml.jackson.databind.node.BaseJsonNode, com.fasterxml.jackson.databind.JsonSerializable
    /* JADX INFO: renamed from: e */
    public final void mo63174e(JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        Object obj = this.f71169b;
        if (obj == null) {
            serializerProvider.m63364G(jsonGenerator);
        } else if (obj instanceof JsonSerializable) {
            ((JsonSerializable) obj).mo63174e(jsonGenerator, serializerProvider);
        } else {
            serializerProvider.m63365H(obj, jsonGenerator);
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof POJONode)) {
            return m64915D((POJONode) obj);
        }
        return false;
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: g */
    public String mo63159g() {
        Object obj = this.f71169b;
        return obj == null ? "null" : obj.toString();
    }

    public int hashCode() {
        return this.f71169b.hashCode();
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: k */
    public byte[] mo63161k() {
        Object obj = this.f71169b;
        return obj instanceof byte[] ? (byte[]) obj : super.mo63161k();
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: s */
    public JsonNodeType mo63166s() {
        return JsonNodeType.POJO;
    }
}
