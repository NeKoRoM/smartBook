package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitable;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.util.NameTransformer;

/* JADX INFO: loaded from: classes6.dex */
public abstract class JsonSerializer<T> implements JsonFormatVisitable {

    /* JADX INFO: loaded from: classes2.dex */
    public static abstract class None extends JsonSerializer<Object> {
    }

    /* JADX INFO: renamed from: c */
    public Class mo63176c() {
        return null;
    }

    /* JADX INFO: renamed from: d */
    public boolean mo63177d(SerializerProvider serializerProvider, Object obj) {
        return obj == null;
    }

    /* JADX INFO: renamed from: e */
    public boolean mo63178e() {
        return false;
    }

    /* JADX INFO: renamed from: f */
    public abstract void mo63179f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider);

    /* JADX INFO: renamed from: g */
    public void mo63180g(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) {
        Class<?> clsMo63176c = mo63176c();
        if (clsMo63176c == null) {
            clsMo63176c = obj.getClass();
        }
        serializerProvider.m62988s(clsMo63176c, String.format("Type id handling not implemented for type %s (by serializer of type %s)", clsMo63176c.getName(), getClass().getName()));
    }

    /* JADX INFO: renamed from: i */
    public JsonSerializer mo63181i(NameTransformer nameTransformer) {
        return this;
    }

    /* JADX INFO: renamed from: j */
    public boolean mo63182j() {
        return false;
    }
}
