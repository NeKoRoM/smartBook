package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.ContainerSerializer;
import com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes11.dex */
public class CollectionSerializer extends AsArraySerializerBase<Collection<?>> {
    public CollectionSerializer(JavaType javaType, boolean z2, TypeSerializer typeSerializer, JsonSerializer jsonSerializer) {
        super(Collection.class, javaType, z2, typeSerializer, jsonSerializer);
    }

    public CollectionSerializer(CollectionSerializer collectionSerializer, BeanProperty beanProperty, TypeSerializer typeSerializer, JsonSerializer jsonSerializer, Boolean bool) {
        super(collectionSerializer, beanProperty, typeSerializer, jsonSerializer, bool);
    }

    @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public boolean mo65039y(Collection collection) {
        return collection.size() == 1;
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public boolean mo63177d(SerializerProvider serializerProvider, Collection collection) {
        return collection.isEmpty();
    }

    @Override // com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase, com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public final void mo63179f(Collection collection, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        int size = collection.size();
        if (size == 1 && ((this.f71301h == null && serializerProvider.m63399q0(SerializationFeature.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) || this.f71301h == Boolean.TRUE)) {
            mo65084C(collection, jsonGenerator, serializerProvider);
            return;
        }
        jsonGenerator.mo61973y1(collection, size);
        mo65084C(collection, jsonGenerator, serializerProvider);
        jsonGenerator.mo61962s0();
    }

    @Override // com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public void mo65084C(Collection collection, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        jsonGenerator.mo61966v(collection);
        JsonSerializer jsonSerializer = this.f71303j;
        if (jsonSerializer != null) {
            m65187I(collection, jsonGenerator, serializerProvider, jsonSerializer);
            return;
        }
        Iterator it = collection.iterator();
        if (it.hasNext()) {
            PropertySerializerMap propertySerializerMap = this.f71304k;
            TypeSerializer typeSerializer = this.f71302i;
            int i3 = 0;
            do {
                try {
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
                    i3++;
                } catch (Exception e3) {
                    m65318v(serializerProvider, e3, collection, i3);
                    return;
                }
            } while (it.hasNext());
        }
    }

    /* JADX INFO: renamed from: I */
    public void m65187I(Collection collection, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, JsonSerializer jsonSerializer) throws IOException {
        Iterator it = collection.iterator();
        if (it.hasNext()) {
            TypeSerializer typeSerializer = this.f71302i;
            int i3 = 0;
            do {
                Object next = it.next();
                if (next == null) {
                    try {
                        serializerProvider.m63364G(jsonGenerator);
                    } catch (Exception e3) {
                        m65318v(serializerProvider, e3, collection, i3);
                    }
                } else if (typeSerializer == null) {
                    jsonSerializer.mo63179f(next, jsonGenerator, serializerProvider);
                } else {
                    jsonSerializer.mo63180g(next, jsonGenerator, serializerProvider, typeSerializer);
                }
                i3++;
            } while (it.hasNext());
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public CollectionSerializer mo65085D(BeanProperty beanProperty, TypeSerializer typeSerializer, JsonSerializer jsonSerializer, Boolean bool) {
        return new CollectionSerializer(this, beanProperty, typeSerializer, jsonSerializer, bool);
    }

    @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
    /* JADX INFO: renamed from: x */
    public ContainerSerializer mo65038x(TypeSerializer typeSerializer) {
        return new CollectionSerializer(this, this.f71299f, typeSerializer, this.f71303j, this.f71301h);
    }
}
