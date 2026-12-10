package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.Nulls;
import com.fasterxml.jackson.core.Base64Variants;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.exc.InputCoercionException;
import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import com.fasterxml.jackson.databind.deser.ContextualDeserializer;
import com.fasterxml.jackson.databind.deser.NullValueProvider;
import com.fasterxml.jackson.databind.deser.impl.NullsConstantProvider;
import com.fasterxml.jackson.databind.deser.impl.NullsFailProvider;
import com.fasterxml.jackson.databind.exc.MismatchedInputException;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.type.LogicalType;
import com.fasterxml.jackson.databind.util.AccessPattern;
import com.fasterxml.jackson.databind.util.ArrayBuilders;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes10.dex */
public abstract class PrimitiveArrayDeserializers<T> extends StdDeserializer<T> implements ContextualDeserializer {

    /* JADX INFO: renamed from: g */
    protected final Boolean f70702g;

    /* JADX INFO: renamed from: h */
    private transient Object f70703h;

    /* JADX INFO: renamed from: i */
    protected final NullValueProvider f70704i;

    /* JADX INFO: loaded from: classes14.dex */
    @JacksonStdImpl
    static final class BooleanDeser extends PrimitiveArrayDeserializers<boolean[]> {
        public BooleanDeser() {
            super(boolean[].class);
        }

        protected BooleanDeser(BooleanDeser booleanDeser, NullValueProvider nullValueProvider, Boolean bool) {
            super(booleanDeser, nullValueProvider, bool);
        }

        @Override // com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers
        /* JADX INFO: renamed from: D0 */
        protected PrimitiveArrayDeserializers mo64183D0(NullValueProvider nullValueProvider, Boolean bool) {
            return new BooleanDeser(this, nullValueProvider, bool);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers
        /* JADX INFO: renamed from: E0, reason: merged with bridge method [inline-methods] */
        public boolean[] mo64184y0(boolean[] zArr, boolean[] zArr2) {
            int length = zArr.length;
            int length2 = zArr2.length;
            boolean[] zArrCopyOf = Arrays.copyOf(zArr, length + length2);
            System.arraycopy(zArr2, 0, zArrCopyOf, length, length2);
            return zArrCopyOf;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers
        /* JADX INFO: renamed from: F0, reason: merged with bridge method [inline-methods] */
        public boolean[] mo64185z0() {
            return new boolean[0];
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
        public boolean[] deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws JsonMappingException {
            boolean zM64234J;
            int i3;
            if (!jsonParser.mo61999W0()) {
                return (boolean[]) m64181B0(jsonParser, deserializationContext);
            }
            ArrayBuilders.BooleanBuilder booleanBuilderM65462b = deserializationContext.m63045R().m65462b();
            boolean[] zArr = (boolean[]) booleanBuilderM65462b.m65620f();
            int i4 = 0;
            while (true) {
                try {
                    JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
                    if (jsonTokenMo62019j1 == JsonToken.END_ARRAY) {
                        return (boolean[]) booleanBuilderM65462b.m65619e(zArr, i4);
                    }
                    try {
                        if (jsonTokenMo62019j1 == JsonToken.VALUE_TRUE) {
                            zM64234J = true;
                        } else {
                            if (jsonTokenMo62019j1 != JsonToken.VALUE_FALSE) {
                                if (jsonTokenMo62019j1 == JsonToken.VALUE_NULL) {
                                    NullValueProvider nullValueProvider = this.f70704i;
                                    if (nullValueProvider != null) {
                                        nullValueProvider.getNullValue(deserializationContext);
                                    } else {
                                        m64260g0(deserializationContext);
                                    }
                                } else {
                                    zM64234J = m64234J(jsonParser, deserializationContext);
                                }
                            }
                            zM64234J = false;
                        }
                        zArr[i4] = zM64234J;
                        i4 = i3;
                    } catch (Exception e3) {
                        e = e3;
                        i4 = i3;
                        throw JsonMappingException.m63148t(e, zArr, booleanBuilderM65462b.m65618d() + i4);
                    }
                    if (i4 >= zArr.length) {
                        zArr = (boolean[]) booleanBuilderM65462b.m65617c(zArr, i4);
                        i4 = 0;
                    }
                    i3 = i4 + 1;
                } catch (Exception e4) {
                    e = e4;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers
        /* JADX INFO: renamed from: H0, reason: merged with bridge method [inline-methods] */
        public boolean[] mo64182C0(JsonParser jsonParser, DeserializationContext deserializationContext) {
            return new boolean[]{m64234J(jsonParser, deserializationContext)};
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @JacksonStdImpl
    static final class ByteDeser extends PrimitiveArrayDeserializers<byte[]> {
        public ByteDeser() {
            super(byte[].class);
        }

        protected ByteDeser(ByteDeser byteDeser, NullValueProvider nullValueProvider, Boolean bool) {
            super(byteDeser, nullValueProvider, bool);
        }

        @Override // com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers
        /* JADX INFO: renamed from: D0 */
        protected PrimitiveArrayDeserializers mo64183D0(NullValueProvider nullValueProvider, Boolean bool) {
            return new ByteDeser(this, nullValueProvider, bool);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers
        /* JADX INFO: renamed from: E0, reason: merged with bridge method [inline-methods] */
        public byte[] mo64184y0(byte[] bArr, byte[] bArr2) {
            int length = bArr.length;
            int length2 = bArr2.length;
            byte[] bArrCopyOf = Arrays.copyOf(bArr, length + length2);
            System.arraycopy(bArr2, 0, bArrCopyOf, length, length2);
            return bArrCopyOf;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers
        /* JADX INFO: renamed from: F0, reason: merged with bridge method [inline-methods] */
        public byte[] mo64185z0() {
            return new byte[0];
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
        public byte[] deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws JsonMappingException {
            byte bMo62027n;
            int i3;
            JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
            if (jsonTokenMo62014i == JsonToken.VALUE_STRING) {
                try {
                    return jsonParser.mo62025m(deserializationContext.m63047S());
                } catch (StreamReadException e3) {
                    String strMo61868b = e3.mo61868b();
                    if (strMo61868b.contains("base64")) {
                        return (byte[]) deserializationContext.m63076q0(byte[].class, jsonParser.mo62018j0(), strMo61868b, new Object[0]);
                    }
                }
            }
            if (jsonTokenMo62014i == JsonToken.VALUE_EMBEDDED_OBJECT) {
                Object objMo62040w = jsonParser.mo62040w();
                if (objMo62040w == null) {
                    return null;
                }
                if (objMo62040w instanceof byte[]) {
                    return (byte[]) objMo62040w;
                }
            }
            if (!jsonParser.mo61999W0()) {
                return (byte[]) m64181B0(jsonParser, deserializationContext);
            }
            ArrayBuilders.ByteBuilder byteBuilderM65463c = deserializationContext.m63045R().m65463c();
            byte[] bArr = (byte[]) byteBuilderM65463c.m65620f();
            int i4 = 0;
            while (true) {
                try {
                    JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
                    if (jsonTokenMo62019j1 == JsonToken.END_ARRAY) {
                        return (byte[]) byteBuilderM65463c.m65619e(bArr, i4);
                    }
                    try {
                        if (jsonTokenMo62019j1 == JsonToken.VALUE_NUMBER_INT) {
                            bMo62027n = jsonParser.mo62027n();
                        } else if (jsonTokenMo62019j1 == JsonToken.VALUE_NULL) {
                            NullValueProvider nullValueProvider = this.f70704i;
                            if (nullValueProvider != null) {
                                nullValueProvider.getNullValue(deserializationContext);
                            } else {
                                m64260g0(deserializationContext);
                                bMo62027n = 0;
                            }
                        } else {
                            bMo62027n = m64235K(jsonParser, deserializationContext);
                        }
                        bArr[i4] = bMo62027n;
                        i4 = i3;
                    } catch (Exception e4) {
                        e = e4;
                        i4 = i3;
                        throw JsonMappingException.m63148t(e, bArr, byteBuilderM65463c.m65618d() + i4);
                    }
                    if (i4 >= bArr.length) {
                        bArr = (byte[]) byteBuilderM65463c.m65617c(bArr, i4);
                        i4 = 0;
                    }
                    i3 = i4 + 1;
                } catch (Exception e5) {
                    e = e5;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers
        /* JADX INFO: renamed from: H0, reason: merged with bridge method [inline-methods] */
        public byte[] mo64182C0(JsonParser jsonParser, DeserializationContext deserializationContext) throws MismatchedInputException, InputCoercionException {
            byte bByteValue;
            JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
            if (jsonTokenMo62014i == JsonToken.VALUE_NUMBER_INT) {
                bByteValue = jsonParser.mo62027n();
            } else {
                if (jsonTokenMo62014i == JsonToken.VALUE_NULL) {
                    NullValueProvider nullValueProvider = this.f70704i;
                    if (nullValueProvider != null) {
                        nullValueProvider.getNullValue(deserializationContext);
                        return (byte[]) getEmptyValue(deserializationContext);
                    }
                    m64260g0(deserializationContext);
                    return null;
                }
                bByteValue = ((Number) deserializationContext.m63069j0(this.f70716b.getComponentType(), jsonParser)).byteValue();
            }
            return new byte[]{bByteValue};
        }

        @Override // com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers, com.fasterxml.jackson.databind.JsonDeserializer
        public LogicalType logicalType() {
            return LogicalType.Binary;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @JacksonStdImpl
    static final class CharDeser extends PrimitiveArrayDeserializers<char[]> {
        public CharDeser() {
            super(char[].class);
        }

        @Override // com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers
        /* JADX INFO: renamed from: D0 */
        protected PrimitiveArrayDeserializers mo64183D0(NullValueProvider nullValueProvider, Boolean bool) {
            return this;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers
        /* JADX INFO: renamed from: E0, reason: merged with bridge method [inline-methods] */
        public char[] mo64184y0(char[] cArr, char[] cArr2) {
            int length = cArr.length;
            int length2 = cArr2.length;
            char[] cArrCopyOf = Arrays.copyOf(cArr, length + length2);
            System.arraycopy(cArr2, 0, cArrCopyOf, length, length2);
            return cArrCopyOf;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers
        /* JADX INFO: renamed from: F0, reason: merged with bridge method [inline-methods] */
        public char[] mo64185z0() {
            return new char[0];
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
        public char[] deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws MismatchedInputException {
            String strMo62018j0;
            if (jsonParser.mo61993L0(JsonToken.VALUE_STRING)) {
                char[] cArrMo62021k0 = jsonParser.mo62021k0();
                int iMo62032r0 = jsonParser.mo62032r0();
                int iMo62024l0 = jsonParser.mo62024l0();
                char[] cArr = new char[iMo62024l0];
                System.arraycopy(cArrMo62021k0, iMo62032r0, cArr, 0, iMo62024l0);
                return cArr;
            }
            if (!jsonParser.mo61999W0()) {
                if (jsonParser.mo61993L0(JsonToken.VALUE_EMBEDDED_OBJECT)) {
                    Object objMo62040w = jsonParser.mo62040w();
                    if (objMo62040w == null) {
                        return null;
                    }
                    if (objMo62040w instanceof char[]) {
                        return (char[]) objMo62040w;
                    }
                    if (objMo62040w instanceof String) {
                        return ((String) objMo62040w).toCharArray();
                    }
                    if (objMo62040w instanceof byte[]) {
                        return Base64Variants.m61865a().m61850k((byte[]) objMo62040w, false).toCharArray();
                    }
                }
                return (char[]) deserializationContext.m63069j0(this.f70716b, jsonParser);
            }
            StringBuilder sb = new StringBuilder(64);
            while (true) {
                JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
                if (jsonTokenMo62019j1 == JsonToken.END_ARRAY) {
                    return sb.toString().toCharArray();
                }
                if (jsonTokenMo62019j1 == JsonToken.VALUE_STRING) {
                    strMo62018j0 = jsonParser.mo62018j0();
                } else if (jsonTokenMo62019j1 == JsonToken.VALUE_NULL) {
                    NullValueProvider nullValueProvider = this.f70704i;
                    if (nullValueProvider != null) {
                        nullValueProvider.getNullValue(deserializationContext);
                    } else {
                        m64260g0(deserializationContext);
                        strMo62018j0 = "\u0000";
                    }
                } else {
                    strMo62018j0 = ((CharSequence) deserializationContext.m63069j0(Character.TYPE, jsonParser)).toString();
                }
                if (strMo62018j0.length() != 1) {
                    deserializationContext.m63028I0(this, "Cannot convert a JSON String of length %d into a char element of char array", Integer.valueOf(strMo62018j0.length()));
                }
                sb.append(strMo62018j0.charAt(0));
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers
        /* JADX INFO: renamed from: H0, reason: merged with bridge method [inline-methods] */
        public char[] mo64182C0(JsonParser jsonParser, DeserializationContext deserializationContext) {
            return (char[]) deserializationContext.m63069j0(this.f70716b, jsonParser);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @JacksonStdImpl
    static final class DoubleDeser extends PrimitiveArrayDeserializers<double[]> {
        public DoubleDeser() {
            super(double[].class);
        }

        protected DoubleDeser(DoubleDeser doubleDeser, NullValueProvider nullValueProvider, Boolean bool) {
            super(doubleDeser, nullValueProvider, bool);
        }

        @Override // com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers
        /* JADX INFO: renamed from: D0 */
        protected PrimitiveArrayDeserializers mo64183D0(NullValueProvider nullValueProvider, Boolean bool) {
            return new DoubleDeser(this, nullValueProvider, bool);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers
        /* JADX INFO: renamed from: E0, reason: merged with bridge method [inline-methods] */
        public double[] mo64184y0(double[] dArr, double[] dArr2) {
            int length = dArr.length;
            int length2 = dArr2.length;
            double[] dArrCopyOf = Arrays.copyOf(dArr, length + length2);
            System.arraycopy(dArr2, 0, dArrCopyOf, length, length2);
            return dArrCopyOf;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers
        /* JADX INFO: renamed from: F0, reason: merged with bridge method [inline-methods] */
        public double[] mo64185z0() {
            return new double[0];
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
        public double[] deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws JsonMappingException {
            NullValueProvider nullValueProvider;
            if (!jsonParser.mo61999W0()) {
                return (double[]) m64181B0(jsonParser, deserializationContext);
            }
            ArrayBuilders.DoubleBuilder doubleBuilderM65464d = deserializationContext.m63045R().m65464d();
            double[] dArr = (double[]) doubleBuilderM65464d.m65620f();
            int i3 = 0;
            while (true) {
                try {
                    JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
                    if (jsonTokenMo62019j1 == JsonToken.END_ARRAY) {
                        return (double[]) doubleBuilderM65464d.m65619e(dArr, i3);
                    }
                    if (jsonTokenMo62019j1 != JsonToken.VALUE_NULL || (nullValueProvider = this.f70704i) == null) {
                        double dM64238P = m64238P(jsonParser, deserializationContext);
                        if (i3 >= dArr.length) {
                            dArr = (double[]) doubleBuilderM65464d.m65617c(dArr, i3);
                            i3 = 0;
                        }
                        int i4 = i3 + 1;
                        try {
                            dArr[i3] = dM64238P;
                            i3 = i4;
                        } catch (Exception e3) {
                            e = e3;
                            i3 = i4;
                            throw JsonMappingException.m63148t(e, dArr, doubleBuilderM65464d.m65618d() + i3);
                        }
                    } else {
                        nullValueProvider.getNullValue(deserializationContext);
                    }
                } catch (Exception e4) {
                    e = e4;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers
        /* JADX INFO: renamed from: H0, reason: merged with bridge method [inline-methods] */
        public double[] mo64182C0(JsonParser jsonParser, DeserializationContext deserializationContext) {
            return new double[]{m64238P(jsonParser, deserializationContext)};
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @JacksonStdImpl
    static final class FloatDeser extends PrimitiveArrayDeserializers<float[]> {
        public FloatDeser() {
            super(float[].class);
        }

        protected FloatDeser(FloatDeser floatDeser, NullValueProvider nullValueProvider, Boolean bool) {
            super(floatDeser, nullValueProvider, bool);
        }

        @Override // com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers
        /* JADX INFO: renamed from: D0 */
        protected PrimitiveArrayDeserializers mo64183D0(NullValueProvider nullValueProvider, Boolean bool) {
            return new FloatDeser(this, nullValueProvider, bool);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers
        /* JADX INFO: renamed from: E0, reason: merged with bridge method [inline-methods] */
        public float[] mo64184y0(float[] fArr, float[] fArr2) {
            int length = fArr.length;
            int length2 = fArr2.length;
            float[] fArrCopyOf = Arrays.copyOf(fArr, length + length2);
            System.arraycopy(fArr2, 0, fArrCopyOf, length, length2);
            return fArrCopyOf;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers
        /* JADX INFO: renamed from: F0, reason: merged with bridge method [inline-methods] */
        public float[] mo64185z0() {
            return new float[0];
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
        public float[] deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws JsonMappingException {
            NullValueProvider nullValueProvider;
            if (!jsonParser.mo61999W0()) {
                return (float[]) m64181B0(jsonParser, deserializationContext);
            }
            ArrayBuilders.FloatBuilder floatBuilderM65465e = deserializationContext.m63045R().m65465e();
            float[] fArr = (float[]) floatBuilderM65465e.m65620f();
            int i3 = 0;
            while (true) {
                try {
                    JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
                    if (jsonTokenMo62019j1 == JsonToken.END_ARRAY) {
                        return (float[]) floatBuilderM65465e.m65619e(fArr, i3);
                    }
                    if (jsonTokenMo62019j1 != JsonToken.VALUE_NULL || (nullValueProvider = this.f70704i) == null) {
                        float fM64240R = m64240R(jsonParser, deserializationContext);
                        if (i3 >= fArr.length) {
                            fArr = (float[]) floatBuilderM65465e.m65617c(fArr, i3);
                            i3 = 0;
                        }
                        int i4 = i3 + 1;
                        try {
                            fArr[i3] = fM64240R;
                            i3 = i4;
                        } catch (Exception e3) {
                            e = e3;
                            i3 = i4;
                            throw JsonMappingException.m63148t(e, fArr, floatBuilderM65465e.m65618d() + i3);
                        }
                    } else {
                        nullValueProvider.getNullValue(deserializationContext);
                    }
                } catch (Exception e4) {
                    e = e4;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers
        /* JADX INFO: renamed from: H0, reason: merged with bridge method [inline-methods] */
        public float[] mo64182C0(JsonParser jsonParser, DeserializationContext deserializationContext) {
            return new float[]{m64240R(jsonParser, deserializationContext)};
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @JacksonStdImpl
    static final class IntDeser extends PrimitiveArrayDeserializers<int[]> {

        /* JADX INFO: renamed from: j */
        public static final IntDeser f70705j = new IntDeser();

        public IntDeser() {
            super(int[].class);
        }

        protected IntDeser(IntDeser intDeser, NullValueProvider nullValueProvider, Boolean bool) {
            super(intDeser, nullValueProvider, bool);
        }

        @Override // com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers
        /* JADX INFO: renamed from: D0 */
        protected PrimitiveArrayDeserializers mo64183D0(NullValueProvider nullValueProvider, Boolean bool) {
            return new IntDeser(this, nullValueProvider, bool);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers
        /* JADX INFO: renamed from: E0, reason: merged with bridge method [inline-methods] */
        public int[] mo64184y0(int[] iArr, int[] iArr2) {
            int length = iArr.length;
            int length2 = iArr2.length;
            int[] iArrCopyOf = Arrays.copyOf(iArr, length + length2);
            System.arraycopy(iArr2, 0, iArrCopyOf, length, length2);
            return iArrCopyOf;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers
        /* JADX INFO: renamed from: F0, reason: merged with bridge method [inline-methods] */
        public int[] mo64185z0() {
            return new int[0];
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
        public int[] deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws JsonMappingException {
            int iMo61990J;
            int i3;
            if (!jsonParser.mo61999W0()) {
                return (int[]) m64181B0(jsonParser, deserializationContext);
            }
            ArrayBuilders.IntBuilder intBuilderM65466f = deserializationContext.m63045R().m65466f();
            int[] iArr = (int[]) intBuilderM65466f.m65620f();
            int i4 = 0;
            while (true) {
                try {
                    JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
                    if (jsonTokenMo62019j1 == JsonToken.END_ARRAY) {
                        return (int[]) intBuilderM65466f.m65619e(iArr, i4);
                    }
                    try {
                        if (jsonTokenMo62019j1 == JsonToken.VALUE_NUMBER_INT) {
                            iMo61990J = jsonParser.mo61990J();
                        } else if (jsonTokenMo62019j1 == JsonToken.VALUE_NULL) {
                            NullValueProvider nullValueProvider = this.f70704i;
                            if (nullValueProvider != null) {
                                nullValueProvider.getNullValue(deserializationContext);
                            } else {
                                m64260g0(deserializationContext);
                                iMo61990J = 0;
                            }
                        } else {
                            iMo61990J = m64242T(jsonParser, deserializationContext);
                        }
                        iArr[i4] = iMo61990J;
                        i4 = i3;
                    } catch (Exception e3) {
                        e = e3;
                        i4 = i3;
                        throw JsonMappingException.m63148t(e, iArr, intBuilderM65466f.m65618d() + i4);
                    }
                    if (i4 >= iArr.length) {
                        iArr = (int[]) intBuilderM65466f.m65617c(iArr, i4);
                        i4 = 0;
                    }
                    i3 = i4 + 1;
                } catch (Exception e4) {
                    e = e4;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers
        /* JADX INFO: renamed from: H0, reason: merged with bridge method [inline-methods] */
        public int[] mo64182C0(JsonParser jsonParser, DeserializationContext deserializationContext) {
            return new int[]{m64242T(jsonParser, deserializationContext)};
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @JacksonStdImpl
    static final class LongDeser extends PrimitiveArrayDeserializers<long[]> {

        /* JADX INFO: renamed from: j */
        public static final LongDeser f70706j = new LongDeser();

        public LongDeser() {
            super(long[].class);
        }

        protected LongDeser(LongDeser longDeser, NullValueProvider nullValueProvider, Boolean bool) {
            super(longDeser, nullValueProvider, bool);
        }

        @Override // com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers
        /* JADX INFO: renamed from: D0 */
        protected PrimitiveArrayDeserializers mo64183D0(NullValueProvider nullValueProvider, Boolean bool) {
            return new LongDeser(this, nullValueProvider, bool);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers
        /* JADX INFO: renamed from: E0, reason: merged with bridge method [inline-methods] */
        public long[] mo64184y0(long[] jArr, long[] jArr2) {
            int length = jArr.length;
            int length2 = jArr2.length;
            long[] jArrCopyOf = Arrays.copyOf(jArr, length + length2);
            System.arraycopy(jArr2, 0, jArrCopyOf, length, length2);
            return jArrCopyOf;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers
        /* JADX INFO: renamed from: F0, reason: merged with bridge method [inline-methods] */
        public long[] mo64185z0() {
            return new long[0];
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
        public long[] deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws JsonMappingException {
            long jMo61991K;
            int i3;
            if (!jsonParser.mo61999W0()) {
                return (long[]) m64181B0(jsonParser, deserializationContext);
            }
            ArrayBuilders.LongBuilder longBuilderM65467g = deserializationContext.m63045R().m65467g();
            long[] jArr = (long[]) longBuilderM65467g.m65620f();
            int i4 = 0;
            while (true) {
                try {
                    JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
                    if (jsonTokenMo62019j1 == JsonToken.END_ARRAY) {
                        return (long[]) longBuilderM65467g.m65619e(jArr, i4);
                    }
                    try {
                        if (jsonTokenMo62019j1 == JsonToken.VALUE_NUMBER_INT) {
                            jMo61991K = jsonParser.mo61991K();
                        } else if (jsonTokenMo62019j1 == JsonToken.VALUE_NULL) {
                            NullValueProvider nullValueProvider = this.f70704i;
                            if (nullValueProvider != null) {
                                nullValueProvider.getNullValue(deserializationContext);
                            } else {
                                m64260g0(deserializationContext);
                                jMo61991K = 0;
                            }
                        } else {
                            jMo61991K = m64248Z(jsonParser, deserializationContext);
                        }
                        jArr[i4] = jMo61991K;
                        i4 = i3;
                    } catch (Exception e3) {
                        e = e3;
                        i4 = i3;
                        throw JsonMappingException.m63148t(e, jArr, longBuilderM65467g.m65618d() + i4);
                    }
                    if (i4 >= jArr.length) {
                        jArr = (long[]) longBuilderM65467g.m65617c(jArr, i4);
                        i4 = 0;
                    }
                    i3 = i4 + 1;
                } catch (Exception e4) {
                    e = e4;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers
        /* JADX INFO: renamed from: H0, reason: merged with bridge method [inline-methods] */
        public long[] mo64182C0(JsonParser jsonParser, DeserializationContext deserializationContext) {
            return new long[]{m64248Z(jsonParser, deserializationContext)};
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @JacksonStdImpl
    static final class ShortDeser extends PrimitiveArrayDeserializers<short[]> {
        public ShortDeser() {
            super(short[].class);
        }

        protected ShortDeser(ShortDeser shortDeser, NullValueProvider nullValueProvider, Boolean bool) {
            super(shortDeser, nullValueProvider, bool);
        }

        @Override // com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers
        /* JADX INFO: renamed from: D0 */
        protected PrimitiveArrayDeserializers mo64183D0(NullValueProvider nullValueProvider, Boolean bool) {
            return new ShortDeser(this, nullValueProvider, bool);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers
        /* JADX INFO: renamed from: E0, reason: merged with bridge method [inline-methods] */
        public short[] mo64184y0(short[] sArr, short[] sArr2) {
            int length = sArr.length;
            int length2 = sArr2.length;
            short[] sArrCopyOf = Arrays.copyOf(sArr, length + length2);
            System.arraycopy(sArr2, 0, sArrCopyOf, length, length2);
            return sArrCopyOf;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers
        /* JADX INFO: renamed from: F0, reason: merged with bridge method [inline-methods] */
        public short[] mo64185z0() {
            return new short[0];
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
        public short[] deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws JsonMappingException {
            short sM64250b0;
            int i3;
            if (!jsonParser.mo61999W0()) {
                return (short[]) m64181B0(jsonParser, deserializationContext);
            }
            ArrayBuilders.ShortBuilder shortBuilderM65468h = deserializationContext.m63045R().m65468h();
            short[] sArr = (short[]) shortBuilderM65468h.m65620f();
            int i4 = 0;
            while (true) {
                try {
                    JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
                    if (jsonTokenMo62019j1 == JsonToken.END_ARRAY) {
                        return (short[]) shortBuilderM65468h.m65619e(sArr, i4);
                    }
                    try {
                        if (jsonTokenMo62019j1 == JsonToken.VALUE_NULL) {
                            NullValueProvider nullValueProvider = this.f70704i;
                            if (nullValueProvider != null) {
                                nullValueProvider.getNullValue(deserializationContext);
                            } else {
                                m64260g0(deserializationContext);
                                sM64250b0 = 0;
                            }
                        } else {
                            sM64250b0 = m64250b0(jsonParser, deserializationContext);
                        }
                        sArr[i4] = sM64250b0;
                        i4 = i3;
                    } catch (Exception e3) {
                        e = e3;
                        i4 = i3;
                        throw JsonMappingException.m63148t(e, sArr, shortBuilderM65468h.m65618d() + i4);
                    }
                    if (i4 >= sArr.length) {
                        sArr = (short[]) shortBuilderM65468h.m65617c(sArr, i4);
                        i4 = 0;
                    }
                    i3 = i4 + 1;
                } catch (Exception e4) {
                    e = e4;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers
        /* JADX INFO: renamed from: H0, reason: merged with bridge method [inline-methods] */
        public short[] mo64182C0(JsonParser jsonParser, DeserializationContext deserializationContext) {
            return new short[]{m64250b0(jsonParser, deserializationContext)};
        }
    }

    protected PrimitiveArrayDeserializers(PrimitiveArrayDeserializers primitiveArrayDeserializers, NullValueProvider nullValueProvider, Boolean bool) {
        super(primitiveArrayDeserializers.f70716b);
        this.f70702g = bool;
        this.f70704i = nullValueProvider;
    }

    protected PrimitiveArrayDeserializers(Class cls) {
        super(cls);
        this.f70702g = null;
        this.f70704i = null;
    }

    /* JADX INFO: renamed from: A0 */
    public static JsonDeserializer m64180A0(Class cls) {
        if (cls == Integer.TYPE) {
            return IntDeser.f70705j;
        }
        if (cls == Long.TYPE) {
            return LongDeser.f70706j;
        }
        if (cls == Byte.TYPE) {
            return new ByteDeser();
        }
        if (cls == Short.TYPE) {
            return new ShortDeser();
        }
        if (cls == Float.TYPE) {
            return new FloatDeser();
        }
        if (cls == Double.TYPE) {
            return new DoubleDeser();
        }
        if (cls == Boolean.TYPE) {
            return new BooleanDeser();
        }
        if (cls == Character.TYPE) {
            return new CharDeser();
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: B0 */
    protected Object m64181B0(JsonParser jsonParser, DeserializationContext deserializationContext) {
        if (jsonParser.mo61993L0(JsonToken.VALUE_STRING)) {
            return m64276r(jsonParser, deserializationContext);
        }
        Boolean bool = this.f70702g;
        return (bool == Boolean.TRUE || (bool == null && deserializationContext.m63081u0(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY))) ? mo64182C0(jsonParser, deserializationContext) : deserializationContext.m63069j0(this.f70716b, jsonParser);
    }

    /* JADX INFO: renamed from: C0 */
    protected abstract Object mo64182C0(JsonParser jsonParser, DeserializationContext deserializationContext);

    /* JADX INFO: renamed from: D0 */
    protected abstract PrimitiveArrayDeserializers mo64183D0(NullValueProvider nullValueProvider, Boolean bool);

    @Override // com.fasterxml.jackson.databind.deser.ContextualDeserializer
    /* JADX INFO: renamed from: a */
    public JsonDeserializer mo63554a(DeserializationContext deserializationContext, BeanProperty beanProperty) {
        NullValueProvider nullValueProviderM63993c;
        Boolean boolM64271n0 = m64271n0(deserializationContext, beanProperty, this.f70716b, JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY);
        Nulls nullsM64266k0 = m64266k0(deserializationContext, beanProperty);
        if (nullsM64266k0 == Nulls.SKIP) {
            nullValueProviderM63993c = NullsConstantProvider.m63990d();
        } else if (nullsM64266k0 == Nulls.FAIL) {
            nullValueProviderM63993c = beanProperty == null ? NullsFailProvider.m63993c(deserializationContext.m63017D(this.f70716b.getComponentType())) : NullsFailProvider.m63992b(beanProperty, beanProperty.getType().mo63127m());
        } else {
            nullValueProviderM63993c = null;
        }
        return (Objects.equals(boolM64271n0, this.f70702g) && nullValueProviderM63993c == this.f70704i) ? this : mo64183D0(nullValueProviderM63993c, boolM64271n0);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) {
        Object objDeserialize = deserialize(jsonParser, deserializationContext);
        return (obj == null || Array.getLength(obj) == 0) ? objDeserialize : mo64184y0(obj, objDeserialize);
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public Object deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, TypeDeserializer typeDeserializer) {
        return typeDeserializer.mo64783d(jsonParser, deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public AccessPattern getEmptyAccessPattern() {
        return AccessPattern.CONSTANT;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object getEmptyValue(DeserializationContext deserializationContext) {
        Object obj = this.f70703h;
        if (obj != null) {
            return obj;
        }
        Object objMo64185z0 = mo64185z0();
        this.f70703h = objMo64185z0;
        return objMo64185z0;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public LogicalType logicalType() {
        return LogicalType.Array;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Boolean supportsUpdate(DeserializationConfig deserializationConfig) {
        return Boolean.TRUE;
    }

    /* JADX INFO: renamed from: y0 */
    protected abstract Object mo64184y0(Object obj, Object obj2);

    /* JADX INFO: renamed from: z0 */
    protected abstract Object mo64185z0();
}
