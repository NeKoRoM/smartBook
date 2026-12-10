package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;

/* JADX INFO: loaded from: classes11.dex */
public interface PropertyFilter {
    /* JADX INFO: renamed from: b */
    void mo65059b(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, PropertyWriter propertyWriter);
}
