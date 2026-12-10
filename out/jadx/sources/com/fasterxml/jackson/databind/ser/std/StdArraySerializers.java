package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.type.WritableTypeId;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.ContainerSerializer;
import com.fasterxml.jackson.databind.type.TypeFactory;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public class StdArraySerializers {

    /* JADX INFO: renamed from: a */
    protected static final HashMap f71389a;

    /* JADX INFO: loaded from: classes12.dex */
    @JacksonStdImpl
    public static class BooleanArraySerializer extends ArraySerializerBase<boolean[]> {

        /* JADX INFO: renamed from: g */
        private static final JavaType f71390g = TypeFactory.m65409L().m65432Q(Boolean.class);

        public BooleanArraySerializer() {
            super(boolean[].class);
        }

        protected BooleanArraySerializer(BooleanArraySerializer booleanArraySerializer, BeanProperty beanProperty, Boolean bool) {
            super(booleanArraySerializer, beanProperty, bool);
        }

        @Override // com.fasterxml.jackson.databind.ser.std.ArraySerializerBase
        /* JADX INFO: renamed from: B */
        public JsonSerializer mo65140B(BeanProperty beanProperty, Boolean bool) {
            return new BooleanArraySerializer(this, beanProperty, bool);
        }

        @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public boolean mo65039y(boolean[] zArr) {
            return zArr.length == 1;
        }

        @Override // com.fasterxml.jackson.databind.JsonSerializer
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public boolean mo63177d(SerializerProvider serializerProvider, boolean[] zArr) {
            return zArr.length == 0;
        }

        @Override // com.fasterxml.jackson.databind.ser.std.ArraySerializerBase, com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public final void mo63179f(boolean[] zArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
            int length = zArr.length;
            if (length == 1 && m65155A(serializerProvider)) {
                mo65141C(zArr, jsonGenerator, serializerProvider);
                return;
            }
            jsonGenerator.mo61973y1(zArr, length);
            mo65141C(zArr, jsonGenerator, serializerProvider);
            jsonGenerator.mo61962s0();
        }

        @Override // com.fasterxml.jackson.databind.ser.std.ArraySerializerBase
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public void mo65141C(boolean[] zArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
            for (boolean z2 : zArr) {
                jsonGenerator.mo61951l0(z2);
            }
        }

        @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
        /* JADX INFO: renamed from: x */
        public ContainerSerializer mo65038x(TypeSerializer typeSerializer) {
            return this;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @JacksonStdImpl
    public static class CharArraySerializer extends StdSerializer<char[]> {
        public CharArraySerializer() {
            super(char[].class);
        }

        /* JADX INFO: renamed from: x */
        private final void m65273x(JsonGenerator jsonGenerator, char[] cArr) {
            int length = cArr.length;
            for (int i3 = 0; i3 < length; i3++) {
                jsonGenerator.mo61917O1(cArr, i3, 1);
            }
        }

        @Override // com.fasterxml.jackson.databind.JsonSerializer
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public void mo63180g(char[] cArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) {
            WritableTypeId writableTypeIdMo64810g;
            if (serializerProvider.m63399q0(SerializationFeature.WRITE_CHAR_ARRAYS_AS_JSON_ARRAYS)) {
                writableTypeIdMo64810g = typeSerializer.mo64810g(jsonGenerator, typeSerializer.m64807d(cArr, JsonToken.START_ARRAY));
                m65273x(jsonGenerator, cArr);
            } else {
                writableTypeIdMo64810g = typeSerializer.mo64810g(jsonGenerator, typeSerializer.m64807d(cArr, JsonToken.VALUE_STRING));
                jsonGenerator.mo61917O1(cArr, 0, cArr.length);
            }
            typeSerializer.mo64811h(jsonGenerator, writableTypeIdMo64810g);
        }

        @Override // com.fasterxml.jackson.databind.JsonSerializer
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public boolean mo63177d(SerializerProvider serializerProvider, char[] cArr) {
            return cArr.length == 0;
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public void mo63179f(char[] cArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
            if (!serializerProvider.m63399q0(SerializationFeature.WRITE_CHAR_ARRAYS_AS_JSON_ARRAYS)) {
                jsonGenerator.mo61917O1(cArr, 0, cArr.length);
                return;
            }
            jsonGenerator.mo61973y1(cArr, cArr.length);
            m65273x(jsonGenerator, cArr);
            jsonGenerator.mo61962s0();
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @JacksonStdImpl
    public static class DoubleArraySerializer extends ArraySerializerBase<double[]> {

        /* JADX INFO: renamed from: g */
        private static final JavaType f71391g = TypeFactory.m65409L().m65432Q(Double.TYPE);

        public DoubleArraySerializer() {
            super(double[].class);
        }

        protected DoubleArraySerializer(DoubleArraySerializer doubleArraySerializer, BeanProperty beanProperty, Boolean bool) {
            super(doubleArraySerializer, beanProperty, bool);
        }

        @Override // com.fasterxml.jackson.databind.ser.std.ArraySerializerBase
        /* JADX INFO: renamed from: B */
        public JsonSerializer mo65140B(BeanProperty beanProperty, Boolean bool) {
            return new DoubleArraySerializer(this, beanProperty, bool);
        }

        @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public boolean mo65039y(double[] dArr) {
            return dArr.length == 1;
        }

        @Override // com.fasterxml.jackson.databind.JsonSerializer
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public boolean mo63177d(SerializerProvider serializerProvider, double[] dArr) {
            return dArr.length == 0;
        }

        @Override // com.fasterxml.jackson.databind.ser.std.ArraySerializerBase, com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public final void mo63179f(double[] dArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
            if (dArr.length == 1 && m65155A(serializerProvider)) {
                mo65141C(dArr, jsonGenerator, serializerProvider);
            } else {
                jsonGenerator.mo61923W(dArr, 0, dArr.length);
            }
        }

        @Override // com.fasterxml.jackson.databind.ser.std.ArraySerializerBase
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public void mo65141C(double[] dArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
            for (double d3 : dArr) {
                jsonGenerator.mo61907F0(d3);
            }
        }

        @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
        /* JADX INFO: renamed from: x */
        public ContainerSerializer mo65038x(TypeSerializer typeSerializer) {
            return this;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @JacksonStdImpl
    public static class FloatArraySerializer extends TypedPrimitiveArraySerializer<float[]> {

        /* JADX INFO: renamed from: g */
        private static final JavaType f71392g = TypeFactory.m65409L().m65432Q(Float.TYPE);

        public FloatArraySerializer() {
            super(float[].class);
        }

        public FloatArraySerializer(FloatArraySerializer floatArraySerializer, BeanProperty beanProperty, Boolean bool) {
            super(floatArraySerializer, beanProperty, bool);
        }

        @Override // com.fasterxml.jackson.databind.ser.std.ArraySerializerBase
        /* JADX INFO: renamed from: B */
        public JsonSerializer mo65140B(BeanProperty beanProperty, Boolean bool) {
            return new FloatArraySerializer(this, beanProperty, bool);
        }

        @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public boolean mo65039y(float[] fArr) {
            return fArr.length == 1;
        }

        @Override // com.fasterxml.jackson.databind.JsonSerializer
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public boolean mo63177d(SerializerProvider serializerProvider, float[] fArr) {
            return fArr.length == 0;
        }

        @Override // com.fasterxml.jackson.databind.ser.std.ArraySerializerBase, com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public final void mo63179f(float[] fArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
            int length = fArr.length;
            if (length == 1 && m65155A(serializerProvider)) {
                mo65141C(fArr, jsonGenerator, serializerProvider);
                return;
            }
            jsonGenerator.mo61973y1(fArr, length);
            mo65141C(fArr, jsonGenerator, serializerProvider);
            jsonGenerator.mo61962s0();
        }

        @Override // com.fasterxml.jackson.databind.ser.std.ArraySerializerBase
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public void mo65141C(float[] fArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
            for (float f3 : fArr) {
                jsonGenerator.mo61908G0(f3);
            }
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @JacksonStdImpl
    public static class IntArraySerializer extends ArraySerializerBase<int[]> {

        /* JADX INFO: renamed from: g */
        private static final JavaType f71393g = TypeFactory.m65409L().m65432Q(Integer.TYPE);

        public IntArraySerializer() {
            super(int[].class);
        }

        protected IntArraySerializer(IntArraySerializer intArraySerializer, BeanProperty beanProperty, Boolean bool) {
            super(intArraySerializer, beanProperty, bool);
        }

        @Override // com.fasterxml.jackson.databind.ser.std.ArraySerializerBase
        /* JADX INFO: renamed from: B */
        public JsonSerializer mo65140B(BeanProperty beanProperty, Boolean bool) {
            return new IntArraySerializer(this, beanProperty, bool);
        }

        @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public boolean mo65039y(int[] iArr) {
            return iArr.length == 1;
        }

        @Override // com.fasterxml.jackson.databind.JsonSerializer
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public boolean mo63177d(SerializerProvider serializerProvider, int[] iArr) {
            return iArr.length == 0;
        }

        @Override // com.fasterxml.jackson.databind.ser.std.ArraySerializerBase, com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public final void mo63179f(int[] iArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
            if (iArr.length == 1 && m65155A(serializerProvider)) {
                mo65141C(iArr, jsonGenerator, serializerProvider);
            } else {
                jsonGenerator.mo61927Y(iArr, 0, iArr.length);
            }
        }

        @Override // com.fasterxml.jackson.databind.ser.std.ArraySerializerBase
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public void mo65141C(int[] iArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
            for (int i3 : iArr) {
                jsonGenerator.mo61909H0(i3);
            }
        }

        @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
        /* JADX INFO: renamed from: x */
        public ContainerSerializer mo65038x(TypeSerializer typeSerializer) {
            return this;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @JacksonStdImpl
    public static class LongArraySerializer extends TypedPrimitiveArraySerializer<long[]> {

        /* JADX INFO: renamed from: g */
        private static final JavaType f71394g = TypeFactory.m65409L().m65432Q(Long.TYPE);

        public LongArraySerializer() {
            super(long[].class);
        }

        public LongArraySerializer(LongArraySerializer longArraySerializer, BeanProperty beanProperty, Boolean bool) {
            super(longArraySerializer, beanProperty, bool);
        }

        @Override // com.fasterxml.jackson.databind.ser.std.ArraySerializerBase
        /* JADX INFO: renamed from: B */
        public JsonSerializer mo65140B(BeanProperty beanProperty, Boolean bool) {
            return new LongArraySerializer(this, beanProperty, bool);
        }

        @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public boolean mo65039y(long[] jArr) {
            return jArr.length == 1;
        }

        @Override // com.fasterxml.jackson.databind.JsonSerializer
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public boolean mo63177d(SerializerProvider serializerProvider, long[] jArr) {
            return jArr.length == 0;
        }

        @Override // com.fasterxml.jackson.databind.ser.std.ArraySerializerBase, com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public final void mo63179f(long[] jArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
            if (jArr.length == 1 && m65155A(serializerProvider)) {
                mo65141C(jArr, jsonGenerator, serializerProvider);
            } else {
                jsonGenerator.mo61928Z(jArr, 0, jArr.length);
            }
        }

        @Override // com.fasterxml.jackson.databind.ser.std.ArraySerializerBase
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public void mo65141C(long[] jArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
            for (long j3 : jArr) {
                jsonGenerator.mo61913K0(j3);
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @JacksonStdImpl
    public static class ShortArraySerializer extends TypedPrimitiveArraySerializer<short[]> {

        /* JADX INFO: renamed from: g */
        private static final JavaType f71395g = TypeFactory.m65409L().m65432Q(Short.TYPE);

        public ShortArraySerializer() {
            super(short[].class);
        }

        public ShortArraySerializer(ShortArraySerializer shortArraySerializer, BeanProperty beanProperty, Boolean bool) {
            super(shortArraySerializer, beanProperty, bool);
        }

        @Override // com.fasterxml.jackson.databind.ser.std.ArraySerializerBase
        /* JADX INFO: renamed from: B */
        public JsonSerializer mo65140B(BeanProperty beanProperty, Boolean bool) {
            return new ShortArraySerializer(this, beanProperty, bool);
        }

        @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public boolean mo65039y(short[] sArr) {
            return sArr.length == 1;
        }

        @Override // com.fasterxml.jackson.databind.JsonSerializer
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public boolean mo63177d(SerializerProvider serializerProvider, short[] sArr) {
            return sArr.length == 0;
        }

        @Override // com.fasterxml.jackson.databind.ser.std.ArraySerializerBase, com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public final void mo63179f(short[] sArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
            int length = sArr.length;
            if (length == 1 && m65155A(serializerProvider)) {
                mo65141C(sArr, jsonGenerator, serializerProvider);
                return;
            }
            jsonGenerator.mo61973y1(sArr, length);
            mo65141C(sArr, jsonGenerator, serializerProvider);
            jsonGenerator.mo61962s0();
        }

        @Override // com.fasterxml.jackson.databind.ser.std.ArraySerializerBase
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public void mo65141C(short[] sArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
            for (short s2 : sArr) {
                jsonGenerator.mo61909H0(s2);
            }
        }
    }

    protected static abstract class TypedPrimitiveArraySerializer<T> extends ArraySerializerBase<T> {
        protected TypedPrimitiveArraySerializer(TypedPrimitiveArraySerializer typedPrimitiveArraySerializer, BeanProperty beanProperty, Boolean bool) {
            super(typedPrimitiveArraySerializer, beanProperty, bool);
        }

        protected TypedPrimitiveArraySerializer(Class cls) {
            super(cls);
        }

        @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
        /* JADX INFO: renamed from: x */
        public final ContainerSerializer mo65038x(TypeSerializer typeSerializer) {
            return this;
        }
    }

    static {
        HashMap map = new HashMap();
        f71389a = map;
        map.put(boolean[].class.getName(), new BooleanArraySerializer());
        map.put(byte[].class.getName(), new ByteArraySerializer());
        map.put(char[].class.getName(), new CharArraySerializer());
        map.put(short[].class.getName(), new ShortArraySerializer());
        map.put(int[].class.getName(), new IntArraySerializer());
        map.put(long[].class.getName(), new LongArraySerializer());
        map.put(float[].class.getName(), new FloatArraySerializer());
        map.put(double[].class.getName(), new DoubleArraySerializer());
    }

    /* JADX INFO: renamed from: a */
    public static JsonSerializer m65268a(Class cls) {
        return (JsonSerializer) f71389a.get(cls.getName());
    }
}
