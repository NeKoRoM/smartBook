package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.type.WritableTypeId;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ArrayNode extends ContainerNode<ArrayNode> implements Serializable {

    /* JADX INFO: renamed from: c */
    private final List f71114c;

    public ArrayNode(JsonNodeFactory jsonNodeFactory) {
        super(jsonNodeFactory);
        this.f71114c = new ArrayList();
    }

    /* JADX INFO: renamed from: E */
    protected ArrayNode m64870E(JsonNode jsonNode) {
        this.f71114c.add(jsonNode);
        return this;
    }

    /* JADX INFO: renamed from: F */
    public ArrayNode m64871F(JsonNode jsonNode) {
        if (jsonNode == null) {
            jsonNode = m64880D();
        }
        m64870E(jsonNode);
        return this;
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializable
    /* JADX INFO: renamed from: a */
    public void mo63173a(JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) {
        WritableTypeId writableTypeIdMo64810g = typeSerializer.mo64810g(jsonGenerator, typeSerializer.m64807d(this, JsonToken.START_ARRAY));
        Iterator it = this.f71114c.iterator();
        while (it.hasNext()) {
            ((BaseJsonNode) ((JsonNode) it.next())).mo63174e(jsonGenerator, serializerProvider);
        }
        typeSerializer.mo64811h(jsonGenerator, writableTypeIdMo64810g);
    }

    @Override // com.fasterxml.jackson.core.TreeNode
    /* JADX INFO: renamed from: d */
    public JsonToken mo62097d() {
        return JsonToken.START_ARRAY;
    }

    @Override // com.fasterxml.jackson.databind.node.BaseJsonNode, com.fasterxml.jackson.databind.JsonSerializable
    /* JADX INFO: renamed from: e */
    public void mo63174e(JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        List list = this.f71114c;
        int size = list.size();
        jsonGenerator.mo61973y1(this, size);
        for (int i3 = 0; i3 < size; i3++) {
            ((BaseJsonNode) ((JsonNode) list.get(i3))).mo63174e(jsonGenerator, serializerProvider);
        }
        jsonGenerator.mo61962s0();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof ArrayNode)) {
            return this.f71114c.equals(((ArrayNode) obj).f71114c);
        }
        return false;
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializable.Base
    /* JADX INFO: renamed from: f */
    public boolean mo63175f(SerializerProvider serializerProvider) {
        return this.f71114c.isEmpty();
    }

    public int hashCode() {
        return this.f71114c.hashCode();
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: o */
    public Iterator mo63164o() {
        return this.f71114c.iterator();
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: p */
    public JsonNode mo63165p(String str) {
        return null;
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: s */
    public JsonNodeType mo63166s() {
        return JsonNodeType.ARRAY;
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: v */
    public boolean mo63168v() {
        return true;
    }
}
