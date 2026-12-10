package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;

/* JADX INFO: loaded from: classes2.dex */
public abstract class SerializerFactory {
    /* JADX INFO: renamed from: a */
    public abstract JsonSerializer mo64939a(SerializationConfig serializationConfig, JavaType javaType, JsonSerializer jsonSerializer);

    /* JADX INFO: renamed from: b */
    public JsonSerializer mo64940b(SerializerProvider serializerProvider, JavaType javaType, JsonSerializer jsonSerializer) {
        return mo64939a(serializerProvider.mo62982m(), javaType, jsonSerializer);
    }

    /* JADX INFO: renamed from: c */
    public abstract JsonSerializer mo65021c(SerializerProvider serializerProvider, JavaType javaType);

    /* JADX INFO: renamed from: d */
    public abstract TypeSerializer mo64941d(SerializationConfig serializationConfig, JavaType javaType);

    /* JADX INFO: renamed from: e */
    public abstract SerializerFactory mo64942e(Serializers serializers);

    /* JADX INFO: renamed from: f */
    public abstract SerializerFactory mo64943f(Serializers serializers);

    /* JADX INFO: renamed from: g */
    public abstract SerializerFactory mo64944g(BeanSerializerModifier beanSerializerModifier);
}
