package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.type.WritableTypeId;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.BeanPropertyWriter;
import com.fasterxml.jackson.databind.ser.std.BeanSerializerBase;
import com.fasterxml.jackson.databind.util.NameTransformer;
import java.io.IOException;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class BeanAsArraySerializer extends BeanSerializerBase {

    /* JADX INFO: renamed from: o */
    protected final BeanSerializerBase f71228o;

    public BeanAsArraySerializer(BeanSerializerBase beanSerializerBase) {
        super(beanSerializerBase, (ObjectIdWriter) null);
        this.f71228o = beanSerializerBase;
    }

    protected BeanAsArraySerializer(BeanSerializerBase beanSerializerBase, ObjectIdWriter objectIdWriter, Object obj) {
        super(beanSerializerBase, objectIdWriter, obj);
        this.f71228o = beanSerializerBase;
    }

    protected BeanAsArraySerializer(BeanSerializerBase beanSerializerBase, Set set, Set set2) {
        super(beanSerializerBase, set, set2);
        this.f71228o = beanSerializerBase;
    }

    /* JADX INFO: renamed from: K */
    private boolean m65077K(SerializerProvider serializerProvider) {
        return ((this.f71309g == null || serializerProvider.m63382Y() == null) ? this.f71308f : this.f71309g).length == 1;
    }

    @Override // com.fasterxml.jackson.databind.ser.std.BeanSerializerBase
    /* JADX INFO: renamed from: B */
    protected BeanSerializerBase mo64986B() {
        return this;
    }

    @Override // com.fasterxml.jackson.databind.ser.std.BeanSerializerBase
    /* JADX INFO: renamed from: H */
    public BeanSerializerBase mo64988H(Object obj) {
        return new BeanAsArraySerializer(this, this.f71313k, obj);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.BeanSerializerBase
    /* JADX INFO: renamed from: I */
    public BeanSerializerBase mo64989I(ObjectIdWriter objectIdWriter) {
        return this.f71228o.mo64989I(objectIdWriter);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.BeanSerializerBase
    /* JADX INFO: renamed from: J */
    protected BeanSerializerBase mo64990J(BeanPropertyWriter[] beanPropertyWriterArr, BeanPropertyWriter[] beanPropertyWriterArr2) {
        return this;
    }

    /* JADX INFO: renamed from: L */
    protected final void m65078L(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        BeanPropertyWriter[] beanPropertyWriterArr = (this.f71309g == null || serializerProvider.m63382Y() == null) ? this.f71308f : this.f71309g;
        int i3 = 0;
        try {
            int length = beanPropertyWriterArr.length;
            while (i3 < length) {
                BeanPropertyWriter beanPropertyWriter = beanPropertyWriterArr[i3];
                if (beanPropertyWriter == null) {
                    jsonGenerator.mo61906D0();
                } else {
                    beanPropertyWriter.mo64983y(obj, jsonGenerator, serializerProvider);
                }
                i3++;
            }
        } catch (Exception e3) {
            m65319w(serializerProvider, e3, obj, beanPropertyWriterArr[i3].getName());
        } catch (StackOverflowError e4) {
            JsonMappingException jsonMappingExceptionM63142j = JsonMappingException.m63142j(jsonGenerator, "Infinite recursion (StackOverflowError)", e4);
            jsonMappingExceptionM63142j.mo62990e(obj, beanPropertyWriterArr[i3].getName());
            throw jsonMappingExceptionM63142j;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fasterxml.jackson.databind.ser.std.BeanSerializerBase
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public BeanAsArraySerializer mo64987G(Set set, Set set2) {
        return new BeanAsArraySerializer(this, set, set2);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: e */
    public boolean mo63178e() {
        return false;
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: f */
    public final void mo63179f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        if (serializerProvider.m63399q0(SerializationFeature.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED) && m65077K(serializerProvider)) {
            m65078L(obj, jsonGenerator, serializerProvider);
            return;
        }
        jsonGenerator.mo61971x1(obj);
        m65078L(obj, jsonGenerator, serializerProvider);
        jsonGenerator.mo61962s0();
    }

    @Override // com.fasterxml.jackson.databind.ser.std.BeanSerializerBase, com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: g */
    public void mo63180g(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
        if (this.f71313k != null) {
            m65172y(obj, jsonGenerator, serializerProvider, typeSerializer);
            return;
        }
        WritableTypeId writableTypeIdM65167A = m65167A(typeSerializer, obj, JsonToken.START_ARRAY);
        typeSerializer.mo64810g(jsonGenerator, writableTypeIdM65167A);
        jsonGenerator.mo61966v(obj);
        m65078L(obj, jsonGenerator, serializerProvider);
        typeSerializer.mo64811h(jsonGenerator, writableTypeIdM65167A);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: i */
    public JsonSerializer mo63181i(NameTransformer nameTransformer) {
        return this.f71228o.mo63181i(nameTransformer);
    }

    public String toString() {
        return "BeanAsArraySerializer for " + mo63176c().getName();
    }
}
