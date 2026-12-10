package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import com.fasterxml.jackson.databind.ser.ContextualSerializer;
import com.fasterxml.jackson.databind.util.EnumValues;
import java.util.Objects;

/* JADX INFO: loaded from: classes12.dex */
@JacksonStdImpl
public class EnumSerializer extends StdScalarSerializer<Enum<?>> implements ContextualSerializer {

    /* JADX INFO: renamed from: d */
    protected final EnumValues f71323d;

    /* JADX INFO: renamed from: f */
    protected final Boolean f71324f;

    public EnumSerializer(EnumValues enumValues, Boolean bool) {
        super(enumValues.m65584c(), false);
        this.f71323d = enumValues;
        this.f71324f = bool;
    }

    /* JADX INFO: renamed from: x */
    protected static Boolean m65194x(Class cls, JsonFormat.Value value, boolean z2, Boolean bool) {
        JsonFormat.Shape shapeM61773j = value == null ? null : value.m61773j();
        if (shapeM61773j == null || shapeM61773j == JsonFormat.Shape.ANY || shapeM61773j == JsonFormat.Shape.SCALAR) {
            return bool;
        }
        if (shapeM61773j == JsonFormat.Shape.STRING || shapeM61773j == JsonFormat.Shape.NATURAL) {
            return Boolean.FALSE;
        }
        if (shapeM61773j.m61763a() || shapeM61773j == JsonFormat.Shape.ARRAY) {
            return Boolean.TRUE;
        }
        throw new IllegalArgumentException(String.format("Unsupported serialization shape (%s) for Enum %s, not supported as %s annotation", shapeM61773j, cls.getName(), z2 ? "class" : "property"));
    }

    /* JADX INFO: renamed from: z */
    public static EnumSerializer m65195z(Class cls, SerializationConfig serializationConfig, BeanDescription beanDescription, JsonFormat.Value value) {
        return new EnumSerializer(EnumValues.m65583b(serializationConfig, cls), m65194x(cls, value, true, null));
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public final void mo63179f(Enum r2, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        if (m65197y(serializerProvider)) {
            jsonGenerator.mo61909H0(r2.ordinal());
        } else if (serializerProvider.m63399q0(SerializationFeature.WRITE_ENUMS_USING_TO_STRING)) {
            jsonGenerator.mo61914K1(r2.toString());
        } else {
            jsonGenerator.mo61910H1(this.f71323d.m65585d(r2));
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.ContextualSerializer
    /* JADX INFO: renamed from: b */
    public JsonSerializer mo64376b(SerializerProvider serializerProvider, BeanProperty beanProperty) {
        JsonFormat.Value valueM65314r = m65314r(serializerProvider, beanProperty, mo63176c());
        if (valueM65314r != null) {
            Boolean boolM65194x = m65194x(mo63176c(), valueM65314r, false, this.f71324f);
            if (!Objects.equals(boolM65194x, this.f71324f)) {
                return new EnumSerializer(this.f71323d, boolM65194x);
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: y */
    protected final boolean m65197y(SerializerProvider serializerProvider) {
        Boolean bool = this.f71324f;
        return bool != null ? bool.booleanValue() : serializerProvider.m63399q0(SerializationFeature.WRITE_ENUMS_USING_INDEX);
    }
}
