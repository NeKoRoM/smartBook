package com.fasterxml.jackson.core.base;

import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.exc.InputCoercionException;
import com.fasterxml.jackson.core.p195io.JsonEOFException;
import com.fasterxml.jackson.core.p195io.NumberInput;
import com.fasterxml.jackson.core.util.ByteArrayBuilder;
import com.fasterxml.jackson.core.util.VersionUtil;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes12.dex */
public abstract class ParserMinimalBase extends JsonParser {

    /* JADX INFO: renamed from: h */
    protected static final byte[] f69566h = new byte[0];

    /* JADX INFO: renamed from: i */
    protected static final int[] f69567i = new int[0];

    /* JADX INFO: renamed from: j */
    protected static final BigInteger f69568j;

    /* JADX INFO: renamed from: k */
    protected static final BigInteger f69569k;

    /* JADX INFO: renamed from: l */
    protected static final BigInteger f69570l;

    /* JADX INFO: renamed from: m */
    protected static final BigInteger f69571m;

    /* JADX INFO: renamed from: n */
    protected static final BigDecimal f69572n;

    /* JADX INFO: renamed from: o */
    protected static final BigDecimal f69573o;

    /* JADX INFO: renamed from: p */
    protected static final BigDecimal f69574p;

    /* JADX INFO: renamed from: q */
    protected static final BigDecimal f69575q;

    /* JADX INFO: renamed from: f */
    protected JsonToken f69576f;

    /* JADX INFO: renamed from: g */
    protected JsonToken f69577g;

    static {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(-2147483648L);
        f69568j = bigIntegerValueOf;
        BigInteger bigIntegerValueOf2 = BigInteger.valueOf(2147483647L);
        f69569k = bigIntegerValueOf2;
        BigInteger bigIntegerValueOf3 = BigInteger.valueOf(Long.MIN_VALUE);
        f69570l = bigIntegerValueOf3;
        BigInteger bigIntegerValueOf4 = BigInteger.valueOf(Long.MAX_VALUE);
        f69571m = bigIntegerValueOf4;
        f69572n = new BigDecimal(bigIntegerValueOf3);
        f69573o = new BigDecimal(bigIntegerValueOf4);
        f69574p = new BigDecimal(bigIntegerValueOf);
        f69575q = new BigDecimal(bigIntegerValueOf2);
    }

    protected ParserMinimalBase(int i3) {
        super(i3);
    }

    /* JADX INFO: renamed from: K1 */
    protected static final String m62142K1(int i3) {
        char c3 = (char) i3;
        if (Character.isISOControl(c3)) {
            return "(CTRL-CHAR, code " + i3 + ")";
        }
        if (i3 <= 255) {
            return "'" + c3 + "' (code " + i3 + ")";
        }
        return "'" + c3 + "' (code " + i3 + " / 0x" + Integer.toHexString(i3) + ")";
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: B0 */
    public long mo61984B0() {
        JsonToken jsonToken = this.f69576f;
        return (jsonToken == JsonToken.VALUE_NUMBER_INT || jsonToken == JsonToken.VALUE_NUMBER_FLOAT) ? mo61991K() : mo61986D0(0L);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: B1 */
    public JsonParser mo61985B1() throws JsonParseException {
        JsonToken jsonToken = this.f69576f;
        if (jsonToken != JsonToken.START_OBJECT && jsonToken != JsonToken.START_ARRAY) {
            return this;
        }
        int i3 = 1;
        while (true) {
            JsonToken jsonTokenMo62019j1 = mo62019j1();
            if (jsonTokenMo62019j1 == null) {
                mo62120O1();
                return this;
            }
            if (jsonTokenMo62019j1.m62072i()) {
                i3++;
            } else if (jsonTokenMo62019j1.m62071g()) {
                i3--;
                if (i3 == 0) {
                    return this;
                }
            } else if (jsonTokenMo62019j1 == JsonToken.NOT_AVAILABLE) {
                m62149b2("Not enough content available for `skipChildren()`: non-blocking parser? (%s)", getClass().getName());
            }
        }
    }

    /* JADX INFO: renamed from: C1 */
    protected final JsonParseException m62143C1(String str, Throwable th) {
        return new JsonParseException(this, str, th);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: D0 */
    public long mo61986D0(long j3) {
        JsonToken jsonToken = this.f69576f;
        if (jsonToken == JsonToken.VALUE_NUMBER_INT || jsonToken == JsonToken.VALUE_NUMBER_FLOAT) {
            return mo61991K();
        }
        if (jsonToken == null) {
            return j3;
        }
        int iM62068c = jsonToken.m62068c();
        if (iM62068c == 6) {
            String strMo62018j0 = mo62018j0();
            if (m62145R1(strMo62018j0)) {
                return 0L;
            }
            return NumberInput.m62293d(strMo62018j0, j3);
        }
        switch (iM62068c) {
            case 9:
                return 1L;
            case 10:
            case 11:
                return 0L;
            case 12:
                Object objMo62040w = mo62040w();
                return objMo62040w instanceof Number ? ((Number) objMo62040w).longValue() : j3;
            default:
                return j3;
        }
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: F0 */
    public String mo61987F0() {
        return mo61988G0(null);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: G0 */
    public String mo61988G0(String str) {
        JsonToken jsonToken = this.f69576f;
        if (jsonToken == JsonToken.VALUE_STRING) {
            return mo62018j0();
        }
        if (jsonToken == JsonToken.FIELD_NAME) {
            return mo62031r();
        }
        return (jsonToken == null || jsonToken == JsonToken.VALUE_NULL || !jsonToken.m62070e()) ? str : mo62018j0();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: H0 */
    public boolean mo61989H0() {
        return this.f69576f != null;
    }

    /* JADX INFO: renamed from: H1 */
    protected void m62144H1(String str, ByteArrayBuilder byteArrayBuilder, Base64Variant base64Variant) {
        try {
            base64Variant.m61845e(str, byteArrayBuilder);
        } catch (IllegalArgumentException e3) {
            m62148a2(e3.getMessage());
        }
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: L0 */
    public boolean mo61993L0(JsonToken jsonToken) {
        return this.f69576f == jsonToken;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: M0 */
    public boolean mo61994M0(int i3) {
        JsonToken jsonToken = this.f69576f;
        if (jsonToken == null) {
            return i3 == 0;
        }
        return jsonToken.m62068c() == i3;
    }

    /* JADX INFO: renamed from: O1 */
    protected abstract void mo62120O1();

    /* JADX INFO: renamed from: R1 */
    protected boolean m62145R1(String str) {
        return "null".equals(str);
    }

    /* JADX INFO: renamed from: T1 */
    protected String m62146T1(String str) {
        int length = str.length();
        if (length < 1000) {
            return str;
        }
        if (str.startsWith("-")) {
            length--;
        }
        return String.format("[Integer with %d digits]", Integer.valueOf(length));
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: V0 */
    public boolean mo61997V0() {
        return this.f69576f == JsonToken.VALUE_NUMBER_INT;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: W0 */
    public boolean mo61999W0() {
        return this.f69576f == JsonToken.START_ARRAY;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: X0 */
    public boolean mo62000X0() {
        return this.f69576f == JsonToken.START_OBJECT;
    }

    /* JADX INFO: renamed from: X1 */
    protected String m62147X1(String str) {
        int length = str.length();
        if (length < 1000) {
            return str;
        }
        if (str.startsWith("-")) {
            length--;
        }
        return String.format("[number with %d characters]", Integer.valueOf(length));
    }

    /* JADX INFO: renamed from: a2 */
    protected final void m62148a2(String str) {
        throw m62005b(str);
    }

    /* JADX INFO: renamed from: b2 */
    protected final void m62149b2(String str, Object obj) throws JsonParseException {
        throw m62005b(String.format(str, obj));
    }

    /* JADX INFO: renamed from: f2 */
    protected final void m62150f2(String str, Object obj, Object obj2) {
        throw m62005b(String.format(str, obj, obj2));
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: g */
    public void mo62010g() {
        JsonToken jsonToken = this.f69576f;
        if (jsonToken != null) {
            this.f69577g = jsonToken;
            this.f69576f = null;
        }
    }

    /* JADX INFO: renamed from: h2 */
    protected void m62151h2(String str, JsonToken jsonToken, Class cls) throws InputCoercionException {
        throw new InputCoercionException(this, str, jsonToken, cls);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: i */
    public JsonToken mo62014i() {
        return this.f69576f;
    }

    /* JADX INFO: renamed from: i2 */
    protected void m62152i2() {
        m62153j2(" in " + this.f69576f, this.f69576f);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: j */
    public int mo62017j() {
        JsonToken jsonToken = this.f69576f;
        if (jsonToken == null) {
            return 0;
        }
        return jsonToken.m62068c();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: j0 */
    public abstract String mo62018j0();

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: j1 */
    public abstract JsonToken mo62019j1();

    /* JADX INFO: renamed from: j2 */
    protected void m62153j2(String str, JsonToken jsonToken) {
        throw new JsonEOFException(this, jsonToken, "Unexpected end-of-input" + str);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: k1 */
    public JsonToken mo62022k1() {
        JsonToken jsonTokenMo62019j1 = mo62019j1();
        return jsonTokenMo62019j1 == JsonToken.FIELD_NAME ? mo62019j1() : jsonTokenMo62019j1;
    }

    /* JADX INFO: renamed from: k2 */
    protected void m62154k2(JsonToken jsonToken) {
        String str;
        if (jsonToken == JsonToken.VALUE_STRING) {
            str = " in a String value";
        } else {
            str = (jsonToken == JsonToken.VALUE_NUMBER_INT || jsonToken == JsonToken.VALUE_NUMBER_FLOAT) ? " in a Number value" : " in a value";
        }
        m62153j2(str, jsonToken);
    }

    /* JADX INFO: renamed from: l2 */
    protected void m62155l2(int i3) {
        m62156m2(i3, "Expected space separating root-level values");
    }

    /* JADX INFO: renamed from: m2 */
    protected void m62156m2(int i3, String str) {
        if (i3 < 0) {
            m62152i2();
        }
        String str2 = String.format("Unexpected character (%s)", m62142K1(i3));
        if (str != null) {
            str2 = str2 + ": " + str;
        }
        m62148a2(str2);
    }

    /* JADX INFO: renamed from: n2 */
    protected final void m62157n2() {
        VersionUtil.m62855c();
    }

    /* JADX INFO: renamed from: o2 */
    protected void m62158o2(int i3) {
        m62148a2("Illegal character (" + m62142K1((char) i3) + "): only regular white space (\\r, \\n, \\t) is allowed between tokens");
    }

    /* JADX INFO: renamed from: p2 */
    protected final void m62159p2(String str, Throwable th) throws JsonParseException {
        throw m62143C1(str, th);
    }

    /* JADX INFO: renamed from: q2 */
    protected void m62160q2(String str) {
        m62148a2("Invalid numeric value: " + str);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: r */
    public abstract String mo62031r();

    /* JADX INFO: renamed from: r2 */
    protected void m62161r2() throws InputCoercionException {
        m62162s2(mo62018j0());
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: s */
    public JsonToken mo62034s() {
        return this.f69576f;
    }

    /* JADX INFO: renamed from: s2 */
    protected void m62162s2(String str) throws InputCoercionException {
        m62163t2(str, mo62014i());
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: t */
    public int mo62037t() {
        JsonToken jsonToken = this.f69576f;
        if (jsonToken == null) {
            return 0;
        }
        return jsonToken.m62068c();
    }

    /* JADX INFO: renamed from: t2 */
    protected void m62163t2(String str, JsonToken jsonToken) throws InputCoercionException {
        m62151h2(String.format("Numeric value (%s) out of range of int (%d - %s)", m62146T1(str), Integer.MIN_VALUE, Integer.MAX_VALUE), jsonToken, Integer.TYPE);
    }

    /* JADX INFO: renamed from: u2 */
    protected void m62164u2() throws InputCoercionException {
        m62165v2(mo62018j0());
    }

    /* JADX INFO: renamed from: v2 */
    protected void m62165v2(String str) throws InputCoercionException {
        m62166w2(str, mo62014i());
    }

    /* JADX INFO: renamed from: w2 */
    protected void m62166w2(String str, JsonToken jsonToken) throws InputCoercionException {
        m62151h2(String.format("Numeric value (%s) out of range of long (%d - %s)", m62146T1(str), Long.MIN_VALUE, Long.MAX_VALUE), jsonToken, Long.TYPE);
    }

    /* JADX INFO: renamed from: x2 */
    protected void m62167x2(int i3, String str) {
        String str2 = String.format("Unexpected character (%s) in numeric value", m62142K1(i3));
        if (str != null) {
            str2 = str2 + ": " + str;
        }
        m62148a2(str2);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: y0 */
    public int mo62045y0() {
        JsonToken jsonToken = this.f69576f;
        return (jsonToken == JsonToken.VALUE_NUMBER_INT || jsonToken == JsonToken.VALUE_NUMBER_FLOAT) ? mo61990J() : mo62047z0(0);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: z0 */
    public int mo62047z0(int i3) {
        JsonToken jsonToken = this.f69576f;
        if (jsonToken == JsonToken.VALUE_NUMBER_INT || jsonToken == JsonToken.VALUE_NUMBER_FLOAT) {
            return mo61990J();
        }
        if (jsonToken == null) {
            return i3;
        }
        int iM62068c = jsonToken.m62068c();
        if (iM62068c == 6) {
            String strMo62018j0 = mo62018j0();
            if (m62145R1(strMo62018j0)) {
                return 0;
            }
            return NumberInput.m62292c(strMo62018j0, i3);
        }
        switch (iM62068c) {
            case 9:
                return 1;
            case 10:
            case 11:
                return 0;
            case 12:
                Object objMo62040w = mo62040w();
                return objMo62040w instanceof Number ? ((Number) objMo62040w).intValue() : i3;
            default:
                return i3;
        }
    }
}
