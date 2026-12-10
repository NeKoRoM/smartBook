package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;

/* JADX INFO: loaded from: classes3.dex */
public class FailingSerializer extends StdSerializer<Object> {

    /* JADX INFO: renamed from: d */
    protected final String f71229d;

    public FailingSerializer(String str) {
        super(Object.class);
        this.f71229d = str;
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: f */
    public void mo63179f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws JsonMappingException {
        serializerProvider.m63406v0(this.f71229d, new Object[0]);
    }
}
