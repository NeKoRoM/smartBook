package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.type.WritableTypeId;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;

/* JADX INFO: loaded from: classes13.dex */
@JacksonStdImpl
public class ByteArraySerializer extends StdSerializer<byte[]> {
    public ByteArraySerializer() {
        super(byte[].class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public boolean mo63177d(SerializerProvider serializerProvider, byte[] bArr) {
        return bArr.length == 0;
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void mo63179f(byte[] bArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        jsonGenerator.mo61942i0(serializerProvider.mo62982m().m63509i(), bArr, 0, bArr.length);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public void mo63180g(byte[] bArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) {
        WritableTypeId writableTypeIdMo64810g = typeSerializer.mo64810g(jsonGenerator, typeSerializer.m64807d(bArr, JsonToken.VALUE_EMBEDDED_OBJECT));
        jsonGenerator.mo61942i0(serializerProvider.mo62982m().m63509i(), bArr, 0, bArr.length);
        typeSerializer.mo64811h(jsonGenerator, writableTypeIdMo64810g);
    }
}
