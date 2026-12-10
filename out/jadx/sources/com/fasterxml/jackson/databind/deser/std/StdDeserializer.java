package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.Nulls;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.StreamReadCapability;
import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.core.p195io.NumberInput;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.KeyDeserializer;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.PropertyMetadata;
import com.fasterxml.jackson.databind.cfg.CoercionAction;
import com.fasterxml.jackson.databind.cfg.CoercionInputShape;
import com.fasterxml.jackson.databind.deser.BeanDeserializerBase;
import com.fasterxml.jackson.databind.deser.NullValueProvider;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.deser.ValueInstantiator;
import com.fasterxml.jackson.databind.deser.impl.NullsAsEmptyProvider;
import com.fasterxml.jackson.databind.deser.impl.NullsConstantProvider;
import com.fasterxml.jackson.databind.deser.impl.NullsFailProvider;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import com.fasterxml.jackson.databind.exc.MismatchedInputException;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.type.LogicalType;
import com.fasterxml.jackson.databind.util.AccessPattern;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.Converter;
import com.json.mediationsdk.metadata.C13781a;
import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public abstract class StdDeserializer<T> extends JsonDeserializer<T> implements Serializable, ValueInstantiator.Gettable {

    /* JADX INFO: renamed from: d */
    protected static final int f70714d = DeserializationFeature.USE_BIG_INTEGER_FOR_INTS.mo63092a() | DeserializationFeature.USE_LONG_FOR_INTS.mo63092a();

    /* JADX INFO: renamed from: f */
    protected static final int f70715f = DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS.mo63092a() | DeserializationFeature.ACCEPT_EMPTY_ARRAY_AS_NULL_OBJECT.mo63092a();

    /* JADX INFO: renamed from: b */
    protected final Class f70716b;

    /* JADX INFO: renamed from: c */
    protected final JavaType f70717c;

    /* JADX INFO: renamed from: com.fasterxml.jackson.databind.deser.std.StdDeserializer$1 */
    /* JADX INFO: loaded from: classes8.dex */
    static /* synthetic */ class C94941 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f70718a;

        static {
            int[] iArr = new int[CoercionAction.values().length];
            f70718a = iArr;
            try {
                iArr[CoercionAction.AsEmpty.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f70718a[CoercionAction.AsNull.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f70718a[CoercionAction.TryConvert.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f70718a[CoercionAction.Fail.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    protected StdDeserializer(JavaType javaType) {
        this.f70716b = javaType == null ? Object.class : javaType.m63133s();
        this.f70717c = javaType;
    }

    protected StdDeserializer(StdDeserializer stdDeserializer) {
        this.f70716b = stdDeserializer.f70716b;
        this.f70717c = stdDeserializer.f70717c;
    }

    protected StdDeserializer(Class cls) {
        this.f70716b = cls;
        this.f70717c = null;
    }

    /* JADX INFO: renamed from: G */
    protected static final boolean m64223G(Object obj, Object obj2) {
        return (obj == null || obj2 == null) ? false : true;
    }

    /* JADX INFO: renamed from: O */
    protected static final double m64224O(String str) {
        if ("2.2250738585072012e-308".equals(str)) {
            return Double.MIN_NORMAL;
        }
        return Double.parseDouble(str);
    }

    /* JADX INFO: renamed from: z */
    protected static final boolean m64225z(String str) {
        int length = str.length();
        for (int i3 = 0; i3 < length; i3++) {
            if (str.charAt(i3) > ' ') {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: A */
    protected boolean m64226A(String str) {
        char cCharAt = str.charAt(0);
        if (cCharAt == 'f') {
            return "false".equals(str);
        }
        if (cCharAt == 'F') {
            return "FALSE".equals(str) || "False".equals(str);
        }
        return false;
    }

    /* JADX INFO: renamed from: B */
    protected final boolean m64227B(String str) {
        int i3;
        int length = str.length();
        if (length <= 0) {
            return false;
        }
        char cCharAt = str.charAt(0);
        if (cCharAt != '-' && cCharAt != '+') {
            i3 = 0;
        } else {
            if (length == 1) {
                return false;
            }
            i3 = 1;
        }
        while (i3 < length) {
            char cCharAt2 = str.charAt(i3);
            if (cCharAt2 > '9' || cCharAt2 < '0') {
                return false;
            }
            i3++;
        }
        return true;
    }

    /* JADX INFO: renamed from: C */
    protected final boolean m64228C(String str) {
        return "NaN".equals(str);
    }

    /* JADX INFO: renamed from: D */
    protected final boolean m64229D(String str) {
        return "-Infinity".equals(str) || "-INF".equals(str);
    }

    /* JADX INFO: renamed from: E */
    protected final boolean m64230E(String str) {
        return "Infinity".equals(str) || "INF".equals(str);
    }

    /* JADX INFO: renamed from: F */
    protected boolean m64231F(String str) {
        char cCharAt = str.charAt(0);
        if (cCharAt == 't') {
            return C13781a.f101796g.equals(str);
        }
        if (cCharAt == 'T') {
            return "TRUE".equals(str) || "True".equals(str);
        }
        return false;
    }

    /* JADX INFO: renamed from: H */
    protected Number m64232H(Number number) {
        if (number == null) {
            return 0;
        }
        return number;
    }

    /* JADX INFO: renamed from: I */
    protected final Boolean m64233I(JsonParser jsonParser, DeserializationContext deserializationContext, Class cls) throws MismatchedInputException {
        String strM63021F;
        int iMo62017j = jsonParser.mo62017j();
        if (iMo62017j == 1) {
            strM63021F = deserializationContext.m63021F(jsonParser, this, cls);
        } else {
            if (iMo62017j == 3) {
                return (Boolean) mo63645p(jsonParser, deserializationContext);
            }
            if (iMo62017j != 6) {
                if (iMo62017j == 7) {
                    return m64268m(jsonParser, deserializationContext, cls);
                }
                switch (iMo62017j) {
                    case 9:
                        return Boolean.TRUE;
                    case 10:
                        return Boolean.FALSE;
                    case 11:
                        return null;
                    default:
                        return (Boolean) deserializationContext.m63069j0(cls, jsonParser);
                }
            }
            strM63021F = jsonParser.mo62018j0();
        }
        CoercionAction coercionActionM64263j = m64263j(deserializationContext, strM63021F, LogicalType.Boolean, cls);
        if (coercionActionM64263j == CoercionAction.AsNull) {
            return null;
        }
        if (coercionActionM64263j == CoercionAction.AsEmpty) {
            return Boolean.FALSE;
        }
        String strTrim = strM63021F.trim();
        int length = strTrim.length();
        if (length == 4) {
            if (m64231F(strTrim)) {
                return Boolean.TRUE;
            }
        } else if (length == 5 && m64226A(strTrim)) {
            return Boolean.FALSE;
        }
        if (m64265k(deserializationContext, strTrim)) {
            return null;
        }
        return (Boolean) deserializationContext.m63076q0(cls, strTrim, "only \"true\" or \"false\" recognized", new Object[0]);
    }

    /* JADX INFO: renamed from: J */
    protected final boolean m64234J(JsonParser jsonParser, DeserializationContext deserializationContext) throws JsonMappingException {
        String strM63021F;
        int iMo62017j = jsonParser.mo62017j();
        if (iMo62017j != 1) {
            if (iMo62017j != 3) {
                if (iMo62017j == 6) {
                    strM63021F = jsonParser.mo62018j0();
                } else {
                    if (iMo62017j == 7) {
                        return Boolean.TRUE.equals(m64268m(jsonParser, deserializationContext, Boolean.TYPE));
                    }
                    switch (iMo62017j) {
                        case 9:
                            return true;
                        case 11:
                            m64260g0(deserializationContext);
                        case 10:
                            return false;
                    }
                }
            } else if (deserializationContext.m63081u0(DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS)) {
                if (jsonParser.mo62019j1() == JsonToken.START_ARRAY) {
                    return ((Boolean) m64282u0(jsonParser, deserializationContext)).booleanValue();
                }
                boolean zM64234J = m64234J(jsonParser, deserializationContext);
                m64258f0(jsonParser, deserializationContext);
                return zM64234J;
            }
            return ((Boolean) deserializationContext.m63069j0(Boolean.TYPE, jsonParser)).booleanValue();
        }
        strM63021F = deserializationContext.m63021F(jsonParser, this, Boolean.TYPE);
        LogicalType logicalType = LogicalType.Boolean;
        Class cls = Boolean.TYPE;
        CoercionAction coercionActionM64263j = m64263j(deserializationContext, strM63021F, logicalType, cls);
        if (coercionActionM64263j == CoercionAction.AsNull) {
            m64260g0(deserializationContext);
            return false;
        }
        if (coercionActionM64263j == CoercionAction.AsEmpty) {
            return false;
        }
        String strTrim = strM63021F.trim();
        int length = strTrim.length();
        if (length == 4) {
            if (m64231F(strTrim)) {
                return true;
            }
        } else if (length == 5 && m64226A(strTrim)) {
            return false;
        }
        if (m64286x(strTrim)) {
            m64262i0(deserializationContext, strTrim);
            return false;
        }
        return Boolean.TRUE.equals((Boolean) deserializationContext.m63076q0(cls, strTrim, "only \"true\"/\"True\"/\"TRUE\" or \"false\"/\"False\"/\"FALSE\" recognized", new Object[0]));
    }

    /* JADX INFO: renamed from: K */
    protected final byte m64235K(JsonParser jsonParser, DeserializationContext deserializationContext) throws JsonMappingException {
        String strM63021F;
        int iMo62017j = jsonParser.mo62017j();
        if (iMo62017j != 1) {
            if (iMo62017j != 3) {
                if (iMo62017j == 11) {
                    m64260g0(deserializationContext);
                    return (byte) 0;
                }
                if (iMo62017j == 6) {
                    strM63021F = jsonParser.mo62018j0();
                } else {
                    if (iMo62017j == 7) {
                        return jsonParser.mo62027n();
                    }
                    if (iMo62017j == 8) {
                        CoercionAction coercionActionM64259g = m64259g(jsonParser, deserializationContext, Byte.TYPE);
                        if (coercionActionM64259g == CoercionAction.AsNull || coercionActionM64259g == CoercionAction.AsEmpty) {
                            return (byte) 0;
                        }
                        return jsonParser.mo62027n();
                    }
                }
            } else if (deserializationContext.m63081u0(DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS)) {
                if (jsonParser.mo62019j1() == JsonToken.START_ARRAY) {
                    return ((Byte) m64282u0(jsonParser, deserializationContext)).byteValue();
                }
                byte bM64235K = m64235K(jsonParser, deserializationContext);
                m64258f0(jsonParser, deserializationContext);
                return bM64235K;
            }
            return ((Byte) deserializationContext.m63067g0(deserializationContext.m63017D(Byte.TYPE), jsonParser)).byteValue();
        }
        strM63021F = deserializationContext.m63021F(jsonParser, this, Byte.TYPE);
        CoercionAction coercionActionM64263j = m64263j(deserializationContext, strM63021F, LogicalType.Integer, Byte.TYPE);
        if (coercionActionM64263j == CoercionAction.AsNull) {
            m64260g0(deserializationContext);
            return (byte) 0;
        }
        if (coercionActionM64263j == CoercionAction.AsEmpty) {
            return (byte) 0;
        }
        String strTrim = strM63021F.trim();
        if (m64286x(strTrim)) {
            m64262i0(deserializationContext, strTrim);
            return (byte) 0;
        }
        try {
            int iM62298i = NumberInput.m62298i(strTrim);
            return m64251c(iM62298i) ? ((Byte) deserializationContext.m63076q0(this.f70716b, strTrim, "overflow, value cannot be represented as 8-bit value", new Object[0])).byteValue() : (byte) iM62298i;
        } catch (IllegalArgumentException unused) {
            return ((Byte) deserializationContext.m63076q0(this.f70716b, strTrim, "not a valid `byte` value", new Object[0])).byteValue();
        }
    }

    /* JADX INFO: renamed from: L */
    protected Date mo64081L(JsonParser jsonParser, DeserializationContext deserializationContext) {
        String strM63021F;
        long jLongValue;
        int iMo62017j = jsonParser.mo62017j();
        if (iMo62017j == 1) {
            strM63021F = deserializationContext.m63021F(jsonParser, this, this.f70716b);
        } else {
            if (iMo62017j == 3) {
                return m64237N(jsonParser, deserializationContext);
            }
            if (iMo62017j == 11) {
                return (Date) getNullValue(deserializationContext);
            }
            if (iMo62017j != 6) {
                if (iMo62017j != 7) {
                    return (Date) deserializationContext.m63069j0(this.f70716b, jsonParser);
                }
                try {
                    jLongValue = jsonParser.mo61991K();
                } catch (StreamReadException unused) {
                    jLongValue = ((Number) deserializationContext.m63075p0(this.f70716b, jsonParser.mo61998W(), "not a valid 64-bit `long` for creating `java.util.Date`", new Object[0])).longValue();
                }
                return new Date(jLongValue);
            }
            strM63021F = jsonParser.mo62018j0();
        }
        return m64236M(strM63021F.trim(), deserializationContext);
    }

    /* JADX INFO: renamed from: M */
    protected Date m64236M(String str, DeserializationContext deserializationContext) {
        try {
            if (str.isEmpty()) {
                if (C94941.f70718a[m64261i(deserializationContext, str).ordinal()] != 1) {
                    return null;
                }
                return new Date(0L);
            }
            if (m64286x(str)) {
                return null;
            }
            return deserializationContext.m63091z0(str);
        } catch (IllegalArgumentException e3) {
            return (Date) deserializationContext.m63076q0(this.f70716b, str, "not a valid representation (error: %s)", ClassUtil.m65536o(e3));
        }
    }

    /* JADX INFO: renamed from: N */
    protected Date m64237N(JsonParser jsonParser, DeserializationContext deserializationContext) throws JsonMappingException {
        CoercionAction coercionActionM64281u = m64281u(deserializationContext);
        boolean zM63081u0 = deserializationContext.m63081u0(DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS);
        if (zM63081u0 || coercionActionM64281u != CoercionAction.Fail) {
            JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
            if (jsonTokenMo62019j1 == JsonToken.END_ARRAY) {
                int i3 = C94941.f70718a[coercionActionM64281u.ordinal()];
                if (i3 == 1) {
                    return (Date) getEmptyValue(deserializationContext);
                }
                if (i3 == 2 || i3 == 3) {
                    return (Date) getNullValue(deserializationContext);
                }
            } else if (zM63081u0) {
                if (jsonTokenMo62019j1 == JsonToken.START_ARRAY) {
                    return (Date) m64282u0(jsonParser, deserializationContext);
                }
                Date dateMo64081L = mo64081L(jsonParser, deserializationContext);
                m64258f0(jsonParser, deserializationContext);
                return dateMo64081L;
            }
        }
        return (Date) deserializationContext.m63070k0(this.f70716b, JsonToken.START_ARRAY, jsonParser, null, new Object[0]);
    }

    /* JADX INFO: renamed from: P */
    protected final double m64238P(JsonParser jsonParser, DeserializationContext deserializationContext) throws JsonMappingException {
        String strM63021F;
        int iMo62017j = jsonParser.mo62017j();
        if (iMo62017j != 1) {
            if (iMo62017j != 3) {
                if (iMo62017j == 11) {
                    m64260g0(deserializationContext);
                    return 0.0d;
                }
                if (iMo62017j == 6) {
                    strM63021F = jsonParser.mo62018j0();
                } else if (iMo62017j == 7 || iMo62017j == 8) {
                    return jsonParser.mo62039v();
                }
            } else if (deserializationContext.m63081u0(DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS)) {
                if (jsonParser.mo62019j1() == JsonToken.START_ARRAY) {
                    return ((Double) m64282u0(jsonParser, deserializationContext)).doubleValue();
                }
                double dM64238P = m64238P(jsonParser, deserializationContext);
                m64258f0(jsonParser, deserializationContext);
                return dM64238P;
            }
            return ((Number) deserializationContext.m63069j0(Double.TYPE, jsonParser)).doubleValue();
        }
        strM63021F = deserializationContext.m63021F(jsonParser, this, Double.TYPE);
        Double dM64255e = m64255e(strM63021F);
        if (dM64255e != null) {
            return dM64255e.doubleValue();
        }
        CoercionAction coercionActionM64263j = m64263j(deserializationContext, strM63021F, LogicalType.Integer, Double.TYPE);
        if (coercionActionM64263j == CoercionAction.AsNull) {
            m64260g0(deserializationContext);
            return 0.0d;
        }
        if (coercionActionM64263j == CoercionAction.AsEmpty) {
            return 0.0d;
        }
        String strTrim = strM63021F.trim();
        if (!m64286x(strTrim)) {
            return m64239Q(deserializationContext, strTrim);
        }
        m64262i0(deserializationContext, strTrim);
        return 0.0d;
    }

    /* JADX INFO: renamed from: Q */
    protected final double m64239Q(DeserializationContext deserializationContext, String str) {
        try {
            return m64224O(str);
        } catch (IllegalArgumentException unused) {
            return m64232H((Number) deserializationContext.m63076q0(Double.TYPE, str, "not a valid `double` value (as String to convert)", new Object[0])).doubleValue();
        }
    }

    /* JADX INFO: renamed from: R */
    protected final float m64240R(JsonParser jsonParser, DeserializationContext deserializationContext) throws JsonMappingException {
        String strM63021F;
        int iMo62017j = jsonParser.mo62017j();
        if (iMo62017j != 1) {
            if (iMo62017j != 3) {
                if (iMo62017j == 11) {
                    m64260g0(deserializationContext);
                    return 0.0f;
                }
                if (iMo62017j == 6) {
                    strM63021F = jsonParser.mo62018j0();
                } else if (iMo62017j == 7 || iMo62017j == 8) {
                    return jsonParser.mo62043x();
                }
            } else if (deserializationContext.m63081u0(DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS)) {
                if (jsonParser.mo62019j1() == JsonToken.START_ARRAY) {
                    return ((Float) m64282u0(jsonParser, deserializationContext)).floatValue();
                }
                float fM64240R = m64240R(jsonParser, deserializationContext);
                m64258f0(jsonParser, deserializationContext);
                return fM64240R;
            }
            return ((Number) deserializationContext.m63069j0(Float.TYPE, jsonParser)).floatValue();
        }
        strM63021F = deserializationContext.m63021F(jsonParser, this, Float.TYPE);
        Float fM64257f = m64257f(strM63021F);
        if (fM64257f != null) {
            return fM64257f.floatValue();
        }
        CoercionAction coercionActionM64263j = m64263j(deserializationContext, strM63021F, LogicalType.Integer, Float.TYPE);
        if (coercionActionM64263j == CoercionAction.AsNull) {
            m64260g0(deserializationContext);
            return 0.0f;
        }
        if (coercionActionM64263j == CoercionAction.AsEmpty) {
            return 0.0f;
        }
        String strTrim = strM63021F.trim();
        if (!m64286x(strTrim)) {
            return m64241S(deserializationContext, strTrim);
        }
        m64262i0(deserializationContext, strTrim);
        return 0.0f;
    }

    /* JADX INFO: renamed from: S */
    protected final float m64241S(DeserializationContext deserializationContext, String str) {
        try {
            return Float.parseFloat(str);
        } catch (IllegalArgumentException unused) {
            return m64232H((Number) deserializationContext.m63076q0(Float.TYPE, str, "not a valid `float` value", new Object[0])).floatValue();
        }
    }

    /* JADX INFO: renamed from: T */
    protected final int m64242T(JsonParser jsonParser, DeserializationContext deserializationContext) throws JsonMappingException {
        String strM63021F;
        int iMo62017j = jsonParser.mo62017j();
        if (iMo62017j != 1) {
            if (iMo62017j != 3) {
                if (iMo62017j == 11) {
                    m64260g0(deserializationContext);
                    return 0;
                }
                if (iMo62017j == 6) {
                    strM63021F = jsonParser.mo62018j0();
                } else {
                    if (iMo62017j == 7) {
                        return jsonParser.mo61990J();
                    }
                    if (iMo62017j == 8) {
                        CoercionAction coercionActionM64259g = m64259g(jsonParser, deserializationContext, Integer.TYPE);
                        if (coercionActionM64259g == CoercionAction.AsNull || coercionActionM64259g == CoercionAction.AsEmpty) {
                            return 0;
                        }
                        return jsonParser.mo62045y0();
                    }
                }
            } else if (deserializationContext.m63081u0(DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS)) {
                if (jsonParser.mo62019j1() == JsonToken.START_ARRAY) {
                    return ((Integer) m64282u0(jsonParser, deserializationContext)).intValue();
                }
                int iM64242T = m64242T(jsonParser, deserializationContext);
                m64258f0(jsonParser, deserializationContext);
                return iM64242T;
            }
            return ((Number) deserializationContext.m63069j0(Integer.TYPE, jsonParser)).intValue();
        }
        strM63021F = deserializationContext.m63021F(jsonParser, this, Integer.TYPE);
        CoercionAction coercionActionM64263j = m64263j(deserializationContext, strM63021F, LogicalType.Integer, Integer.TYPE);
        if (coercionActionM64263j == CoercionAction.AsNull) {
            m64260g0(deserializationContext);
            return 0;
        }
        if (coercionActionM64263j == CoercionAction.AsEmpty) {
            return 0;
        }
        String strTrim = strM63021F.trim();
        if (!m64286x(strTrim)) {
            return m64243U(deserializationContext, strTrim);
        }
        m64262i0(deserializationContext, strTrim);
        return 0;
    }

    /* JADX INFO: renamed from: U */
    protected final int m64243U(DeserializationContext deserializationContext, String str) {
        try {
            if (str.length() <= 9) {
                return NumberInput.m62298i(str);
            }
            long jM62300k = NumberInput.m62300k(str);
            return m64288y(jM62300k) ? m64232H((Number) deserializationContext.m63076q0(Integer.TYPE, str, "Overflow: numeric value (%s) out of range of int (%d -%d)", str, Integer.MIN_VALUE, Integer.MAX_VALUE)).intValue() : (int) jM62300k;
        } catch (IllegalArgumentException unused) {
            return m64232H((Number) deserializationContext.m63076q0(Integer.TYPE, str, "not a valid `int` value", new Object[0])).intValue();
        }
    }

    /* JADX INFO: renamed from: V */
    protected final Integer m64244V(JsonParser jsonParser, DeserializationContext deserializationContext, Class cls) {
        String strM63021F;
        int iMo62017j = jsonParser.mo62017j();
        if (iMo62017j == 1) {
            strM63021F = deserializationContext.m63021F(jsonParser, this, cls);
        } else {
            if (iMo62017j == 3) {
                return (Integer) mo63645p(jsonParser, deserializationContext);
            }
            if (iMo62017j == 11) {
                return (Integer) getNullValue(deserializationContext);
            }
            if (iMo62017j != 6) {
                if (iMo62017j == 7) {
                    return Integer.valueOf(jsonParser.mo61990J());
                }
                if (iMo62017j != 8) {
                    return (Integer) deserializationContext.m63067g0(m64278s0(deserializationContext), jsonParser);
                }
                CoercionAction coercionActionM64259g = m64259g(jsonParser, deserializationContext, cls);
                if (coercionActionM64259g == CoercionAction.AsNull) {
                    return (Integer) getNullValue(deserializationContext);
                }
                return coercionActionM64259g == CoercionAction.AsEmpty ? (Integer) getEmptyValue(deserializationContext) : Integer.valueOf(jsonParser.mo62045y0());
            }
            strM63021F = jsonParser.mo62018j0();
        }
        CoercionAction coercionActionM64261i = m64261i(deserializationContext, strM63021F);
        if (coercionActionM64261i == CoercionAction.AsNull) {
            return (Integer) getNullValue(deserializationContext);
        }
        if (coercionActionM64261i == CoercionAction.AsEmpty) {
            return (Integer) getEmptyValue(deserializationContext);
        }
        String strTrim = strM63021F.trim();
        return m64265k(deserializationContext, strTrim) ? (Integer) getNullValue(deserializationContext) : m64245W(deserializationContext, strTrim);
    }

    /* JADX INFO: renamed from: W */
    protected final Integer m64245W(DeserializationContext deserializationContext, String str) {
        try {
            if (str.length() <= 9) {
                return Integer.valueOf(NumberInput.m62298i(str));
            }
            long jM62300k = NumberInput.m62300k(str);
            return m64288y(jM62300k) ? (Integer) deserializationContext.m63076q0(Integer.class, str, "Overflow: numeric value (%s) out of range of `java.lang.Integer` (%d -%d)", str, Integer.MIN_VALUE, Integer.MAX_VALUE) : Integer.valueOf((int) jM62300k);
        } catch (IllegalArgumentException unused) {
            return (Integer) deserializationContext.m63076q0(Integer.class, str, "not a valid `java.lang.Integer` value", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: X */
    protected final Long m64246X(JsonParser jsonParser, DeserializationContext deserializationContext, Class cls) {
        String strM63021F;
        int iMo62017j = jsonParser.mo62017j();
        if (iMo62017j == 1) {
            strM63021F = deserializationContext.m63021F(jsonParser, this, cls);
        } else {
            if (iMo62017j == 3) {
                return (Long) mo63645p(jsonParser, deserializationContext);
            }
            if (iMo62017j == 11) {
                return (Long) getNullValue(deserializationContext);
            }
            if (iMo62017j != 6) {
                if (iMo62017j == 7) {
                    return Long.valueOf(jsonParser.mo61991K());
                }
                if (iMo62017j != 8) {
                    return (Long) deserializationContext.m63067g0(m64278s0(deserializationContext), jsonParser);
                }
                CoercionAction coercionActionM64259g = m64259g(jsonParser, deserializationContext, cls);
                if (coercionActionM64259g == CoercionAction.AsNull) {
                    return (Long) getNullValue(deserializationContext);
                }
                return coercionActionM64259g == CoercionAction.AsEmpty ? (Long) getEmptyValue(deserializationContext) : Long.valueOf(jsonParser.mo61984B0());
            }
            strM63021F = jsonParser.mo62018j0();
        }
        CoercionAction coercionActionM64261i = m64261i(deserializationContext, strM63021F);
        if (coercionActionM64261i == CoercionAction.AsNull) {
            return (Long) getNullValue(deserializationContext);
        }
        if (coercionActionM64261i == CoercionAction.AsEmpty) {
            return (Long) getEmptyValue(deserializationContext);
        }
        String strTrim = strM63021F.trim();
        return m64265k(deserializationContext, strTrim) ? (Long) getNullValue(deserializationContext) : m64247Y(deserializationContext, strTrim);
    }

    /* JADX INFO: renamed from: Y */
    protected final Long m64247Y(DeserializationContext deserializationContext, String str) {
        try {
            return Long.valueOf(NumberInput.m62300k(str));
        } catch (IllegalArgumentException unused) {
            return (Long) deserializationContext.m63076q0(Long.class, str, "not a valid `java.lang.Long` value", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: Z */
    protected final long m64248Z(JsonParser jsonParser, DeserializationContext deserializationContext) throws JsonMappingException {
        String strM63021F;
        int iMo62017j = jsonParser.mo62017j();
        if (iMo62017j != 1) {
            if (iMo62017j != 3) {
                if (iMo62017j == 11) {
                    m64260g0(deserializationContext);
                    return 0L;
                }
                if (iMo62017j == 6) {
                    strM63021F = jsonParser.mo62018j0();
                } else {
                    if (iMo62017j == 7) {
                        return jsonParser.mo61991K();
                    }
                    if (iMo62017j == 8) {
                        CoercionAction coercionActionM64259g = m64259g(jsonParser, deserializationContext, Long.TYPE);
                        if (coercionActionM64259g == CoercionAction.AsNull || coercionActionM64259g == CoercionAction.AsEmpty) {
                            return 0L;
                        }
                        return jsonParser.mo61984B0();
                    }
                }
            } else if (deserializationContext.m63081u0(DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS)) {
                if (jsonParser.mo62019j1() == JsonToken.START_ARRAY) {
                    return ((Long) m64282u0(jsonParser, deserializationContext)).longValue();
                }
                long jM64248Z = m64248Z(jsonParser, deserializationContext);
                m64258f0(jsonParser, deserializationContext);
                return jM64248Z;
            }
            return ((Number) deserializationContext.m63069j0(Long.TYPE, jsonParser)).longValue();
        }
        strM63021F = deserializationContext.m63021F(jsonParser, this, Long.TYPE);
        CoercionAction coercionActionM64263j = m64263j(deserializationContext, strM63021F, LogicalType.Integer, Long.TYPE);
        if (coercionActionM64263j == CoercionAction.AsNull) {
            m64260g0(deserializationContext);
            return 0L;
        }
        if (coercionActionM64263j == CoercionAction.AsEmpty) {
            return 0L;
        }
        String strTrim = strM63021F.trim();
        if (!m64286x(strTrim)) {
            return m64249a0(deserializationContext, strTrim);
        }
        m64262i0(deserializationContext, strTrim);
        return 0L;
    }

    /* JADX INFO: renamed from: a0 */
    protected final long m64249a0(DeserializationContext deserializationContext, String str) {
        try {
            return NumberInput.m62300k(str);
        } catch (IllegalArgumentException unused) {
            return m64232H((Number) deserializationContext.m63076q0(Long.TYPE, str, "not a valid `long` value", new Object[0])).longValue();
        }
    }

    /* JADX INFO: renamed from: b0 */
    protected final short m64250b0(JsonParser jsonParser, DeserializationContext deserializationContext) throws JsonMappingException {
        String strM63021F;
        int iMo62017j = jsonParser.mo62017j();
        if (iMo62017j != 1) {
            if (iMo62017j != 3) {
                if (iMo62017j == 11) {
                    m64260g0(deserializationContext);
                    return (short) 0;
                }
                if (iMo62017j == 6) {
                    strM63021F = jsonParser.mo62018j0();
                } else {
                    if (iMo62017j == 7) {
                        return jsonParser.mo62015i0();
                    }
                    if (iMo62017j == 8) {
                        CoercionAction coercionActionM64259g = m64259g(jsonParser, deserializationContext, Short.TYPE);
                        if (coercionActionM64259g == CoercionAction.AsNull || coercionActionM64259g == CoercionAction.AsEmpty) {
                            return (short) 0;
                        }
                        return jsonParser.mo62015i0();
                    }
                }
            } else if (deserializationContext.m63081u0(DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS)) {
                if (jsonParser.mo62019j1() == JsonToken.START_ARRAY) {
                    return ((Short) m64282u0(jsonParser, deserializationContext)).shortValue();
                }
                short sM64250b0 = m64250b0(jsonParser, deserializationContext);
                m64258f0(jsonParser, deserializationContext);
                return sM64250b0;
            }
            return ((Short) deserializationContext.m63067g0(deserializationContext.m63017D(Short.TYPE), jsonParser)).shortValue();
        }
        strM63021F = deserializationContext.m63021F(jsonParser, this, Short.TYPE);
        LogicalType logicalType = LogicalType.Integer;
        Class cls = Short.TYPE;
        CoercionAction coercionActionM64263j = m64263j(deserializationContext, strM63021F, logicalType, cls);
        if (coercionActionM64263j == CoercionAction.AsNull) {
            m64260g0(deserializationContext);
            return (short) 0;
        }
        if (coercionActionM64263j == CoercionAction.AsEmpty) {
            return (short) 0;
        }
        String strTrim = strM63021F.trim();
        if (m64286x(strTrim)) {
            m64262i0(deserializationContext, strTrim);
            return (short) 0;
        }
        try {
            int iM62298i = NumberInput.m62298i(strTrim);
            return m64256e0(iM62298i) ? ((Short) deserializationContext.m63076q0(cls, strTrim, "overflow, value cannot be represented as 16-bit value", new Object[0])).shortValue() : (short) iM62298i;
        } catch (IllegalArgumentException unused) {
            return ((Short) deserializationContext.m63076q0(Short.TYPE, strTrim, "not a valid `short` value", new Object[0])).shortValue();
        }
    }

    /* JADX INFO: renamed from: c */
    protected final boolean m64251c(int i3) {
        return i3 < -128 || i3 > 255;
    }

    /* JADX INFO: renamed from: c0 */
    protected final String m64252c0(JsonParser jsonParser, DeserializationContext deserializationContext) {
        if (jsonParser.mo61993L0(JsonToken.VALUE_STRING)) {
            return jsonParser.mo62018j0();
        }
        if (!jsonParser.mo61993L0(JsonToken.VALUE_EMBEDDED_OBJECT)) {
            if (jsonParser.mo61993L0(JsonToken.START_OBJECT)) {
                return deserializationContext.m63021F(jsonParser, this, this.f70716b);
            }
            String strMo61987F0 = jsonParser.mo61987F0();
            return strMo61987F0 != null ? strMo61987F0 : (String) deserializationContext.m63069j0(String.class, jsonParser);
        }
        Object objMo62040w = jsonParser.mo62040w();
        if (objMo62040w instanceof byte[]) {
            return deserializationContext.m63047S().m61850k((byte[]) objMo62040w, false);
        }
        if (objMo62040w == null) {
            return null;
        }
        return objMo62040w.toString();
    }

    /* JADX INFO: renamed from: d */
    protected CoercionAction m64253d(DeserializationContext deserializationContext, CoercionAction coercionAction, Class cls, Object obj, String str) throws InvalidFormatException {
        if (coercionAction == CoercionAction.Fail) {
            deserializationContext.m63018D0(this, cls, obj, "Cannot coerce %s to %s (but could if coercion was enabled using `CoercionConfig`)", str, m64272o());
        }
        return coercionAction;
    }

    /* JADX INFO: renamed from: d0 */
    protected void m64254d0(DeserializationContext deserializationContext, boolean z2, Enum r7, String str) throws MismatchedInputException {
        deserializationContext.m63028I0(this, "Cannot coerce %s to Null value as %s (%s `%s.%s` to allow)", str, m64272o(), z2 ? C13781a.f101799j : "disable", r7.getDeclaringClass().getSimpleName(), r7.name());
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, TypeDeserializer typeDeserializer) {
        return typeDeserializer.mo64782c(jsonParser, deserializationContext);
    }

    /* JADX INFO: renamed from: e */
    protected Double m64255e(String str) {
        if (str.isEmpty()) {
            return null;
        }
        char cCharAt = str.charAt(0);
        if (cCharAt == '-') {
            if (m64229D(str)) {
                return Double.valueOf(Double.NEGATIVE_INFINITY);
            }
            return null;
        }
        if (cCharAt == 'I') {
            if (m64230E(str)) {
                return Double.valueOf(Double.POSITIVE_INFINITY);
            }
            return null;
        }
        if (cCharAt == 'N' && m64228C(str)) {
            return Double.valueOf(Double.NaN);
        }
        return null;
    }

    /* JADX INFO: renamed from: e0 */
    protected final boolean m64256e0(int i3) {
        return i3 < -32768 || i3 > 32767;
    }

    /* JADX INFO: renamed from: f */
    protected Float m64257f(String str) {
        if (str.isEmpty()) {
            return null;
        }
        char cCharAt = str.charAt(0);
        if (cCharAt == '-') {
            if (m64229D(str)) {
                return Float.valueOf(Float.NEGATIVE_INFINITY);
            }
            return null;
        }
        if (cCharAt == 'I') {
            if (m64230E(str)) {
                return Float.valueOf(Float.POSITIVE_INFINITY);
            }
            return null;
        }
        if (cCharAt == 'N' && m64228C(str)) {
            return Float.valueOf(Float.NaN);
        }
        return null;
    }

    /* JADX INFO: renamed from: f0 */
    protected void m64258f0(JsonParser jsonParser, DeserializationContext deserializationContext) throws JsonMappingException {
        if (jsonParser.mo62019j1() != JsonToken.END_ARRAY) {
            m64280t0(jsonParser, deserializationContext);
        }
    }

    /* JADX INFO: renamed from: g */
    protected CoercionAction m64259g(JsonParser jsonParser, DeserializationContext deserializationContext, Class cls) {
        CoercionAction coercionActionM63025H = deserializationContext.m63025H(LogicalType.Integer, cls, CoercionInputShape.Float);
        if (coercionActionM63025H != CoercionAction.Fail) {
            return coercionActionM63025H;
        }
        return m64253d(deserializationContext, coercionActionM63025H, cls, jsonParser.mo61998W(), "Floating-point value (" + jsonParser.mo62018j0() + ")");
    }

    /* JADX INFO: renamed from: g0 */
    protected final void m64260g0(DeserializationContext deserializationContext) throws MismatchedInputException {
        if (deserializationContext.m63081u0(DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES)) {
            deserializationContext.m63028I0(this, "Cannot coerce `null` to %s (disable `DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES` to allow)", m64272o());
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Class handledType() {
        return this.f70716b;
    }

    /* JADX INFO: renamed from: i */
    protected CoercionAction m64261i(DeserializationContext deserializationContext, String str) {
        return m64263j(deserializationContext, str, logicalType(), handledType());
    }

    /* JADX INFO: renamed from: i0 */
    protected final void m64262i0(DeserializationContext deserializationContext, String str) throws MismatchedInputException {
        boolean z2;
        DeserializationFeature deserializationFeature;
        MapperFeature mapperFeature = MapperFeature.ALLOW_COERCION_OF_SCALARS;
        if (deserializationContext.m63083v0(mapperFeature)) {
            DeserializationFeature deserializationFeature2 = DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES;
            if (!deserializationContext.m63081u0(deserializationFeature2)) {
                return;
            }
            z2 = false;
            deserializationFeature = deserializationFeature2;
        } else {
            z2 = true;
            deserializationFeature = mapperFeature;
        }
        m64254d0(deserializationContext, z2, deserializationFeature, str.isEmpty() ? "empty String (\"\")" : String.format("String \"%s\"", str));
    }

    /* JADX INFO: renamed from: j */
    protected CoercionAction m64263j(DeserializationContext deserializationContext, String str, LogicalType logicalType, Class cls) throws MismatchedInputException {
        if (str.isEmpty()) {
            return m64253d(deserializationContext, deserializationContext.m63025H(logicalType, cls, CoercionInputShape.EmptyString), cls, str, "empty String (\"\")");
        }
        if (m64225z(str)) {
            return m64253d(deserializationContext, deserializationContext.m63027I(logicalType, cls, CoercionAction.Fail), cls, str, "blank String (all whitespace)");
        }
        if (deserializationContext.m63079t0(StreamReadCapability.UNTYPED_SCALARS)) {
            return CoercionAction.TryConvert;
        }
        CoercionAction coercionActionM63025H = deserializationContext.m63025H(logicalType, cls, CoercionInputShape.String);
        if (coercionActionM63025H == CoercionAction.Fail) {
            deserializationContext.m63028I0(this, "Cannot coerce String value (\"%s\") to %s (but might if coercion using `CoercionConfig` was enabled)", str, m64272o());
        }
        return coercionActionM63025H;
    }

    /* JADX INFO: renamed from: j0 */
    protected NullValueProvider m64264j0(DeserializationContext deserializationContext, BeanProperty beanProperty, JsonDeserializer jsonDeserializer) {
        Nulls nullsM64266k0 = m64266k0(deserializationContext, beanProperty);
        if (nullsM64266k0 == Nulls.SKIP) {
            return NullsConstantProvider.m63990d();
        }
        if (nullsM64266k0 != Nulls.FAIL) {
            NullValueProvider nullValueProviderM64284w = m64284w(deserializationContext, beanProperty, nullsM64266k0, jsonDeserializer);
            return nullValueProviderM64284w != null ? nullValueProviderM64284w : jsonDeserializer;
        }
        if (beanProperty != null) {
            return NullsFailProvider.m63992b(beanProperty, beanProperty.getType().mo63127m());
        }
        JavaType javaTypeM63017D = deserializationContext.m63017D(jsonDeserializer.handledType());
        if (javaTypeM63017D.mo63101F()) {
            javaTypeM63017D = javaTypeM63017D.mo63127m();
        }
        return NullsFailProvider.m63993c(javaTypeM63017D);
    }

    /* JADX INFO: renamed from: k */
    protected boolean m64265k(DeserializationContext deserializationContext, String str) throws MismatchedInputException {
        if (!m64286x(str)) {
            return false;
        }
        MapperFeature mapperFeature = MapperFeature.ALLOW_COERCION_OF_SCALARS;
        if (!deserializationContext.m63083v0(mapperFeature)) {
            m64254d0(deserializationContext, true, mapperFeature, "String \"null\"");
        }
        return true;
    }

    /* JADX INFO: renamed from: k0 */
    protected Nulls m64266k0(DeserializationContext deserializationContext, BeanProperty beanProperty) {
        return beanProperty != null ? beanProperty.getMetadata().m63317b() : deserializationContext.mo62982m().mo63519t().m61818e();
    }

    /* JADX INFO: renamed from: l0 */
    protected JsonDeserializer m64267l0(DeserializationContext deserializationContext, BeanProperty beanProperty, JsonDeserializer jsonDeserializer) {
        AnnotatedMember annotatedMemberMo62967a;
        Object objMo62906m;
        AnnotationIntrospector annotationIntrospectorM63043Q = deserializationContext.m63043Q();
        if (!m64223G(annotationIntrospectorM63043Q, beanProperty) || (annotatedMemberMo62967a = beanProperty.mo62967a()) == null || (objMo62906m = annotationIntrospectorM63043Q.mo62906m(annotatedMemberMo62967a)) == null) {
            return jsonDeserializer;
        }
        Converter converterM62981k = deserializationContext.m62981k(beanProperty.mo62967a(), objMo62906m);
        JavaType javaTypeMo63984a = converterM62981k.mo63984a(deserializationContext.mo62983n());
        if (jsonDeserializer == null) {
            jsonDeserializer = deserializationContext.m63029J(javaTypeMo63984a, beanProperty);
        }
        return new StdDelegatingDeserializer(converterM62981k, javaTypeMo63984a, jsonDeserializer);
    }

    /* JADX INFO: renamed from: m */
    protected Boolean m64268m(JsonParser jsonParser, DeserializationContext deserializationContext, Class cls) throws InvalidFormatException {
        CoercionAction coercionActionM63025H = deserializationContext.m63025H(LogicalType.Boolean, cls, CoercionInputShape.Integer);
        int i3 = C94941.f70718a[coercionActionM63025H.ordinal()];
        if (i3 == 1) {
            return Boolean.FALSE;
        }
        if (i3 == 2) {
            return null;
        }
        if (i3 != 4) {
            if (jsonParser.mo61995Q() == JsonParser.NumberType.INT) {
                return Boolean.valueOf(jsonParser.mo61990J() != 0);
            }
            return Boolean.valueOf(!"0".equals(jsonParser.mo62018j0()));
        }
        m64253d(deserializationContext, coercionActionM63025H, cls, jsonParser.mo61998W(), "Integer value (" + jsonParser.mo62018j0() + ")");
        return Boolean.FALSE;
    }

    /* JADX INFO: renamed from: m0 */
    protected JsonDeserializer m64269m0(DeserializationContext deserializationContext, JavaType javaType, BeanProperty beanProperty) {
        return deserializationContext.m63029J(javaType, beanProperty);
    }

    /* JADX INFO: renamed from: n */
    protected Object m64270n(JsonParser jsonParser, DeserializationContext deserializationContext) {
        if (deserializationContext.m63081u0(DeserializationFeature.USE_BIG_INTEGER_FOR_INTS)) {
            return jsonParser.mo62020k();
        }
        return deserializationContext.m63081u0(DeserializationFeature.USE_LONG_FOR_INTS) ? Long.valueOf(jsonParser.mo61991K()) : jsonParser.mo61998W();
    }

    /* JADX INFO: renamed from: n0 */
    protected Boolean m64271n0(DeserializationContext deserializationContext, BeanProperty beanProperty, Class cls, JsonFormat.Feature feature) {
        JsonFormat.Value valueM64273o0 = m64273o0(deserializationContext, beanProperty, cls);
        if (valueM64273o0 != null) {
            return valueM64273o0.m61769e(feature);
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    protected String m64272o() {
        String strM65547y;
        JavaType javaTypeMo63688r0 = mo63688r0();
        boolean z2 = true;
        if (javaTypeMo63688r0 == null || javaTypeMo63688r0.m63108M()) {
            Class clsHandledType = handledType();
            if (!clsHandledType.isArray() && !Collection.class.isAssignableFrom(clsHandledType) && !Map.class.isAssignableFrom(clsHandledType)) {
                z2 = false;
            }
            strM65547y = ClassUtil.m65547y(clsHandledType);
        } else {
            if (!javaTypeMo63688r0.mo63101F() && !javaTypeMo63688r0.mo62772c()) {
                z2 = false;
            }
            strM65547y = ClassUtil.m65488G(javaTypeMo63688r0);
        }
        if (z2) {
            return "element of " + strM65547y;
        }
        return strM65547y + " value";
    }

    /* JADX INFO: renamed from: o0 */
    protected JsonFormat.Value m64273o0(DeserializationContext deserializationContext, BeanProperty beanProperty, Class cls) {
        return beanProperty != null ? beanProperty.mo62969c(deserializationContext.mo62982m(), cls) : deserializationContext.m63051U(cls);
    }

    /* JADX INFO: renamed from: p */
    protected Object mo63645p(JsonParser jsonParser, DeserializationContext deserializationContext) throws JsonMappingException {
        CoercionAction coercionActionM64281u = m64281u(deserializationContext);
        boolean zM63081u0 = deserializationContext.m63081u0(DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS);
        if (zM63081u0 || coercionActionM64281u != CoercionAction.Fail) {
            JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
            JsonToken jsonToken = JsonToken.END_ARRAY;
            if (jsonTokenMo62019j1 == jsonToken) {
                int i3 = C94941.f70718a[coercionActionM64281u.ordinal()];
                if (i3 == 1) {
                    return getEmptyValue(deserializationContext);
                }
                if (i3 == 2 || i3 == 3) {
                    return getNullValue(deserializationContext);
                }
            } else if (zM63081u0) {
                Object objM64277s = m64277s(jsonParser, deserializationContext);
                if (jsonParser.mo62019j1() != jsonToken) {
                    m64280t0(jsonParser, deserializationContext);
                }
                return objM64277s;
            }
        }
        return deserializationContext.m63068i0(m64278s0(deserializationContext), JsonToken.START_ARRAY, jsonParser, null, new Object[0]);
    }

    /* JADX INFO: renamed from: p0 */
    protected final NullValueProvider m64274p0(DeserializationContext deserializationContext, SettableBeanProperty settableBeanProperty, PropertyMetadata propertyMetadata) {
        if (settableBeanProperty != null) {
            return m64284w(deserializationContext, settableBeanProperty, propertyMetadata.m63320e(), settableBeanProperty.mo63853x());
        }
        return null;
    }

    /* JADX INFO: renamed from: q */
    protected Object m64275q(JsonParser jsonParser, DeserializationContext deserializationContext, CoercionAction coercionAction, Class cls, String str) throws InvalidFormatException {
        int i3 = C94941.f70718a[coercionAction.ordinal()];
        if (i3 == 1) {
            return getEmptyValue(deserializationContext);
        }
        if (i3 != 4) {
            return null;
        }
        m64253d(deserializationContext, coercionAction, cls, "", "empty String (\"\")");
        return null;
    }

    /* JADX INFO: renamed from: q0 */
    public ValueInstantiator mo63687q0() {
        return null;
    }

    /* JADX INFO: renamed from: r */
    protected Object m64276r(JsonParser jsonParser, DeserializationContext deserializationContext) {
        ValueInstantiator valueInstantiatorMo63687q0 = mo63687q0();
        Class clsHandledType = handledType();
        String strMo61987F0 = jsonParser.mo61987F0();
        if (valueInstantiatorMo63687q0 != null && valueInstantiatorMo63687q0.mo63878i()) {
            return valueInstantiatorMo63687q0.mo63892x(deserializationContext, strMo61987F0);
        }
        if (strMo61987F0.isEmpty()) {
            return m64275q(jsonParser, deserializationContext, deserializationContext.m63025H(logicalType(), clsHandledType, CoercionInputShape.EmptyString), clsHandledType, "empty String (\"\")");
        }
        if (m64225z(strMo61987F0)) {
            return m64275q(jsonParser, deserializationContext, deserializationContext.m63027I(logicalType(), clsHandledType, CoercionAction.Fail), clsHandledType, "blank String (all whitespace)");
        }
        if (valueInstantiatorMo63687q0 != null) {
            strMo61987F0 = strMo61987F0.trim();
            if (valueInstantiatorMo63687q0.mo63875e() && deserializationContext.m63025H(LogicalType.Integer, Integer.class, CoercionInputShape.String) == CoercionAction.TryConvert) {
                return valueInstantiatorMo63687q0.mo63888t(deserializationContext, m64243U(deserializationContext, strMo61987F0));
            }
            if (valueInstantiatorMo63687q0.mo63876f() && deserializationContext.m63025H(LogicalType.Integer, Long.class, CoercionInputShape.String) == CoercionAction.TryConvert) {
                return valueInstantiatorMo63687q0.mo63889u(deserializationContext, m64249a0(deserializationContext, strMo61987F0));
            }
            if (valueInstantiatorMo63687q0.mo63873c() && deserializationContext.m63025H(LogicalType.Boolean, Boolean.class, CoercionInputShape.String) == CoercionAction.TryConvert) {
                String strTrim = strMo61987F0.trim();
                if (C13781a.f101796g.equals(strTrim)) {
                    return valueInstantiatorMo63687q0.mo63886r(deserializationContext, true);
                }
                if ("false".equals(strTrim)) {
                    return valueInstantiatorMo63687q0.mo63886r(deserializationContext, false);
                }
            }
        }
        return deserializationContext.m63063c0(clsHandledType, valueInstantiatorMo63687q0, deserializationContext.m63059Y(), "no String-argument constructor/factory method to deserialize from String value ('%s')", strMo61987F0);
    }

    /* JADX INFO: renamed from: r0 */
    public JavaType mo63688r0() {
        return this.f70717c;
    }

    /* JADX INFO: renamed from: s */
    protected Object m64277s(JsonParser jsonParser, DeserializationContext deserializationContext) {
        return jsonParser.mo61993L0(JsonToken.START_ARRAY) ? m64282u0(jsonParser, deserializationContext) : deserialize(jsonParser, deserializationContext);
    }

    /* JADX INFO: renamed from: s0 */
    public JavaType m64278s0(DeserializationContext deserializationContext) {
        JavaType javaType = this.f70717c;
        return javaType != null ? javaType : deserializationContext.m63017D(this.f70716b);
    }

    /* JADX INFO: renamed from: t */
    protected CoercionAction m64279t(DeserializationContext deserializationContext) {
        return deserializationContext.m63027I(logicalType(), handledType(), CoercionAction.Fail);
    }

    /* JADX INFO: renamed from: t0 */
    protected void m64280t0(JsonParser jsonParser, DeserializationContext deserializationContext) throws JsonMappingException {
        deserializationContext.m63042P0(this, JsonToken.END_ARRAY, "Attempted to unwrap '%s' value from an array (with `DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS`) but it contains more than one value", handledType().getName());
    }

    /* JADX INFO: renamed from: u */
    protected CoercionAction m64281u(DeserializationContext deserializationContext) {
        return deserializationContext.m63025H(logicalType(), handledType(), CoercionInputShape.EmptyArray);
    }

    /* JADX INFO: renamed from: u0 */
    protected Object m64282u0(JsonParser jsonParser, DeserializationContext deserializationContext) {
        return deserializationContext.m63068i0(m64278s0(deserializationContext), jsonParser.mo62014i(), jsonParser, String.format("Cannot deserialize instance of %s out of %s token: nested Arrays not allowed with %s", ClassUtil.m65505X(this.f70716b), JsonToken.START_ARRAY, "DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS"), new Object[0]);
    }

    /* JADX INFO: renamed from: v */
    protected CoercionAction m64283v(DeserializationContext deserializationContext) {
        return deserializationContext.m63025H(logicalType(), handledType(), CoercionInputShape.EmptyString);
    }

    /* JADX INFO: renamed from: v0 */
    protected void mo63689v0(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj, String str) {
        if (obj == null) {
            obj = handledType();
        }
        if (deserializationContext.m63071l0(jsonParser, this, obj, str)) {
            return;
        }
        jsonParser.mo61985B1();
    }

    /* JADX INFO: renamed from: w */
    protected final NullValueProvider m64284w(DeserializationContext deserializationContext, BeanProperty beanProperty, Nulls nulls, JsonDeserializer jsonDeserializer) {
        if (nulls == Nulls.FAIL) {
            if (beanProperty == null) {
                return NullsFailProvider.m63993c(deserializationContext.m63017D(jsonDeserializer == null ? Object.class : jsonDeserializer.handledType()));
            }
            return NullsFailProvider.m63991a(beanProperty);
        }
        if (nulls != Nulls.AS_EMPTY) {
            if (nulls == Nulls.SKIP) {
                return NullsConstantProvider.m63990d();
            }
            return null;
        }
        if (jsonDeserializer == null) {
            return null;
        }
        if (jsonDeserializer instanceof BeanDeserializerBase) {
            BeanDeserializerBase beanDeserializerBase = (BeanDeserializerBase) jsonDeserializer;
            if (!beanDeserializerBase.mo63687q0().mo63880k()) {
                JavaType javaTypeMo63688r0 = beanProperty == null ? beanDeserializerBase.mo63688r0() : beanProperty.getType();
                return (NullValueProvider) deserializationContext.mo62987r(javaTypeMo63688r0, String.format("Cannot create empty instance of %s, no default Creator", javaTypeMo63688r0));
            }
        }
        AccessPattern emptyAccessPattern = jsonDeserializer.getEmptyAccessPattern();
        if (emptyAccessPattern == AccessPattern.ALWAYS_NULL) {
            return NullsConstantProvider.m63989c();
        }
        return emptyAccessPattern == AccessPattern.CONSTANT ? NullsConstantProvider.m63987a(jsonDeserializer.getEmptyValue(deserializationContext)) : new NullsAsEmptyProvider(jsonDeserializer);
    }

    /* JADX INFO: renamed from: w0 */
    protected boolean m64285w0(JsonDeserializer jsonDeserializer) {
        return ClassUtil.m65496O(jsonDeserializer);
    }

    /* JADX INFO: renamed from: x */
    protected boolean m64286x(String str) {
        return "null".equals(str);
    }

    /* JADX INFO: renamed from: x0 */
    protected boolean m64287x0(KeyDeserializer keyDeserializer) {
        return ClassUtil.m65496O(keyDeserializer);
    }

    /* JADX INFO: renamed from: y */
    protected final boolean m64288y(long j3) {
        return j3 < -2147483648L || j3 > 2147483647L;
    }
}
