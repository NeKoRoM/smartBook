package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;

/* JADX INFO: loaded from: classes12.dex */
public class ClassSerializer extends StdScalarSerializer<Class<?>> {
    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo63179f(Class cls, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        jsonGenerator.mo61914K1(cls.getName());
    }
}
