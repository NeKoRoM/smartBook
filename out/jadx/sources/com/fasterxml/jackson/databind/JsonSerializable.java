package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;

/* JADX INFO: loaded from: classes2.dex */
public interface JsonSerializable {

    /* JADX INFO: loaded from: classes6.dex */
    public static abstract class Base implements JsonSerializable {
        /* JADX INFO: renamed from: f */
        public boolean mo63175f(SerializerProvider serializerProvider) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    void mo63173a(JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer);

    /* JADX INFO: renamed from: e */
    void mo63174e(JsonGenerator jsonGenerator, SerializerProvider serializerProvider);
}
