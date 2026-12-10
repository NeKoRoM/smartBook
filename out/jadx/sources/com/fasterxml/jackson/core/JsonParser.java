package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.exc.InputCoercionException;
import com.fasterxml.jackson.core.util.JacksonFeatureSet;
import com.fasterxml.jackson.core.util.RequestPayload;
import java.io.Closeable;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes10.dex */
public abstract class JsonParser implements Closeable, Versioned {

    /* JADX INFO: renamed from: d */
    protected static final JacksonFeatureSet f69428d = JacksonFeatureSet.m62806a(StreamReadCapability.values());

    /* JADX INFO: renamed from: b */
    protected int f69429b;

    /* JADX INFO: renamed from: c */
    protected transient RequestPayload f69430c;

    /* JADX INFO: loaded from: classes8.dex */
    public enum Feature {
        AUTO_CLOSE_SOURCE(true),
        ALLOW_COMMENTS(false),
        ALLOW_YAML_COMMENTS(false),
        ALLOW_UNQUOTED_FIELD_NAMES(false),
        ALLOW_SINGLE_QUOTES(false),
        ALLOW_UNQUOTED_CONTROL_CHARS(false),
        ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER(false),
        ALLOW_NUMERIC_LEADING_ZEROS(false),
        ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS(false),
        ALLOW_NON_NUMERIC_NUMBERS(false),
        ALLOW_MISSING_VALUES(false),
        ALLOW_TRAILING_COMMA(false),
        STRICT_DUPLICATE_DETECTION(false),
        IGNORE_UNDEFINED(false),
        INCLUDE_SOURCE_IN_LOCATION(true);


        /* JADX INFO: renamed from: b */
        private final boolean f69447b;

        /* JADX INFO: renamed from: c */
        private final int f69448c = 1 << ordinal();

        Feature(boolean z2) {
            this.f69447b = z2;
        }

        /* JADX INFO: renamed from: a */
        public static int m62048a() {
            int iM62051d = 0;
            for (Feature feature : values()) {
                if (feature.m62049b()) {
                    iM62051d |= feature.m62051d();
                }
            }
            return iM62051d;
        }

        /* JADX INFO: renamed from: b */
        public boolean m62049b() {
            return this.f69447b;
        }

        /* JADX INFO: renamed from: c */
        public boolean m62050c(int i3) {
            return (i3 & this.f69448c) != 0;
        }

        /* JADX INFO: renamed from: d */
        public int m62051d() {
            return this.f69448c;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    public enum NumberType {
        INT,
        LONG,
        BIG_INTEGER,
        FLOAT,
        DOUBLE,
        BIG_DECIMAL
    }

    protected JsonParser() {
    }

    protected JsonParser(int i3) {
        this.f69429b = i3;
    }

    /* JADX INFO: renamed from: A1 */
    public void mo61983A1(FormatSchema formatSchema) {
        throw new UnsupportedOperationException("Parser of type " + getClass().getName() + " does not support schema of type '" + formatSchema.m61866a() + "'");
    }

    /* JADX INFO: renamed from: B0 */
    public long mo61984B0() {
        return mo61986D0(0L);
    }

    /* JADX INFO: renamed from: B1 */
    public abstract JsonParser mo61985B1();

    /* JADX INFO: renamed from: D0 */
    public long mo61986D0(long j3) {
        return j3;
    }

    /* JADX INFO: renamed from: F0 */
    public String mo61987F0() {
        return mo61988G0(null);
    }

    /* JADX INFO: renamed from: G0 */
    public abstract String mo61988G0(String str);

    /* JADX INFO: renamed from: H0 */
    public abstract boolean mo61989H0();

    /* JADX INFO: renamed from: J */
    public abstract int mo61990J();

    /* JADX INFO: renamed from: K */
    public abstract long mo61991K();

    /* JADX INFO: renamed from: K0 */
    public abstract boolean mo61992K0();

    /* JADX INFO: renamed from: L0 */
    public abstract boolean mo61993L0(JsonToken jsonToken);

    /* JADX INFO: renamed from: M0 */
    public abstract boolean mo61994M0(int i3);

    /* JADX INFO: renamed from: Q */
    public abstract NumberType mo61995Q();

    /* JADX INFO: renamed from: U0 */
    public boolean m61996U0(Feature feature) {
        return feature.m62050c(this.f69429b);
    }

    /* JADX INFO: renamed from: V0 */
    public boolean mo61997V0() {
        return mo62014i() == JsonToken.VALUE_NUMBER_INT;
    }

    /* JADX INFO: renamed from: W */
    public abstract Number mo61998W();

    /* JADX INFO: renamed from: W0 */
    public boolean mo61999W0() {
        return mo62014i() == JsonToken.START_ARRAY;
    }

    /* JADX INFO: renamed from: X0 */
    public boolean mo62000X0() {
        return mo62014i() == JsonToken.START_OBJECT;
    }

    /* JADX INFO: renamed from: Y */
    public Number mo62001Y() {
        return mo61998W();
    }

    /* JADX INFO: renamed from: Z */
    public Object mo62002Z() {
        return null;
    }

    /* JADX INFO: renamed from: Z0 */
    public boolean mo62003Z0() {
        return false;
    }

    /* JADX INFO: renamed from: a */
    protected ObjectCodec m62004a() {
        ObjectCodec objectCodecMo62029p = mo62029p();
        if (objectCodecMo62029p != null) {
            return objectCodecMo62029p;
        }
        throw new IllegalStateException("No ObjectCodec defined for parser, needed for deserialization");
    }

    /* JADX INFO: renamed from: b */
    protected JsonParseException m62005b(String str) {
        return new JsonParseException(this, str).m61982f(this.f69430c);
    }

    /* JADX INFO: renamed from: b0 */
    public abstract JsonStreamContext mo62006b0();

    /* JADX INFO: renamed from: c */
    protected void m62007c() {
        throw new UnsupportedOperationException("Operation not supported by parser of type " + getClass().getName());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public abstract void close();

    /* JADX INFO: renamed from: d */
    public boolean mo62008d() {
        return false;
    }

    /* JADX INFO: renamed from: e */
    public boolean mo62009e() {
        return false;
    }

    /* JADX INFO: renamed from: g */
    public abstract void mo62010g();

    /* JADX INFO: renamed from: h */
    public String mo62011h() {
        return mo62031r();
    }

    /* JADX INFO: renamed from: h0 */
    public JacksonFeatureSet mo62012h0() {
        return f69428d;
    }

    /* JADX INFO: renamed from: h1 */
    public String mo62013h1() {
        if (mo62019j1() == JsonToken.FIELD_NAME) {
            return mo62031r();
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public JsonToken mo62014i() {
        return mo62034s();
    }

    /* JADX INFO: renamed from: i0 */
    public short mo62015i0() throws InputCoercionException {
        int iMo61990J = mo61990J();
        if (iMo61990J < -32768 || iMo61990J > 32767) {
            throw new InputCoercionException(this, String.format("Numeric value (%s) out of range of Java short", mo62018j0()), JsonToken.VALUE_NUMBER_INT, Short.TYPE);
        }
        return (short) iMo61990J;
    }

    /* JADX INFO: renamed from: i1 */
    public String mo62016i1() {
        if (mo62019j1() == JsonToken.VALUE_STRING) {
            return mo62018j0();
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public int mo62017j() {
        return mo62037t();
    }

    /* JADX INFO: renamed from: j0 */
    public abstract String mo62018j0();

    /* JADX INFO: renamed from: j1 */
    public abstract JsonToken mo62019j1();

    /* JADX INFO: renamed from: k */
    public abstract BigInteger mo62020k();

    /* JADX INFO: renamed from: k0 */
    public abstract char[] mo62021k0();

    /* JADX INFO: renamed from: k1 */
    public abstract JsonToken mo62022k1();

    /* JADX INFO: renamed from: l */
    public byte[] m62023l() {
        return mo62025m(Base64Variants.m61865a());
    }

    /* JADX INFO: renamed from: l0 */
    public abstract int mo62024l0();

    /* JADX INFO: renamed from: m */
    public abstract byte[] mo62025m(Base64Variant base64Variant);

    /* JADX INFO: renamed from: m1 */
    public JsonParser mo62026m1(int i3, int i4) {
        return this;
    }

    /* JADX INFO: renamed from: n */
    public byte mo62027n() throws InputCoercionException {
        int iMo61990J = mo61990J();
        if (iMo61990J < -128 || iMo61990J > 255) {
            throw new InputCoercionException(this, String.format("Numeric value (%s) out of range of Java byte", mo62018j0()), JsonToken.VALUE_NUMBER_INT, Byte.TYPE);
        }
        return (byte) iMo61990J;
    }

    /* JADX INFO: renamed from: o1 */
    public JsonParser mo62028o1(int i3, int i4) {
        return mo62046y1((i3 & i4) | (this.f69429b & (~i4)));
    }

    /* JADX INFO: renamed from: p */
    public abstract ObjectCodec mo62029p();

    /* JADX INFO: renamed from: q */
    public abstract JsonLocation mo62030q();

    /* JADX INFO: renamed from: r */
    public abstract String mo62031r();

    /* JADX INFO: renamed from: r0 */
    public abstract int mo62032r0();

    /* JADX INFO: renamed from: r1 */
    public int mo62033r1(Base64Variant base64Variant, OutputStream outputStream) {
        m62007c();
        return 0;
    }

    /* JADX INFO: renamed from: s */
    public abstract JsonToken mo62034s();

    /* JADX INFO: renamed from: s0 */
    public abstract JsonLocation mo62035s0();

    /* JADX INFO: renamed from: s1 */
    public TreeNode m62036s1() {
        return m62004a().mo62076a(this);
    }

    /* JADX INFO: renamed from: t */
    public abstract int mo62037t();

    /* JADX INFO: renamed from: u */
    public abstract BigDecimal mo62038u();

    /* JADX INFO: renamed from: v */
    public abstract double mo62039v();

    /* JADX INFO: renamed from: w */
    public Object mo62040w() {
        return null;
    }

    /* JADX INFO: renamed from: w0 */
    public Object mo62041w0() {
        return null;
    }

    /* JADX INFO: renamed from: w1 */
    public boolean mo62042w1() {
        return false;
    }

    /* JADX INFO: renamed from: x */
    public abstract float mo62043x();

    /* JADX INFO: renamed from: x1 */
    public void mo62044x1(Object obj) {
        JsonStreamContext jsonStreamContextMo62006b0 = mo62006b0();
        if (jsonStreamContextMo62006b0 != null) {
            jsonStreamContextMo62006b0.mo62064i(obj);
        }
    }

    /* JADX INFO: renamed from: y0 */
    public int mo62045y0() {
        return mo62047z0(0);
    }

    /* JADX INFO: renamed from: y1 */
    public JsonParser mo62046y1(int i3) {
        this.f69429b = i3;
        return this;
    }

    /* JADX INFO: renamed from: z0 */
    public int mo62047z0(int i3) {
        return i3;
    }
}
