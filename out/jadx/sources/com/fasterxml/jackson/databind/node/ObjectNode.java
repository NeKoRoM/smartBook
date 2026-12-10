package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.type.WritableTypeId;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class ObjectNode extends ContainerNode<ObjectNode> implements Serializable {

    /* JADX INFO: renamed from: c */
    protected final Map f71168c;

    public ObjectNode(JsonNodeFactory jsonNodeFactory) {
        super(jsonNodeFactory);
        this.f71168c = new LinkedHashMap();
    }

    /* JADX INFO: renamed from: E */
    protected boolean m64911E(ObjectNode objectNode) {
        return this.f71168c.equals(objectNode.f71168c);
    }

    /* JADX INFO: renamed from: F */
    public Iterator m64912F() {
        return this.f71168c.entrySet().iterator();
    }

    /* JADX INFO: renamed from: G */
    public JsonNode m64913G(String str, JsonNode jsonNode) {
        if (jsonNode == null) {
            jsonNode = m64880D();
        }
        return (JsonNode) this.f71168c.put(str, jsonNode);
    }

    /* JADX INFO: renamed from: H */
    public JsonNode m64914H(String str, JsonNode jsonNode) {
        if (jsonNode == null) {
            jsonNode = m64880D();
        }
        this.f71168c.put(str, jsonNode);
        return this;
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializable
    /* JADX INFO: renamed from: a */
    public void mo63173a(JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) {
        boolean z2 = (serializerProvider == null || serializerProvider.m63399q0(SerializationFeature.WRITE_EMPTY_JSON_ARRAYS)) ? false : true;
        WritableTypeId writableTypeIdMo64810g = typeSerializer.mo64810g(jsonGenerator, typeSerializer.m64807d(this, JsonToken.START_OBJECT));
        for (Map.Entry entry : this.f71168c.entrySet()) {
            BaseJsonNode baseJsonNode = (BaseJsonNode) entry.getValue();
            if (!z2 || !baseJsonNode.mo63168v() || !baseJsonNode.mo63175f(serializerProvider)) {
                jsonGenerator.mo61903B0((String) entry.getKey());
                baseJsonNode.mo63174e(jsonGenerator, serializerProvider);
            }
        }
        typeSerializer.mo64811h(jsonGenerator, writableTypeIdMo64810g);
    }

    @Override // com.fasterxml.jackson.core.TreeNode
    /* JADX INFO: renamed from: d */
    public JsonToken mo62097d() {
        return JsonToken.START_OBJECT;
    }

    @Override // com.fasterxml.jackson.databind.node.BaseJsonNode, com.fasterxml.jackson.databind.JsonSerializable
    /* JADX INFO: renamed from: e */
    public void mo63174e(JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        boolean z2 = (serializerProvider == null || serializerProvider.m63399q0(SerializationFeature.WRITE_EMPTY_JSON_ARRAYS)) ? false : true;
        jsonGenerator.mo61904B1(this);
        for (Map.Entry entry : this.f71168c.entrySet()) {
            BaseJsonNode baseJsonNode = (BaseJsonNode) entry.getValue();
            if (!z2 || !baseJsonNode.mo63168v() || !baseJsonNode.mo63175f(serializerProvider)) {
                jsonGenerator.mo61903B0((String) entry.getKey());
                baseJsonNode.mo63174e(jsonGenerator, serializerProvider);
            }
        }
        jsonGenerator.mo61968w0();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof ObjectNode)) {
            return m64911E((ObjectNode) obj);
        }
        return false;
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializable.Base
    /* JADX INFO: renamed from: f */
    public boolean mo63175f(SerializerProvider serializerProvider) {
        return this.f71168c.isEmpty();
    }

    public int hashCode() {
        return this.f71168c.hashCode();
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: o */
    public Iterator mo63164o() {
        return this.f71168c.values().iterator();
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: p */
    public JsonNode mo63165p(String str) {
        return (JsonNode) this.f71168c.get(str);
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: s */
    public JsonNodeType mo63166s() {
        return JsonNodeType.OBJECT;
    }

    @Override // com.fasterxml.jackson.databind.JsonNode
    /* JADX INFO: renamed from: y */
    public final boolean mo63171y() {
        return true;
    }
}
