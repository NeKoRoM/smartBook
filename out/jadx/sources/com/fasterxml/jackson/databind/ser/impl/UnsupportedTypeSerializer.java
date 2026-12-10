package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.exc.InvalidDefinitionException;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;

/* JADX INFO: loaded from: classes5.dex */
public class UnsupportedTypeSerializer extends StdSerializer<Object> {

    /* JADX INFO: renamed from: d */
    protected final JavaType f71289d;

    /* JADX INFO: renamed from: f */
    protected final String f71290f;

    public UnsupportedTypeSerializer(JavaType javaType, String str) {
        super(Object.class);
        this.f71289d = javaType;
        this.f71290f = str;
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: f */
    public void mo63179f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws InvalidDefinitionException {
        serializerProvider.mo62987r(this.f71289d, this.f71290f);
    }
}
