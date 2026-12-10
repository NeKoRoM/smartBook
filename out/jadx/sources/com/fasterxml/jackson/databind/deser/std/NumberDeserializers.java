package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.p195io.NumberInput;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import com.fasterxml.jackson.databind.cfg.CoercionAction;
import com.fasterxml.jackson.databind.cfg.CoercionInputShape;
import com.fasterxml.jackson.databind.exc.MismatchedInputException;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.type.LogicalType;
import com.fasterxml.jackson.databind.util.AccessPattern;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.HashSet;

/* JADX INFO: loaded from: classes9.dex */
public class NumberDeserializers {

    /* JADX INFO: renamed from: a */
    private static final HashSet f70672a = new HashSet();

    /* JADX INFO: renamed from: com.fasterxml.jackson.databind.deser.std.NumberDeserializers$1 */
    /* JADX INFO: loaded from: classes13.dex */
    static /* synthetic */ class C94931 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f70673a;

        static {
            int[] iArr = new int[CoercionAction.values().length];
            f70673a = iArr;
            try {
                iArr[CoercionAction.Fail.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f70673a[CoercionAction.AsNull.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f70673a[CoercionAction.AsEmpty.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @JacksonStdImpl
    public static class BigDecimalDeserializer extends StdScalarDeserializer<BigDecimal> {

        /* JADX INFO: renamed from: g */
        public static final BigDecimalDeserializer f70674g = new BigDecimalDeserializer();

        public BigDecimalDeserializer() {
            super(BigDecimal.class);
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        public Object getEmptyValue(DeserializationContext deserializationContext) {
            return BigDecimal.ZERO;
        }

        @Override // com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
        public final LogicalType logicalType() {
            return LogicalType.Float;
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
        public BigDecimal deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
            String strM63021F;
            int iMo62017j = jsonParser.mo62017j();
            if (iMo62017j == 1) {
                strM63021F = deserializationContext.m63021F(jsonParser, this, this.f70716b);
            } else {
                if (iMo62017j == 3) {
                    return (BigDecimal) mo63645p(jsonParser, deserializationContext);
                }
                if (iMo62017j != 6) {
                    return (iMo62017j == 7 || iMo62017j == 8) ? jsonParser.mo62038u() : (BigDecimal) deserializationContext.m63067g0(m64278s0(deserializationContext), jsonParser);
                }
                strM63021F = jsonParser.mo62018j0();
            }
            CoercionAction coercionActionM64261i = m64261i(deserializationContext, strM63021F);
            if (coercionActionM64261i == CoercionAction.AsNull) {
                return getNullValue(deserializationContext);
            }
            if (coercionActionM64261i == CoercionAction.AsEmpty) {
                return (BigDecimal) getEmptyValue(deserializationContext);
            }
            String strTrim = strM63021F.trim();
            if (m64286x(strTrim)) {
                return getNullValue(deserializationContext);
            }
            try {
                return new BigDecimal(strTrim);
            } catch (IllegalArgumentException unused) {
                return (BigDecimal) deserializationContext.m63076q0(this.f70716b, strTrim, "not a valid representation", new Object[0]);
            }
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @JacksonStdImpl
    public static class BigIntegerDeserializer extends StdScalarDeserializer<BigInteger> {

        /* JADX INFO: renamed from: g */
        public static final BigIntegerDeserializer f70675g = new BigIntegerDeserializer();

        public BigIntegerDeserializer() {
            super(BigInteger.class);
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        public Object getEmptyValue(DeserializationContext deserializationContext) {
            return BigInteger.ZERO;
        }

        @Override // com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
        public final LogicalType logicalType() {
            return LogicalType.Integer;
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
        public BigInteger deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
            String strM63021F;
            if (jsonParser.mo61997V0()) {
                return jsonParser.mo62020k();
            }
            int iMo62017j = jsonParser.mo62017j();
            if (iMo62017j == 1) {
                strM63021F = deserializationContext.m63021F(jsonParser, this, this.f70716b);
            } else {
                if (iMo62017j == 3) {
                    return (BigInteger) mo63645p(jsonParser, deserializationContext);
                }
                if (iMo62017j != 6) {
                    if (iMo62017j != 8) {
                        return (BigInteger) deserializationContext.m63067g0(m64278s0(deserializationContext), jsonParser);
                    }
                    CoercionAction coercionActionM64259g = m64259g(jsonParser, deserializationContext, this.f70716b);
                    if (coercionActionM64259g == CoercionAction.AsNull) {
                        return getNullValue(deserializationContext);
                    }
                    return coercionActionM64259g == CoercionAction.AsEmpty ? (BigInteger) getEmptyValue(deserializationContext) : jsonParser.mo62038u().toBigInteger();
                }
                strM63021F = jsonParser.mo62018j0();
            }
            CoercionAction coercionActionM64261i = m64261i(deserializationContext, strM63021F);
            if (coercionActionM64261i == CoercionAction.AsNull) {
                return getNullValue(deserializationContext);
            }
            if (coercionActionM64261i == CoercionAction.AsEmpty) {
                return (BigInteger) getEmptyValue(deserializationContext);
            }
            String strTrim = strM63021F.trim();
            if (m64286x(strTrim)) {
                return getNullValue(deserializationContext);
            }
            try {
                return new BigInteger(strTrim);
            } catch (IllegalArgumentException unused) {
                return (BigInteger) deserializationContext.m63076q0(this.f70716b, strTrim, "not a valid representation", new Object[0]);
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @JacksonStdImpl
    public static final class BooleanDeserializer extends PrimitiveOrWrapperDeserializer<Boolean> {

        /* JADX INFO: renamed from: k */
        static final BooleanDeserializer f70676k = new BooleanDeserializer(Boolean.TYPE, Boolean.FALSE);

        /* JADX INFO: renamed from: l */
        static final BooleanDeserializer f70677l = new BooleanDeserializer(Boolean.class, null);

        public BooleanDeserializer(Class cls, Boolean bool) {
            super(cls, LogicalType.Boolean, bool, Boolean.FALSE);
        }

        @Override // com.fasterxml.jackson.databind.deser.std.NumberDeserializers.PrimitiveOrWrapperDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
        public /* bridge */ /* synthetic */ Object getEmptyValue(DeserializationContext deserializationContext) {
            return super.getEmptyValue(deserializationContext);
        }

        @Override // com.fasterxml.jackson.databind.deser.std.NumberDeserializers.PrimitiveOrWrapperDeserializer, com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
        public /* bridge */ /* synthetic */ AccessPattern getNullAccessPattern() {
            return super.getNullAccessPattern();
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
        public Boolean deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
            JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
            if (jsonTokenMo62014i == JsonToken.VALUE_TRUE) {
                return Boolean.TRUE;
            }
            if (jsonTokenMo62014i == JsonToken.VALUE_FALSE) {
                return Boolean.FALSE;
            }
            return this.f70694j ? Boolean.valueOf(m64234J(jsonParser, deserializationContext)) : m64233I(jsonParser, deserializationContext, this.f70716b);
        }

        @Override // com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer, com.fasterxml.jackson.databind.deser.std.StdDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
        /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
        public Boolean deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, TypeDeserializer typeDeserializer) {
            JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
            if (jsonTokenMo62014i == JsonToken.VALUE_TRUE) {
                return Boolean.TRUE;
            }
            if (jsonTokenMo62014i == JsonToken.VALUE_FALSE) {
                return Boolean.FALSE;
            }
            return this.f70694j ? Boolean.valueOf(m64234J(jsonParser, deserializationContext)) : m64233I(jsonParser, deserializationContext, this.f70716b);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @JacksonStdImpl
    public static class ByteDeserializer extends PrimitiveOrWrapperDeserializer<Byte> {

        /* JADX INFO: renamed from: k */
        static final ByteDeserializer f70678k = new ByteDeserializer(Byte.TYPE, (byte) 0);

        /* JADX INFO: renamed from: l */
        static final ByteDeserializer f70679l = new ByteDeserializer(Byte.class, null);

        public ByteDeserializer(Class cls, Byte b3) {
            super(cls, LogicalType.Integer, b3, (byte) 0);
        }

        @Override // com.fasterxml.jackson.databind.deser.std.NumberDeserializers.PrimitiveOrWrapperDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
        public /* bridge */ /* synthetic */ Object getEmptyValue(DeserializationContext deserializationContext) {
            return super.getEmptyValue(deserializationContext);
        }

        @Override // com.fasterxml.jackson.databind.deser.std.NumberDeserializers.PrimitiveOrWrapperDeserializer, com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
        public /* bridge */ /* synthetic */ AccessPattern getNullAccessPattern() {
            return super.getNullAccessPattern();
        }

        /* JADX INFO: renamed from: y0 */
        protected Byte m64161y0(JsonParser jsonParser, DeserializationContext deserializationContext) {
            String strM63021F;
            int iMo62017j = jsonParser.mo62017j();
            if (iMo62017j == 1) {
                strM63021F = deserializationContext.m63021F(jsonParser, this, this.f70716b);
            } else {
                if (iMo62017j == 3) {
                    return (Byte) mo63645p(jsonParser, deserializationContext);
                }
                if (iMo62017j == 11) {
                    return (Byte) getNullValue(deserializationContext);
                }
                if (iMo62017j != 6) {
                    if (iMo62017j == 7) {
                        return Byte.valueOf(jsonParser.mo62027n());
                    }
                    if (iMo62017j != 8) {
                        return (Byte) deserializationContext.m63067g0(m64278s0(deserializationContext), jsonParser);
                    }
                    CoercionAction coercionActionM64259g = m64259g(jsonParser, deserializationContext, this.f70716b);
                    if (coercionActionM64259g == CoercionAction.AsNull) {
                        return (Byte) getNullValue(deserializationContext);
                    }
                    return coercionActionM64259g == CoercionAction.AsEmpty ? (Byte) getEmptyValue(deserializationContext) : Byte.valueOf(jsonParser.mo62027n());
                }
                strM63021F = jsonParser.mo62018j0();
            }
            CoercionAction coercionActionM64261i = m64261i(deserializationContext, strM63021F);
            if (coercionActionM64261i == CoercionAction.AsNull) {
                return (Byte) getNullValue(deserializationContext);
            }
            if (coercionActionM64261i == CoercionAction.AsEmpty) {
                return (Byte) getEmptyValue(deserializationContext);
            }
            String strTrim = strM63021F.trim();
            if (m64265k(deserializationContext, strTrim)) {
                return (Byte) getNullValue(deserializationContext);
            }
            try {
                int iM62298i = NumberInput.m62298i(strTrim);
                return m64251c(iM62298i) ? (Byte) deserializationContext.m63076q0(this.f70716b, strTrim, "overflow, value cannot be represented as 8-bit value", new Object[0]) : Byte.valueOf((byte) iM62298i);
            } catch (IllegalArgumentException unused) {
                return (Byte) deserializationContext.m63076q0(this.f70716b, strTrim, "not a valid Byte value", new Object[0]);
            }
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
        public Byte deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
            if (jsonParser.mo61997V0()) {
                return Byte.valueOf(jsonParser.mo62027n());
            }
            return this.f70694j ? Byte.valueOf(m64235K(jsonParser, deserializationContext)) : m64161y0(jsonParser, deserializationContext);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @JacksonStdImpl
    public static class CharacterDeserializer extends PrimitiveOrWrapperDeserializer<Character> {

        /* JADX INFO: renamed from: k */
        static final CharacterDeserializer f70680k = new CharacterDeserializer(Character.TYPE, 0);

        /* JADX INFO: renamed from: l */
        static final CharacterDeserializer f70681l = new CharacterDeserializer(Character.class, null);

        public CharacterDeserializer(Class cls, Character ch) {
            super(cls, LogicalType.Integer, ch, (char) 0);
        }

        @Override // com.fasterxml.jackson.databind.deser.std.NumberDeserializers.PrimitiveOrWrapperDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
        public /* bridge */ /* synthetic */ Object getEmptyValue(DeserializationContext deserializationContext) {
            return super.getEmptyValue(deserializationContext);
        }

        @Override // com.fasterxml.jackson.databind.deser.std.NumberDeserializers.PrimitiveOrWrapperDeserializer, com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
        public /* bridge */ /* synthetic */ AccessPattern getNullAccessPattern() {
            return super.getNullAccessPattern();
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
        public Character deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws MismatchedInputException {
            String strM63021F;
            int iMo62017j = jsonParser.mo62017j();
            if (iMo62017j == 1) {
                strM63021F = deserializationContext.m63021F(jsonParser, this, this.f70716b);
            } else {
                if (iMo62017j == 3) {
                    return (Character) mo63645p(jsonParser, deserializationContext);
                }
                if (iMo62017j == 11) {
                    if (this.f70694j) {
                        m64260g0(deserializationContext);
                    }
                    return (Character) getNullValue(deserializationContext);
                }
                if (iMo62017j != 6) {
                    if (iMo62017j != 7) {
                        return (Character) deserializationContext.m63067g0(m64278s0(deserializationContext), jsonParser);
                    }
                    CoercionAction coercionActionM63025H = deserializationContext.m63025H(logicalType(), this.f70716b, CoercionInputShape.Integer);
                    int i3 = C94931.f70673a[coercionActionM63025H.ordinal()];
                    if (i3 == 1) {
                        m64253d(deserializationContext, coercionActionM63025H, this.f70716b, jsonParser.mo61998W(), "Integer value (" + jsonParser.mo62018j0() + ")");
                    } else if (i3 != 2) {
                        if (i3 == 3) {
                            return (Character) getEmptyValue(deserializationContext);
                        }
                        int iMo61990J = jsonParser.mo61990J();
                        return (iMo61990J < 0 || iMo61990J > 65535) ? (Character) deserializationContext.m63075p0(handledType(), Integer.valueOf(iMo61990J), "value outside valid Character range (0x0000 - 0xFFFF)", new Object[0]) : Character.valueOf((char) iMo61990J);
                    }
                    return (Character) getNullValue(deserializationContext);
                }
                strM63021F = jsonParser.mo62018j0();
            }
            if (strM63021F.length() == 1) {
                return Character.valueOf(strM63021F.charAt(0));
            }
            CoercionAction coercionActionM64261i = m64261i(deserializationContext, strM63021F);
            if (coercionActionM64261i == CoercionAction.AsNull) {
                return (Character) getNullValue(deserializationContext);
            }
            if (coercionActionM64261i == CoercionAction.AsEmpty) {
                return (Character) getEmptyValue(deserializationContext);
            }
            String strTrim = strM63021F.trim();
            return m64265k(deserializationContext, strTrim) ? (Character) getNullValue(deserializationContext) : (Character) deserializationContext.m63076q0(handledType(), strTrim, "Expected either Integer value code or 1-character String", new Object[0]);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @JacksonStdImpl
    public static class DoubleDeserializer extends PrimitiveOrWrapperDeserializer<Double> {

        /* JADX INFO: renamed from: k */
        static final DoubleDeserializer f70682k = new DoubleDeserializer(Double.TYPE, Double.valueOf(0.0d));

        /* JADX INFO: renamed from: l */
        static final DoubleDeserializer f70683l = new DoubleDeserializer(Double.class, null);

        public DoubleDeserializer(Class cls, Double d3) {
            super(cls, LogicalType.Float, d3, Double.valueOf(0.0d));
        }

        @Override // com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer, com.fasterxml.jackson.databind.deser.std.StdDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
        /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
        public Double deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, TypeDeserializer typeDeserializer) {
            if (jsonParser.mo61993L0(JsonToken.VALUE_NUMBER_FLOAT)) {
                return Double.valueOf(jsonParser.mo62039v());
            }
            return this.f70694j ? Double.valueOf(m64238P(jsonParser, deserializationContext)) : m64165y0(jsonParser, deserializationContext);
        }

        @Override // com.fasterxml.jackson.databind.deser.std.NumberDeserializers.PrimitiveOrWrapperDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
        public /* bridge */ /* synthetic */ Object getEmptyValue(DeserializationContext deserializationContext) {
            return super.getEmptyValue(deserializationContext);
        }

        @Override // com.fasterxml.jackson.databind.deser.std.NumberDeserializers.PrimitiveOrWrapperDeserializer, com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
        public /* bridge */ /* synthetic */ AccessPattern getNullAccessPattern() {
            return super.getNullAccessPattern();
        }

        /* JADX INFO: renamed from: y0 */
        protected final Double m64165y0(JsonParser jsonParser, DeserializationContext deserializationContext) {
            String strM63021F;
            int iMo62017j = jsonParser.mo62017j();
            if (iMo62017j == 1) {
                strM63021F = deserializationContext.m63021F(jsonParser, this, this.f70716b);
            } else {
                if (iMo62017j == 3) {
                    return (Double) mo63645p(jsonParser, deserializationContext);
                }
                if (iMo62017j == 11) {
                    return (Double) getNullValue(deserializationContext);
                }
                if (iMo62017j != 6) {
                    return (iMo62017j == 7 || iMo62017j == 8) ? Double.valueOf(jsonParser.mo62039v()) : (Double) deserializationContext.m63067g0(m64278s0(deserializationContext), jsonParser);
                }
                strM63021F = jsonParser.mo62018j0();
            }
            Double dM64255e = m64255e(strM63021F);
            if (dM64255e != null) {
                return dM64255e;
            }
            CoercionAction coercionActionM64261i = m64261i(deserializationContext, strM63021F);
            if (coercionActionM64261i == CoercionAction.AsNull) {
                return (Double) getNullValue(deserializationContext);
            }
            if (coercionActionM64261i == CoercionAction.AsEmpty) {
                return (Double) getEmptyValue(deserializationContext);
            }
            String strTrim = strM63021F.trim();
            if (m64265k(deserializationContext, strTrim)) {
                return (Double) getNullValue(deserializationContext);
            }
            try {
                return Double.valueOf(StdDeserializer.m64224O(strTrim));
            } catch (IllegalArgumentException unused) {
                return (Double) deserializationContext.m63076q0(this.f70716b, strTrim, "not a valid `Double` value", new Object[0]);
            }
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
        public Double deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
            if (jsonParser.mo61993L0(JsonToken.VALUE_NUMBER_FLOAT)) {
                return Double.valueOf(jsonParser.mo62039v());
            }
            return this.f70694j ? Double.valueOf(m64238P(jsonParser, deserializationContext)) : m64165y0(jsonParser, deserializationContext);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @JacksonStdImpl
    public static class FloatDeserializer extends PrimitiveOrWrapperDeserializer<Float> {

        /* JADX INFO: renamed from: k */
        static final FloatDeserializer f70684k = new FloatDeserializer(Float.TYPE, Float.valueOf(0.0f));

        /* JADX INFO: renamed from: l */
        static final FloatDeserializer f70685l = new FloatDeserializer(Float.class, null);

        public FloatDeserializer(Class cls, Float f3) {
            super(cls, LogicalType.Float, f3, Float.valueOf(0.0f));
        }

        @Override // com.fasterxml.jackson.databind.deser.std.NumberDeserializers.PrimitiveOrWrapperDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
        public /* bridge */ /* synthetic */ Object getEmptyValue(DeserializationContext deserializationContext) {
            return super.getEmptyValue(deserializationContext);
        }

        @Override // com.fasterxml.jackson.databind.deser.std.NumberDeserializers.PrimitiveOrWrapperDeserializer, com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
        public /* bridge */ /* synthetic */ AccessPattern getNullAccessPattern() {
            return super.getNullAccessPattern();
        }

        /* JADX INFO: renamed from: y0 */
        protected final Float m64167y0(JsonParser jsonParser, DeserializationContext deserializationContext) {
            String strM63021F;
            int iMo62017j = jsonParser.mo62017j();
            if (iMo62017j == 1) {
                strM63021F = deserializationContext.m63021F(jsonParser, this, this.f70716b);
            } else {
                if (iMo62017j == 3) {
                    return (Float) mo63645p(jsonParser, deserializationContext);
                }
                if (iMo62017j == 11) {
                    return (Float) getNullValue(deserializationContext);
                }
                if (iMo62017j != 6) {
                    return (iMo62017j == 7 || iMo62017j == 8) ? Float.valueOf(jsonParser.mo62043x()) : (Float) deserializationContext.m63067g0(m64278s0(deserializationContext), jsonParser);
                }
                strM63021F = jsonParser.mo62018j0();
            }
            Float fM64257f = m64257f(strM63021F);
            if (fM64257f != null) {
                return fM64257f;
            }
            CoercionAction coercionActionM64261i = m64261i(deserializationContext, strM63021F);
            if (coercionActionM64261i == CoercionAction.AsNull) {
                return (Float) getNullValue(deserializationContext);
            }
            if (coercionActionM64261i == CoercionAction.AsEmpty) {
                return (Float) getEmptyValue(deserializationContext);
            }
            String strTrim = strM63021F.trim();
            if (m64265k(deserializationContext, strTrim)) {
                return (Float) getNullValue(deserializationContext);
            }
            try {
                return Float.valueOf(Float.parseFloat(strTrim));
            } catch (IllegalArgumentException unused) {
                return (Float) deserializationContext.m63076q0(this.f70716b, strTrim, "not a valid `Float` value", new Object[0]);
            }
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
        public Float deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
            if (jsonParser.mo61993L0(JsonToken.VALUE_NUMBER_FLOAT)) {
                return Float.valueOf(jsonParser.mo62043x());
            }
            return this.f70694j ? Float.valueOf(m64240R(jsonParser, deserializationContext)) : m64167y0(jsonParser, deserializationContext);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @JacksonStdImpl
    public static final class IntegerDeserializer extends PrimitiveOrWrapperDeserializer<Integer> {

        /* JADX INFO: renamed from: k */
        static final IntegerDeserializer f70686k = new IntegerDeserializer(Integer.TYPE, 0);

        /* JADX INFO: renamed from: l */
        static final IntegerDeserializer f70687l = new IntegerDeserializer(Integer.class, null);

        public IntegerDeserializer(Class cls, Integer num) {
            super(cls, LogicalType.Integer, num, 0);
        }

        @Override // com.fasterxml.jackson.databind.deser.std.NumberDeserializers.PrimitiveOrWrapperDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
        public /* bridge */ /* synthetic */ Object getEmptyValue(DeserializationContext deserializationContext) {
            return super.getEmptyValue(deserializationContext);
        }

        @Override // com.fasterxml.jackson.databind.deser.std.NumberDeserializers.PrimitiveOrWrapperDeserializer, com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
        public /* bridge */ /* synthetic */ AccessPattern getNullAccessPattern() {
            return super.getNullAccessPattern();
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        public boolean isCachable() {
            return true;
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
        public Integer deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
            if (jsonParser.mo61997V0()) {
                return Integer.valueOf(jsonParser.mo61990J());
            }
            return this.f70694j ? Integer.valueOf(m64242T(jsonParser, deserializationContext)) : m64244V(jsonParser, deserializationContext, Integer.class);
        }

        @Override // com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer, com.fasterxml.jackson.databind.deser.std.StdDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
        /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
        public Integer deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, TypeDeserializer typeDeserializer) {
            if (jsonParser.mo61997V0()) {
                return Integer.valueOf(jsonParser.mo61990J());
            }
            return this.f70694j ? Integer.valueOf(m64242T(jsonParser, deserializationContext)) : m64244V(jsonParser, deserializationContext, Integer.class);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @JacksonStdImpl
    public static final class LongDeserializer extends PrimitiveOrWrapperDeserializer<Long> {

        /* JADX INFO: renamed from: k */
        static final LongDeserializer f70688k = new LongDeserializer(Long.TYPE, 0L);

        /* JADX INFO: renamed from: l */
        static final LongDeserializer f70689l = new LongDeserializer(Long.class, null);

        public LongDeserializer(Class cls, Long l2) {
            super(cls, LogicalType.Integer, l2, 0L);
        }

        @Override // com.fasterxml.jackson.databind.deser.std.NumberDeserializers.PrimitiveOrWrapperDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
        public /* bridge */ /* synthetic */ Object getEmptyValue(DeserializationContext deserializationContext) {
            return super.getEmptyValue(deserializationContext);
        }

        @Override // com.fasterxml.jackson.databind.deser.std.NumberDeserializers.PrimitiveOrWrapperDeserializer, com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
        public /* bridge */ /* synthetic */ AccessPattern getNullAccessPattern() {
            return super.getNullAccessPattern();
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        public boolean isCachable() {
            return true;
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
        public Long deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
            if (jsonParser.mo61997V0()) {
                return Long.valueOf(jsonParser.mo61991K());
            }
            return this.f70694j ? Long.valueOf(m64248Z(jsonParser, deserializationContext)) : m64246X(jsonParser, deserializationContext, Long.class);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @JacksonStdImpl
    public static class NumberDeserializer extends StdScalarDeserializer<Object> {

        /* JADX INFO: renamed from: g */
        public static final NumberDeserializer f70690g = new NumberDeserializer();

        public NumberDeserializer() {
            super(Number.class);
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        public Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
            String strM63021F;
            int iMo62017j = jsonParser.mo62017j();
            if (iMo62017j == 1) {
                strM63021F = deserializationContext.m63021F(jsonParser, this, this.f70716b);
            } else {
                if (iMo62017j == 3) {
                    return mo63645p(jsonParser, deserializationContext);
                }
                if (iMo62017j != 6) {
                    if (iMo62017j == 7) {
                        return deserializationContext.m63077r0(StdDeserializer.f70714d) ? m64270n(jsonParser, deserializationContext) : jsonParser.mo61998W();
                    }
                    if (iMo62017j != 8) {
                        return deserializationContext.m63067g0(m64278s0(deserializationContext), jsonParser);
                    }
                    return (!deserializationContext.m63081u0(DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS) || jsonParser.mo62003Z0()) ? jsonParser.mo61998W() : jsonParser.mo62038u();
                }
                strM63021F = jsonParser.mo62018j0();
            }
            CoercionAction coercionActionM64261i = m64261i(deserializationContext, strM63021F);
            if (coercionActionM64261i == CoercionAction.AsNull) {
                return getNullValue(deserializationContext);
            }
            if (coercionActionM64261i == CoercionAction.AsEmpty) {
                return getEmptyValue(deserializationContext);
            }
            String strTrim = strM63021F.trim();
            if (m64286x(strTrim)) {
                return getNullValue(deserializationContext);
            }
            if (m64230E(strTrim)) {
                return Double.valueOf(Double.POSITIVE_INFINITY);
            }
            if (m64229D(strTrim)) {
                return Double.valueOf(Double.NEGATIVE_INFINITY);
            }
            if (m64228C(strTrim)) {
                return Double.valueOf(Double.NaN);
            }
            try {
                if (!m64227B(strTrim)) {
                    return deserializationContext.m63081u0(DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS) ? new BigDecimal(strTrim) : Double.valueOf(strTrim);
                }
                if (deserializationContext.m63081u0(DeserializationFeature.USE_BIG_INTEGER_FOR_INTS)) {
                    return new BigInteger(strTrim);
                }
                long j3 = Long.parseLong(strTrim);
                return (deserializationContext.m63081u0(DeserializationFeature.USE_LONG_FOR_INTS) || j3 > 2147483647L || j3 < -2147483648L) ? Long.valueOf(j3) : Integer.valueOf((int) j3);
            } catch (IllegalArgumentException unused) {
                return deserializationContext.m63076q0(this.f70716b, strTrim, "not a valid number", new Object[0]);
            }
        }

        @Override // com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer, com.fasterxml.jackson.databind.deser.std.StdDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
        public Object deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, TypeDeserializer typeDeserializer) {
            int iMo62017j = jsonParser.mo62017j();
            return (iMo62017j == 6 || iMo62017j == 7 || iMo62017j == 8) ? deserialize(jsonParser, deserializationContext) : typeDeserializer.mo64785f(jsonParser, deserializationContext);
        }

        @Override // com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
        public final LogicalType logicalType() {
            return LogicalType.Integer;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    protected static abstract class PrimitiveOrWrapperDeserializer<T> extends StdScalarDeserializer<T> {

        /* JADX INFO: renamed from: g */
        protected final LogicalType f70691g;

        /* JADX INFO: renamed from: h */
        protected final Object f70692h;

        /* JADX INFO: renamed from: i */
        protected final Object f70693i;

        /* JADX INFO: renamed from: j */
        protected final boolean f70694j;

        protected PrimitiveOrWrapperDeserializer(Class cls, LogicalType logicalType, Object obj, Object obj2) {
            super(cls);
            this.f70691g = logicalType;
            this.f70692h = obj;
            this.f70693i = obj2;
            this.f70694j = cls.isPrimitive();
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        public Object getEmptyValue(DeserializationContext deserializationContext) {
            return this.f70693i;
        }

        @Override // com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
        public AccessPattern getNullAccessPattern() {
            if (this.f70694j) {
                return AccessPattern.DYNAMIC;
            }
            return this.f70692h == null ? AccessPattern.ALWAYS_NULL : AccessPattern.CONSTANT;
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer, com.fasterxml.jackson.databind.deser.NullValueProvider
        public final Object getNullValue(DeserializationContext deserializationContext) throws MismatchedInputException {
            if (this.f70694j && deserializationContext.m63081u0(DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES)) {
                deserializationContext.m63028I0(this, "Cannot map `null` into type %s (set DeserializationConfig.DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES to 'false' to allow)", ClassUtil.m65522h(handledType()));
            }
            return this.f70692h;
        }

        @Override // com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
        public final LogicalType logicalType() {
            return this.f70691g;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @JacksonStdImpl
    public static class ShortDeserializer extends PrimitiveOrWrapperDeserializer<Short> {

        /* JADX INFO: renamed from: k */
        static final ShortDeserializer f70695k = new ShortDeserializer(Short.TYPE, 0);

        /* JADX INFO: renamed from: l */
        static final ShortDeserializer f70696l = new ShortDeserializer(Short.class, null);

        public ShortDeserializer(Class cls, Short sh) {
            super(cls, LogicalType.Integer, sh, (short) 0);
        }

        @Override // com.fasterxml.jackson.databind.deser.std.NumberDeserializers.PrimitiveOrWrapperDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
        public /* bridge */ /* synthetic */ Object getEmptyValue(DeserializationContext deserializationContext) {
            return super.getEmptyValue(deserializationContext);
        }

        @Override // com.fasterxml.jackson.databind.deser.std.NumberDeserializers.PrimitiveOrWrapperDeserializer, com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
        public /* bridge */ /* synthetic */ AccessPattern getNullAccessPattern() {
            return super.getNullAccessPattern();
        }

        /* JADX INFO: renamed from: y0 */
        protected Short m64172y0(JsonParser jsonParser, DeserializationContext deserializationContext) {
            String strM63021F;
            int iMo62017j = jsonParser.mo62017j();
            if (iMo62017j == 1) {
                strM63021F = deserializationContext.m63021F(jsonParser, this, this.f70716b);
            } else {
                if (iMo62017j == 3) {
                    return (Short) mo63645p(jsonParser, deserializationContext);
                }
                if (iMo62017j == 11) {
                    return (Short) getNullValue(deserializationContext);
                }
                if (iMo62017j != 6) {
                    if (iMo62017j == 7) {
                        return Short.valueOf(jsonParser.mo62015i0());
                    }
                    if (iMo62017j != 8) {
                        return (Short) deserializationContext.m63067g0(m64278s0(deserializationContext), jsonParser);
                    }
                    CoercionAction coercionActionM64259g = m64259g(jsonParser, deserializationContext, this.f70716b);
                    if (coercionActionM64259g == CoercionAction.AsNull) {
                        return (Short) getNullValue(deserializationContext);
                    }
                    return coercionActionM64259g == CoercionAction.AsEmpty ? (Short) getEmptyValue(deserializationContext) : Short.valueOf(jsonParser.mo62015i0());
                }
                strM63021F = jsonParser.mo62018j0();
            }
            CoercionAction coercionActionM64261i = m64261i(deserializationContext, strM63021F);
            if (coercionActionM64261i == CoercionAction.AsNull) {
                return (Short) getNullValue(deserializationContext);
            }
            if (coercionActionM64261i == CoercionAction.AsEmpty) {
                return (Short) getEmptyValue(deserializationContext);
            }
            String strTrim = strM63021F.trim();
            if (m64265k(deserializationContext, strTrim)) {
                return (Short) getNullValue(deserializationContext);
            }
            try {
                int iM62298i = NumberInput.m62298i(strTrim);
                return m64256e0(iM62298i) ? (Short) deserializationContext.m63076q0(this.f70716b, strTrim, "overflow, value cannot be represented as 16-bit value", new Object[0]) : Short.valueOf((short) iM62298i);
            } catch (IllegalArgumentException unused) {
                return (Short) deserializationContext.m63076q0(this.f70716b, strTrim, "not a valid Short value", new Object[0]);
            }
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
        public Short deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
            if (jsonParser.mo61997V0()) {
                return Short.valueOf(jsonParser.mo62015i0());
            }
            return this.f70694j ? Short.valueOf(m64250b0(jsonParser, deserializationContext)) : m64172y0(jsonParser, deserializationContext);
        }
    }

    static {
        Class[] clsArr = {Boolean.class, Byte.class, Short.class, Character.class, Integer.class, Long.class, Float.class, Double.class, Number.class, BigDecimal.class, BigInteger.class};
        for (int i3 = 0; i3 < 11; i3++) {
            f70672a.add(clsArr[i3].getName());
        }
    }

    /* JADX INFO: renamed from: a */
    public static JsonDeserializer m64156a(Class cls, String str) {
        if (cls.isPrimitive()) {
            if (cls == Integer.TYPE) {
                return IntegerDeserializer.f70686k;
            }
            if (cls == Boolean.TYPE) {
                return BooleanDeserializer.f70676k;
            }
            if (cls == Long.TYPE) {
                return LongDeserializer.f70688k;
            }
            if (cls == Double.TYPE) {
                return DoubleDeserializer.f70682k;
            }
            if (cls == Character.TYPE) {
                return CharacterDeserializer.f70680k;
            }
            if (cls == Byte.TYPE) {
                return ByteDeserializer.f70678k;
            }
            if (cls == Short.TYPE) {
                return ShortDeserializer.f70695k;
            }
            if (cls == Float.TYPE) {
                return FloatDeserializer.f70684k;
            }
            if (cls == Void.TYPE) {
                return NullifyingDeserializer.f70671g;
            }
        } else {
            if (!f70672a.contains(str)) {
                return null;
            }
            if (cls == Integer.class) {
                return IntegerDeserializer.f70687l;
            }
            if (cls == Boolean.class) {
                return BooleanDeserializer.f70677l;
            }
            if (cls == Long.class) {
                return LongDeserializer.f70689l;
            }
            if (cls == Double.class) {
                return DoubleDeserializer.f70683l;
            }
            if (cls == Character.class) {
                return CharacterDeserializer.f70681l;
            }
            if (cls == Byte.class) {
                return ByteDeserializer.f70679l;
            }
            if (cls == Short.class) {
                return ShortDeserializer.f70696l;
            }
            if (cls == Float.class) {
                return FloatDeserializer.f70685l;
            }
            if (cls == Number.class) {
                return NumberDeserializer.f70690g;
            }
            if (cls == BigDecimal.class) {
                return BigDecimalDeserializer.f70674g;
            }
            if (cls == BigInteger.class) {
                return BigIntegerDeserializer.f70675g;
            }
        }
        throw new IllegalArgumentException("Internal error: can't find deserializer for " + cls.getName());
    }
}
