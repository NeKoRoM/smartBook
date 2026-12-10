package com.fasterxml.jackson.databind.ext;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.type.WritableTypeId;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.std.StdScalarSerializer;
import java.io.InputStream;
import java.sql.Blob;
import java.sql.SQLException;

/* JADX INFO: loaded from: classes5.dex */
@JacksonStdImpl
public class SqlBlobSerializer extends StdScalarSerializer<Blob> {
    @Override // com.fasterxml.jackson.databind.ser.std.StdScalarSerializer, com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void mo63180g(Blob blob, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws JsonMappingException {
        WritableTypeId writableTypeIdMo64810g = typeSerializer.mo64810g(jsonGenerator, typeSerializer.m64807d(blob, JsonToken.VALUE_EMBEDDED_OBJECT));
        m64402x(blob, jsonGenerator, serializerProvider);
        typeSerializer.mo64811h(jsonGenerator, writableTypeIdMo64810g);
    }

    /* JADX INFO: renamed from: x */
    protected void m64402x(Blob blob, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws JsonMappingException {
        InputStream binaryStream;
        try {
            binaryStream = blob.getBinaryStream();
        } catch (SQLException e3) {
            serializerProvider.m63408w0(e3, "Failed to access `java.sql.Blob` value to write as binary value", new Object[0]);
            binaryStream = null;
        }
        jsonGenerator.mo61933b0(serializerProvider.mo62982m().m63509i(), binaryStream, -1);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public boolean mo63177d(SerializerProvider serializerProvider, Blob blob) {
        return blob == null;
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public void mo63179f(Blob blob, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws JsonMappingException {
        m64402x(blob, jsonGenerator, serializerProvider);
    }
}
