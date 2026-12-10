package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.type.WritableTypeId;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.ContainerSerializer;
import com.fasterxml.jackson.databind.ser.ContextualSerializer;
import com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes12.dex */
public abstract class AsArraySerializerBase<T> extends ContainerSerializer<T> implements ContextualSerializer {

    /* JADX INFO: renamed from: d */
    protected final JavaType f71298d;

    /* JADX INFO: renamed from: f */
    protected final BeanProperty f71299f;

    /* JADX INFO: renamed from: g */
    protected final boolean f71300g;

    /* JADX INFO: renamed from: h */
    protected final Boolean f71301h;

    /* JADX INFO: renamed from: i */
    protected final TypeSerializer f71302i;

    /* JADX INFO: renamed from: j */
    protected final JsonSerializer f71303j;

    /* JADX INFO: renamed from: k */
    protected PropertySerializerMap f71304k;

    protected AsArraySerializerBase(AsArraySerializerBase asArraySerializerBase, BeanProperty beanProperty, TypeSerializer typeSerializer, JsonSerializer jsonSerializer, Boolean bool) {
        super(asArraySerializerBase);
        this.f71298d = asArraySerializerBase.f71298d;
        this.f71300g = asArraySerializerBase.f71300g;
        this.f71302i = typeSerializer;
        this.f71299f = beanProperty;
        this.f71303j = jsonSerializer;
        this.f71304k = PropertySerializerMap.m65116c();
        this.f71301h = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected AsArraySerializerBase(Class cls, JavaType javaType, boolean z2, TypeSerializer typeSerializer, BeanProperty beanProperty, JsonSerializer jsonSerializer, Boolean bool) {
        super(cls, false);
        boolean z3 = false;
        this.f71298d = javaType;
        if (z2 || (javaType != null && javaType.m63104I())) {
            z3 = true;
        }
        this.f71300g = z3;
        this.f71302i = typeSerializer;
        this.f71299f = beanProperty;
        this.f71303j = jsonSerializer;
        this.f71304k = PropertySerializerMap.m65116c();
        this.f71301h = bool;
    }

    protected AsArraySerializerBase(Class cls, JavaType javaType, boolean z2, TypeSerializer typeSerializer, JsonSerializer jsonSerializer) {
        this(cls, javaType, z2, typeSerializer, null, jsonSerializer, null);
    }

    /* JADX INFO: renamed from: A */
    protected final JsonSerializer m65156A(PropertySerializerMap propertySerializerMap, JavaType javaType, SerializerProvider serializerProvider) {
        PropertySerializerMap.SerializerAndMapResult serializerAndMapResultM65122g = propertySerializerMap.m65122g(javaType, serializerProvider, this.f71299f);
        PropertySerializerMap propertySerializerMap2 = serializerAndMapResultM65122g.f71263b;
        if (propertySerializerMap != propertySerializerMap2) {
            this.f71304k = propertySerializerMap2;
        }
        return serializerAndMapResultM65122g.f71262a;
    }

    /* JADX INFO: renamed from: B */
    protected final JsonSerializer m65157B(PropertySerializerMap propertySerializerMap, Class cls, SerializerProvider serializerProvider) {
        PropertySerializerMap.SerializerAndMapResult serializerAndMapResultM65123h = propertySerializerMap.m65123h(cls, serializerProvider, this.f71299f);
        PropertySerializerMap propertySerializerMap2 = serializerAndMapResultM65123h.f71263b;
        if (propertySerializerMap != propertySerializerMap2) {
            this.f71304k = propertySerializerMap2;
        }
        return serializerAndMapResultM65123h.f71262a;
    }

    /* JADX INFO: renamed from: C */
    protected abstract void mo65084C(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider);

    /* JADX INFO: renamed from: D */
    public abstract AsArraySerializerBase mo65085D(BeanProperty beanProperty, TypeSerializer typeSerializer, JsonSerializer jsonSerializer, Boolean bool);

    /* JADX WARN: Code duplicated, block: B:12:0x0020  */
    @Override // com.fasterxml.jackson.databind.ser.ContextualSerializer
    /* JADX INFO: renamed from: b */
    public JsonSerializer mo64376b(SerializerProvider serializerProvider, BeanProperty beanProperty) {
        JsonSerializer jsonSerializerMo63410x0;
        JavaType javaType;
        Object objMo62897g;
        TypeSerializer typeSerializerMo64804a = this.f71302i;
        if (typeSerializerMo64804a != null) {
            typeSerializerMo64804a = typeSerializerMo64804a.mo64804a(beanProperty);
        }
        if (beanProperty != null) {
            AnnotationIntrospector annotationIntrospectorM63383Z = serializerProvider.m63383Z();
            AnnotatedMember annotatedMemberMo62967a = beanProperty.mo62967a();
            if (annotatedMemberMo62967a == null || (objMo62897g = annotationIntrospectorM63383Z.mo62897g(annotatedMemberMo62967a)) == null) {
                jsonSerializerMo63410x0 = null;
            } else {
                jsonSerializerMo63410x0 = serializerProvider.mo63410x0(annotatedMemberMo62967a, objMo62897g);
            }
        } else {
            jsonSerializerMo63410x0 = null;
        }
        JsonFormat.Value valueM65314r = m65314r(serializerProvider, beanProperty, mo63176c());
        Boolean boolM61769e = valueM65314r != null ? valueM65314r.m61769e(JsonFormat.Feature.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED) : null;
        if (jsonSerializerMo63410x0 == null) {
            jsonSerializerMo63410x0 = this.f71303j;
        }
        JsonSerializer jsonSerializerM65311o = m65311o(serializerProvider, beanProperty, jsonSerializerMo63410x0);
        if (jsonSerializerM65311o == null && (javaType = this.f71298d) != null && this.f71300g && !javaType.m63106K()) {
            jsonSerializerM65311o = serializerProvider.m63366I(this.f71298d, beanProperty);
        }
        return (jsonSerializerM65311o == this.f71303j && beanProperty == this.f71299f && this.f71302i == typeSerializerMo64804a && Objects.equals(this.f71301h, boolM61769e)) ? this : mo65085D(beanProperty, typeSerializerMo64804a, jsonSerializerM65311o, boolM61769e);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: f */
    public void mo63179f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        if (serializerProvider.m63399q0(SerializationFeature.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED) && mo65039y(obj)) {
            mo65084C(obj, jsonGenerator, serializerProvider);
            return;
        }
        jsonGenerator.mo61971x1(obj);
        mo65084C(obj, jsonGenerator, serializerProvider);
        jsonGenerator.mo61962s0();
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: g */
    public void mo63180g(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) {
        WritableTypeId writableTypeIdMo64810g = typeSerializer.mo64810g(jsonGenerator, typeSerializer.m64807d(obj, JsonToken.START_ARRAY));
        jsonGenerator.mo61966v(obj);
        mo65084C(obj, jsonGenerator, serializerProvider);
        typeSerializer.mo64811h(jsonGenerator, writableTypeIdMo64810g);
    }
}
