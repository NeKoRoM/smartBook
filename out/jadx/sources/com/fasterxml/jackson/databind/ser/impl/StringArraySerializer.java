package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.ContainerSerializer;
import com.fasterxml.jackson.databind.ser.ContextualSerializer;
import com.fasterxml.jackson.databind.ser.std.ArraySerializerBase;
import com.fasterxml.jackson.databind.type.TypeFactory;
import java.util.Objects;

/* JADX INFO: loaded from: classes11.dex */
@JacksonStdImpl
public class StringArraySerializer extends ArraySerializerBase<String[]> implements ContextualSerializer {

    /* JADX INFO: renamed from: h */
    private static final JavaType f71283h = TypeFactory.m65409L().m65432Q(String.class);

    /* JADX INFO: renamed from: i */
    public static final StringArraySerializer f71284i = new StringArraySerializer();

    /* JADX INFO: renamed from: g */
    protected final JsonSerializer f71285g;

    protected StringArraySerializer() {
        super(String[].class);
        this.f71285g = null;
    }

    public StringArraySerializer(StringArraySerializer stringArraySerializer, BeanProperty beanProperty, JsonSerializer jsonSerializer, Boolean bool) {
        super(stringArraySerializer, beanProperty, bool);
        this.f71285g = jsonSerializer;
    }

    /* JADX INFO: renamed from: H */
    private void m65139H(String[] strArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, JsonSerializer jsonSerializer) {
        for (String str : strArr) {
            if (str == null) {
                serializerProvider.m63364G(jsonGenerator);
            } else {
                jsonSerializer.mo63179f(str, jsonGenerator, serializerProvider);
            }
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.std.ArraySerializerBase
    /* JADX INFO: renamed from: B */
    public JsonSerializer mo65140B(BeanProperty beanProperty, Boolean bool) {
        return new StringArraySerializer(this, beanProperty, this.f71285g, bool);
    }

    @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public boolean mo65039y(String[] strArr) {
        return strArr.length == 1;
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public boolean mo63177d(SerializerProvider serializerProvider, String[] strArr) {
        return strArr.length == 0;
    }

    @Override // com.fasterxml.jackson.databind.ser.std.ArraySerializerBase, com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public final void mo63179f(String[] strArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        int length = strArr.length;
        if (length == 1 && ((this.f71297f == null && serializerProvider.m63399q0(SerializationFeature.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) || this.f71297f == Boolean.TRUE)) {
            mo65141C(strArr, jsonGenerator, serializerProvider);
            return;
        }
        jsonGenerator.mo61973y1(strArr, length);
        mo65141C(strArr, jsonGenerator, serializerProvider);
        jsonGenerator.mo61962s0();
    }

    @Override // com.fasterxml.jackson.databind.ser.std.ArraySerializerBase
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public void mo65141C(String[] strArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        if (strArr.length == 0) {
            return;
        }
        JsonSerializer jsonSerializer = this.f71285g;
        if (jsonSerializer != null) {
            m65139H(strArr, jsonGenerator, serializerProvider, jsonSerializer);
            return;
        }
        for (String str : strArr) {
            if (str == null) {
                jsonGenerator.mo61906D0();
            } else {
                jsonGenerator.mo61914K1(str);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    @Override // com.fasterxml.jackson.databind.ser.std.ArraySerializerBase, com.fasterxml.jackson.databind.ser.ContextualSerializer
    /* JADX INFO: renamed from: b */
    public JsonSerializer mo64376b(SerializerProvider serializerProvider, BeanProperty beanProperty) {
        JsonSerializer jsonSerializerMo63410x0;
        Object objMo62897g;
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
        Boolean boolM65313q = m65313q(serializerProvider, beanProperty, String[].class, JsonFormat.Feature.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED);
        if (jsonSerializerMo63410x0 == null) {
            jsonSerializerMo63410x0 = this.f71285g;
        }
        JsonSerializer jsonSerializerM65311o = m65311o(serializerProvider, beanProperty, jsonSerializerMo63410x0);
        if (jsonSerializerM65311o == null) {
            jsonSerializerM65311o = serializerProvider.m63367J(String.class, beanProperty);
        }
        JsonSerializer jsonSerializer = m65317u(jsonSerializerM65311o) ? null : jsonSerializerM65311o;
        return (jsonSerializer == this.f71285g && Objects.equals(boolM65313q, this.f71297f)) ? this : new StringArraySerializer(this, beanProperty, jsonSerializer, boolM65313q);
    }

    @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
    /* JADX INFO: renamed from: x */
    public ContainerSerializer mo65038x(TypeSerializer typeSerializer) {
        return this;
    }
}
