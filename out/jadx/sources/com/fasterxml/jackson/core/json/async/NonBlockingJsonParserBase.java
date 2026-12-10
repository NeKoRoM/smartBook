package com.fasterxml.jackson.core.json.async;

import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.ObjectCodec;
import com.fasterxml.jackson.core.base.ParserBase;
import com.fasterxml.jackson.core.json.JsonReadContext;
import com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer;
import com.fasterxml.jackson.core.util.ByteArrayBuilder;
import com.fasterxml.jackson.core.util.JacksonFeatureSet;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.io.IOException;
import java.io.OutputStream;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public abstract class NonBlockingJsonParserBase extends ParserBase {

    /* JADX INFO: renamed from: j0 */
    protected static final String[] f69837j0 = {"NaN", "Infinity", "+Infinity", "-Infinity"};

    /* JADX INFO: renamed from: k0 */
    protected static final double[] f69838k0 = {Double.NaN, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY};

    /* JADX INFO: renamed from: T */
    protected final ByteQuadsCanonicalizer f69839T;

    /* JADX INFO: renamed from: U */
    protected int[] f69840U;

    /* JADX INFO: renamed from: V */
    protected int f69841V;

    /* JADX INFO: renamed from: W */
    protected int f69842W;

    /* JADX INFO: renamed from: X */
    protected int f69843X;

    /* JADX INFO: renamed from: Y */
    protected int f69844Y;

    /* JADX INFO: renamed from: Z */
    protected int f69845Z;

    /* JADX INFO: renamed from: a0 */
    protected int f69846a0;

    /* JADX INFO: renamed from: b0 */
    protected int f69847b0;

    /* JADX INFO: renamed from: c0 */
    protected int f69848c0;

    /* JADX INFO: renamed from: d0 */
    protected int f69849d0;

    /* JADX INFO: renamed from: e0 */
    protected int f69850e0;

    /* JADX INFO: renamed from: f0 */
    protected boolean f69851f0;

    /* JADX INFO: renamed from: g0 */
    protected int f69852g0;

    /* JADX INFO: renamed from: h0 */
    protected int f69853h0;

    /* JADX INFO: renamed from: i0 */
    protected int f69854i0;

    /* JADX INFO: renamed from: s3 */
    protected static final int m62692s3(int i3, int i4) {
        return i4 == 4 ? i3 : i3 | ((-1) << (i4 << 3));
    }

    /* JADX INFO: renamed from: A3 */
    protected final JsonToken m62693A3(JsonToken jsonToken) {
        this.f69847b0 = this.f69848c0;
        this.f69576f = jsonToken;
        return jsonToken;
    }

    /* JADX INFO: renamed from: B3 */
    protected final JsonToken m62694B3(int i3, String str) {
        this.f69542D.m62825B(str);
        this.f69554P = str.length();
        this.f69547I = 1;
        this.f69548J = i3;
        this.f69847b0 = this.f69848c0;
        JsonToken jsonToken = JsonToken.VALUE_NUMBER_INT;
        this.f69576f = jsonToken;
        return jsonToken;
    }

    /* JADX INFO: renamed from: C3 */
    protected final JsonToken m62695C3(int i3) throws JsonParseException {
        String str = f69837j0[i3];
        this.f69542D.m62825B(str);
        if (!m61996U0(JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS)) {
            m62149b2("Non-standard token '%s': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow", str);
        }
        this.f69554P = 0;
        this.f69547I = 8;
        this.f69550L = f69838k0[i3];
        this.f69847b0 = this.f69848c0;
        JsonToken jsonToken = JsonToken.VALUE_NUMBER_FLOAT;
        this.f69576f = jsonToken;
        return jsonToken;
    }

    @Override // com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: F0 */
    public String mo61987F0() {
        JsonToken jsonToken = this.f69576f;
        if (jsonToken == JsonToken.VALUE_STRING) {
            return this.f69542D.m62837l();
        }
        return jsonToken == JsonToken.FIELD_NAME ? mo62031r() : super.mo61988G0(null);
    }

    @Override // com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: G0 */
    public String mo61988G0(String str) {
        JsonToken jsonToken = this.f69576f;
        if (jsonToken == JsonToken.VALUE_STRING) {
            return this.f69542D.m62837l();
        }
        return jsonToken == JsonToken.FIELD_NAME ? mo62031r() : super.mo61988G0(str);
    }

    @Override // com.fasterxml.jackson.core.base.ParserBase, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: K0 */
    public boolean mo61992K0() {
        JsonToken jsonToken = this.f69576f;
        if (jsonToken == JsonToken.VALUE_STRING) {
            return this.f69542D.m62846w();
        }
        if (jsonToken == JsonToken.FIELD_NAME) {
            return this.f69544F;
        }
        return false;
    }

    @Override // com.fasterxml.jackson.core.base.ParserBase
    /* JADX INFO: renamed from: M2 */
    protected void mo62118M2() {
        super.mo62118M2();
        this.f69839T.m62735G();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: h0 */
    public JacksonFeatureSet mo62012h0() {
        return ParserBase.f69538S;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0060  */
    /* JADX WARN: Code duplicated, block: B:26:0x0079  */
    /* JADX WARN: Code duplicated, block: B:29:0x0084  */
    /* JADX WARN: Code duplicated, block: B:31:0x0094  */
    /* JADX WARN: Code duplicated, block: B:34:0x009f  */
    /* JADX WARN: Code duplicated, block: B:36:0x00af  */
    /* JADX WARN: Code duplicated, block: B:40:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c3  */
    /* JADX INFO: renamed from: i3 */
    protected final String m62696i3(int[] iArr, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12 = ((i3 << 2) - 4) + i4;
        if (i4 < 4) {
            int i13 = i3 - 1;
            i5 = iArr[i13];
            iArr[i13] = i5 << ((4 - i4) << 3);
        } else {
            i5 = 0;
        }
        char[] cArrM62838m = this.f69542D.m62838m();
        int i14 = 0;
        int i15 = 0;
        while (i14 < i12) {
            int i16 = iArr[i14 >> 2] >> ((3 - (i14 & 3)) << 3);
            int i17 = i16 & 255;
            int i18 = i14 + 1;
            if (i17 > 127) {
                if ((i16 & 224) == 192) {
                    i6 = i16 & 31;
                } else {
                    if ((i16 & PsExtractor.VIDEO_STREAM_MASK) == 224) {
                        i6 = i16 & 15;
                        i7 = 2;
                    } else if ((i16 & 248) == 240) {
                        i6 = i16 & 7;
                        i7 = 3;
                    } else {
                        m62707u3(i17);
                        i6 = 1;
                    }
                    if (i18 + i7 > i12) {
                        m62153j2(" in field name", JsonToken.FIELD_NAME);
                    }
                    i8 = iArr[i18 >> 2] >> ((3 - (i18 & 3)) << 3);
                    i18 = i14 + 2;
                    if ((i8 & PsExtractor.AUDIO_STREAM) != 128) {
                        m62708v3(i8);
                    }
                    i9 = (i6 << 6) | (i8 & 63);
                    if (i7 > 1) {
                        i10 = iArr[i18 >> 2] >> ((3 - (i18 & 3)) << 3);
                        i18 = i14 + 3;
                        if ((i10 & PsExtractor.AUDIO_STREAM) != 128) {
                            m62708v3(i10);
                        }
                        i9 = (i9 << 6) | (i10 & 63);
                        if (i7 > 2) {
                            i11 = iArr[i18 >> 2] >> ((3 - (i18 & 3)) << 3);
                            i18 = i14 + 4;
                            if ((i11 & PsExtractor.AUDIO_STREAM) != 128) {
                                m62708v3(i11 & 255);
                            }
                            i9 = (i9 << 6) | (i11 & 63);
                        }
                    }
                    i17 = i9;
                    if (i7 > 2) {
                        int i19 = i17 - 65536;
                        if (i15 >= cArrM62838m.length) {
                            cArrM62838m = this.f69542D.m62839o();
                        }
                        cArrM62838m[i15] = (char) ((i19 >> 10) + 55296);
                        i17 = (i19 & 1023) | Utf8.LOG_SURROGATE_HEADER;
                        i15++;
                    }
                }
                i7 = 1;
                if (i18 + i7 > i12) {
                    m62153j2(" in field name", JsonToken.FIELD_NAME);
                }
                i8 = iArr[i18 >> 2] >> ((3 - (i18 & 3)) << 3);
                i18 = i14 + 2;
                if ((i8 & PsExtractor.AUDIO_STREAM) != 128) {
                    m62708v3(i8);
                }
                i9 = (i6 << 6) | (i8 & 63);
                if (i7 > 1) {
                    i10 = iArr[i18 >> 2] >> ((3 - (i18 & 3)) << 3);
                    i18 = i14 + 3;
                    if ((i10 & PsExtractor.AUDIO_STREAM) != 128) {
                        m62708v3(i10);
                    }
                    i9 = (i9 << 6) | (i10 & 63);
                    if (i7 > 2) {
                        i11 = iArr[i18 >> 2] >> ((3 - (i18 & 3)) << 3);
                        i18 = i14 + 4;
                        if ((i11 & PsExtractor.AUDIO_STREAM) != 128) {
                            m62708v3(i11 & 255);
                        }
                        i9 = (i9 << 6) | (i11 & 63);
                    }
                }
                i17 = i9;
                if (i7 > 2) {
                    int i110 = i17 - 65536;
                    if (i15 >= cArrM62838m.length) {
                        cArrM62838m = this.f69542D.m62839o();
                    }
                    cArrM62838m[i15] = (char) ((i110 >> 10) + 55296);
                    i17 = (i110 & 1023) | Utf8.LOG_SURROGATE_HEADER;
                    i15++;
                }
            }
            i14 = i18;
            if (i15 >= cArrM62838m.length) {
                cArrM62838m = this.f69542D.m62839o();
            }
            cArrM62838m[i15] = (char) i17;
            i15++;
        }
        String str = new String(cArrM62838m, 0, i15);
        if (i4 < 4) {
            iArr[i3 - 1] = i5;
        }
        return this.f69839T.m62741p(str, iArr, i3);
    }

    @Override // com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: j0 */
    public String mo62018j0() {
        JsonToken jsonToken = this.f69576f;
        return jsonToken == JsonToken.VALUE_STRING ? this.f69542D.m62837l() : m62704q3(jsonToken);
    }

    /* JADX INFO: renamed from: j3 */
    protected final JsonToken m62697j3() {
        int i3;
        if (!this.f69540B.m62061f()) {
            m62119N2(93, '}');
        }
        JsonReadContext jsonReadContextMo62060e = this.f69540B.mo62060e();
        this.f69540B = jsonReadContextMo62060e;
        if (jsonReadContextMo62060e.m62062g()) {
            i3 = 3;
        } else {
            i3 = jsonReadContextMo62060e.m62061f() ? 6 : 1;
        }
        this.f69847b0 = i3;
        this.f69848c0 = i3;
        JsonToken jsonToken = JsonToken.END_ARRAY;
        this.f69576f = jsonToken;
        return jsonToken;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: k0 */
    public char[] mo62021k0() {
        JsonToken jsonToken = this.f69576f;
        if (jsonToken == null) {
            return null;
        }
        int iM62068c = jsonToken.m62068c();
        if (iM62068c != 5) {
            return (iM62068c == 6 || iM62068c == 7 || iM62068c == 8) ? this.f69542D.m62844u() : this.f69576f.m62066a();
        }
        if (!this.f69544F) {
            String strMo62057b = this.f69540B.mo62057b();
            int length = strMo62057b.length();
            char[] cArr = this.f69543E;
            if (cArr == null) {
                this.f69543E = this.f69557r.m62259f(length);
            } else if (cArr.length < length) {
                this.f69543E = new char[length];
            }
            strMo62057b.getChars(0, length, this.f69543E, 0);
            this.f69544F = true;
        }
        return this.f69543E;
    }

    /* JADX INFO: renamed from: k3 */
    protected final JsonToken m62698k3() {
        int i3;
        if (!this.f69540B.m62062g()) {
            m62119N2(125, ']');
        }
        JsonReadContext jsonReadContextMo62060e = this.f69540B.mo62060e();
        this.f69540B = jsonReadContextMo62060e;
        if (jsonReadContextMo62060e.m62062g()) {
            i3 = 3;
        } else {
            i3 = jsonReadContextMo62060e.m62061f() ? 6 : 1;
        }
        this.f69847b0 = i3;
        this.f69848c0 = i3;
        JsonToken jsonToken = JsonToken.END_OBJECT;
        this.f69576f = jsonToken;
        return jsonToken;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: l0 */
    public int mo62024l0() {
        JsonToken jsonToken = this.f69576f;
        if (jsonToken == null) {
            return 0;
        }
        int iM62068c = jsonToken.m62068c();
        if (iM62068c != 5) {
            return (iM62068c == 6 || iM62068c == 7 || iM62068c == 8) ? this.f69542D.m62828F() : this.f69576f.m62066a().length;
        }
        return this.f69540B.mo62057b().length();
    }

    /* JADX INFO: renamed from: l3 */
    protected final JsonToken m62699l3() {
        this.f69847b0 = 7;
        if (!this.f69540B.m62063h()) {
            mo62120O1();
        }
        close();
        this.f69576f = null;
        return null;
    }

    @Override // com.fasterxml.jackson.core.base.ParserBase, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: m */
    public byte[] mo62025m(Base64Variant base64Variant) throws JsonParseException {
        JsonToken jsonToken = this.f69576f;
        if (jsonToken != JsonToken.VALUE_STRING) {
            m62149b2("Current token (%s) not VALUE_STRING or VALUE_EMBEDDED_OBJECT, can not access as binary", jsonToken);
        }
        if (this.f69546H == null) {
            ByteArrayBuilder byteArrayBuilderM62113F2 = m62113F2();
            m62144H1(mo62018j0(), byteArrayBuilderM62113F2, base64Variant);
            this.f69546H = byteArrayBuilderM62113F2.m62800n();
        }
        return this.f69546H;
    }

    /* JADX INFO: renamed from: m3 */
    protected final JsonToken m62700m3(String str) throws JsonParseException {
        this.f69847b0 = 4;
        this.f69540B.m62363t(str);
        JsonToken jsonToken = JsonToken.FIELD_NAME;
        this.f69576f = jsonToken;
        return jsonToken;
    }

    /* JADX INFO: renamed from: n3 */
    protected final String m62701n3(int i3, int i4) {
        int iM62692s3 = m62692s3(i3, i4);
        String strM62746w = this.f69839T.m62746w(iM62692s3);
        if (strM62746w != null) {
            return strM62746w;
        }
        int[] iArr = this.f69840U;
        iArr[0] = iM62692s3;
        return m62696i3(iArr, 1, i4);
    }

    /* JADX INFO: renamed from: o3 */
    protected final String m62702o3(int i3, int i4, int i5) {
        int iM62692s3 = m62692s3(i4, i5);
        String strM62747x = this.f69839T.m62747x(i3, iM62692s3);
        if (strM62747x != null) {
            return strM62747x;
        }
        int[] iArr = this.f69840U;
        iArr[0] = i3;
        iArr[1] = iM62692s3;
        return m62696i3(iArr, 2, i5);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: p */
    public ObjectCodec mo62029p() {
        return null;
    }

    /* JADX INFO: renamed from: p3 */
    protected final String m62703p3(int i3, int i4, int i5, int i6) {
        int iM62692s3 = m62692s3(i5, i6);
        String strM62748y = this.f69839T.m62748y(i3, i4, iM62692s3);
        if (strM62748y != null) {
            return strM62748y;
        }
        int[] iArr = this.f69840U;
        iArr[0] = i3;
        iArr[1] = i4;
        iArr[2] = m62692s3(iM62692s3, i6);
        return m62696i3(iArr, 3, i6);
    }

    @Override // com.fasterxml.jackson.core.base.ParserBase, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: q */
    public JsonLocation mo62030q() {
        int i3 = (this.f69559t - this.f69563x) + 1;
        return new JsonLocation(m62108A2(), this.f69561v + ((long) (this.f69559t - this.f69853h0)), -1L, Math.max(this.f69562w, this.f69854i0), i3);
    }

    /* JADX INFO: renamed from: q3 */
    protected final String m62704q3(JsonToken jsonToken) {
        int iM62068c;
        if (jsonToken == null || (iM62068c = jsonToken.m62068c()) == -1) {
            return null;
        }
        if (iM62068c != 5) {
            return (iM62068c == 6 || iM62068c == 7 || iM62068c == 8) ? this.f69542D.m62837l() : jsonToken.m62067b();
        }
        return this.f69540B.mo62057b();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: r0 */
    public int mo62032r0() {
        JsonToken jsonToken = this.f69576f;
        if (jsonToken == null) {
            return 0;
        }
        int iM62068c = jsonToken.m62068c();
        if (iM62068c == 6 || iM62068c == 7 || iM62068c == 8) {
            return this.f69542D.m62845v();
        }
        return 0;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: r1 */
    public int mo62033r1(Base64Variant base64Variant, OutputStream outputStream) throws IOException {
        byte[] bArrMo62025m = mo62025m(base64Variant);
        outputStream.write(bArrMo62025m);
        return bArrMo62025m.length;
    }

    /* JADX INFO: renamed from: r3 */
    protected final String m62705r3(int i3) {
        return f69837j0[i3];
    }

    @Override // com.fasterxml.jackson.core.base.ParserBase, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: s0 */
    public JsonLocation mo62035s0() {
        return new JsonLocation(m62108A2(), this.f69564y, -1L, this.f69565z, this.f69539A);
    }

    /* JADX INFO: renamed from: t3 */
    protected void m62706t3(int i3) {
        if (i3 < 32) {
            m62158o2(i3);
        }
        m62707u3(i3);
    }

    /* JADX INFO: renamed from: u3 */
    protected void m62707u3(int i3) {
        m62148a2("Invalid UTF-8 start byte 0x" + Integer.toHexString(i3));
    }

    /* JADX INFO: renamed from: v3 */
    protected void m62708v3(int i3) {
        m62148a2("Invalid UTF-8 middle byte 0x" + Integer.toHexString(i3));
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: w */
    public Object mo62040w() {
        if (this.f69576f == JsonToken.VALUE_EMBEDDED_OBJECT) {
            return this.f69546H;
        }
        return null;
    }

    /* JADX INFO: renamed from: w3 */
    protected void m62709w3(int i3, int i4) {
        this.f69559t = i4;
        m62708v3(i3);
    }

    /* JADX INFO: renamed from: x3 */
    protected final JsonToken m62710x3() {
        this.f69540B = this.f69540B.m62357m(-1, -1);
        this.f69847b0 = 5;
        this.f69848c0 = 6;
        JsonToken jsonToken = JsonToken.START_ARRAY;
        this.f69576f = jsonToken;
        return jsonToken;
    }

    /* JADX INFO: renamed from: y3 */
    protected final JsonToken m62711y3() {
        this.f69540B = this.f69540B.m62358n(-1, -1);
        this.f69847b0 = 2;
        this.f69848c0 = 3;
        JsonToken jsonToken = JsonToken.START_OBJECT;
        this.f69576f = jsonToken;
        return jsonToken;
    }

    @Override // com.fasterxml.jackson.core.base.ParserBase
    /* JADX INFO: renamed from: z2 */
    protected void mo62141z2() {
        this.f69853h0 = 0;
        this.f69560u = 0;
    }

    /* JADX INFO: renamed from: z3 */
    protected final void m62712z3() {
        this.f69565z = Math.max(this.f69562w, this.f69854i0);
        int i3 = this.f69559t;
        this.f69539A = i3 - this.f69563x;
        this.f69564y = this.f69561v + ((long) (i3 - this.f69853h0));
    }
}
