package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
public class FileSerializer extends StdScalarSerializer<File> {
    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo63179f(File file, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        jsonGenerator.mo61914K1(file.getAbsolutePath());
    }
}
