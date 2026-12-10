package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.p195io.CharacterEscapes;
import com.fasterxml.jackson.core.type.WritableTypeId;
import com.fasterxml.jackson.core.util.JacksonFeatureSet;
import com.fasterxml.jackson.core.util.VersionUtil;
import java.io.Closeable;
import java.io.Flushable;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public abstract class JsonGenerator implements Closeable, Flushable, Versioned {

    /* JADX INFO: renamed from: c */
    protected static final JacksonFeatureSet f69403c;

    /* JADX INFO: renamed from: d */
    protected static final JacksonFeatureSet f69404d;

    /* JADX INFO: renamed from: f */
    protected static final JacksonFeatureSet f69405f;

    /* JADX INFO: renamed from: b */
    protected PrettyPrinter f69406b;

    /* JADX INFO: renamed from: com.fasterxml.jackson.core.JsonGenerator$1 */
    /* JADX INFO: loaded from: classes4.dex */
    static /* synthetic */ class C94791 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f69407a;

        static {
            int[] iArr = new int[WritableTypeId.Inclusion.values().length];
            f69407a = iArr;
            try {
                iArr[WritableTypeId.Inclusion.PARENT_PROPERTY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f69407a[WritableTypeId.Inclusion.PAYLOAD_PROPERTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f69407a[WritableTypeId.Inclusion.METADATA_PROPERTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f69407a[WritableTypeId.Inclusion.WRAPPER_OBJECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f69407a[WritableTypeId.Inclusion.WRAPPER_ARRAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    public enum Feature {
        AUTO_CLOSE_TARGET(true),
        AUTO_CLOSE_JSON_CONTENT(true),
        FLUSH_PASSED_TO_STREAM(true),
        QUOTE_FIELD_NAMES(true),
        QUOTE_NON_NUMERIC_NUMBERS(true),
        ESCAPE_NON_ASCII(false),
        WRITE_NUMBERS_AS_STRINGS(false),
        WRITE_BIGDECIMAL_AS_PLAIN(false),
        STRICT_DUPLICATE_DETECTION(false),
        IGNORE_UNKNOWN(false);


        /* JADX INFO: renamed from: b */
        private final boolean f69419b;

        /* JADX INFO: renamed from: c */
        private final int f69420c = 1 << ordinal();

        Feature(boolean z2) {
            this.f69419b = z2;
        }

        /* JADX INFO: renamed from: a */
        public static int m61975a() {
            int iM61978d = 0;
            for (Feature feature : values()) {
                if (feature.m61976b()) {
                    iM61978d |= feature.m61978d();
                }
            }
            return iM61978d;
        }

        /* JADX INFO: renamed from: b */
        public boolean m61976b() {
            return this.f69419b;
        }

        /* JADX INFO: renamed from: c */
        public boolean m61977c(int i3) {
            return (i3 & this.f69420c) != 0;
        }

        /* JADX INFO: renamed from: d */
        public int m61978d() {
            return this.f69420c;
        }
    }

    static {
        JacksonFeatureSet jacksonFeatureSetM62806a = JacksonFeatureSet.m62806a(StreamWriteCapability.values());
        f69403c = jacksonFeatureSetM62806a;
        f69404d = jacksonFeatureSetM62806a.m62808c(StreamWriteCapability.CAN_WRITE_FORMATTED_NUMBERS);
        f69405f = jacksonFeatureSetM62806a.m62808c(StreamWriteCapability.CAN_WRITE_BINARY_NATIVELY);
    }

    protected JsonGenerator() {
    }

    /* JADX INFO: renamed from: A1 */
    public abstract void mo61902A1();

    /* JADX INFO: renamed from: B0 */
    public abstract void mo61903B0(String str);

    /* JADX INFO: renamed from: B1 */
    public void mo61904B1(Object obj) {
        mo61902A1();
        mo61966v(obj);
    }

    /* JADX INFO: renamed from: C1 */
    public void mo61905C1(Object obj, int i3) {
        mo61902A1();
        mo61966v(obj);
    }

    /* JADX INFO: renamed from: D0 */
    public abstract void mo61906D0();

    /* JADX INFO: renamed from: F0 */
    public abstract void mo61907F0(double d3);

    /* JADX INFO: renamed from: G0 */
    public abstract void mo61908G0(float f3);

    /* JADX INFO: renamed from: H0 */
    public abstract void mo61909H0(int i3);

    /* JADX INFO: renamed from: H1 */
    public abstract void mo61910H1(SerializableString serializableString);

    /* JADX INFO: renamed from: J */
    public JsonGenerator mo61911J(PrettyPrinter prettyPrinter) {
        this.f69406b = prettyPrinter;
        return this;
    }

    /* JADX INFO: renamed from: K */
    public JsonGenerator mo61912K(SerializableString serializableString) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: K0 */
    public abstract void mo61913K0(long j3);

    /* JADX INFO: renamed from: K1 */
    public abstract void mo61914K1(String str);

    /* JADX INFO: renamed from: L0 */
    public abstract void mo61915L0(String str);

    /* JADX INFO: renamed from: M0 */
    public abstract void mo61916M0(BigDecimal bigDecimal);

    /* JADX INFO: renamed from: O1 */
    public abstract void mo61917O1(char[] cArr, int i3, int i4);

    /* JADX INFO: renamed from: Q */
    public void mo61918Q(FormatSchema formatSchema) {
        throw new UnsupportedOperationException(String.format("Generator of type %s does not support schema of type '%s'", getClass().getName(), formatSchema.m61866a()));
    }

    /* JADX INFO: renamed from: R1 */
    public void m61919R1(String str, String str2) {
        mo61903B0(str);
        mo61914K1(str2);
    }

    /* JADX INFO: renamed from: T1 */
    public void mo61920T1(Object obj) throws JsonGenerationException {
        throw new JsonGenerationException("No native support for writing Type Ids", this);
    }

    /* JADX INFO: renamed from: U0 */
    public abstract void mo61921U0(BigInteger bigInteger);

    /* JADX INFO: renamed from: V0 */
    public void mo61922V0(short s2) {
        mo61909H0(s2);
    }

    /* JADX INFO: renamed from: W */
    public void mo61923W(double[] dArr, int i3, int i4) {
        if (dArr == null) {
            throw new IllegalArgumentException("null array");
        }
        m61935d(dArr.length, i3, i4);
        mo61973y1(dArr, i4);
        int i5 = i4 + i3;
        while (i3 < i5) {
            mo61907F0(dArr[i3]);
            i3++;
        }
        mo61962s0();
    }

    /* JADX INFO: renamed from: W0 */
    public abstract void mo61924W0(Object obj);

    /* JADX INFO: renamed from: X0 */
    public void mo61925X0(Object obj) throws JsonGenerationException {
        throw new JsonGenerationException("No native support for writing Object Ids", this);
    }

    /* JADX INFO: renamed from: X1 */
    public WritableTypeId m61926X1(WritableTypeId writableTypeId) throws JsonGenerationException {
        Object obj = writableTypeId.f69904c;
        JsonToken jsonToken = writableTypeId.f69907f;
        if (mo61944j()) {
            writableTypeId.f69908g = false;
            mo61920T1(obj);
        } else {
            String strValueOf = obj instanceof String ? (String) obj : String.valueOf(obj);
            writableTypeId.f69908g = true;
            WritableTypeId.Inclusion inclusion = writableTypeId.f69906e;
            if (jsonToken != JsonToken.START_OBJECT && inclusion.m62776a()) {
                inclusion = WritableTypeId.Inclusion.WRAPPER_ARRAY;
                writableTypeId.f69906e = inclusion;
            }
            int i3 = C94791.f69407a[inclusion.ordinal()];
            if (i3 != 1 && i3 != 2) {
                if (i3 == 3) {
                    mo61904B1(writableTypeId.f69902a);
                    m61919R1(writableTypeId.f69905d, strValueOf);
                    return writableTypeId;
                }
                if (i3 != 4) {
                    mo61963s1();
                    mo61914K1(strValueOf);
                } else {
                    mo61902A1();
                    mo61903B0(strValueOf);
                }
            }
        }
        if (jsonToken == JsonToken.START_OBJECT) {
            mo61904B1(writableTypeId.f69902a);
        } else if (jsonToken == JsonToken.START_ARRAY) {
            mo61963s1();
        }
        return writableTypeId;
    }

    /* JADX INFO: renamed from: Y */
    public void mo61927Y(int[] iArr, int i3, int i4) {
        if (iArr == null) {
            throw new IllegalArgumentException("null array");
        }
        m61935d(iArr.length, i3, i4);
        mo61973y1(iArr, i4);
        int i5 = i4 + i3;
        while (i3 < i5) {
            mo61909H0(iArr[i3]);
            i3++;
        }
        mo61962s0();
    }

    /* JADX INFO: renamed from: Z */
    public void mo61928Z(long[] jArr, int i3, int i4) {
        if (jArr == null) {
            throw new IllegalArgumentException("null array");
        }
        m61935d(jArr.length, i3, i4);
        mo61973y1(jArr, i4);
        int i5 = i4 + i3;
        while (i3 < i5) {
            mo61913K0(jArr[i3]);
            i3++;
        }
        mo61962s0();
    }

    /* JADX INFO: renamed from: Z0 */
    public void mo61929Z0(Object obj) throws JsonGenerationException {
        throw new JsonGenerationException("No native support for writing Object Ids", this);
    }

    /* JADX INFO: renamed from: a */
    protected void m61930a(String str) throws JsonGenerationException {
        throw new JsonGenerationException(str, this);
    }

    /* JADX INFO: renamed from: a2 */
    public WritableTypeId m61931a2(WritableTypeId writableTypeId) {
        JsonToken jsonToken = writableTypeId.f69907f;
        if (jsonToken == JsonToken.START_OBJECT) {
            mo61968w0();
        } else if (jsonToken == JsonToken.START_ARRAY) {
            mo61962s0();
        }
        if (writableTypeId.f69908g) {
            int i3 = C94791.f69407a[writableTypeId.f69906e.ordinal()];
            if (i3 == 1) {
                Object obj = writableTypeId.f69904c;
                m61919R1(writableTypeId.f69905d, obj instanceof String ? (String) obj : String.valueOf(obj));
            } else if (i3 != 2 && i3 != 3) {
                if (i3 != 5) {
                    mo61968w0();
                } else {
                    mo61962s0();
                }
            }
        }
        return writableTypeId;
    }

    /* JADX INFO: renamed from: b */
    protected void mo61932b() {
        throw new UnsupportedOperationException("Operation not supported by generator of type " + getClass().getName());
    }

    /* JADX INFO: renamed from: b0 */
    public abstract int mo61933b0(Base64Variant base64Variant, InputStream inputStream, int i3);

    /* JADX INFO: renamed from: c */
    protected final void m61934c() {
        VersionUtil.m62855c();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public abstract void close();

    /* JADX INFO: renamed from: d */
    protected final void m61935d(int i3, int i4, int i5) {
        if (i4 < 0 || i4 + i5 > i3) {
            throw new IllegalArgumentException(String.format("invalid argument(s) (offset=%d, length=%d) for input array of %d element", Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i3)));
        }
    }

    /* JADX INFO: renamed from: e */
    protected void m61936e(Object obj) {
        if (obj == null) {
            mo61906D0();
            return;
        }
        if (obj instanceof String) {
            mo61914K1((String) obj);
            return;
        }
        if (obj instanceof Number) {
            Number number = (Number) obj;
            if (number instanceof Integer) {
                mo61909H0(number.intValue());
                return;
            }
            if (number instanceof Long) {
                mo61913K0(number.longValue());
                return;
            }
            if (number instanceof Double) {
                mo61907F0(number.doubleValue());
                return;
            }
            if (number instanceof Float) {
                mo61908G0(number.floatValue());
                return;
            }
            if (number instanceof Short) {
                mo61922V0(number.shortValue());
                return;
            }
            if (number instanceof Byte) {
                mo61922V0(number.byteValue());
                return;
            }
            if (number instanceof BigInteger) {
                mo61921U0((BigInteger) number);
                return;
            }
            if (number instanceof BigDecimal) {
                mo61916M0((BigDecimal) number);
                return;
            } else if (number instanceof AtomicInteger) {
                mo61909H0(((AtomicInteger) number).get());
                return;
            } else if (number instanceof AtomicLong) {
                mo61913K0(((AtomicLong) number).get());
                return;
            }
        } else if (obj instanceof byte[]) {
            m61945j0((byte[]) obj);
            return;
        } else if (obj instanceof Boolean) {
            mo61951l0(((Boolean) obj).booleanValue());
            return;
        } else if (obj instanceof AtomicBoolean) {
            mo61951l0(((AtomicBoolean) obj).get());
            return;
        }
        throw new IllegalStateException("No ObjectCodec defined for the generator, can only serialize simple wrapper types (type passed " + obj.getClass().getName() + ")");
    }

    @Override // java.io.Flushable
    public abstract void flush();

    /* JADX INFO: renamed from: g */
    public boolean mo61937g() {
        return true;
    }

    /* JADX INFO: renamed from: h */
    public boolean mo61938h() {
        return false;
    }

    /* JADX INFO: renamed from: h0 */
    public int m61939h0(InputStream inputStream, int i3) {
        return mo61933b0(Base64Variants.m61865a(), inputStream, i3);
    }

    /* JADX INFO: renamed from: h1 */
    public void mo61940h1(String str) {
    }

    /* JADX INFO: renamed from: i */
    public boolean mo61941i() {
        return false;
    }

    /* JADX INFO: renamed from: i0 */
    public abstract void mo61942i0(Base64Variant base64Variant, byte[] bArr, int i3, int i4);

    /* JADX INFO: renamed from: i1 */
    public abstract void mo61943i1(char c3);

    /* JADX INFO: renamed from: j */
    public boolean mo61944j() {
        return false;
    }

    /* JADX INFO: renamed from: j0 */
    public void m61945j0(byte[] bArr) {
        mo61942i0(Base64Variants.m61865a(), bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: j1 */
    public void mo61946j1(SerializableString serializableString) {
        mo61949k1(serializableString.getValue());
    }

    /* JADX INFO: renamed from: k */
    public abstract JsonGenerator mo61947k(Feature feature);

    /* JADX INFO: renamed from: k0 */
    public void m61948k0(byte[] bArr, int i3, int i4) {
        mo61942i0(Base64Variants.m61865a(), bArr, i3, i4);
    }

    /* JADX INFO: renamed from: k1 */
    public abstract void mo61949k1(String str);

    /* JADX INFO: renamed from: l */
    public CharacterEscapes mo61950l() {
        return null;
    }

    /* JADX INFO: renamed from: l0 */
    public abstract void mo61951l0(boolean z2);

    /* JADX INFO: renamed from: m */
    public abstract ObjectCodec mo61952m();

    /* JADX INFO: renamed from: m1 */
    public abstract void mo61953m1(char[] cArr, int i3, int i4);

    /* JADX INFO: renamed from: n */
    public abstract int mo61954n();

    /* JADX INFO: renamed from: o1 */
    public void mo61955o1(SerializableString serializableString) {
        mo61960r1(serializableString.getValue());
    }

    /* JADX INFO: renamed from: p */
    public abstract JsonStreamContext mo61956p();

    /* JADX INFO: renamed from: q */
    public PrettyPrinter mo61957q() {
        return this.f69406b;
    }

    /* JADX INFO: renamed from: r */
    public abstract boolean mo61958r(Feature feature);

    /* JADX INFO: renamed from: r0 */
    public void mo61959r0(Object obj) throws JsonGenerationException {
        if (obj == null) {
            mo61906D0();
        } else {
            if (obj instanceof byte[]) {
                m61945j0((byte[]) obj);
                return;
            }
            throw new JsonGenerationException("No native support for writing embedded objects of type " + obj.getClass().getName(), this);
        }
    }

    /* JADX INFO: renamed from: r1 */
    public abstract void mo61960r1(String str);

    /* JADX INFO: renamed from: s */
    public JsonGenerator mo61961s(int i3, int i4) {
        return this;
    }

    /* JADX INFO: renamed from: s0 */
    public abstract void mo61962s0();

    /* JADX INFO: renamed from: s1 */
    public abstract void mo61963s1();

    /* JADX INFO: renamed from: t */
    public JsonGenerator mo61964t(int i3, int i4) {
        return mo61967w((i3 & i4) | (mo61954n() & (~i4)));
    }

    /* JADX INFO: renamed from: u */
    public JsonGenerator mo61965u(CharacterEscapes characterEscapes) {
        return this;
    }

    /* JADX INFO: renamed from: v */
    public void mo61966v(Object obj) {
        JsonStreamContext jsonStreamContextMo61956p = mo61956p();
        if (jsonStreamContextMo61956p != null) {
            jsonStreamContextMo61956p.mo62064i(obj);
        }
    }

    /* JADX INFO: renamed from: w */
    public abstract JsonGenerator mo61967w(int i3);

    /* JADX INFO: renamed from: w0 */
    public abstract void mo61968w0();

    /* JADX INFO: renamed from: w1 */
    public void mo61969w1(int i3) {
        mo61963s1();
    }

    /* JADX INFO: renamed from: x */
    public JsonGenerator mo61970x(int i3) {
        return this;
    }

    /* JADX INFO: renamed from: x1 */
    public void mo61971x1(Object obj) {
        mo61963s1();
        mo61966v(obj);
    }

    /* JADX INFO: renamed from: y0 */
    public void mo61972y0(long j3) {
        mo61903B0(Long.toString(j3));
    }

    /* JADX INFO: renamed from: y1 */
    public void mo61973y1(Object obj, int i3) {
        mo61969w1(i3);
        mo61966v(obj);
    }

    /* JADX INFO: renamed from: z0 */
    public abstract void mo61974z0(SerializableString serializableString);
}
