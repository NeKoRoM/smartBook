package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitable;
import com.fasterxml.jackson.databind.jsonschema.SchemaAware;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.ContextualSerializer;
import com.fasterxml.jackson.databind.ser.ResolvableSerializer;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.Converter;

/* JADX INFO: loaded from: classes13.dex */
public class StdDelegatingSerializer extends StdSerializer<Object> implements ContextualSerializer, ResolvableSerializer, JsonFormatVisitable, SchemaAware {

    /* JADX INFO: renamed from: d */
    protected final Converter f71396d;

    /* JADX INFO: renamed from: f */
    protected final JavaType f71397f;

    /* JADX INFO: renamed from: g */
    protected final JsonSerializer f71398g;

    public StdDelegatingSerializer(Converter converter, JavaType javaType, JsonSerializer jsonSerializer) {
        super(javaType);
        this.f71396d = converter;
        this.f71397f = javaType;
        this.f71398g = jsonSerializer;
    }

    @Override // com.fasterxml.jackson.databind.ser.ResolvableSerializer
    /* JADX INFO: renamed from: a */
    public void mo65060a(SerializerProvider serializerProvider) {
        JsonFormatVisitable jsonFormatVisitable = this.f71398g;
        if (jsonFormatVisitable == null || !(jsonFormatVisitable instanceof ResolvableSerializer)) {
            return;
        }
        ((ResolvableSerializer) jsonFormatVisitable).mo65060a(serializerProvider);
    }

    @Override // com.fasterxml.jackson.databind.ser.ContextualSerializer
    /* JADX INFO: renamed from: b */
    public JsonSerializer mo64376b(SerializerProvider serializerProvider, BeanProperty beanProperty) throws JsonMappingException {
        JsonSerializer jsonSerializerM63395m0 = this.f71398g;
        JavaType javaTypeMo63985b = this.f71397f;
        if (jsonSerializerM63395m0 == null) {
            if (javaTypeMo63985b == null) {
                javaTypeMo63985b = this.f71396d.mo63985b(serializerProvider.mo62983n());
            }
            if (!javaTypeMo63985b.m63106K()) {
                jsonSerializerM63395m0 = serializerProvider.m63378U(javaTypeMo63985b);
            }
        }
        if (jsonSerializerM63395m0 instanceof ContextualSerializer) {
            jsonSerializerM63395m0 = serializerProvider.m63395m0(jsonSerializerM63395m0, beanProperty);
        }
        return (jsonSerializerM63395m0 == this.f71398g && javaTypeMo63985b == this.f71397f) ? this : m65299z(this.f71396d, javaTypeMo63985b, jsonSerializerM63395m0);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: d */
    public boolean mo63177d(SerializerProvider serializerProvider, Object obj) {
        Object objM65298y = m65298y(obj);
        if (objM65298y == null) {
            return true;
        }
        JsonSerializer jsonSerializer = this.f71398g;
        if (jsonSerializer == null) {
            return obj == null;
        }
        return jsonSerializer.mo63177d(serializerProvider, objM65298y);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: f */
    public void mo63179f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        Object objM65298y = m65298y(obj);
        if (objM65298y == null) {
            serializerProvider.m63364G(jsonGenerator);
            return;
        }
        JsonSerializer jsonSerializerM65297x = this.f71398g;
        if (jsonSerializerM65297x == null) {
            jsonSerializerM65297x = m65297x(objM65298y, serializerProvider);
        }
        jsonSerializerM65297x.mo63179f(objM65298y, jsonGenerator, serializerProvider);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: g */
    public void mo63180g(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) {
        Object objM65298y = m65298y(obj);
        JsonSerializer jsonSerializerM65297x = this.f71398g;
        if (jsonSerializerM65297x == null) {
            jsonSerializerM65297x = m65297x(obj, serializerProvider);
        }
        jsonSerializerM65297x.mo63180g(objM65298y, jsonGenerator, serializerProvider, typeSerializer);
    }

    /* JADX INFO: renamed from: x */
    protected JsonSerializer m65297x(Object obj, SerializerProvider serializerProvider) {
        return serializerProvider.m63380W(obj.getClass());
    }

    /* JADX INFO: renamed from: y */
    protected Object m65298y(Object obj) {
        return this.f71396d.convert(obj);
    }

    /* JADX INFO: renamed from: z */
    protected StdDelegatingSerializer m65299z(Converter converter, JavaType javaType, JsonSerializer jsonSerializer) {
        ClassUtil.m65535n0(StdDelegatingSerializer.class, this, "withDelegate");
        return new StdDelegatingSerializer(converter, javaType, jsonSerializer);
    }
}
