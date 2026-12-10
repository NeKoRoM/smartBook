package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonSerializable;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;

/* JADX INFO: loaded from: classes11.dex */
public class JSONWrappedObject implements JsonSerializable {

    /* JADX INFO: renamed from: b */
    protected final String f71542b;

    /* JADX INFO: renamed from: c */
    protected final String f71543c;

    /* JADX INFO: renamed from: d */
    protected final Object f71544d;

    /* JADX INFO: renamed from: f */
    protected final JavaType f71545f;

    @Override // com.fasterxml.jackson.databind.JsonSerializable
    /* JADX INFO: renamed from: a */
    public void mo63173a(JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) {
        mo63174e(jsonGenerator, serializerProvider);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializable
    /* JADX INFO: renamed from: e */
    public void mo63174e(JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        String str = this.f71542b;
        if (str != null) {
            jsonGenerator.mo61949k1(str);
        }
        Object obj = this.f71544d;
        if (obj == null) {
            serializerProvider.m63364G(jsonGenerator);
        } else {
            JavaType javaType = this.f71545f;
            if (javaType != null) {
                serializerProvider.m63376S(javaType, true, null).mo63179f(this.f71544d, jsonGenerator, serializerProvider);
            } else {
                serializerProvider.m63377T(obj.getClass(), true, null).mo63179f(this.f71544d, jsonGenerator, serializerProvider);
            }
        }
        String str2 = this.f71543c;
        if (str2 != null) {
            jsonGenerator.mo61949k1(str2);
        }
    }
}
