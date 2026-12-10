package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonStreamContext;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.ObjectCodec;
import com.fasterxml.jackson.core.SerializableString;
import com.fasterxml.jackson.core.base.ParserMinimalBase;
import com.fasterxml.jackson.core.exc.InputCoercionException;
import com.fasterxml.jackson.core.json.JsonWriteContext;
import com.fasterxml.jackson.core.util.ByteArrayBuilder;
import com.fasterxml.jackson.core.util.JacksonFeatureSet;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonSerializable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes8.dex */
public class TokenBuffer extends JsonGenerator {

    /* JADX INFO: renamed from: v */
    protected static final int f71589v = JsonGenerator.Feature.m61975a();

    /* JADX INFO: renamed from: g */
    protected ObjectCodec f71590g;

    /* JADX INFO: renamed from: h */
    protected JsonStreamContext f71591h;

    /* JADX INFO: renamed from: j */
    protected boolean f71593j;

    /* JADX INFO: renamed from: k */
    protected boolean f71594k;

    /* JADX INFO: renamed from: l */
    protected boolean f71595l;

    /* JADX INFO: renamed from: m */
    protected boolean f71596m;

    /* JADX INFO: renamed from: n */
    protected boolean f71597n;

    /* JADX INFO: renamed from: o */
    protected Segment f71598o;

    /* JADX INFO: renamed from: p */
    protected Segment f71599p;

    /* JADX INFO: renamed from: q */
    protected int f71600q;

    /* JADX INFO: renamed from: r */
    protected Object f71601r;

    /* JADX INFO: renamed from: s */
    protected Object f71602s;

    /* JADX INFO: renamed from: t */
    protected boolean f71603t = false;

    /* JADX INFO: renamed from: i */
    protected int f71592i = f71589v;

    /* JADX INFO: renamed from: u */
    protected JsonWriteContext f71604u = JsonWriteContext.m62368q(null);

    /* JADX INFO: renamed from: com.fasterxml.jackson.databind.util.TokenBuffer$1 */
    /* JADX INFO: loaded from: classes5.dex */
    static /* synthetic */ class C95341 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f71605a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f71606b;

        static {
            int[] iArr = new int[JsonParser.NumberType.values().length];
            f71606b = iArr;
            try {
                iArr[JsonParser.NumberType.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f71606b[JsonParser.NumberType.BIG_INTEGER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f71606b[JsonParser.NumberType.BIG_DECIMAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f71606b[JsonParser.NumberType.FLOAT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f71606b[JsonParser.NumberType.LONG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[JsonToken.values().length];
            f71605a = iArr2;
            try {
                iArr2[JsonToken.START_OBJECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f71605a[JsonToken.END_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f71605a[JsonToken.START_ARRAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f71605a[JsonToken.END_ARRAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f71605a[JsonToken.FIELD_NAME.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f71605a[JsonToken.VALUE_STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f71605a[JsonToken.VALUE_NUMBER_INT.ordinal()] = 7;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f71605a[JsonToken.VALUE_NUMBER_FLOAT.ordinal()] = 8;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f71605a[JsonToken.VALUE_TRUE.ordinal()] = 9;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f71605a[JsonToken.VALUE_FALSE.ordinal()] = 10;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f71605a[JsonToken.VALUE_NULL.ordinal()] = 11;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f71605a[JsonToken.VALUE_EMBEDDED_OBJECT.ordinal()] = 12;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    protected static final class Parser extends ParserMinimalBase {

        /* JADX INFO: renamed from: A */
        protected JsonLocation f71607A;

        /* JADX INFO: renamed from: r */
        protected ObjectCodec f71608r;

        /* JADX INFO: renamed from: s */
        protected final boolean f71609s;

        /* JADX INFO: renamed from: t */
        protected final boolean f71610t;

        /* JADX INFO: renamed from: u */
        protected final boolean f71611u;

        /* JADX INFO: renamed from: v */
        protected Segment f71612v;

        /* JADX INFO: renamed from: w */
        protected int f71613w;

        /* JADX INFO: renamed from: x */
        protected TokenBufferReadContext f71614x;

        /* JADX INFO: renamed from: y */
        protected boolean f71615y;

        /* JADX INFO: renamed from: z */
        protected transient ByteArrayBuilder f71616z;

        public Parser(Segment segment, ObjectCodec objectCodec, boolean z2, boolean z3, JsonStreamContext jsonStreamContext) {
            super(0);
            this.f71607A = null;
            this.f71612v = segment;
            this.f71613w = -1;
            this.f71608r = objectCodec;
            this.f71614x = TokenBufferReadContext.m65698m(jsonStreamContext);
            this.f71609s = z2;
            this.f71610t = z3;
            this.f71611u = z2 || z3;
        }

        /* JADX INFO: renamed from: C2 */
        private final boolean m65674C2(Number number) {
            return (number instanceof Short) || (number instanceof Byte);
        }

        /* JADX INFO: renamed from: D2 */
        private final boolean m65675D2(Number number) {
            return (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
        }

        /* JADX INFO: renamed from: A2 */
        protected long m65676A2(Number number) throws InputCoercionException {
            if (number instanceof BigInteger) {
                BigInteger bigInteger = (BigInteger) number;
                if (ParserMinimalBase.f69570l.compareTo(bigInteger) > 0 || ParserMinimalBase.f69571m.compareTo(bigInteger) < 0) {
                    m62164u2();
                }
            } else {
                if ((number instanceof Double) || (number instanceof Float)) {
                    double dDoubleValue = number.doubleValue();
                    if (dDoubleValue < -9.223372036854776E18d || dDoubleValue > 9.223372036854776E18d) {
                        m62164u2();
                    }
                    return (long) dDoubleValue;
                }
                if (number instanceof BigDecimal) {
                    BigDecimal bigDecimal = (BigDecimal) number;
                    if (ParserMinimalBase.f69572n.compareTo(bigDecimal) > 0 || ParserMinimalBase.f69573o.compareTo(bigDecimal) < 0) {
                        m62164u2();
                    }
                } else {
                    m62157n2();
                }
            }
            return number.longValue();
        }

        /* JADX INFO: renamed from: B2 */
        protected final Object m65677B2() {
            return this.f71612v.m65694j(this.f71613w);
        }

        /* JADX INFO: renamed from: E2 */
        public void m65678E2(JsonLocation jsonLocation) {
            this.f71607A = jsonLocation;
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* JADX INFO: renamed from: J */
        public int mo61990J() {
            Number numberMo61998W = this.f69576f == JsonToken.VALUE_NUMBER_INT ? (Number) m65677B2() : mo61998W();
            return ((numberMo61998W instanceof Integer) || m65674C2(numberMo61998W)) ? numberMo61998W.intValue() : m65680z2(numberMo61998W);
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* JADX INFO: renamed from: K */
        public long mo61991K() {
            Number numberMo61998W = this.f69576f == JsonToken.VALUE_NUMBER_INT ? (Number) m65677B2() : mo61998W();
            return ((numberMo61998W instanceof Long) || m65675D2(numberMo61998W)) ? numberMo61998W.longValue() : m65676A2(numberMo61998W);
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* JADX INFO: renamed from: K0 */
        public boolean mo61992K0() {
            return false;
        }

        @Override // com.fasterxml.jackson.core.base.ParserMinimalBase
        /* JADX INFO: renamed from: O1 */
        protected void mo62120O1() {
            m62157n2();
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* JADX INFO: renamed from: Q */
        public JsonParser.NumberType mo61995Q() throws JsonParseException {
            Number numberMo61998W = mo61998W();
            if (numberMo61998W instanceof Integer) {
                return JsonParser.NumberType.INT;
            }
            if (numberMo61998W instanceof Long) {
                return JsonParser.NumberType.LONG;
            }
            if (numberMo61998W instanceof Double) {
                return JsonParser.NumberType.DOUBLE;
            }
            if (numberMo61998W instanceof BigDecimal) {
                return JsonParser.NumberType.BIG_DECIMAL;
            }
            if (numberMo61998W instanceof BigInteger) {
                return JsonParser.NumberType.BIG_INTEGER;
            }
            if (numberMo61998W instanceof Float) {
                return JsonParser.NumberType.FLOAT;
            }
            if (numberMo61998W instanceof Short) {
                return JsonParser.NumberType.INT;
            }
            return null;
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* JADX INFO: renamed from: W */
        public final Number mo61998W() throws JsonParseException {
            m65679y2();
            Object objM65677B2 = m65677B2();
            if (objM65677B2 instanceof Number) {
                return (Number) objM65677B2;
            }
            if (objM65677B2 instanceof String) {
                String str = (String) objM65677B2;
                return str.indexOf(46) >= 0 ? Double.valueOf(Double.parseDouble(str)) : Long.valueOf(Long.parseLong(str));
            }
            if (objM65677B2 == null) {
                return null;
            }
            throw new IllegalStateException("Internal error: entry should be a Number, but is of type " + objM65677B2.getClass().getName());
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* JADX INFO: renamed from: Z */
        public Object mo62002Z() {
            return this.f71612v.m65692h(this.f71613w);
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* JADX INFO: renamed from: Z0 */
        public boolean mo62003Z0() {
            if (this.f69576f != JsonToken.VALUE_NUMBER_FLOAT) {
                return false;
            }
            Object objM65677B2 = m65677B2();
            if (objM65677B2 instanceof Double) {
                Double d3 = (Double) objM65677B2;
                return d3.isNaN() || d3.isInfinite();
            }
            if (!(objM65677B2 instanceof Float)) {
                return false;
            }
            Float f3 = (Float) objM65677B2;
            return f3.isNaN() || f3.isInfinite();
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* JADX INFO: renamed from: b0 */
        public JsonStreamContext mo62006b0() {
            return this.f71614x;
        }

        @Override // com.fasterxml.jackson.core.JsonParser, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f71615y) {
                return;
            }
            this.f71615y = true;
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* JADX INFO: renamed from: d */
        public boolean mo62008d() {
            return this.f71610t;
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* JADX INFO: renamed from: e */
        public boolean mo62009e() {
            return this.f71609s;
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* JADX INFO: renamed from: h */
        public String mo62011h() {
            JsonToken jsonToken = this.f69576f;
            return (jsonToken == JsonToken.START_OBJECT || jsonToken == JsonToken.START_ARRAY) ? this.f71614x.mo62060e().mo62057b() : this.f71614x.mo62057b();
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* JADX INFO: renamed from: h0 */
        public JacksonFeatureSet mo62012h0() {
            return JsonParser.f69428d;
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* JADX INFO: renamed from: h1 */
        public String mo62013h1() {
            Segment segment;
            if (this.f71615y || (segment = this.f71612v) == null) {
                return null;
            }
            int i3 = this.f71613w + 1;
            if (i3 < 16) {
                JsonToken jsonTokenM65697q = segment.m65697q(i3);
                JsonToken jsonToken = JsonToken.FIELD_NAME;
                if (jsonTokenM65697q == jsonToken) {
                    this.f71613w = i3;
                    this.f69576f = jsonToken;
                    Object objM65694j = this.f71612v.m65694j(i3);
                    String string = objM65694j instanceof String ? (String) objM65694j : objM65694j.toString();
                    this.f71614x.m65702o(string);
                    return string;
                }
            }
            if (mo62019j1() == JsonToken.FIELD_NAME) {
                return mo62011h();
            }
            return null;
        }

        @Override // com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser
        /* JADX INFO: renamed from: j0 */
        public String mo62018j0() {
            JsonToken jsonToken = this.f69576f;
            if (jsonToken == JsonToken.VALUE_STRING || jsonToken == JsonToken.FIELD_NAME) {
                Object objM65677B2 = m65677B2();
                return objM65677B2 instanceof String ? (String) objM65677B2 : ClassUtil.m65509a0(objM65677B2);
            }
            if (jsonToken == null) {
                return null;
            }
            int i3 = C95341.f71605a[jsonToken.ordinal()];
            return (i3 == 7 || i3 == 8) ? ClassUtil.m65509a0(m65677B2()) : this.f69576f.m62067b();
        }

        @Override // com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser
        /* JADX INFO: renamed from: j1 */
        public JsonToken mo62019j1() {
            Segment segment;
            if (this.f71615y || (segment = this.f71612v) == null) {
                return null;
            }
            int i3 = this.f71613w + 1;
            this.f71613w = i3;
            if (i3 >= 16) {
                this.f71613w = 0;
                Segment segmentM65696l = segment.m65696l();
                this.f71612v = segmentM65696l;
                if (segmentM65696l == null) {
                    return null;
                }
            }
            JsonToken jsonTokenM65697q = this.f71612v.m65697q(this.f71613w);
            this.f69576f = jsonTokenM65697q;
            if (jsonTokenM65697q == JsonToken.FIELD_NAME) {
                Object objM65677B2 = m65677B2();
                this.f71614x.m65702o(objM65677B2 instanceof String ? (String) objM65677B2 : objM65677B2.toString());
            } else if (jsonTokenM65697q == JsonToken.START_OBJECT) {
                this.f71614x = this.f71614x.m65700l();
            } else if (jsonTokenM65697q == JsonToken.START_ARRAY) {
                this.f71614x = this.f71614x.m65699k();
            } else if (jsonTokenM65697q == JsonToken.END_OBJECT || jsonTokenM65697q == JsonToken.END_ARRAY) {
                this.f71614x = this.f71614x.m65701n();
            } else {
                this.f71614x.m65703p();
            }
            return this.f69576f;
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* JADX INFO: renamed from: k */
        public BigInteger mo62020k() throws JsonParseException {
            Number numberMo61998W = mo61998W();
            if (numberMo61998W instanceof BigInteger) {
                return (BigInteger) numberMo61998W;
            }
            return mo61995Q() == JsonParser.NumberType.BIG_DECIMAL ? ((BigDecimal) numberMo61998W).toBigInteger() : BigInteger.valueOf(numberMo61998W.longValue());
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* JADX INFO: renamed from: k0 */
        public char[] mo62021k0() {
            String strMo62018j0 = mo62018j0();
            if (strMo62018j0 == null) {
                return null;
            }
            return strMo62018j0.toCharArray();
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* JADX INFO: renamed from: l0 */
        public int mo62024l0() {
            String strMo62018j0 = mo62018j0();
            if (strMo62018j0 == null) {
                return 0;
            }
            return strMo62018j0.length();
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* JADX INFO: renamed from: m */
        public byte[] mo62025m(Base64Variant base64Variant) throws JsonParseException {
            if (this.f69576f == JsonToken.VALUE_EMBEDDED_OBJECT) {
                Object objM65677B2 = m65677B2();
                if (objM65677B2 instanceof byte[]) {
                    return (byte[]) objM65677B2;
                }
            }
            if (this.f69576f != JsonToken.VALUE_STRING) {
                throw m62005b("Current token (" + this.f69576f + ") not VALUE_STRING (or VALUE_EMBEDDED_OBJECT with byte[]), cannot access as binary");
            }
            String strMo62018j0 = mo62018j0();
            if (strMo62018j0 == null) {
                return null;
            }
            ByteArrayBuilder byteArrayBuilder = this.f71616z;
            if (byteArrayBuilder == null) {
                byteArrayBuilder = new ByteArrayBuilder(100);
                this.f71616z = byteArrayBuilder;
            } else {
                byteArrayBuilder.m62797k();
            }
            m62144H1(strMo62018j0, byteArrayBuilder, base64Variant);
            return byteArrayBuilder.m62800n();
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* JADX INFO: renamed from: p */
        public ObjectCodec mo62029p() {
            return this.f71608r;
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* JADX INFO: renamed from: q */
        public JsonLocation mo62030q() {
            JsonLocation jsonLocation = this.f71607A;
            return jsonLocation == null ? JsonLocation.f69421i : jsonLocation;
        }

        @Override // com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser
        /* JADX INFO: renamed from: r */
        public String mo62031r() {
            return mo62011h();
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* JADX INFO: renamed from: r0 */
        public int mo62032r0() {
            return 0;
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* JADX INFO: renamed from: r1 */
        public int mo62033r1(Base64Variant base64Variant, OutputStream outputStream) throws IOException {
            byte[] bArrMo62025m = mo62025m(base64Variant);
            if (bArrMo62025m == null) {
                return 0;
            }
            outputStream.write(bArrMo62025m, 0, bArrMo62025m.length);
            return bArrMo62025m.length;
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* JADX INFO: renamed from: s0 */
        public JsonLocation mo62035s0() {
            return mo62030q();
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* JADX INFO: renamed from: u */
        public BigDecimal mo62038u() throws JsonParseException {
            Number numberMo61998W = mo61998W();
            if (numberMo61998W instanceof BigDecimal) {
                return (BigDecimal) numberMo61998W;
            }
            int i3 = C95341.f71606b[mo61995Q().ordinal()];
            if (i3 != 1) {
                if (i3 == 2) {
                    return new BigDecimal((BigInteger) numberMo61998W);
                }
                if (i3 != 5) {
                    return BigDecimal.valueOf(numberMo61998W.doubleValue());
                }
            }
            return BigDecimal.valueOf(numberMo61998W.longValue());
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* JADX INFO: renamed from: v */
        public double mo62039v() {
            return mo61998W().doubleValue();
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* JADX INFO: renamed from: w */
        public Object mo62040w() {
            if (this.f69576f == JsonToken.VALUE_EMBEDDED_OBJECT) {
                return m65677B2();
            }
            return null;
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* JADX INFO: renamed from: w0 */
        public Object mo62041w0() {
            return this.f71612v.m65693i(this.f71613w);
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* JADX INFO: renamed from: x */
        public float mo62043x() {
            return mo61998W().floatValue();
        }

        /* JADX INFO: renamed from: y2 */
        protected final void m65679y2() throws JsonParseException {
            JsonToken jsonToken = this.f69576f;
            if (jsonToken == null || !jsonToken.m62069d()) {
                throw m62005b("Current token (" + this.f69576f + ") not numeric, cannot use numeric value accessors");
            }
        }

        /* JADX INFO: renamed from: z2 */
        protected int m65680z2(Number number) throws InputCoercionException {
            if (number instanceof Long) {
                long jLongValue = number.longValue();
                int i3 = (int) jLongValue;
                if (i3 != jLongValue) {
                    m62161r2();
                }
                return i3;
            }
            if (number instanceof BigInteger) {
                BigInteger bigInteger = (BigInteger) number;
                if (ParserMinimalBase.f69568j.compareTo(bigInteger) > 0 || ParserMinimalBase.f69569k.compareTo(bigInteger) < 0) {
                    m62161r2();
                }
            } else {
                if ((number instanceof Double) || (number instanceof Float)) {
                    double dDoubleValue = number.doubleValue();
                    if (dDoubleValue < -2.147483648E9d || dDoubleValue > 2.147483647E9d) {
                        m62161r2();
                    }
                    return (int) dDoubleValue;
                }
                if (number instanceof BigDecimal) {
                    BigDecimal bigDecimal = (BigDecimal) number;
                    if (ParserMinimalBase.f69574p.compareTo(bigDecimal) > 0 || ParserMinimalBase.f69575q.compareTo(bigDecimal) < 0) {
                        m62161r2();
                    }
                } else {
                    m62157n2();
                }
            }
            return number.intValue();
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    protected static final class Segment {

        /* JADX INFO: renamed from: e */
        private static final JsonToken[] f71617e;

        /* JADX INFO: renamed from: a */
        protected Segment f71618a;

        /* JADX INFO: renamed from: b */
        protected long f71619b;

        /* JADX INFO: renamed from: c */
        protected final Object[] f71620c = new Object[16];

        /* JADX INFO: renamed from: d */
        protected TreeMap f71621d;

        static {
            JsonToken[] jsonTokenArr = new JsonToken[16];
            f71617e = jsonTokenArr;
            JsonToken[] jsonTokenArrValues = JsonToken.values();
            System.arraycopy(jsonTokenArrValues, 1, jsonTokenArr, 1, Math.min(15, jsonTokenArrValues.length - 1));
        }

        /* JADX INFO: renamed from: a */
        private final int m65681a(int i3) {
            return i3 + i3 + 1;
        }

        /* JADX INFO: renamed from: b */
        private final int m65682b(int i3) {
            return i3 + i3;
        }

        /* JADX INFO: renamed from: g */
        private final void m65683g(int i3, Object obj, Object obj2) {
            if (this.f71621d == null) {
                this.f71621d = new TreeMap();
            }
            if (obj != null) {
                this.f71621d.put(Integer.valueOf(m65681a(i3)), obj);
            }
            if (obj2 != null) {
                this.f71621d.put(Integer.valueOf(m65682b(i3)), obj2);
            }
        }

        /* JADX INFO: renamed from: m */
        private void m65684m(int i3, JsonToken jsonToken) {
            long jOrdinal = jsonToken.ordinal();
            if (i3 > 0) {
                jOrdinal <<= i3 << 2;
            }
            this.f71619b |= jOrdinal;
        }

        /* JADX INFO: renamed from: n */
        private void m65685n(int i3, JsonToken jsonToken, Object obj) {
            this.f71620c[i3] = obj;
            long jOrdinal = jsonToken.ordinal();
            if (i3 > 0) {
                jOrdinal <<= i3 << 2;
            }
            this.f71619b |= jOrdinal;
        }

        /* JADX INFO: renamed from: o */
        private void m65686o(int i3, JsonToken jsonToken, Object obj, Object obj2) {
            long jOrdinal = jsonToken.ordinal();
            if (i3 > 0) {
                jOrdinal <<= i3 << 2;
            }
            this.f71619b = jOrdinal | this.f71619b;
            m65683g(i3, obj, obj2);
        }

        /* JADX INFO: renamed from: p */
        private void m65687p(int i3, JsonToken jsonToken, Object obj, Object obj2, Object obj3) {
            this.f71620c[i3] = obj;
            long jOrdinal = jsonToken.ordinal();
            if (i3 > 0) {
                jOrdinal <<= i3 << 2;
            }
            this.f71619b = jOrdinal | this.f71619b;
            m65683g(i3, obj2, obj3);
        }

        /* JADX INFO: renamed from: c */
        public Segment m65688c(int i3, JsonToken jsonToken) {
            if (i3 < 16) {
                m65684m(i3, jsonToken);
                return null;
            }
            Segment segment = new Segment();
            this.f71618a = segment;
            segment.m65684m(0, jsonToken);
            return this.f71618a;
        }

        /* JADX INFO: renamed from: d */
        public Segment m65689d(int i3, JsonToken jsonToken, Object obj) {
            if (i3 < 16) {
                m65685n(i3, jsonToken, obj);
                return null;
            }
            Segment segment = new Segment();
            this.f71618a = segment;
            segment.m65685n(0, jsonToken, obj);
            return this.f71618a;
        }

        /* JADX INFO: renamed from: e */
        public Segment m65690e(int i3, JsonToken jsonToken, Object obj, Object obj2) {
            if (i3 < 16) {
                m65686o(i3, jsonToken, obj, obj2);
                return null;
            }
            Segment segment = new Segment();
            this.f71618a = segment;
            segment.m65686o(0, jsonToken, obj, obj2);
            return this.f71618a;
        }

        /* JADX INFO: renamed from: f */
        public Segment m65691f(int i3, JsonToken jsonToken, Object obj, Object obj2, Object obj3) {
            if (i3 < 16) {
                m65687p(i3, jsonToken, obj, obj2, obj3);
                return null;
            }
            Segment segment = new Segment();
            this.f71618a = segment;
            segment.m65687p(0, jsonToken, obj, obj2, obj3);
            return this.f71618a;
        }

        /* JADX INFO: renamed from: h */
        Object m65692h(int i3) {
            TreeMap treeMap = this.f71621d;
            if (treeMap == null) {
                return null;
            }
            return treeMap.get(Integer.valueOf(m65681a(i3)));
        }

        /* JADX INFO: renamed from: i */
        Object m65693i(int i3) {
            TreeMap treeMap = this.f71621d;
            if (treeMap == null) {
                return null;
            }
            return treeMap.get(Integer.valueOf(m65682b(i3)));
        }

        /* JADX INFO: renamed from: j */
        public Object m65694j(int i3) {
            return this.f71620c[i3];
        }

        /* JADX INFO: renamed from: k */
        public boolean m65695k() {
            return this.f71621d != null;
        }

        /* JADX INFO: renamed from: l */
        public Segment m65696l() {
            return this.f71618a;
        }

        /* JADX INFO: renamed from: q */
        public JsonToken m65697q(int i3) {
            long j3 = this.f71619b;
            if (i3 > 0) {
                j3 >>= i3 << 2;
            }
            return f71617e[((int) j3) & 15];
        }
    }

    public TokenBuffer(JsonParser jsonParser, DeserializationContext deserializationContext) {
        this.f71590g = jsonParser.mo62029p();
        this.f71591h = jsonParser.mo62006b0();
        Segment segment = new Segment();
        this.f71599p = segment;
        this.f71598o = segment;
        this.f71600q = 0;
        this.f71594k = jsonParser.mo62009e();
        boolean zMo62008d = jsonParser.mo62008d();
        this.f71595l = zMo62008d;
        this.f71596m = this.f71594k || zMo62008d;
        this.f71597n = deserializationContext != null ? deserializationContext.m63081u0(DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS) : false;
    }

    /* JADX INFO: renamed from: h2 */
    private final void m65655h2(StringBuilder sb) {
        Object objM65692h = this.f71599p.m65692h(this.f71600q - 1);
        if (objM65692h != null) {
            sb.append("[objectId=");
            sb.append(String.valueOf(objM65692h));
            sb.append(']');
        }
        Object objM65693i = this.f71599p.m65693i(this.f71600q - 1);
        if (objM65693i != null) {
            sb.append("[typeId=");
            sb.append(String.valueOf(objM65693i));
            sb.append(']');
        }
    }

    /* JADX INFO: renamed from: l2 */
    private final void m65656l2(JsonParser jsonParser) {
        Object objMo62041w0 = jsonParser.mo62041w0();
        this.f71601r = objMo62041w0;
        if (objMo62041w0 != null) {
            this.f71603t = true;
        }
        Object objMo62002Z = jsonParser.mo62002Z();
        this.f71602s = objMo62002Z;
        if (objMo62002Z != null) {
            this.f71603t = true;
        }
    }

    /* JADX INFO: renamed from: n2 */
    private void m65657n2(JsonParser jsonParser, JsonToken jsonToken) {
        if (this.f71596m) {
            m65656l2(jsonParser);
        }
        switch (C95341.f71605a[jsonToken.ordinal()]) {
            case 6:
                if (jsonParser.mo61992K0()) {
                    mo61917O1(jsonParser.mo62021k0(), jsonParser.mo62032r0(), jsonParser.mo62024l0());
                    return;
                } else {
                    mo61914K1(jsonParser.mo62018j0());
                    return;
                }
            case 7:
                int i3 = C95341.f71606b[jsonParser.mo61995Q().ordinal()];
                if (i3 == 1) {
                    mo61909H0(jsonParser.mo61990J());
                    return;
                } else if (i3 != 2) {
                    mo61913K0(jsonParser.mo61991K());
                    return;
                } else {
                    mo61921U0(jsonParser.mo62020k());
                    return;
                }
            case 8:
                if (this.f71597n) {
                    mo61916M0(jsonParser.mo62038u());
                    return;
                } else {
                    m65662k2(JsonToken.VALUE_NUMBER_FLOAT, jsonParser.mo62001Y());
                    return;
                }
            case 9:
                mo61951l0(true);
                return;
            case 10:
                mo61951l0(false);
                return;
            case 11:
                mo61906D0();
                return;
            case 12:
                mo61924W0(jsonParser.mo62040w());
                return;
            default:
                throw new RuntimeException("Internal error: unexpected token: " + jsonToken);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: A1 */
    public final void mo61902A1() {
        this.f71604u.m62380x();
        m65660i2(JsonToken.START_OBJECT);
        this.f71604u = this.f71604u.m62372o();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: B0 */
    public final void mo61903B0(String str) throws JsonGenerationException {
        this.f71604u.m62379w(str);
        m65659f2(str);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: B1 */
    public void mo61904B1(Object obj) {
        this.f71604u.m62380x();
        m65660i2(JsonToken.START_OBJECT);
        this.f71604u = this.f71604u.m62373p(obj);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: C1 */
    public void mo61905C1(Object obj, int i3) {
        this.f71604u.m62380x();
        m65660i2(JsonToken.START_OBJECT);
        this.f71604u = this.f71604u.m62373p(obj);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: D0 */
    public void mo61906D0() {
        m65661j2(JsonToken.VALUE_NULL);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: F0 */
    public void mo61907F0(double d3) {
        m65662k2(JsonToken.VALUE_NUMBER_FLOAT, Double.valueOf(d3));
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: G0 */
    public void mo61908G0(float f3) {
        m65662k2(JsonToken.VALUE_NUMBER_FLOAT, Float.valueOf(f3));
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: H0 */
    public void mo61909H0(int i3) {
        m65662k2(JsonToken.VALUE_NUMBER_INT, Integer.valueOf(i3));
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: H1 */
    public void mo61910H1(SerializableString serializableString) {
        if (serializableString == null) {
            mo61906D0();
        } else {
            m65662k2(JsonToken.VALUE_STRING, serializableString);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: K0 */
    public void mo61913K0(long j3) {
        m65662k2(JsonToken.VALUE_NUMBER_INT, Long.valueOf(j3));
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: K1 */
    public void mo61914K1(String str) {
        if (str == null) {
            mo61906D0();
        } else {
            m65662k2(JsonToken.VALUE_STRING, str);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: L0 */
    public void mo61915L0(String str) {
        m65662k2(JsonToken.VALUE_NUMBER_FLOAT, str);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: M0 */
    public void mo61916M0(BigDecimal bigDecimal) {
        if (bigDecimal == null) {
            mo61906D0();
        } else {
            m65662k2(JsonToken.VALUE_NUMBER_FLOAT, bigDecimal);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: O1 */
    public void mo61917O1(char[] cArr, int i3, int i4) {
        mo61914K1(new String(cArr, i3, i4));
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: T1 */
    public void mo61920T1(Object obj) {
        this.f71601r = obj;
        this.f71603t = true;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: U0 */
    public void mo61921U0(BigInteger bigInteger) {
        if (bigInteger == null) {
            mo61906D0();
        } else {
            m65662k2(JsonToken.VALUE_NUMBER_INT, bigInteger);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: V0 */
    public void mo61922V0(short s2) {
        m65662k2(JsonToken.VALUE_NUMBER_INT, Short.valueOf(s2));
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: W0 */
    public void mo61924W0(Object obj) {
        if (obj == null) {
            mo61906D0();
            return;
        }
        if (obj.getClass() == byte[].class || (obj instanceof RawValue)) {
            m65662k2(JsonToken.VALUE_EMBEDDED_OBJECT, obj);
            return;
        }
        ObjectCodec objectCodec = this.f71590g;
        if (objectCodec == null) {
            m65662k2(JsonToken.VALUE_EMBEDDED_OBJECT, obj);
        } else {
            objectCodec.mo62078c(this, obj);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: X0 */
    public void mo61925X0(Object obj) {
        this.f71602s = obj;
        this.f71603t = true;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: b */
    protected void mo61932b() {
        throw new UnsupportedOperationException("Called operation not supported for TokenBuffer");
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: b0 */
    public int mo61933b0(Base64Variant base64Variant, InputStream inputStream, int i3) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: b2 */
    protected final void m65658b2(JsonToken jsonToken) {
        Segment segmentM65688c = this.f71599p.m65688c(this.f71600q, jsonToken);
        if (segmentM65688c == null) {
            this.f71600q++;
        } else {
            this.f71599p = segmentM65688c;
            this.f71600q = 1;
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f71593j = true;
    }

    /* JADX INFO: renamed from: f2 */
    protected final void m65659f2(Object obj) {
        Segment segmentM65691f = this.f71603t ? this.f71599p.m65691f(this.f71600q, JsonToken.FIELD_NAME, obj, this.f71602s, this.f71601r) : this.f71599p.m65689d(this.f71600q, JsonToken.FIELD_NAME, obj);
        if (segmentM65691f == null) {
            this.f71600q++;
        } else {
            this.f71599p = segmentM65691f;
            this.f71600q = 1;
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator, java.io.Flushable
    public void flush() {
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: h */
    public boolean mo61938h() {
        return true;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: i */
    public boolean mo61941i() {
        return this.f71595l;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: i0 */
    public void mo61942i0(Base64Variant base64Variant, byte[] bArr, int i3, int i4) {
        byte[] bArr2 = new byte[i4];
        System.arraycopy(bArr, i3, bArr2, 0, i4);
        mo61924W0(bArr2);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: i1 */
    public void mo61943i1(char c3) {
        mo61932b();
    }

    /* JADX INFO: renamed from: i2 */
    protected final void m65660i2(JsonToken jsonToken) {
        Segment segmentM65690e = this.f71603t ? this.f71599p.m65690e(this.f71600q, jsonToken, this.f71602s, this.f71601r) : this.f71599p.m65688c(this.f71600q, jsonToken);
        if (segmentM65690e == null) {
            this.f71600q++;
        } else {
            this.f71599p = segmentM65690e;
            this.f71600q = 1;
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: j */
    public boolean mo61944j() {
        return this.f71594k;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: j1 */
    public void mo61946j1(SerializableString serializableString) {
        mo61932b();
    }

    /* JADX INFO: renamed from: j2 */
    protected final void m65661j2(JsonToken jsonToken) {
        this.f71604u.m62380x();
        Segment segmentM65690e = this.f71603t ? this.f71599p.m65690e(this.f71600q, jsonToken, this.f71602s, this.f71601r) : this.f71599p.m65688c(this.f71600q, jsonToken);
        if (segmentM65690e == null) {
            this.f71600q++;
        } else {
            this.f71599p = segmentM65690e;
            this.f71600q = 1;
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: k */
    public JsonGenerator mo61947k(JsonGenerator.Feature feature) {
        this.f71592i = (~feature.m61978d()) & this.f71592i;
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: k1 */
    public void mo61949k1(String str) {
        mo61932b();
    }

    /* JADX INFO: renamed from: k2 */
    protected final void m65662k2(JsonToken jsonToken, Object obj) {
        this.f71604u.m62380x();
        Segment segmentM65691f = this.f71603t ? this.f71599p.m65691f(this.f71600q, jsonToken, obj, this.f71602s, this.f71601r) : this.f71599p.m65689d(this.f71600q, jsonToken, obj);
        if (segmentM65691f == null) {
            this.f71600q++;
        } else {
            this.f71599p = segmentM65691f;
            this.f71600q = 1;
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: l0 */
    public void mo61951l0(boolean z2) {
        m65661j2(z2 ? JsonToken.VALUE_TRUE : JsonToken.VALUE_FALSE);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: m */
    public ObjectCodec mo61952m() {
        return this.f71590g;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: m1 */
    public void mo61953m1(char[] cArr, int i3, int i4) {
        mo61932b();
    }

    /* JADX INFO: renamed from: m2 */
    protected void m65663m2(JsonParser jsonParser) throws JsonGenerationException {
        int i3 = 1;
        while (true) {
            JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
            if (jsonTokenMo62019j1 == null) {
                return;
            }
            int i4 = C95341.f71605a[jsonTokenMo62019j1.ordinal()];
            if (i4 == 1) {
                if (this.f71596m) {
                    m65656l2(jsonParser);
                }
                mo61902A1();
            } else if (i4 == 2) {
                mo61968w0();
                i3--;
                if (i3 == 0) {
                    return;
                }
            } else if (i4 == 3) {
                if (this.f71596m) {
                    m65656l2(jsonParser);
                }
                mo61963s1();
            } else if (i4 == 4) {
                mo61962s0();
                i3--;
                if (i3 == 0) {
                    return;
                }
            } else if (i4 != 5) {
                m65657n2(jsonParser, jsonTokenMo62019j1);
            } else {
                if (this.f71596m) {
                    m65656l2(jsonParser);
                }
                mo61903B0(jsonParser.mo62011h());
            }
            i3++;
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: n */
    public int mo61954n() {
        return this.f71592i;
    }

    /* JADX INFO: renamed from: o2 */
    public TokenBuffer m65664o2(TokenBuffer tokenBuffer) {
        if (!this.f71594k) {
            this.f71594k = tokenBuffer.mo61944j();
        }
        if (!this.f71595l) {
            this.f71595l = tokenBuffer.mo61941i();
        }
        this.f71596m = this.f71594k || this.f71595l;
        JsonParser jsonParserM65665p2 = tokenBuffer.m65665p2();
        while (jsonParserM65665p2.mo62019j1() != null) {
            m65669t2(jsonParserM65665p2);
        }
        return this;
    }

    /* JADX INFO: renamed from: p2 */
    public JsonParser m65665p2() {
        return m65667r2(this.f71590g);
    }

    /* JADX INFO: renamed from: q2 */
    public JsonParser m65666q2(JsonParser jsonParser) {
        Parser parser = new Parser(this.f71598o, jsonParser.mo62029p(), this.f71594k, this.f71595l, this.f71591h);
        parser.m65678E2(jsonParser.mo62035s0());
        return parser;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: r */
    public boolean mo61958r(JsonGenerator.Feature feature) {
        return (feature.m61978d() & this.f71592i) != 0;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: r0 */
    public void mo61959r0(Object obj) {
        m65662k2(JsonToken.VALUE_EMBEDDED_OBJECT, obj);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: r1 */
    public void mo61960r1(String str) {
        m65662k2(JsonToken.VALUE_EMBEDDED_OBJECT, new RawValue(str));
    }

    /* JADX INFO: renamed from: r2 */
    public JsonParser m65667r2(ObjectCodec objectCodec) {
        return new Parser(this.f71598o, objectCodec, this.f71594k, this.f71595l, this.f71591h);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: s0 */
    public final void mo61962s0() {
        m65658b2(JsonToken.END_ARRAY);
        JsonWriteContext jsonWriteContextMo62060e = this.f71604u.mo62060e();
        if (jsonWriteContextMo62060e != null) {
            this.f71604u = jsonWriteContextMo62060e;
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: s1 */
    public final void mo61963s1() {
        this.f71604u.m62380x();
        m65660i2(JsonToken.START_ARRAY);
        this.f71604u = this.f71604u.m62370m();
    }

    /* JADX INFO: renamed from: s2 */
    public JsonParser m65668s2() {
        JsonParser jsonParserM65667r2 = m65667r2(this.f71590g);
        jsonParserM65667r2.mo62019j1();
        return jsonParserM65667r2;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: t */
    public JsonGenerator mo61964t(int i3, int i4) {
        this.f71592i = (i3 & i4) | (mo61954n() & (~i4));
        return this;
    }

    /* JADX INFO: renamed from: t2 */
    public void m65669t2(JsonParser jsonParser) {
        JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
        if (jsonTokenMo62014i == JsonToken.FIELD_NAME) {
            if (this.f71596m) {
                m65656l2(jsonParser);
            }
            mo61903B0(jsonParser.mo62011h());
            jsonTokenMo62014i = jsonParser.mo62019j1();
        } else if (jsonTokenMo62014i == null) {
            throw new IllegalStateException("No token available from argument `JsonParser`");
        }
        int i3 = C95341.f71605a[jsonTokenMo62014i.ordinal()];
        if (i3 == 1) {
            if (this.f71596m) {
                m65656l2(jsonParser);
            }
            mo61902A1();
            m65663m2(jsonParser);
            return;
        }
        if (i3 == 2) {
            mo61968w0();
            return;
        }
        if (i3 != 3) {
            if (i3 != 4) {
                m65657n2(jsonParser, jsonTokenMo62014i);
                return;
            } else {
                mo61962s0();
                return;
            }
        }
        if (this.f71596m) {
            m65656l2(jsonParser);
        }
        mo61963s1();
        m65663m2(jsonParser);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[TokenBuffer: ");
        JsonParser jsonParserM65665p2 = m65665p2();
        int i3 = 0;
        boolean z2 = this.f71594k || this.f71595l;
        while (true) {
            try {
                JsonToken jsonTokenMo62019j1 = jsonParserM65665p2.mo62019j1();
                if (jsonTokenMo62019j1 == null) {
                    break;
                }
                if (z2) {
                    m65655h2(sb);
                }
                if (i3 < 100) {
                    if (i3 > 0) {
                        sb.append(", ");
                    }
                    sb.append(jsonTokenMo62019j1.toString());
                    if (jsonTokenMo62019j1 == JsonToken.FIELD_NAME) {
                        sb.append('(');
                        sb.append(jsonParserM65665p2.mo62011h());
                        sb.append(')');
                    }
                }
                i3++;
            } catch (IOException e3) {
                throw new IllegalStateException(e3);
            }
        }
        if (i3 >= 100) {
            sb.append(" ... (truncated ");
            sb.append(i3 - 100);
            sb.append(" entries)");
        }
        sb.append(']');
        return sb.toString();
    }

    /* JADX INFO: renamed from: u2 */
    public TokenBuffer m65670u2(JsonParser jsonParser, DeserializationContext deserializationContext) throws JsonMappingException {
        JsonToken jsonTokenMo62019j1;
        if (!jsonParser.mo61993L0(JsonToken.FIELD_NAME)) {
            m65669t2(jsonParser);
            return this;
        }
        mo61902A1();
        do {
            m65669t2(jsonParser);
            jsonTokenMo62019j1 = jsonParser.mo62019j1();
        } while (jsonTokenMo62019j1 == JsonToken.FIELD_NAME);
        JsonToken jsonToken = JsonToken.END_OBJECT;
        if (jsonTokenMo62019j1 != jsonToken) {
            deserializationContext.m63044Q0(TokenBuffer.class, jsonToken, "Expected END_OBJECT after copying contents of a JsonParser into TokenBuffer, got " + jsonTokenMo62019j1, new Object[0]);
        }
        mo61968w0();
        return this;
    }

    /* JADX INFO: renamed from: v2 */
    public JsonToken m65671v2() {
        return this.f71598o.m65697q(0);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: w */
    public JsonGenerator mo61967w(int i3) {
        this.f71592i = i3;
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: w0 */
    public final void mo61968w0() {
        m65658b2(JsonToken.END_OBJECT);
        JsonWriteContext jsonWriteContextMo62060e = this.f71604u.mo62060e();
        if (jsonWriteContextMo62060e != null) {
            this.f71604u = jsonWriteContextMo62060e;
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: w2, reason: merged with bridge method [inline-methods] */
    public final JsonWriteContext mo61956p() {
        return this.f71604u;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: x1 */
    public void mo61971x1(Object obj) {
        this.f71604u.m62380x();
        m65660i2(JsonToken.START_ARRAY);
        this.f71604u = this.f71604u.m62371n(obj);
    }

    /* JADX INFO: renamed from: x2 */
    public void m65673x2(JsonGenerator jsonGenerator) throws JsonGenerationException {
        Segment segmentM65696l = this.f71598o;
        boolean z2 = this.f71596m;
        boolean z3 = z2 && segmentM65696l.m65695k();
        int i3 = -1;
        while (true) {
            i3++;
            if (i3 >= 16) {
                segmentM65696l = segmentM65696l.m65696l();
                if (segmentM65696l == null) {
                    return;
                }
                z3 = z2 && segmentM65696l.m65695k();
                i3 = 0;
            }
            JsonToken jsonTokenM65697q = segmentM65696l.m65697q(i3);
            if (jsonTokenM65697q == null) {
                return;
            }
            if (z3) {
                Object objM65692h = segmentM65696l.m65692h(i3);
                if (objM65692h != null) {
                    jsonGenerator.mo61925X0(objM65692h);
                }
                Object objM65693i = segmentM65696l.m65693i(i3);
                if (objM65693i != null) {
                    jsonGenerator.mo61920T1(objM65693i);
                }
            }
            switch (C95341.f71605a[jsonTokenM65697q.ordinal()]) {
                case 1:
                    jsonGenerator.mo61902A1();
                    break;
                case 2:
                    jsonGenerator.mo61968w0();
                    break;
                case 3:
                    jsonGenerator.mo61963s1();
                    break;
                case 4:
                    jsonGenerator.mo61962s0();
                    break;
                case 5:
                    Object objM65694j = segmentM65696l.m65694j(i3);
                    if (!(objM65694j instanceof SerializableString)) {
                        jsonGenerator.mo61903B0((String) objM65694j);
                    } else {
                        jsonGenerator.mo61974z0((SerializableString) objM65694j);
                    }
                    break;
                case 6:
                    Object objM65694j2 = segmentM65696l.m65694j(i3);
                    if (!(objM65694j2 instanceof SerializableString)) {
                        jsonGenerator.mo61914K1((String) objM65694j2);
                    } else {
                        jsonGenerator.mo61910H1((SerializableString) objM65694j2);
                    }
                    break;
                case 7:
                    Object objM65694j3 = segmentM65696l.m65694j(i3);
                    if (objM65694j3 instanceof Integer) {
                        jsonGenerator.mo61909H0(((Integer) objM65694j3).intValue());
                    } else if (objM65694j3 instanceof BigInteger) {
                        jsonGenerator.mo61921U0((BigInteger) objM65694j3);
                    } else if (objM65694j3 instanceof Long) {
                        jsonGenerator.mo61913K0(((Long) objM65694j3).longValue());
                    } else if (!(objM65694j3 instanceof Short)) {
                        jsonGenerator.mo61909H0(((Number) objM65694j3).intValue());
                    } else {
                        jsonGenerator.mo61922V0(((Short) objM65694j3).shortValue());
                    }
                    break;
                case 8:
                    Object objM65694j4 = segmentM65696l.m65694j(i3);
                    if (objM65694j4 instanceof Double) {
                        jsonGenerator.mo61907F0(((Double) objM65694j4).doubleValue());
                    } else if (objM65694j4 instanceof BigDecimal) {
                        jsonGenerator.mo61916M0((BigDecimal) objM65694j4);
                    } else if (objM65694j4 instanceof Float) {
                        jsonGenerator.mo61908G0(((Float) objM65694j4).floatValue());
                    } else if (objM65694j4 == null) {
                        jsonGenerator.mo61906D0();
                    } else if (!(objM65694j4 instanceof String)) {
                        m61930a(String.format("Unrecognized value type for VALUE_NUMBER_FLOAT: %s, cannot serialize", objM65694j4.getClass().getName()));
                    } else {
                        jsonGenerator.mo61915L0((String) objM65694j4);
                    }
                    break;
                case 9:
                    jsonGenerator.mo61951l0(true);
                    break;
                case 10:
                    jsonGenerator.mo61951l0(false);
                    break;
                case 11:
                    jsonGenerator.mo61906D0();
                    break;
                case 12:
                    Object objM65694j5 = segmentM65696l.m65694j(i3);
                    if (objM65694j5 instanceof RawValue) {
                        ((RawValue) objM65694j5).m65626c(jsonGenerator);
                    } else if (!(objM65694j5 instanceof JsonSerializable)) {
                        jsonGenerator.mo61959r0(objM65694j5);
                    } else {
                        jsonGenerator.mo61924W0(objM65694j5);
                    }
                    break;
                default:
                    throw new RuntimeException("Internal error: should never end up through this code path");
            }
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: y1 */
    public void mo61973y1(Object obj, int i3) {
        this.f71604u.m62380x();
        m65660i2(JsonToken.START_ARRAY);
        this.f71604u = this.f71604u.m62371n(obj);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: z0 */
    public void mo61974z0(SerializableString serializableString) throws JsonGenerationException {
        this.f71604u.m62379w(serializableString.getValue());
        m65659f2(serializableString);
    }
}
