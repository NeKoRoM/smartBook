package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.ContextualSerializer;

/* JADX INFO: loaded from: classes14.dex */
public final class TypeWrappedSerializer extends JsonSerializer<Object> implements ContextualSerializer {

    /* JADX INFO: renamed from: b */
    protected final TypeSerializer f71287b;

    /* JADX INFO: renamed from: c */
    protected final JsonSerializer f71288c;

    public TypeWrappedSerializer(TypeSerializer typeSerializer, JsonSerializer jsonSerializer) {
        this.f71287b = typeSerializer;
        this.f71288c = jsonSerializer;
    }

    @Override // com.fasterxml.jackson.databind.ser.ContextualSerializer
    /* JADX INFO: renamed from: b */
    public JsonSerializer mo64376b(SerializerProvider serializerProvider, BeanProperty beanProperty) {
        JsonSerializer jsonSerializerM63395m0 = this.f71288c;
        if (jsonSerializerM63395m0 instanceof ContextualSerializer) {
            jsonSerializerM63395m0 = serializerProvider.m63395m0(jsonSerializerM63395m0, beanProperty);
        }
        return jsonSerializerM63395m0 == this.f71288c ? this : new TypeWrappedSerializer(this.f71287b, jsonSerializerM63395m0);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: c */
    public Class mo63176c() {
        return Object.class;
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: f */
    public void mo63179f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        this.f71288c.mo63180g(obj, jsonGenerator, serializerProvider, this.f71287b);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: g */
    public void mo63180g(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) {
        this.f71288c.mo63180g(obj, jsonGenerator, serializerProvider, typeSerializer);
    }

    /* JADX INFO: renamed from: k */
    public TypeSerializer m65148k() {
        return this.f71287b;
    }
}
