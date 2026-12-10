package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.ContainerSerializer;
import com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
@JacksonStdImpl
public final class IndexedListSerializer extends AsArraySerializerBase<List<?>> {
    public IndexedListSerializer(JavaType javaType, boolean z2, TypeSerializer typeSerializer, JsonSerializer jsonSerializer) {
        super(List.class, javaType, z2, typeSerializer, jsonSerializer);
    }

    public IndexedListSerializer(IndexedListSerializer indexedListSerializer, BeanProperty beanProperty, TypeSerializer typeSerializer, JsonSerializer jsonSerializer, Boolean bool) {
        super(indexedListSerializer, beanProperty, typeSerializer, jsonSerializer, bool);
    }

    @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public boolean mo65039y(List list) {
        return list.size() == 1;
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public boolean mo63177d(SerializerProvider serializerProvider, List list) {
        return list.isEmpty();
    }

    @Override // com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase, com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public final void mo63179f(List list, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        int size = list.size();
        if (size == 1 && ((this.f71301h == null && serializerProvider.m63399q0(SerializationFeature.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) || this.f71301h == Boolean.TRUE)) {
            mo65084C(list, jsonGenerator, serializerProvider);
            return;
        }
        jsonGenerator.mo61973y1(list, size);
        mo65084C(list, jsonGenerator, serializerProvider);
        jsonGenerator.mo61962s0();
    }

    @Override // com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public void mo65084C(List list, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        JsonSerializer jsonSerializer = this.f71303j;
        if (jsonSerializer != null) {
            m65090I(list, jsonGenerator, serializerProvider, jsonSerializer);
            return;
        }
        if (this.f71302i != null) {
            m65091J(list, jsonGenerator, serializerProvider);
            return;
        }
        int size = list.size();
        if (size == 0) {
            return;
        }
        int i3 = 0;
        try {
            PropertySerializerMap propertySerializerMap = this.f71304k;
            while (i3 < size) {
                Object obj = list.get(i3);
                if (obj == null) {
                    serializerProvider.m63364G(jsonGenerator);
                } else {
                    Class<?> cls = obj.getClass();
                    JsonSerializer jsonSerializerMo65125j = propertySerializerMap.mo65125j(cls);
                    if (jsonSerializerMo65125j == null) {
                        jsonSerializerMo65125j = this.f71298d.mo63139y() ? m65156A(propertySerializerMap, serializerProvider.m63360C(this.f71298d, cls), serializerProvider) : m65157B(propertySerializerMap, cls, serializerProvider);
                        propertySerializerMap = this.f71304k;
                    }
                    jsonSerializerMo65125j.mo63179f(obj, jsonGenerator, serializerProvider);
                }
                i3++;
            }
        } catch (Exception e3) {
            m65318v(serializerProvider, e3, list, i3);
        }
    }

    /* JADX INFO: renamed from: I */
    public void m65090I(List list, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, JsonSerializer jsonSerializer) throws IOException {
        int size = list.size();
        if (size == 0) {
            return;
        }
        TypeSerializer typeSerializer = this.f71302i;
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = list.get(i3);
            if (obj == null) {
                try {
                    serializerProvider.m63364G(jsonGenerator);
                } catch (Exception e3) {
                    m65318v(serializerProvider, e3, list, i3);
                }
            } else if (typeSerializer == null) {
                jsonSerializer.mo63179f(obj, jsonGenerator, serializerProvider);
            } else {
                jsonSerializer.mo63180g(obj, jsonGenerator, serializerProvider, typeSerializer);
            }
        }
    }

    /* JADX INFO: renamed from: J */
    public void m65091J(List list, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        int size = list.size();
        if (size == 0) {
            return;
        }
        int i3 = 0;
        try {
            TypeSerializer typeSerializer = this.f71302i;
            PropertySerializerMap propertySerializerMap = this.f71304k;
            while (i3 < size) {
                Object obj = list.get(i3);
                if (obj == null) {
                    serializerProvider.m63364G(jsonGenerator);
                } else {
                    Class<?> cls = obj.getClass();
                    JsonSerializer jsonSerializerMo65125j = propertySerializerMap.mo65125j(cls);
                    if (jsonSerializerMo65125j == null) {
                        jsonSerializerMo65125j = this.f71298d.mo63139y() ? m65156A(propertySerializerMap, serializerProvider.m63360C(this.f71298d, cls), serializerProvider) : m65157B(propertySerializerMap, cls, serializerProvider);
                        propertySerializerMap = this.f71304k;
                    }
                    jsonSerializerMo65125j.mo63180g(obj, jsonGenerator, serializerProvider, typeSerializer);
                }
                i3++;
            }
        } catch (Exception e3) {
            m65318v(serializerProvider, e3, list, i3);
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public IndexedListSerializer mo65085D(BeanProperty beanProperty, TypeSerializer typeSerializer, JsonSerializer jsonSerializer, Boolean bool) {
        return new IndexedListSerializer(this, beanProperty, typeSerializer, jsonSerializer, bool);
    }

    @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
    /* JADX INFO: renamed from: x */
    public ContainerSerializer mo65038x(TypeSerializer typeSerializer) {
        return new IndexedListSerializer(this, this.f71299f, typeSerializer, this.f71303j, this.f71301h);
    }
}
