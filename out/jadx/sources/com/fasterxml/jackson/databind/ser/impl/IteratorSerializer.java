package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.ContainerSerializer;
import com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase;
import java.util.Iterator;

/* JADX INFO: loaded from: classes13.dex */
@JacksonStdImpl
public class IteratorSerializer extends AsArraySerializerBase<Iterator<?>> {
    public IteratorSerializer(JavaType javaType, boolean z2, TypeSerializer typeSerializer) {
        super(Iterator.class, javaType, z2, typeSerializer, (JsonSerializer) null);
    }

    public IteratorSerializer(IteratorSerializer iteratorSerializer, BeanProperty beanProperty, TypeSerializer typeSerializer, JsonSerializer jsonSerializer, Boolean bool) {
        super(iteratorSerializer, beanProperty, typeSerializer, jsonSerializer, bool);
    }

    /* JADX INFO: renamed from: E */
    protected void m65098E(Iterator it, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        TypeSerializer typeSerializer = this.f71302i;
        PropertySerializerMap propertySerializerMap = this.f71304k;
        do {
            Object next = it.next();
            if (next == null) {
                serializerProvider.m63364G(jsonGenerator);
            } else {
                Class<?> cls = next.getClass();
                JsonSerializer jsonSerializerMo65125j = propertySerializerMap.mo65125j(cls);
                if (jsonSerializerMo65125j == null) {
                    jsonSerializerMo65125j = this.f71298d.mo63139y() ? m65156A(propertySerializerMap, serializerProvider.m63360C(this.f71298d, cls), serializerProvider) : m65157B(propertySerializerMap, cls, serializerProvider);
                    propertySerializerMap = this.f71304k;
                }
                if (typeSerializer == null) {
                    jsonSerializerMo65125j.mo63179f(next, jsonGenerator, serializerProvider);
                } else {
                    jsonSerializerMo65125j.mo63180g(next, jsonGenerator, serializerProvider, typeSerializer);
                }
            }
        } while (it.hasNext());
    }

    @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public boolean mo65039y(Iterator it) {
        return false;
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public boolean mo63177d(SerializerProvider serializerProvider, Iterator it) {
        return !it.hasNext();
    }

    @Override // com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase, com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public final void mo63179f(Iterator it, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        jsonGenerator.mo61971x1(it);
        mo65084C(it, jsonGenerator, serializerProvider);
        jsonGenerator.mo61962s0();
    }

    @Override // com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public void mo65084C(Iterator it, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        if (it.hasNext()) {
            JsonSerializer jsonSerializer = this.f71303j;
            if (jsonSerializer == null) {
                m65098E(it, jsonGenerator, serializerProvider);
                return;
            }
            TypeSerializer typeSerializer = this.f71302i;
            do {
                Object next = it.next();
                if (next == null) {
                    serializerProvider.m63364G(jsonGenerator);
                } else if (typeSerializer == null) {
                    jsonSerializer.mo63179f(next, jsonGenerator, serializerProvider);
                } else {
                    jsonSerializer.mo63180g(next, jsonGenerator, serializerProvider, typeSerializer);
                }
            } while (it.hasNext());
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public IteratorSerializer mo65085D(BeanProperty beanProperty, TypeSerializer typeSerializer, JsonSerializer jsonSerializer, Boolean bool) {
        return new IteratorSerializer(this, beanProperty, typeSerializer, jsonSerializer, bool);
    }

    @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
    /* JADX INFO: renamed from: x */
    public ContainerSerializer mo65038x(TypeSerializer typeSerializer) {
        return new IteratorSerializer(this, this.f71299f, typeSerializer, this.f71303j, this.f71301h);
    }
}
