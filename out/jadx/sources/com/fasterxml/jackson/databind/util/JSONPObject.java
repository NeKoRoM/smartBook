package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonpCharacterEscapes;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonSerializable;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;

/* JADX INFO: loaded from: classes8.dex */
public class JSONPObject implements JsonSerializable {

    /* JADX INFO: renamed from: b */
    protected final String f71539b;

    /* JADX INFO: renamed from: c */
    protected final Object f71540c;

    /* JADX INFO: renamed from: d */
    protected final JavaType f71541d;

    @Override // com.fasterxml.jackson.databind.JsonSerializable
    /* JADX INFO: renamed from: a */
    public void mo63173a(JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) {
        mo63174e(jsonGenerator, serializerProvider);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializable
    /* JADX INFO: renamed from: e */
    public void mo63174e(JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        jsonGenerator.mo61949k1(this.f71539b);
        jsonGenerator.mo61943i1('(');
        if (this.f71540c == null) {
            serializerProvider.m63364G(jsonGenerator);
        } else {
            boolean z2 = jsonGenerator.mo61950l() == null;
            if (z2) {
                jsonGenerator.mo61965u(JsonpCharacterEscapes.m62073d());
            }
            try {
                JavaType javaType = this.f71541d;
                if (javaType != null) {
                    serializerProvider.m63376S(javaType, true, null).mo63179f(this.f71540c, jsonGenerator, serializerProvider);
                } else {
                    serializerProvider.m63377T(this.f71540c.getClass(), true, null).mo63179f(this.f71540c, jsonGenerator, serializerProvider);
                }
                if (z2) {
                    jsonGenerator.mo61965u(null);
                }
            } catch (Throwable th) {
                if (z2) {
                    jsonGenerator.mo61965u(null);
                }
                throw th;
            }
        }
        jsonGenerator.mo61943i1(')');
    }
}
