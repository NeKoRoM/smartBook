package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
public interface BeanPropertyFilter {
    /* JADX INFO: renamed from: a */
    void mo64962a(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, BeanPropertyWriter beanPropertyWriter);
}
