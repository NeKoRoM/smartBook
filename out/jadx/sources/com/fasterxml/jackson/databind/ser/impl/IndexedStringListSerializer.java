package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.type.WritableTypeId;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.std.StaticListSerializerBase;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@JacksonStdImpl
public final class IndexedStringListSerializer extends StaticListSerializerBase<List<String>> {

    /* JADX INFO: renamed from: f */
    public static final IndexedStringListSerializer f71234f = new IndexedStringListSerializer();

    protected IndexedStringListSerializer() {
        super(List.class);
    }

    public IndexedStringListSerializer(IndexedStringListSerializer indexedStringListSerializer, Boolean bool) {
        super(indexedStringListSerializer, bool);
    }

    /* JADX INFO: renamed from: B */
    private final void m65093B(List list, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, int i3) throws IOException {
        for (int i4 = 0; i4 < i3; i4++) {
            try {
                String str = (String) list.get(i4);
                if (str == null) {
                    serializerProvider.m63364G(jsonGenerator);
                } else {
                    jsonGenerator.mo61914K1(str);
                }
            } catch (Exception e3) {
                m65318v(serializerProvider, e3, list, i4);
                return;
            }
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void mo63179f(List list, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        int size = list.size();
        if (size == 1 && ((this.f71388d == null && serializerProvider.m63399q0(SerializationFeature.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) || this.f71388d == Boolean.TRUE)) {
            m65093B(list, jsonGenerator, serializerProvider, 1);
            return;
        }
        jsonGenerator.mo61973y1(list, size);
        m65093B(list, jsonGenerator, serializerProvider, size);
        jsonGenerator.mo61962s0();
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StaticListSerializerBase
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public void mo63180g(List list, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
        WritableTypeId writableTypeIdMo64810g = typeSerializer.mo64810g(jsonGenerator, typeSerializer.m64807d(list, JsonToken.START_ARRAY));
        jsonGenerator.mo61966v(list);
        m65093B(list, jsonGenerator, serializerProvider, list.size());
        typeSerializer.mo64811h(jsonGenerator, writableTypeIdMo64810g);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StaticListSerializerBase
    /* JADX INFO: renamed from: x */
    public JsonSerializer mo65096x(BeanProperty beanProperty, Boolean bool) {
        return new IndexedStringListSerializer(this, bool);
    }
}
