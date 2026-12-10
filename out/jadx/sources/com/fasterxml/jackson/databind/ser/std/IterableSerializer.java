package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.ContainerSerializer;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
@JacksonStdImpl
public class IterableSerializer extends AsArraySerializerBase<Iterable<?>> {
    public IterableSerializer(JavaType javaType, boolean z2, TypeSerializer typeSerializer) {
        super(Iterable.class, javaType, z2, typeSerializer, (JsonSerializer) null);
    }

    public IterableSerializer(IterableSerializer iterableSerializer, BeanProperty beanProperty, TypeSerializer typeSerializer, JsonSerializer jsonSerializer, Boolean bool) {
        super(iterableSerializer, beanProperty, typeSerializer, jsonSerializer, bool);
    }

    @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public boolean mo65039y(Iterable iterable) {
        if (iterable == null) {
            return false;
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return false;
        }
        it.next();
        return !it.hasNext();
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public boolean mo63177d(SerializerProvider serializerProvider, Iterable iterable) {
        return !iterable.iterator().hasNext();
    }

    @Override // com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase, com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public final void mo63179f(Iterable iterable, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        if (((this.f71301h == null && serializerProvider.m63399q0(SerializationFeature.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) || this.f71301h == Boolean.TRUE) && mo65039y(iterable)) {
            mo65084C(iterable, jsonGenerator, serializerProvider);
            return;
        }
        jsonGenerator.mo61971x1(iterable);
        mo65084C(iterable, jsonGenerator, serializerProvider);
        jsonGenerator.mo61962s0();
    }

    @Override // com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public void mo65084C(Iterable iterable, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        JsonSerializer jsonSerializer;
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            TypeSerializer typeSerializer = this.f71302i;
            Class<?> cls = null;
            JsonSerializer jsonSerializerM63381X = null;
            do {
                Object next = it.next();
                if (next == null) {
                    serializerProvider.m63364G(jsonGenerator);
                } else {
                    JsonSerializer jsonSerializer2 = this.f71303j;
                    if (jsonSerializer2 == null) {
                        Class<?> cls2 = next.getClass();
                        if (cls2 != cls) {
                            jsonSerializerM63381X = serializerProvider.m63381X(cls2, this.f71299f);
                            cls = cls2;
                        }
                        jsonSerializer = jsonSerializerM63381X;
                    } else {
                        jsonSerializer = jsonSerializerM63381X;
                        jsonSerializerM63381X = jsonSerializer2;
                    }
                    if (typeSerializer == null) {
                        jsonSerializerM63381X.mo63179f(next, jsonGenerator, serializerProvider);
                    } else {
                        jsonSerializerM63381X.mo63180g(next, jsonGenerator, serializerProvider, typeSerializer);
                    }
                    jsonSerializerM63381X = jsonSerializer;
                }
            } while (it.hasNext());
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public IterableSerializer mo65085D(BeanProperty beanProperty, TypeSerializer typeSerializer, JsonSerializer jsonSerializer, Boolean bool) {
        return new IterableSerializer(this, beanProperty, typeSerializer, jsonSerializer, bool);
    }

    @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
    /* JADX INFO: renamed from: x */
    public ContainerSerializer mo65038x(TypeSerializer typeSerializer) {
        return new IterableSerializer(this, this.f71299f, typeSerializer, this.f71303j, this.f71301h);
    }
}
