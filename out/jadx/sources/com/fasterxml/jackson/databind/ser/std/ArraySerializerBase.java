package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.type.WritableTypeId;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.ContainerSerializer;
import com.fasterxml.jackson.databind.ser.ContextualSerializer;
import java.util.Objects;

/* JADX INFO: loaded from: classes12.dex */
public abstract class ArraySerializerBase<T> extends ContainerSerializer<T> implements ContextualSerializer {

    /* JADX INFO: renamed from: d */
    protected final BeanProperty f71296d;

    /* JADX INFO: renamed from: f */
    protected final Boolean f71297f;

    protected ArraySerializerBase(ArraySerializerBase arraySerializerBase, BeanProperty beanProperty, Boolean bool) {
        super(arraySerializerBase.f71405b, false);
        this.f71296d = beanProperty;
        this.f71297f = bool;
    }

    protected ArraySerializerBase(Class cls) {
        super(cls);
        this.f71296d = null;
        this.f71297f = null;
    }

    /* JADX INFO: renamed from: A */
    protected final boolean m65155A(SerializerProvider serializerProvider) {
        Boolean bool = this.f71297f;
        return bool == null ? serializerProvider.m63399q0(SerializationFeature.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED) : bool.booleanValue();
    }

    /* JADX INFO: renamed from: B */
    public abstract JsonSerializer mo65140B(BeanProperty beanProperty, Boolean bool);

    /* JADX INFO: renamed from: C */
    protected abstract void mo65141C(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider);

    /* JADX INFO: renamed from: b */
    public JsonSerializer mo64376b(SerializerProvider serializerProvider, BeanProperty beanProperty) {
        JsonFormat.Value valueM65314r;
        if (beanProperty != null && (valueM65314r = m65314r(serializerProvider, beanProperty, mo63176c())) != null) {
            Boolean boolM61769e = valueM65314r.m61769e(JsonFormat.Feature.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED);
            if (!Objects.equals(boolM61769e, this.f71297f)) {
                return mo65140B(beanProperty, boolM61769e);
            }
        }
        return this;
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: f */
    public void mo63179f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        if (m65155A(serializerProvider) && mo65039y(obj)) {
            mo65141C(obj, jsonGenerator, serializerProvider);
            return;
        }
        jsonGenerator.mo61971x1(obj);
        mo65141C(obj, jsonGenerator, serializerProvider);
        jsonGenerator.mo61962s0();
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: g */
    public final void mo63180g(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) {
        WritableTypeId writableTypeIdMo64810g = typeSerializer.mo64810g(jsonGenerator, typeSerializer.m64807d(obj, JsonToken.START_ARRAY));
        jsonGenerator.mo61966v(obj);
        mo65141C(obj, jsonGenerator, serializerProvider);
        typeSerializer.mo64811h(jsonGenerator, writableTypeIdMo64810g);
    }
}
