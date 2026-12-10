package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.jsontype.TypeIdResolver;

/* JADX INFO: loaded from: classes3.dex */
public abstract class DeserializationProblemHandler {

    /* JADX INFO: renamed from: a */
    public static final Object f70448a = new Object();

    /* JADX INFO: renamed from: a */
    public Object m63789a(DeserializationContext deserializationContext, Class cls, Object obj, Throwable th) {
        return f70448a;
    }

    /* JADX INFO: renamed from: b */
    public Object m63790b(DeserializationContext deserializationContext, Class cls, JsonParser jsonParser, String str) {
        return f70448a;
    }

    /* JADX INFO: renamed from: c */
    public Object m63791c(DeserializationContext deserializationContext, Class cls, ValueInstantiator valueInstantiator, JsonParser jsonParser, String str) {
        return m63790b(deserializationContext, cls, jsonParser, str);
    }

    /* JADX INFO: renamed from: d */
    public JavaType m63792d(DeserializationContext deserializationContext, JavaType javaType, TypeIdResolver typeIdResolver, String str) {
        return null;
    }

    /* JADX INFO: renamed from: e */
    public Object m63793e(DeserializationContext deserializationContext, JavaType javaType, JsonToken jsonToken, JsonParser jsonParser, String str) {
        return m63794f(deserializationContext, javaType.m63133s(), jsonToken, jsonParser, str);
    }

    /* JADX INFO: renamed from: f */
    public Object m63794f(DeserializationContext deserializationContext, Class cls, JsonToken jsonToken, JsonParser jsonParser, String str) {
        return f70448a;
    }

    /* JADX INFO: renamed from: g */
    public boolean m63795g(DeserializationContext deserializationContext, JsonParser jsonParser, JsonDeserializer jsonDeserializer, Object obj, String str) {
        return false;
    }

    /* JADX INFO: renamed from: h */
    public JavaType m63796h(DeserializationContext deserializationContext, JavaType javaType, String str, TypeIdResolver typeIdResolver, String str2) {
        return null;
    }

    /* JADX INFO: renamed from: i */
    public Object m63797i(DeserializationContext deserializationContext, Class cls, String str, String str2) {
        return f70448a;
    }

    /* JADX INFO: renamed from: j */
    public Object m63798j(DeserializationContext deserializationContext, JavaType javaType, Object obj, JsonParser jsonParser) {
        return f70448a;
    }

    /* JADX INFO: renamed from: k */
    public Object m63799k(DeserializationContext deserializationContext, Class cls, Number number, String str) {
        return f70448a;
    }

    /* JADX INFO: renamed from: l */
    public Object m63800l(DeserializationContext deserializationContext, Class cls, String str, String str2) {
        return f70448a;
    }
}
