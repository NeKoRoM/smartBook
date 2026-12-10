package com.fasterxml.jackson.databind.ser.std;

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
import com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes11.dex */
@JacksonStdImpl
public class ObjectArraySerializer extends ArraySerializerBase<Object[]> implements ContextualSerializer {

    /* JADX INFO: renamed from: g */
    protected final boolean f71372g;

    /* JADX INFO: renamed from: h */
    protected final JavaType f71373h;

    /* JADX INFO: renamed from: i */
    protected final TypeSerializer f71374i;

    /* JADX INFO: renamed from: j */
    protected JsonSerializer f71375j;

    /* JADX INFO: renamed from: k */
    protected PropertySerializerMap f71376k;

    public ObjectArraySerializer(JavaType javaType, boolean z2, TypeSerializer typeSerializer, JsonSerializer jsonSerializer) {
        super(Object[].class);
        this.f71373h = javaType;
        this.f71372g = z2;
        this.f71374i = typeSerializer;
        this.f71376k = PropertySerializerMap.m65116c();
        this.f71375j = jsonSerializer;
    }

    public ObjectArraySerializer(ObjectArraySerializer objectArraySerializer, BeanProperty beanProperty, TypeSerializer typeSerializer, JsonSerializer jsonSerializer, Boolean bool) {
        super(objectArraySerializer, beanProperty, bool);
        this.f71373h = objectArraySerializer.f71373h;
        this.f71374i = typeSerializer;
        this.f71372g = objectArraySerializer.f71372g;
        this.f71376k = PropertySerializerMap.m65116c();
        this.f71375j = jsonSerializer;
    }

    @Override // com.fasterxml.jackson.databind.ser.std.ArraySerializerBase
    /* JADX INFO: renamed from: B */
    public JsonSerializer mo65140B(BeanProperty beanProperty, Boolean bool) {
        return new ObjectArraySerializer(this, beanProperty, this.f71374i, this.f71375j, bool);
    }

    /* JADX INFO: renamed from: D */
    protected final JsonSerializer m65248D(PropertySerializerMap propertySerializerMap, JavaType javaType, SerializerProvider serializerProvider) {
        PropertySerializerMap.SerializerAndMapResult serializerAndMapResultM65122g = propertySerializerMap.m65122g(javaType, serializerProvider, this.f71296d);
        PropertySerializerMap propertySerializerMap2 = serializerAndMapResultM65122g.f71263b;
        if (propertySerializerMap != propertySerializerMap2) {
            this.f71376k = propertySerializerMap2;
        }
        return serializerAndMapResultM65122g.f71262a;
    }

    /* JADX INFO: renamed from: E */
    protected final JsonSerializer m65249E(PropertySerializerMap propertySerializerMap, Class cls, SerializerProvider serializerProvider) {
        PropertySerializerMap.SerializerAndMapResult serializerAndMapResultM65123h = propertySerializerMap.m65123h(cls, serializerProvider, this.f71296d);
        PropertySerializerMap propertySerializerMap2 = serializerAndMapResultM65123h.f71263b;
        if (propertySerializerMap != propertySerializerMap2) {
            this.f71376k = propertySerializerMap2;
        }
        return serializerAndMapResultM65123h.f71262a;
    }

    @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public boolean mo65039y(Object[] objArr) {
        return objArr.length == 1;
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public boolean mo63177d(SerializerProvider serializerProvider, Object[] objArr) {
        return objArr.length == 0;
    }

    @Override // com.fasterxml.jackson.databind.ser.std.ArraySerializerBase, com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public final void mo63179f(Object[] objArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        int length = objArr.length;
        if (length == 1 && ((this.f71297f == null && serializerProvider.m63399q0(SerializationFeature.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) || this.f71297f == Boolean.TRUE)) {
            mo65141C(objArr, jsonGenerator, serializerProvider);
            return;
        }
        jsonGenerator.mo61973y1(objArr, length);
        mo65141C(objArr, jsonGenerator, serializerProvider);
        jsonGenerator.mo61962s0();
    }

    @Override // com.fasterxml.jackson.databind.ser.std.ArraySerializerBase
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public void mo65141C(Object[] objArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        int length = objArr.length;
        if (length == 0) {
            return;
        }
        JsonSerializer jsonSerializer = this.f71375j;
        if (jsonSerializer != null) {
            m65254J(objArr, jsonGenerator, serializerProvider, jsonSerializer);
            return;
        }
        if (this.f71374i != null) {
            m65255K(objArr, jsonGenerator, serializerProvider);
            return;
        }
        int i3 = 0;
        Object obj = null;
        try {
            PropertySerializerMap propertySerializerMap = this.f71376k;
            while (i3 < length) {
                obj = objArr[i3];
                if (obj == null) {
                    serializerProvider.m63364G(jsonGenerator);
                } else {
                    Class<?> cls = obj.getClass();
                    JsonSerializer jsonSerializerMo65125j = propertySerializerMap.mo65125j(cls);
                    if (jsonSerializerMo65125j == null) {
                        jsonSerializerMo65125j = this.f71373h.mo63139y() ? m65248D(propertySerializerMap, serializerProvider.m63360C(this.f71373h, cls), serializerProvider) : m65249E(propertySerializerMap, cls, serializerProvider);
                    }
                    jsonSerializerMo65125j.mo63179f(obj, jsonGenerator, serializerProvider);
                }
                i3++;
            }
        } catch (Exception e3) {
            m65318v(serializerProvider, e3, obj, i3);
        }
    }

    /* JADX INFO: renamed from: J */
    public void m65254J(Object[] objArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, JsonSerializer jsonSerializer) throws IOException {
        int length = objArr.length;
        TypeSerializer typeSerializer = this.f71374i;
        Object obj = null;
        for (int i3 = 0; i3 < length; i3++) {
            try {
                obj = objArr[i3];
                if (obj == null) {
                    serializerProvider.m63364G(jsonGenerator);
                } else if (typeSerializer == null) {
                    jsonSerializer.mo63179f(obj, jsonGenerator, serializerProvider);
                } else {
                    jsonSerializer.mo63180g(obj, jsonGenerator, serializerProvider, typeSerializer);
                }
            } catch (Exception e3) {
                m65318v(serializerProvider, e3, obj, i3);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: K */
    public void m65255K(Object[] objArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        int length = objArr.length;
        TypeSerializer typeSerializer = this.f71374i;
        int i3 = 0;
        Object obj = null;
        try {
            PropertySerializerMap propertySerializerMap = this.f71376k;
            while (i3 < length) {
                obj = objArr[i3];
                if (obj == null) {
                    serializerProvider.m63364G(jsonGenerator);
                } else {
                    Class<?> cls = obj.getClass();
                    JsonSerializer jsonSerializerMo65125j = propertySerializerMap.mo65125j(cls);
                    if (jsonSerializerMo65125j == null) {
                        jsonSerializerMo65125j = m65249E(propertySerializerMap, cls, serializerProvider);
                    }
                    jsonSerializerMo65125j.mo63180g(obj, jsonGenerator, serializerProvider, typeSerializer);
                }
                i3++;
            }
        } catch (Exception e3) {
            m65318v(serializerProvider, e3, obj, i3);
        }
    }

    /* JADX INFO: renamed from: L */
    public ObjectArraySerializer m65256L(BeanProperty beanProperty, TypeSerializer typeSerializer, JsonSerializer jsonSerializer, Boolean bool) {
        return (this.f71296d == beanProperty && jsonSerializer == this.f71375j && this.f71374i == typeSerializer && Objects.equals(this.f71297f, bool)) ? this : new ObjectArraySerializer(this, beanProperty, typeSerializer, jsonSerializer, bool);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0020  */
    @Override // com.fasterxml.jackson.databind.ser.std.ArraySerializerBase, com.fasterxml.jackson.databind.ser.ContextualSerializer
    /* JADX INFO: renamed from: b */
    public JsonSerializer mo64376b(SerializerProvider serializerProvider, BeanProperty beanProperty) {
        JsonSerializer jsonSerializerMo63410x0;
        JavaType javaType;
        Object objMo62897g;
        TypeSerializer typeSerializerMo64804a = this.f71374i;
        if (typeSerializerMo64804a != null) {
            typeSerializerMo64804a = typeSerializerMo64804a.mo64804a(beanProperty);
        }
        if (beanProperty != null) {
            AnnotatedMember annotatedMemberMo62967a = beanProperty.mo62967a();
            AnnotationIntrospector annotationIntrospectorM63383Z = serializerProvider.m63383Z();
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
            jsonSerializerMo63410x0 = this.f71375j;
        }
        JsonSerializer jsonSerializerM65311o = m65311o(serializerProvider, beanProperty, jsonSerializerMo63410x0);
        if (jsonSerializerM65311o == null && (javaType = this.f71373h) != null && this.f71372g && !javaType.m63106K()) {
            jsonSerializerM65311o = serializerProvider.m63366I(this.f71373h, beanProperty);
        }
        return m65256L(beanProperty, typeSerializerMo64804a, jsonSerializerM65311o, boolM61769e);
    }

    @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
    /* JADX INFO: renamed from: x */
    public ContainerSerializer mo65038x(TypeSerializer typeSerializer) {
        return new ObjectArraySerializer(this.f71373h, this.f71372g, typeSerializer, this.f71375j);
    }
}
