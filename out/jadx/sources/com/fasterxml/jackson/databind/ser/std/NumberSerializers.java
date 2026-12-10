package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.p195io.NumberOutput;
import com.fasterxml.jackson.core.type.WritableTypeId;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.ContextualSerializer;
import java.math.BigDecimal;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class NumberSerializers {

    /* JADX INFO: renamed from: com.fasterxml.jackson.databind.ser.std.NumberSerializers$1 */
    /* JADX INFO: loaded from: classes14.dex */
    static /* synthetic */ class C95281 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f71365a;

        static {
            int[] iArr = new int[JsonFormat.Shape.values().length];
            f71365a = iArr;
            try {
                iArr[JsonFormat.Shape.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    public static abstract class Base<T> extends StdScalarSerializer<T> implements ContextualSerializer {

        /* JADX INFO: renamed from: d */
        protected final JsonParser.NumberType f71366d;

        /* JADX INFO: renamed from: f */
        protected final String f71367f;

        /* JADX INFO: renamed from: g */
        protected final boolean f71368g;

        protected Base(Class cls, JsonParser.NumberType numberType, String str) {
            super(cls, false);
            this.f71366d = numberType;
            this.f71367f = str;
            this.f71368g = numberType == JsonParser.NumberType.INT || numberType == JsonParser.NumberType.LONG || numberType == JsonParser.NumberType.BIG_INTEGER;
        }

        @Override // com.fasterxml.jackson.databind.ser.ContextualSerializer
        /* JADX INFO: renamed from: b */
        public JsonSerializer mo64376b(SerializerProvider serializerProvider, BeanProperty beanProperty) {
            JsonFormat.Value valueM65314r = m65314r(serializerProvider, beanProperty, mo63176c());
            if (valueM65314r == null || C95281.f71365a[valueM65314r.m61773j().ordinal()] != 1) {
                return this;
            }
            return mo63176c() == BigDecimal.class ? NumberSerializer.m65243x() : ToStringSerializer.f71406d;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @JacksonStdImpl
    public static class DoubleSerializer extends Base<Object> {
        public DoubleSerializer(Class cls) {
            super(cls, JsonParser.NumberType.DOUBLE, "number");
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
        /* JADX INFO: renamed from: f */
        public void mo63179f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
            jsonGenerator.mo61907F0(((Double) obj).doubleValue());
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdScalarSerializer, com.fasterxml.jackson.databind.JsonSerializer
        /* JADX INFO: renamed from: g */
        public void mo63180g(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) {
            Double d3 = (Double) obj;
            if (!NumberOutput.m62316o(d3.doubleValue())) {
                jsonGenerator.mo61907F0(d3.doubleValue());
                return;
            }
            WritableTypeId writableTypeIdMo64810g = typeSerializer.mo64810g(jsonGenerator, typeSerializer.m64807d(obj, JsonToken.VALUE_NUMBER_FLOAT));
            jsonGenerator.mo61907F0(d3.doubleValue());
            typeSerializer.mo64811h(jsonGenerator, writableTypeIdMo64810g);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @JacksonStdImpl
    public static class FloatSerializer extends Base<Object> {

        /* JADX INFO: renamed from: h */
        static final FloatSerializer f71369h = new FloatSerializer();

        public FloatSerializer() {
            super(Float.class, JsonParser.NumberType.FLOAT, "number");
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
        /* JADX INFO: renamed from: f */
        public void mo63179f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
            jsonGenerator.mo61908G0(((Float) obj).floatValue());
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @JacksonStdImpl
    public static class IntLikeSerializer extends Base<Object> {

        /* JADX INFO: renamed from: h */
        static final IntLikeSerializer f71370h = new IntLikeSerializer();

        public IntLikeSerializer() {
            super(Number.class, JsonParser.NumberType.INT, "integer");
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
        /* JADX INFO: renamed from: f */
        public void mo63179f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
            jsonGenerator.mo61909H0(((Number) obj).intValue());
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @JacksonStdImpl
    public static class IntegerSerializer extends Base<Object> {
        public IntegerSerializer(Class cls) {
            super(cls, JsonParser.NumberType.INT, "integer");
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
        /* JADX INFO: renamed from: f */
        public void mo63179f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
            jsonGenerator.mo61909H0(((Integer) obj).intValue());
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdScalarSerializer, com.fasterxml.jackson.databind.JsonSerializer
        /* JADX INFO: renamed from: g */
        public void mo63180g(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) {
            mo63179f(obj, jsonGenerator, serializerProvider);
        }
    }

    @JacksonStdImpl
    public static class LongSerializer extends Base<Object> {
        public LongSerializer(Class cls) {
            super(cls, JsonParser.NumberType.LONG, "number");
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
        /* JADX INFO: renamed from: f */
        public void mo63179f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
            jsonGenerator.mo61913K0(((Long) obj).longValue());
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @JacksonStdImpl
    public static class ShortSerializer extends Base<Object> {

        /* JADX INFO: renamed from: h */
        static final ShortSerializer f71371h = new ShortSerializer();

        public ShortSerializer() {
            super(Short.class, JsonParser.NumberType.INT, "number");
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
        /* JADX INFO: renamed from: f */
        public void mo63179f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
            jsonGenerator.mo61922V0(((Short) obj).shortValue());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m65247a(Map map) {
        map.put(Integer.class.getName(), new IntegerSerializer(Integer.class));
        Class cls = Integer.TYPE;
        map.put(cls.getName(), new IntegerSerializer(cls));
        map.put(Long.class.getName(), new LongSerializer(Long.class));
        Class cls2 = Long.TYPE;
        map.put(cls2.getName(), new LongSerializer(cls2));
        String name = Byte.class.getName();
        IntLikeSerializer intLikeSerializer = IntLikeSerializer.f71370h;
        map.put(name, intLikeSerializer);
        map.put(Byte.TYPE.getName(), intLikeSerializer);
        String name2 = Short.class.getName();
        ShortSerializer shortSerializer = ShortSerializer.f71371h;
        map.put(name2, shortSerializer);
        map.put(Short.TYPE.getName(), shortSerializer);
        map.put(Double.class.getName(), new DoubleSerializer(Double.class));
        Class cls3 = Double.TYPE;
        map.put(cls3.getName(), new DoubleSerializer(cls3));
        String name3 = Float.class.getName();
        FloatSerializer floatSerializer = FloatSerializer.f71369h;
        map.put(name3, floatSerializer);
        map.put(Float.TYPE.getName(), floatSerializer);
    }
}
