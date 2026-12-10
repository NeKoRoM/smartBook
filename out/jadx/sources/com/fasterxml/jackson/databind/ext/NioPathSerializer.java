package com.fasterxml.jackson.databind.ext;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.type.WritableTypeId;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.std.StdScalarSerializer;
import java.nio.file.Path;
import p431r.AbstractC26037a;
import p431r.AbstractC26038b;

/* JADX INFO: loaded from: classes.dex */
public class NioPathSerializer extends StdScalarSerializer<Path> {
    public NioPathSerializer() {
        super(AbstractC26037a.m165421a());
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: f */
    public /* bridge */ /* synthetic */ void mo63179f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        m64393x(AbstractC26038b.m165422a(obj), jsonGenerator, serializerProvider);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdScalarSerializer, com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: g */
    public /* bridge */ /* synthetic */ void mo63180g(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) {
        m64394y(AbstractC26038b.m165422a(obj), jsonGenerator, serializerProvider, typeSerializer);
    }

    /* JADX INFO: renamed from: x */
    public void m64393x(Path path, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        jsonGenerator.mo61914K1(path.toUri().toString());
    }

    /* JADX INFO: renamed from: y */
    public void m64394y(Path path, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) {
        WritableTypeId writableTypeIdMo64810g = typeSerializer.mo64810g(jsonGenerator, typeSerializer.m64809f(path, AbstractC26037a.m165421a(), JsonToken.VALUE_STRING));
        m64393x(path, jsonGenerator, serializerProvider);
        typeSerializer.mo64811h(jsonGenerator, writableTypeIdMo64810g);
    }
}
