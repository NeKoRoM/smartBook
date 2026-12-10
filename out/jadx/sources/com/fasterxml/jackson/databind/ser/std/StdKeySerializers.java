package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.EnumValues;
import java.util.Calendar;
import java.util.Date;
import java.util.UUID;

/* JADX INFO: loaded from: classes12.dex */
public abstract class StdKeySerializers {

    /* JADX INFO: renamed from: a */
    protected static final JsonSerializer f71399a = new StdKeySerializer();

    /* JADX INFO: renamed from: b */
    protected static final JsonSerializer f71400b = new StringKeySerializer();

    /* JADX INFO: loaded from: classes10.dex */
    public static class Default extends StdSerializer<Object> {

        /* JADX INFO: renamed from: d */
        protected final int f71401d;

        public Default(int i3, Class cls) {
            super(cls, false);
            this.f71401d = i3;
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
        /* JADX INFO: renamed from: f */
        public void mo63179f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
            String strValueOf;
            switch (this.f71401d) {
                case 1:
                    serializerProvider.m63362E((Date) obj, jsonGenerator);
                    break;
                case 2:
                    serializerProvider.m63361D(((Calendar) obj).getTimeInMillis(), jsonGenerator);
                    break;
                case 3:
                    jsonGenerator.mo61903B0(((Class) obj).getName());
                    break;
                case 4:
                    if (serializerProvider.m63399q0(SerializationFeature.WRITE_ENUMS_USING_TO_STRING)) {
                        strValueOf = obj.toString();
                    } else {
                        Enum r3 = (Enum) obj;
                        strValueOf = serializerProvider.m63399q0(SerializationFeature.WRITE_ENUM_KEYS_USING_INDEX) ? String.valueOf(r3.ordinal()) : r3.name();
                    }
                    jsonGenerator.mo61903B0(strValueOf);
                    break;
                case 5:
                case 6:
                    jsonGenerator.mo61972y0(((Number) obj).longValue());
                    break;
                case 7:
                    jsonGenerator.mo61903B0(serializerProvider.mo62982m().m63509i().m61849j((byte[]) obj));
                    break;
                default:
                    jsonGenerator.mo61903B0(obj.toString());
                    break;
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class Dynamic extends StdSerializer<Object> {

        /* JADX INFO: renamed from: d */
        protected transient PropertySerializerMap f71402d;

        public Dynamic() {
            super(String.class, false);
            this.f71402d = PropertySerializerMap.m65116c();
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
        /* JADX INFO: renamed from: f */
        public void mo63179f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
            Class<?> cls = obj.getClass();
            PropertySerializerMap propertySerializerMap = this.f71402d;
            JsonSerializer jsonSerializerMo65125j = propertySerializerMap.mo65125j(cls);
            if (jsonSerializerMo65125j == null) {
                jsonSerializerMo65125j = m65306x(propertySerializerMap, cls, serializerProvider);
            }
            jsonSerializerMo65125j.mo63179f(obj, jsonGenerator, serializerProvider);
        }

        /* JADX INFO: renamed from: x */
        protected JsonSerializer m65306x(PropertySerializerMap propertySerializerMap, Class cls, SerializerProvider serializerProvider) {
            if (cls == Object.class) {
                Default r4 = new Default(8, cls);
                this.f71402d = propertySerializerMap.mo65124i(cls, r4);
                return r4;
            }
            PropertySerializerMap.SerializerAndMapResult serializerAndMapResultM65119d = propertySerializerMap.m65119d(cls, serializerProvider, null);
            PropertySerializerMap propertySerializerMap2 = serializerAndMapResultM65119d.f71263b;
            if (propertySerializerMap != propertySerializerMap2) {
                this.f71402d = propertySerializerMap2;
            }
            return serializerAndMapResultM65119d.f71262a;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public static class EnumKeySerializer extends StdSerializer<Object> {

        /* JADX INFO: renamed from: d */
        protected final EnumValues f71403d;

        protected EnumKeySerializer(Class cls, EnumValues enumValues) {
            super(cls, false);
            this.f71403d = enumValues;
        }

        /* JADX INFO: renamed from: x */
        public static EnumKeySerializer m65307x(Class cls, EnumValues enumValues) {
            return new EnumKeySerializer(cls, enumValues);
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
        /* JADX INFO: renamed from: f */
        public void mo63179f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
            if (serializerProvider.m63399q0(SerializationFeature.WRITE_ENUMS_USING_TO_STRING)) {
                jsonGenerator.mo61903B0(obj.toString());
                return;
            }
            Enum r2 = (Enum) obj;
            if (serializerProvider.m63399q0(SerializationFeature.WRITE_ENUM_KEYS_USING_INDEX)) {
                jsonGenerator.mo61903B0(String.valueOf(r2.ordinal()));
            } else {
                jsonGenerator.mo61974z0(this.f71403d.m65585d(r2));
            }
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    public static class StringKeySerializer extends StdSerializer<Object> {
        public StringKeySerializer() {
            super(String.class, false);
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
        /* JADX INFO: renamed from: f */
        public void mo63179f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
            jsonGenerator.mo61903B0((String) obj);
        }
    }

    /* JADX INFO: renamed from: a */
    public static JsonSerializer m65304a(SerializationConfig serializationConfig, Class cls) {
        if (cls != null) {
            if (cls == Enum.class) {
                return new Dynamic();
            }
            if (ClassUtil.m65493L(cls)) {
                return EnumKeySerializer.m65307x(cls, EnumValues.m65583b(serializationConfig, cls));
            }
        }
        return new Default(8, cls);
    }

    /* JADX INFO: renamed from: b */
    public static JsonSerializer m65305b(SerializationConfig serializationConfig, Class cls, boolean z2) {
        if (cls == null || cls == Object.class) {
            return new Dynamic();
        }
        if (cls == String.class) {
            return f71400b;
        }
        if (cls.isPrimitive()) {
            cls = ClassUtil.m65537o0(cls);
        }
        if (cls == Integer.class) {
            return new Default(5, cls);
        }
        if (cls == Long.class) {
            return new Default(6, cls);
        }
        if (cls.isPrimitive() || Number.class.isAssignableFrom(cls)) {
            return new Default(8, cls);
        }
        if (cls == Class.class) {
            return new Default(3, cls);
        }
        if (Date.class.isAssignableFrom(cls)) {
            return new Default(1, cls);
        }
        if (Calendar.class.isAssignableFrom(cls)) {
            return new Default(2, cls);
        }
        if (cls == UUID.class) {
            return new Default(8, cls);
        }
        if (cls == byte[].class) {
            return new Default(7, cls);
        }
        if (z2) {
            return new Default(8, cls);
        }
        return null;
    }
}
