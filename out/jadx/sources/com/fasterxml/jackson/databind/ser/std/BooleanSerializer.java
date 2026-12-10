package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.ContextualSerializer;

/* JADX INFO: loaded from: classes5.dex */
@JacksonStdImpl
public final class BooleanSerializer extends StdScalarSerializer<Object> implements ContextualSerializer {

    /* JADX INFO: renamed from: d */
    protected final boolean f71316d;

    /* JADX INFO: loaded from: classes12.dex */
    static final class AsNumber extends StdScalarSerializer<Object> implements ContextualSerializer {

        /* JADX INFO: renamed from: d */
        protected final boolean f71317d;

        public AsNumber(boolean z2) {
            super(z2 ? Boolean.TYPE : Boolean.class, false);
            this.f71317d = z2;
        }

        @Override // com.fasterxml.jackson.databind.ser.ContextualSerializer
        /* JADX INFO: renamed from: b */
        public JsonSerializer mo64376b(SerializerProvider serializerProvider, BeanProperty beanProperty) {
            JsonFormat.Value valueM65314r = m65314r(serializerProvider, beanProperty, Boolean.class);
            return (valueM65314r == null || valueM65314r.m61773j().m61763a()) ? this : new BooleanSerializer(this.f71317d);
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
        /* JADX INFO: renamed from: f */
        public void mo63179f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
            jsonGenerator.mo61909H0(!Boolean.FALSE.equals(obj) ? 1 : 0);
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdScalarSerializer, com.fasterxml.jackson.databind.JsonSerializer
        /* JADX INFO: renamed from: g */
        public final void mo63180g(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) {
            jsonGenerator.mo61951l0(Boolean.TRUE.equals(obj));
        }
    }

    public BooleanSerializer(boolean z2) {
        super(z2 ? Boolean.TYPE : Boolean.class, false);
        this.f71316d = z2;
    }

    @Override // com.fasterxml.jackson.databind.ser.ContextualSerializer
    /* JADX INFO: renamed from: b */
    public JsonSerializer mo64376b(SerializerProvider serializerProvider, BeanProperty beanProperty) {
        JsonFormat.Value valueM65314r = m65314r(serializerProvider, beanProperty, mo63176c());
        if (valueM65314r != null) {
            JsonFormat.Shape shapeM61773j = valueM65314r.m61773j();
            if (shapeM61773j.m61763a()) {
                return new AsNumber(this.f71316d);
            }
            if (shapeM61773j == JsonFormat.Shape.STRING) {
                return new ToStringSerializer(this.f71405b);
            }
        }
        return this;
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: f */
    public void mo63179f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        jsonGenerator.mo61951l0(Boolean.TRUE.equals(obj));
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdScalarSerializer, com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: g */
    public final void mo63180g(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) {
        jsonGenerator.mo61951l0(Boolean.TRUE.equals(obj));
    }
}
