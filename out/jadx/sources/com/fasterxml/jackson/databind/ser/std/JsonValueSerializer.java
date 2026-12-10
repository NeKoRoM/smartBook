package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.type.WritableTypeId;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.RuntimeJsonMappingException;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitable;
import com.fasterxml.jackson.databind.jsonschema.SchemaAware;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.ContextualSerializer;
import com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@JacksonStdImpl
public class JsonValueSerializer extends StdSerializer<Object> implements ContextualSerializer, JsonFormatVisitable, SchemaAware {

    /* JADX INFO: renamed from: d */
    protected final AnnotatedMember f71326d;

    /* JADX INFO: renamed from: f */
    protected final TypeSerializer f71327f;

    /* JADX INFO: renamed from: g */
    protected final JsonSerializer f71328g;

    /* JADX INFO: renamed from: h */
    protected final BeanProperty f71329h;

    /* JADX INFO: renamed from: i */
    protected final JavaType f71330i;

    /* JADX INFO: renamed from: j */
    protected final boolean f71331j;

    /* JADX INFO: renamed from: k */
    protected transient PropertySerializerMap f71332k;

    static class TypeSerializerRerouter extends TypeSerializer {

        /* JADX INFO: renamed from: a */
        protected final TypeSerializer f71333a;

        /* JADX INFO: renamed from: b */
        protected final Object f71334b;

        public TypeSerializerRerouter(TypeSerializer typeSerializer, Object obj) {
            this.f71333a = typeSerializer;
            this.f71334b = obj;
        }

        @Override // com.fasterxml.jackson.databind.jsontype.TypeSerializer
        /* JADX INFO: renamed from: a */
        public TypeSerializer mo64804a(BeanProperty beanProperty) {
            throw new UnsupportedOperationException();
        }

        @Override // com.fasterxml.jackson.databind.jsontype.TypeSerializer
        /* JADX INFO: renamed from: b */
        public String mo64805b() {
            return this.f71333a.mo64805b();
        }

        @Override // com.fasterxml.jackson.databind.jsontype.TypeSerializer
        /* JADX INFO: renamed from: c */
        public JsonTypeInfo.EnumC9477As mo64806c() {
            return this.f71333a.mo64806c();
        }

        @Override // com.fasterxml.jackson.databind.jsontype.TypeSerializer
        /* JADX INFO: renamed from: g */
        public WritableTypeId mo64810g(JsonGenerator jsonGenerator, WritableTypeId writableTypeId) {
            writableTypeId.f69902a = this.f71334b;
            return this.f71333a.mo64810g(jsonGenerator, writableTypeId);
        }

        @Override // com.fasterxml.jackson.databind.jsontype.TypeSerializer
        /* JADX INFO: renamed from: h */
        public WritableTypeId mo64811h(JsonGenerator jsonGenerator, WritableTypeId writableTypeId) {
            return this.f71333a.mo64811h(jsonGenerator, writableTypeId);
        }
    }

    public JsonValueSerializer(AnnotatedMember annotatedMember, TypeSerializer typeSerializer, JsonSerializer jsonSerializer) {
        super(annotatedMember.mo64415e());
        this.f71326d = annotatedMember;
        this.f71330i = annotatedMember.mo64415e();
        this.f71327f = typeSerializer;
        this.f71328g = jsonSerializer;
        this.f71329h = null;
        this.f71331j = true;
        this.f71332k = PropertySerializerMap.m65116c();
    }

    public JsonValueSerializer(JsonValueSerializer jsonValueSerializer, BeanProperty beanProperty, TypeSerializer typeSerializer, JsonSerializer jsonSerializer, boolean z2) {
        super(m65214y(jsonValueSerializer.mo63176c()));
        this.f71326d = jsonValueSerializer.f71326d;
        this.f71330i = jsonValueSerializer.f71330i;
        this.f71327f = typeSerializer;
        this.f71328g = jsonSerializer;
        this.f71329h = beanProperty;
        this.f71331j = z2;
        this.f71332k = PropertySerializerMap.m65116c();
    }

    /* JADX INFO: renamed from: y */
    private static final Class m65214y(Class cls) {
        return cls == null ? Object.class : cls;
    }

    /* JADX INFO: renamed from: A */
    protected JsonValueSerializer m65215A(BeanProperty beanProperty, TypeSerializer typeSerializer, JsonSerializer jsonSerializer, boolean z2) {
        return (this.f71329h == beanProperty && this.f71327f == typeSerializer && this.f71328g == jsonSerializer && z2 == this.f71331j) ? this : new JsonValueSerializer(this, beanProperty, typeSerializer, jsonSerializer, z2);
    }

    @Override // com.fasterxml.jackson.databind.ser.ContextualSerializer
    /* JADX INFO: renamed from: b */
    public JsonSerializer mo64376b(SerializerProvider serializerProvider, BeanProperty beanProperty) {
        TypeSerializer typeSerializerMo64804a = this.f71327f;
        if (typeSerializerMo64804a != null) {
            typeSerializerMo64804a = typeSerializerMo64804a.mo64804a(beanProperty);
        }
        JsonSerializer jsonSerializer = this.f71328g;
        if (jsonSerializer != null) {
            return m65215A(beanProperty, typeSerializerMo64804a, serializerProvider.m63394l0(jsonSerializer, beanProperty), this.f71331j);
        }
        if (!serializerProvider.m63398p0(MapperFeature.USE_STATIC_TYPING) && !this.f71330i.m63104I()) {
            return beanProperty != this.f71329h ? m65215A(beanProperty, typeSerializerMo64804a, jsonSerializer, this.f71331j) : this;
        }
        JsonSerializer jsonSerializerM63373P = serializerProvider.m63373P(this.f71330i, beanProperty);
        return m65215A(beanProperty, typeSerializerMo64804a, jsonSerializerM63373P, m65217z(this.f71330i.m63133s(), jsonSerializerM63373P));
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: d */
    public boolean mo63177d(SerializerProvider serializerProvider, Object obj) {
        Object objMo64452o = this.f71326d.mo64452o(obj);
        if (objMo64452o == null) {
            return true;
        }
        JsonSerializer jsonSerializerM65216x = this.f71328g;
        if (jsonSerializerM65216x == null) {
            try {
                jsonSerializerM65216x = m65216x(serializerProvider, objMo64452o.getClass());
            } catch (JsonMappingException e3) {
                throw new RuntimeJsonMappingException(e3);
            }
        }
        return jsonSerializerM65216x.mo63177d(serializerProvider, objMo64452o);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: f */
    public void mo63179f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        Object objMo64452o;
        try {
            objMo64452o = this.f71326d.mo64452o(obj);
        } catch (Exception e3) {
            m65319w(serializerProvider, e3, obj, this.f71326d.getName() + "()");
            objMo64452o = null;
        }
        if (objMo64452o == null) {
            serializerProvider.m63364G(jsonGenerator);
            return;
        }
        JsonSerializer jsonSerializerM65216x = this.f71328g;
        if (jsonSerializerM65216x == null) {
            jsonSerializerM65216x = m65216x(serializerProvider, objMo64452o.getClass());
        }
        TypeSerializer typeSerializer = this.f71327f;
        if (typeSerializer != null) {
            jsonSerializerM65216x.mo63180g(objMo64452o, jsonGenerator, serializerProvider, typeSerializer);
        } else {
            jsonSerializerM65216x.mo63179f(objMo64452o, jsonGenerator, serializerProvider);
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: g */
    public void mo63180g(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
        Object objMo64452o;
        try {
            objMo64452o = this.f71326d.mo64452o(obj);
        } catch (Exception e3) {
            m65319w(serializerProvider, e3, obj, this.f71326d.getName() + "()");
            objMo64452o = null;
        }
        if (objMo64452o == null) {
            serializerProvider.m63364G(jsonGenerator);
            return;
        }
        JsonSerializer jsonSerializerM65216x = this.f71328g;
        if (jsonSerializerM65216x == null) {
            jsonSerializerM65216x = m65216x(serializerProvider, objMo64452o.getClass());
        } else if (this.f71331j) {
            WritableTypeId writableTypeIdMo64810g = typeSerializer.mo64810g(jsonGenerator, typeSerializer.m64807d(obj, JsonToken.VALUE_STRING));
            jsonSerializerM65216x.mo63179f(objMo64452o, jsonGenerator, serializerProvider);
            typeSerializer.mo64811h(jsonGenerator, writableTypeIdMo64810g);
            return;
        }
        jsonSerializerM65216x.mo63180g(objMo64452o, jsonGenerator, serializerProvider, new TypeSerializerRerouter(typeSerializer, obj));
    }

    public String toString() {
        return "(@JsonValue serializer for method " + this.f71326d.mo64450k() + "#" + this.f71326d.getName() + ")";
    }

    /* JADX INFO: renamed from: x */
    protected JsonSerializer m65216x(SerializerProvider serializerProvider, Class cls) {
        JsonSerializer jsonSerializerMo65125j = this.f71332k.mo65125j(cls);
        if (jsonSerializerMo65125j != null) {
            return jsonSerializerMo65125j;
        }
        if (!this.f71330i.mo63139y()) {
            JsonSerializer jsonSerializerM63374Q = serializerProvider.m63374Q(cls, this.f71329h);
            this.f71332k = this.f71332k.m65118b(cls, jsonSerializerM63374Q).f71263b;
            return jsonSerializerM63374Q;
        }
        JavaType javaTypeM63360C = serializerProvider.m63360C(this.f71330i, cls);
        JsonSerializer jsonSerializerM63373P = serializerProvider.m63373P(javaTypeM63360C, this.f71329h);
        this.f71332k = this.f71332k.m65117a(javaTypeM63360C, jsonSerializerM63373P).f71263b;
        return jsonSerializerM63373P;
    }

    /* JADX INFO: renamed from: z */
    protected boolean m65217z(Class cls, JsonSerializer jsonSerializer) {
        if (cls.isPrimitive()) {
            if (cls != Integer.TYPE && cls != Boolean.TYPE && cls != Double.TYPE) {
                return false;
            }
        } else if (cls != String.class && cls != Integer.class && cls != Boolean.class && cls != Double.class) {
            return false;
        }
        return m65317u(jsonSerializer);
    }
}
