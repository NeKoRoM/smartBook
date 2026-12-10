package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import com.fasterxml.jackson.databind.exc.InvalidDefinitionException;

/* JADX INFO: loaded from: classes14.dex */
public class UnsupportedTypeDeserializer extends StdDeserializer<Object> {

    /* JADX INFO: renamed from: g */
    protected final JavaType f70592g;

    /* JADX INFO: renamed from: h */
    protected final String f70593h;

    public UnsupportedTypeDeserializer(JavaType javaType, String str) {
        super(javaType);
        this.f70592g = javaType;
        this.f70593h = str;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws InvalidDefinitionException {
        Object objMo62040w;
        if (jsonParser.mo62014i() == JsonToken.VALUE_EMBEDDED_OBJECT && ((objMo62040w = jsonParser.mo62040w()) == null || this.f70592g.m63133s().isAssignableFrom(objMo62040w.getClass()))) {
            return objMo62040w;
        }
        deserializationContext.mo62987r(this.f70592g, this.f70593h);
        return null;
    }
}
