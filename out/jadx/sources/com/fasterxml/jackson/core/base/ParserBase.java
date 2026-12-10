package com.fasterxml.jackson.core.base;

import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.exc.InputCoercionException;
import com.fasterxml.jackson.core.json.DupDetector;
import com.fasterxml.jackson.core.json.JsonReadContext;
import com.fasterxml.jackson.core.p195io.ContentReference;
import com.fasterxml.jackson.core.p195io.IOContext;
import com.fasterxml.jackson.core.p195io.NumberInput;
import com.fasterxml.jackson.core.util.ByteArrayBuilder;
import com.fasterxml.jackson.core.util.JacksonFeatureSet;
import com.fasterxml.jackson.core.util.TextBuffer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;

/* JADX INFO: loaded from: classes11.dex */
public abstract class ParserBase extends ParserMinimalBase {

    /* JADX INFO: renamed from: S */
    protected static final JacksonFeatureSet f69538S = JsonParser.f69428d;

    /* JADX INFO: renamed from: A */
    protected int f69539A;

    /* JADX INFO: renamed from: B */
    protected JsonReadContext f69540B;

    /* JADX INFO: renamed from: C */
    protected JsonToken f69541C;

    /* JADX INFO: renamed from: D */
    protected final TextBuffer f69542D;

    /* JADX INFO: renamed from: E */
    protected char[] f69543E;

    /* JADX INFO: renamed from: F */
    protected boolean f69544F;

    /* JADX INFO: renamed from: G */
    protected ByteArrayBuilder f69545G;

    /* JADX INFO: renamed from: H */
    protected byte[] f69546H;

    /* JADX INFO: renamed from: I */
    protected int f69547I;

    /* JADX INFO: renamed from: J */
    protected int f69548J;

    /* JADX INFO: renamed from: K */
    protected long f69549K;

    /* JADX INFO: renamed from: L */
    protected double f69550L;

    /* JADX INFO: renamed from: M */
    protected BigInteger f69551M;

    /* JADX INFO: renamed from: N */
    protected BigDecimal f69552N;

    /* JADX INFO: renamed from: O */
    protected boolean f69553O;

    /* JADX INFO: renamed from: P */
    protected int f69554P;

    /* JADX INFO: renamed from: Q */
    protected int f69555Q;

    /* JADX INFO: renamed from: R */
    protected int f69556R;

    /* JADX INFO: renamed from: r */
    protected final IOContext f69557r;

    /* JADX INFO: renamed from: s */
    protected boolean f69558s;

    /* JADX INFO: renamed from: t */
    protected int f69559t;

    /* JADX INFO: renamed from: u */
    protected int f69560u;

    /* JADX INFO: renamed from: v */
    protected long f69561v;

    /* JADX INFO: renamed from: w */
    protected int f69562w;

    /* JADX INFO: renamed from: x */
    protected int f69563x;

    /* JADX INFO: renamed from: y */
    protected long f69564y;

    /* JADX INFO: renamed from: z */
    protected int f69565z;

    protected ParserBase(IOContext iOContext, int i3) {
        super(i3);
        this.f69562w = 1;
        this.f69565z = 1;
        this.f69547I = 0;
        this.f69557r = iOContext;
        this.f69542D = iOContext.m62264k();
        this.f69540B = JsonReadContext.m62355o(JsonParser.Feature.STRICT_DUPLICATE_DETECTION.m62050c(i3) ? DupDetector.m62347f(this) : null);
    }

    /* JADX INFO: renamed from: K2 */
    private void m62105K2(int i3) throws JsonParseException {
        try {
            if (i3 == 16) {
                this.f69552N = this.f69542D.m62833h();
                this.f69547I = 16;
            } else {
                this.f69550L = this.f69542D.m62834i();
                this.f69547I = 8;
            }
        } catch (NumberFormatException e3) {
            m62159p2("Malformed numeric value (" + m62147X1(this.f69542D.m62837l()) + ")", e3);
        }
    }

    /* JADX INFO: renamed from: L2 */
    private void m62106L2(int i3) throws JsonParseException, InputCoercionException {
        String strM62837l = this.f69542D.m62837l();
        try {
            int i4 = this.f69554P;
            char[] cArrM62844u = this.f69542D.m62844u();
            int iM62845v = this.f69542D.m62845v();
            boolean z2 = this.f69553O;
            if (z2) {
                iM62845v++;
            }
            if (NumberInput.m62291b(cArrM62844u, iM62845v, i4, z2)) {
                this.f69549K = Long.parseLong(strM62837l);
                this.f69547I = 2;
                return;
            }
            if (i3 == 1 || i3 == 2) {
                m62121O2(i3, strM62837l);
            }
            if (i3 != 8 && i3 != 32) {
                this.f69551M = new BigInteger(strM62837l);
                this.f69547I = 4;
                return;
            }
            this.f69550L = NumberInput.m62297h(strM62837l);
            this.f69547I = 8;
        } catch (NumberFormatException e3) {
            m62159p2("Malformed numeric value (" + m62147X1(strM62837l) + ")", e3);
        }
    }

    /* JADX INFO: renamed from: b3 */
    protected static int[] m62107b3(int[] iArr, int i3) {
        return iArr == null ? new int[i3] : Arrays.copyOf(iArr, iArr.length + i3);
    }

    /* JADX INFO: renamed from: A2 */
    protected ContentReference m62108A2() {
        return JsonParser.Feature.INCLUDE_SOURCE_IN_LOCATION.m62050c(this.f69429b) ? this.f69557r.m62265l() : ContentReference.m62239s();
    }

    /* JADX INFO: renamed from: B2 */
    protected final int m62109B2(Base64Variant base64Variant, char c3, int i3) {
        if (c3 != '\\') {
            throw m62134c3(base64Variant, c3, i3);
        }
        char cMo62111D2 = mo62111D2();
        if (cMo62111D2 <= ' ' && i3 == 0) {
            return -1;
        }
        int iM61847g = base64Variant.m61847g(cMo62111D2);
        if (iM61847g >= 0 || (iM61847g == -2 && i3 >= 2)) {
            return iM61847g;
        }
        throw m62134c3(base64Variant, cMo62111D2, i3);
    }

    /* JADX INFO: renamed from: C2 */
    protected final int m62110C2(Base64Variant base64Variant, int i3, int i4) {
        if (i3 != 92) {
            throw m62134c3(base64Variant, i3, i4);
        }
        char cMo62111D2 = mo62111D2();
        if (cMo62111D2 <= ' ' && i4 == 0) {
            return -1;
        }
        int iM61848i = base64Variant.m61848i(cMo62111D2);
        if (iM61848i >= 0 || iM61848i == -2) {
            return iM61848i;
        }
        throw m62134c3(base64Variant, cMo62111D2, i4);
    }

    /* JADX INFO: renamed from: D2 */
    protected char mo62111D2() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: E2 */
    protected final int m62112E2() {
        mo62120O1();
        return -1;
    }

    /* JADX INFO: renamed from: F2 */
    public ByteArrayBuilder m62113F2() {
        ByteArrayBuilder byteArrayBuilder = this.f69545G;
        if (byteArrayBuilder == null) {
            this.f69545G = new ByteArrayBuilder();
        } else {
            byteArrayBuilder.m62797k();
        }
        return this.f69545G;
    }

    /* JADX INFO: renamed from: G2 */
    protected void m62114G2(Base64Variant base64Variant) {
        m62148a2(base64Variant.m61859u());
    }

    /* JADX INFO: renamed from: H2 */
    protected char m62115H2(char c3) {
        if (m61996U0(JsonParser.Feature.ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER)) {
            return c3;
        }
        if (c3 == '\'' && m61996U0(JsonParser.Feature.ALLOW_SINGLE_QUOTES)) {
            return c3;
        }
        m62148a2("Unrecognized character escape " + ParserMinimalBase.m62142K1(c3));
        return c3;
    }

    /* JADX INFO: renamed from: I2 */
    protected int m62116I2() throws JsonParseException, InputCoercionException {
        if (this.f69558s) {
            m62148a2("Internal error: _parseNumericValue called when parser instance closed");
        }
        if (this.f69576f != JsonToken.VALUE_NUMBER_INT || this.f69554P > 9) {
            m62117J2(1);
            if ((this.f69547I & 1) == 0) {
                m62128V2();
            }
            return this.f69548J;
        }
        int iM62835j = this.f69542D.m62835j(this.f69553O);
        this.f69548J = iM62835j;
        this.f69547I = 1;
        return iM62835j;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: J */
    public int mo61990J() throws InputCoercionException {
        int i3 = this.f69547I;
        if ((i3 & 1) == 0) {
            if (i3 == 0) {
                return m62116I2();
            }
            if ((i3 & 1) == 0) {
                m62128V2();
            }
        }
        return this.f69548J;
    }

    /* JADX INFO: renamed from: J2 */
    protected void m62117J2(int i3) throws JsonParseException, InputCoercionException {
        if (this.f69558s) {
            m62148a2("Internal error: _parseNumericValue called when parser instance closed");
        }
        JsonToken jsonToken = this.f69576f;
        if (jsonToken != JsonToken.VALUE_NUMBER_INT) {
            if (jsonToken == JsonToken.VALUE_NUMBER_FLOAT) {
                m62105K2(i3);
                return;
            } else {
                m62149b2("Current token (%s) not numeric, can not use numeric value accessors", jsonToken);
                return;
            }
        }
        int i4 = this.f69554P;
        if (i4 <= 9) {
            this.f69548J = this.f69542D.m62835j(this.f69553O);
            this.f69547I = 1;
            return;
        }
        if (i4 > 18) {
            m62106L2(i3);
            return;
        }
        long jM62836k = this.f69542D.m62836k(this.f69553O);
        if (i4 == 10) {
            if (this.f69553O) {
                if (jM62836k >= -2147483648L) {
                    this.f69548J = (int) jM62836k;
                    this.f69547I = 1;
                    return;
                }
            } else if (jM62836k <= 2147483647L) {
                this.f69548J = (int) jM62836k;
                this.f69547I = 1;
                return;
            }
        }
        this.f69549K = jM62836k;
        this.f69547I = 2;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: K */
    public long mo61991K() throws JsonParseException, InputCoercionException {
        int i3 = this.f69547I;
        if ((i3 & 2) == 0) {
            if (i3 == 0) {
                m62117J2(2);
            }
            if ((this.f69547I & 2) == 0) {
                m62129W2();
            }
        }
        return this.f69549K;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: K0 */
    public boolean mo61992K0() {
        JsonToken jsonToken = this.f69576f;
        if (jsonToken == JsonToken.VALUE_STRING) {
            return true;
        }
        if (jsonToken == JsonToken.FIELD_NAME) {
            return this.f69544F;
        }
        return false;
    }

    /* JADX INFO: renamed from: M2 */
    protected void mo62118M2() {
        this.f69542D.m62847x();
        char[] cArr = this.f69543E;
        if (cArr != null) {
            this.f69543E = null;
            this.f69557r.m62270q(cArr);
        }
    }

    /* JADX INFO: renamed from: N2 */
    protected void m62119N2(int i3, char c3) {
        JsonReadContext jsonReadContextMo62006b0 = mo62006b0();
        m62148a2(String.format("Unexpected close marker '%s': expected '%c' (for %s starting at %s)", Character.valueOf((char) i3), Character.valueOf(c3), jsonReadContextMo62006b0.m62065j(), jsonReadContextMo62006b0.m62364u(m62108A2())));
    }

    @Override // com.fasterxml.jackson.core.base.ParserMinimalBase
    /* JADX INFO: renamed from: O1 */
    protected void mo62120O1() {
        if (this.f69540B.m62063h()) {
            return;
        }
        m62153j2(String.format(": expected close marker for %s (start marker at %s)", this.f69540B.m62061f() ? "Array" : "Object", this.f69540B.m62364u(m62108A2())), null);
    }

    /* JADX INFO: renamed from: O2 */
    protected void m62121O2(int i3, String str) throws InputCoercionException {
        if (i3 == 1) {
            m62162s2(str);
        } else {
            m62165v2(str);
        }
    }

    /* JADX INFO: renamed from: P2 */
    protected void m62122P2(int i3, String str) {
        if (!m61996U0(JsonParser.Feature.ALLOW_UNQUOTED_CONTROL_CHARS) || i3 > 32) {
            m62148a2("Illegal unquoted character (" + ParserMinimalBase.m62142K1((char) i3) + "): has to be escaped using backslash to be included in " + str);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: Q */
    public JsonParser.NumberType mo61995Q() throws JsonParseException, InputCoercionException {
        if (this.f69547I == 0) {
            m62117J2(0);
        }
        if (this.f69576f != JsonToken.VALUE_NUMBER_INT) {
            return (this.f69547I & 16) != 0 ? JsonParser.NumberType.BIG_DECIMAL : JsonParser.NumberType.DOUBLE;
        }
        int i3 = this.f69547I;
        if ((i3 & 1) != 0) {
            return JsonParser.NumberType.INT;
        }
        return (i3 & 2) != 0 ? JsonParser.NumberType.LONG : JsonParser.NumberType.BIG_INTEGER;
    }

    /* JADX INFO: renamed from: Q2 */
    protected String m62123Q2() {
        return m62124R2();
    }

    /* JADX INFO: renamed from: R2 */
    protected String m62124R2() {
        return m61996U0(JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS) ? "(JSON String, Number (or 'NaN'/'INF'/'+INF'), Array, Object or token 'null', 'true' or 'false')" : "(JSON String, Number, Array, Object or token 'null', 'true' or 'false')";
    }

    /* JADX INFO: renamed from: S2 */
    protected void m62125S2() {
        int i3 = this.f69547I;
        if ((i3 & 8) != 0) {
            this.f69552N = NumberInput.m62294e(mo62018j0());
        } else if ((i3 & 4) != 0) {
            this.f69552N = new BigDecimal(this.f69551M);
        } else if ((i3 & 2) != 0) {
            this.f69552N = BigDecimal.valueOf(this.f69549K);
        } else if ((i3 & 1) != 0) {
            this.f69552N = BigDecimal.valueOf(this.f69548J);
        } else {
            m62157n2();
        }
        this.f69547I |= 16;
    }

    /* JADX INFO: renamed from: T2 */
    protected void m62126T2() {
        int i3 = this.f69547I;
        if ((i3 & 16) != 0) {
            this.f69551M = this.f69552N.toBigInteger();
        } else if ((i3 & 2) != 0) {
            this.f69551M = BigInteger.valueOf(this.f69549K);
        } else if ((i3 & 1) != 0) {
            this.f69551M = BigInteger.valueOf(this.f69548J);
        } else if ((i3 & 8) != 0) {
            this.f69551M = BigDecimal.valueOf(this.f69550L).toBigInteger();
        } else {
            m62157n2();
        }
        this.f69547I |= 4;
    }

    /* JADX INFO: renamed from: U2 */
    protected void m62127U2() {
        int i3 = this.f69547I;
        if ((i3 & 16) != 0) {
            this.f69550L = this.f69552N.doubleValue();
        } else if ((i3 & 4) != 0) {
            this.f69550L = this.f69551M.doubleValue();
        } else if ((i3 & 2) != 0) {
            this.f69550L = this.f69549K;
        } else if ((i3 & 1) != 0) {
            this.f69550L = this.f69548J;
        } else {
            m62157n2();
        }
        this.f69547I |= 8;
    }

    /* JADX INFO: renamed from: V2 */
    protected void m62128V2() throws InputCoercionException {
        int i3 = this.f69547I;
        if ((i3 & 2) != 0) {
            long j3 = this.f69549K;
            int i4 = (int) j3;
            if (i4 != j3) {
                m62163t2(mo62018j0(), mo62014i());
            }
            this.f69548J = i4;
        } else if ((i3 & 4) != 0) {
            if (ParserMinimalBase.f69568j.compareTo(this.f69551M) > 0 || ParserMinimalBase.f69569k.compareTo(this.f69551M) < 0) {
                m62161r2();
            }
            this.f69548J = this.f69551M.intValue();
        } else if ((i3 & 8) != 0) {
            double d3 = this.f69550L;
            if (d3 < -2.147483648E9d || d3 > 2.147483647E9d) {
                m62161r2();
            }
            this.f69548J = (int) this.f69550L;
        } else if ((i3 & 16) != 0) {
            if (ParserMinimalBase.f69574p.compareTo(this.f69552N) > 0 || ParserMinimalBase.f69575q.compareTo(this.f69552N) < 0) {
                m62161r2();
            }
            this.f69548J = this.f69552N.intValue();
        } else {
            m62157n2();
        }
        this.f69547I |= 1;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: W */
    public Number mo61998W() throws JsonParseException, InputCoercionException {
        if (this.f69547I == 0) {
            m62117J2(0);
        }
        if (this.f69576f == JsonToken.VALUE_NUMBER_INT) {
            int i3 = this.f69547I;
            if ((i3 & 1) != 0) {
                return Integer.valueOf(this.f69548J);
            }
            if ((i3 & 2) != 0) {
                return Long.valueOf(this.f69549K);
            }
            if ((i3 & 4) != 0) {
                return this.f69551M;
            }
            m62157n2();
        }
        int i4 = this.f69547I;
        if ((i4 & 16) != 0) {
            return this.f69552N;
        }
        if ((i4 & 8) == 0) {
            m62157n2();
        }
        return Double.valueOf(this.f69550L);
    }

    /* JADX INFO: renamed from: W2 */
    protected void m62129W2() throws InputCoercionException {
        int i3 = this.f69547I;
        if ((i3 & 1) != 0) {
            this.f69549K = this.f69548J;
        } else if ((i3 & 4) != 0) {
            if (ParserMinimalBase.f69570l.compareTo(this.f69551M) > 0 || ParserMinimalBase.f69571m.compareTo(this.f69551M) < 0) {
                m62164u2();
            }
            this.f69549K = this.f69551M.longValue();
        } else if ((i3 & 8) != 0) {
            double d3 = this.f69550L;
            if (d3 < -9.223372036854776E18d || d3 > 9.223372036854776E18d) {
                m62164u2();
            }
            this.f69549K = (long) this.f69550L;
        } else if ((i3 & 16) != 0) {
            if (ParserMinimalBase.f69572n.compareTo(this.f69552N) > 0 || ParserMinimalBase.f69573o.compareTo(this.f69552N) < 0) {
                m62164u2();
            }
            this.f69549K = this.f69552N.longValue();
        } else {
            m62157n2();
        }
        this.f69547I |= 2;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: X2, reason: merged with bridge method [inline-methods] */
    public JsonReadContext mo62006b0() {
        return this.f69540B;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: Y */
    public Number mo62001Y() throws JsonParseException, InputCoercionException {
        if (this.f69576f == JsonToken.VALUE_NUMBER_INT) {
            if (this.f69547I == 0) {
                m62117J2(0);
            }
            int i3 = this.f69547I;
            if ((i3 & 1) != 0) {
                return Integer.valueOf(this.f69548J);
            }
            if ((i3 & 2) != 0) {
                return Long.valueOf(this.f69549K);
            }
            if ((i3 & 4) != 0) {
                return this.f69551M;
            }
            m62157n2();
        }
        if (this.f69547I == 0) {
            m62117J2(16);
        }
        int i4 = this.f69547I;
        if ((i4 & 16) != 0) {
            return this.f69552N;
        }
        if ((i4 & 8) == 0) {
            m62157n2();
        }
        return Double.valueOf(this.f69550L);
    }

    /* JADX INFO: renamed from: Y2 */
    public long m62131Y2() {
        return this.f69564y;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: Z0 */
    public boolean mo62003Z0() {
        if (this.f69576f != JsonToken.VALUE_NUMBER_FLOAT || (this.f69547I & 8) == 0) {
            return false;
        }
        double d3 = this.f69550L;
        return Double.isNaN(d3) || Double.isInfinite(d3);
    }

    /* JADX INFO: renamed from: Z2 */
    public int m62132Z2() {
        int i3 = this.f69539A;
        return i3 < 0 ? i3 : i3 + 1;
    }

    /* JADX INFO: renamed from: a3 */
    public int m62133a3() {
        return this.f69565z;
    }

    /* JADX INFO: renamed from: c3 */
    protected IllegalArgumentException m62134c3(Base64Variant base64Variant, int i3, int i4) {
        return m62135d3(base64Variant, i3, i4, null);
    }

    @Override // com.fasterxml.jackson.core.JsonParser, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f69558s) {
            return;
        }
        this.f69559t = Math.max(this.f69559t, this.f69560u);
        this.f69558s = true;
        try {
            mo62141z2();
        } finally {
            mo62118M2();
        }
    }

    /* JADX INFO: renamed from: d3 */
    protected IllegalArgumentException m62135d3(Base64Variant base64Variant, int i3, int i4, String str) {
        String str2;
        if (i3 <= 32) {
            str2 = String.format("Illegal white space character (code 0x%s) as character #%d of 4-char base64 unit: can only used between units", Integer.toHexString(i3), Integer.valueOf(i4 + 1));
        } else if (base64Variant.m61864z(i3)) {
            str2 = "Unexpected padding character ('" + base64Variant.m61858t() + "') as character #" + (i4 + 1) + " of 4-char base64 unit: padding only legal as 3rd or 4th character";
        } else if (!Character.isDefined(i3) || Character.isISOControl(i3)) {
            str2 = "Illegal character (code 0x" + Integer.toHexString(i3) + ") in base64 content";
        } else {
            str2 = "Illegal character '" + ((char) i3) + "' (code 0x" + Integer.toHexString(i3) + ") in base64 content";
        }
        if (str != null) {
            str2 = str2 + ": " + str;
        }
        return new IllegalArgumentException(str2);
    }

    /* JADX INFO: renamed from: e3 */
    protected final JsonToken m62136e3(boolean z2, int i3, int i4, int i5) {
        return (i4 >= 1 || i5 >= 1) ? m62138g3(z2, i3, i4, i5) : m62139h3(z2, i3);
    }

    /* JADX INFO: renamed from: f3 */
    protected final JsonToken m62137f3(String str, double d3) {
        this.f69542D.m62825B(str);
        this.f69550L = d3;
        this.f69547I = 8;
        return JsonToken.VALUE_NUMBER_FLOAT;
    }

    /* JADX INFO: renamed from: g3 */
    protected final JsonToken m62138g3(boolean z2, int i3, int i4, int i5) {
        this.f69553O = z2;
        this.f69554P = i3;
        this.f69555Q = i4;
        this.f69556R = i5;
        this.f69547I = 0;
        return JsonToken.VALUE_NUMBER_FLOAT;
    }

    /* JADX INFO: renamed from: h3 */
    protected final JsonToken m62139h3(boolean z2, int i3) {
        this.f69553O = z2;
        this.f69554P = i3;
        this.f69555Q = 0;
        this.f69556R = 0;
        this.f69547I = 0;
        return JsonToken.VALUE_NUMBER_INT;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: k */
    public BigInteger mo62020k() throws JsonParseException, InputCoercionException {
        int i3 = this.f69547I;
        if ((i3 & 4) == 0) {
            if (i3 == 0) {
                m62117J2(4);
            }
            if ((this.f69547I & 4) == 0) {
                m62126T2();
            }
        }
        return this.f69551M;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: m */
    public byte[] mo62025m(Base64Variant base64Variant) {
        if (this.f69546H == null) {
            if (this.f69576f != JsonToken.VALUE_STRING) {
                m62148a2("Current token (" + this.f69576f + ") not VALUE_STRING, can not access as binary");
            }
            ByteArrayBuilder byteArrayBuilderM62113F2 = m62113F2();
            m62144H1(mo62018j0(), byteArrayBuilderM62113F2, base64Variant);
            this.f69546H = byteArrayBuilderM62113F2.m62800n();
        }
        return this.f69546H;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: o1 */
    public JsonParser mo62028o1(int i3, int i4) {
        int i5 = this.f69429b;
        int i6 = (i3 & i4) | ((~i4) & i5);
        int i7 = i5 ^ i6;
        if (i7 != 0) {
            this.f69429b = i6;
            m62140y2(i6, i7);
        }
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: q */
    public JsonLocation mo62030q() {
        int i3 = (this.f69559t - this.f69563x) + 1;
        return new JsonLocation(m62108A2(), -1L, ((long) this.f69559t) + this.f69561v, this.f69562w, i3);
    }

    @Override // com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: r */
    public String mo62031r() {
        JsonReadContext jsonReadContextMo62060e;
        JsonToken jsonToken = this.f69576f;
        return ((jsonToken == JsonToken.START_OBJECT || jsonToken == JsonToken.START_ARRAY) && (jsonReadContextMo62060e = this.f69540B.mo62060e()) != null) ? jsonReadContextMo62060e.mo62057b() : this.f69540B.mo62057b();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: s0 */
    public JsonLocation mo62035s0() {
        return new JsonLocation(m62108A2(), -1L, m62131Y2(), m62133a3(), m62132Z2());
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: u */
    public BigDecimal mo62038u() throws JsonParseException, InputCoercionException {
        int i3 = this.f69547I;
        if ((i3 & 16) == 0) {
            if (i3 == 0) {
                m62117J2(16);
            }
            if ((this.f69547I & 16) == 0) {
                m62125S2();
            }
        }
        return this.f69552N;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: v */
    public double mo62039v() throws JsonParseException, InputCoercionException {
        int i3 = this.f69547I;
        if ((i3 & 8) == 0) {
            if (i3 == 0) {
                m62117J2(8);
            }
            if ((this.f69547I & 8) == 0) {
                m62127U2();
            }
        }
        return this.f69550L;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: x */
    public float mo62043x() {
        return (float) mo62039v();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: x1 */
    public void mo62044x1(Object obj) {
        this.f69540B.mo62064i(obj);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: y1 */
    public JsonParser mo62046y1(int i3) {
        int i4 = this.f69429b ^ i3;
        if (i4 != 0) {
            this.f69429b = i3;
            m62140y2(i3, i4);
        }
        return this;
    }

    /* JADX INFO: renamed from: y2 */
    protected void m62140y2(int i3, int i4) {
        int iM62051d = JsonParser.Feature.STRICT_DUPLICATE_DETECTION.m62051d();
        if ((i4 & iM62051d) == 0 || (i3 & iM62051d) == 0) {
            return;
        }
        if (this.f69540B.m62360q() == null) {
            this.f69540B = this.f69540B.m62365v(DupDetector.m62347f(this));
        } else {
            this.f69540B = this.f69540B.m62365v(null);
        }
    }

    /* JADX INFO: renamed from: z2 */
    protected abstract void mo62141z2();
}
