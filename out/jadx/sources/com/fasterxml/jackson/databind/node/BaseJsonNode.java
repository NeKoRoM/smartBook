package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.SerializerProvider;
import java.io.Serializable;

/* JADX INFO: loaded from: classes14.dex */
public abstract class BaseJsonNode extends JsonNode implements Serializable {
    protected BaseJsonNode() {
    }

    @Override // com.fasterxml.jackson.core.TreeNode
    /* JADX INFO: renamed from: b */
    public JsonParser.NumberType mo62096b() {
        return null;
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializable
    /* JADX INFO: renamed from: e */
    public abstract void mo63174e(JsonGenerator jsonGenerator, SerializerProvider serializerProvider);

    public String toString() {
        return InternalNodeMapper.m64886a(this);
    }
}
