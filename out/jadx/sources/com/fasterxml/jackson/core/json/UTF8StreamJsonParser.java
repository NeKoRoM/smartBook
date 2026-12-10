package com.fasterxml.jackson.core.json;

import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.ObjectCodec;
import com.fasterxml.jackson.core.base.ParserBase;
import com.fasterxml.jackson.core.base.ParserMinimalBase;
import com.fasterxml.jackson.core.exc.InputCoercionException;
import com.fasterxml.jackson.core.p195io.CharTypes;
import com.fasterxml.jackson.core.p195io.IOContext;
import com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer;
import com.fasterxml.jackson.core.util.ByteArrayBuilder;
import com.fasterxml.jackson.core.util.JacksonFeatureSet;
import com.json.mediationsdk.metadata.C13781a;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import okio.Utf8;

/* JADX INFO: loaded from: classes10.dex */
public class UTF8StreamJsonParser extends ParserBase {

    /* JADX INFO: renamed from: e0 */
    private static final int f69796e0 = JsonParser.Feature.ALLOW_TRAILING_COMMA.m62051d();

    /* JADX INFO: renamed from: f0 */
    private static final int f69797f0 = JsonParser.Feature.ALLOW_NUMERIC_LEADING_ZEROS.m62051d();

    /* JADX INFO: renamed from: g0 */
    private static final int f69798g0 = JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS.m62051d();

    /* JADX INFO: renamed from: h0 */
    private static final int f69799h0 = JsonParser.Feature.ALLOW_MISSING_VALUES.m62051d();

    /* JADX INFO: renamed from: i0 */
    private static final int f69800i0 = JsonParser.Feature.ALLOW_SINGLE_QUOTES.m62051d();

    /* JADX INFO: renamed from: j0 */
    private static final int f69801j0 = JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES.m62051d();

    /* JADX INFO: renamed from: k0 */
    private static final int f69802k0 = JsonParser.Feature.ALLOW_COMMENTS.m62051d();

    /* JADX INFO: renamed from: l0 */
    private static final int f69803l0 = JsonParser.Feature.ALLOW_YAML_COMMENTS.m62051d();

    /* JADX INFO: renamed from: m0 */
    private static final int[] f69804m0 = CharTypes.m62231j();

    /* JADX INFO: renamed from: n0 */
    protected static final int[] f69805n0 = CharTypes.m62229h();

    /* JADX INFO: renamed from: T */
    protected ObjectCodec f69806T;

    /* JADX INFO: renamed from: U */
    protected final ByteQuadsCanonicalizer f69807U;

    /* JADX INFO: renamed from: V */
    protected int[] f69808V;

    /* JADX INFO: renamed from: W */
    protected boolean f69809W;

    /* JADX INFO: renamed from: X */
    private int f69810X;

    /* JADX INFO: renamed from: Y */
    protected int f69811Y;

    /* JADX INFO: renamed from: Z */
    protected int f69812Z;

    /* JADX INFO: renamed from: a0 */
    protected int f69813a0;

    /* JADX INFO: renamed from: b0 */
    protected InputStream f69814b0;

    /* JADX INFO: renamed from: c0 */
    protected byte[] f69815c0;

    /* JADX INFO: renamed from: d0 */
    protected boolean f69816d0;

    public UTF8StreamJsonParser(IOContext iOContext, int i3, InputStream inputStream, ObjectCodec objectCodec, ByteQuadsCanonicalizer byteQuadsCanonicalizer, byte[] bArr, int i4, int i5, int i6, boolean z2) {
        super(iOContext, i3);
        this.f69808V = new int[16];
        this.f69814b0 = inputStream;
        this.f69806T = objectCodec;
        this.f69807U = byteQuadsCanonicalizer;
        this.f69815c0 = bArr;
        this.f69559t = i4;
        this.f69560u = i5;
        this.f69563x = i4 - i6;
        this.f69561v = (-i4) + i6;
        this.f69816d0 = z2;
    }

    /* JADX INFO: renamed from: B4 */
    private final String m62525B4(int i3, int i4, int i5) {
        return m62595x4(this.f69808V, 0, i3, i4, i5);
    }

    /* JADX INFO: renamed from: C4 */
    private final String m62526C4(int i3, int i4, int i5, int i6) {
        int[] iArr = this.f69808V;
        iArr[0] = i3;
        return m62595x4(iArr, 1, i4, i5, i6);
    }

    /* JADX INFO: renamed from: D4 */
    private final String m62527D4(int i3, int i4, int i5, int i6, int i7) {
        int[] iArr = this.f69808V;
        iArr[0] = i3;
        iArr[1] = i4;
        return m62595x4(iArr, 2, i5, i6, i7);
    }

    /* JADX INFO: renamed from: F3 */
    private final void m62528F3(String str, int i3) {
        int i4;
        int i5;
        int length = str.length();
        do {
            if ((this.f69559t >= this.f69560u && !m62566A3()) || this.f69815c0[this.f69559t] != str.charAt(i3)) {
                m62584W3(str.substring(0, i3));
            }
            i4 = this.f69559t + 1;
            this.f69559t = i4;
            i3++;
        } while (i3 < length);
        if ((i4 < this.f69560u || m62566A3()) && (i5 = this.f69815c0[this.f69559t] & 255) >= 48 && i5 != 93 && i5 != 125) {
            m62542i3(str, i3, i5);
        }
    }

    /* JADX INFO: renamed from: H3 */
    private final JsonToken m62529H3() {
        this.f69544F = false;
        JsonToken jsonToken = this.f69541C;
        this.f69541C = null;
        if (jsonToken == JsonToken.START_ARRAY) {
            this.f69540B = this.f69540B.m62357m(this.f69565z, this.f69539A);
        } else if (jsonToken == JsonToken.START_OBJECT) {
            this.f69540B = this.f69540B.m62358n(this.f69565z, this.f69539A);
        }
        this.f69576f = jsonToken;
        return jsonToken;
    }

    /* JADX INFO: renamed from: I3 */
    private final JsonToken m62530I3(int i3) {
        if (i3 == 34) {
            this.f69809W = true;
            JsonToken jsonToken = JsonToken.VALUE_STRING;
            this.f69576f = jsonToken;
            return jsonToken;
        }
        if (i3 == 45) {
            JsonToken jsonTokenM62577O3 = m62577O3();
            this.f69576f = jsonTokenM62577O3;
            return jsonTokenM62577O3;
        }
        if (i3 == 46) {
            JsonToken jsonTokenM62575M3 = m62575M3();
            this.f69576f = jsonTokenM62575M3;
            return jsonTokenM62575M3;
        }
        if (i3 == 91) {
            this.f69540B = this.f69540B.m62357m(this.f69565z, this.f69539A);
            JsonToken jsonToken2 = JsonToken.START_ARRAY;
            this.f69576f = jsonToken2;
            return jsonToken2;
        }
        if (i3 == 102) {
            m62569C3();
            JsonToken jsonToken3 = JsonToken.VALUE_FALSE;
            this.f69576f = jsonToken3;
            return jsonToken3;
        }
        if (i3 == 110) {
            m62570D3();
            JsonToken jsonToken4 = JsonToken.VALUE_NULL;
            this.f69576f = jsonToken4;
            return jsonToken4;
        }
        if (i3 == 116) {
            m62573G3();
            JsonToken jsonToken5 = JsonToken.VALUE_TRUE;
            this.f69576f = jsonToken5;
            return jsonToken5;
        }
        if (i3 == 123) {
            this.f69540B = this.f69540B.m62358n(this.f69565z, this.f69539A);
            JsonToken jsonToken6 = JsonToken.START_OBJECT;
            this.f69576f = jsonToken6;
            return jsonToken6;
        }
        switch (i3) {
            case 48:
            case 49:
            case 50:
            case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
            case IronSourceConstants.SET_USER_ID /* 52 */:
            case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
            case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
            case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
            case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
            case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                JsonToken jsonTokenM62578Q3 = m62578Q3(i3);
                this.f69576f = jsonTokenM62578Q3;
                return jsonTokenM62578Q3;
            default:
                JsonToken jsonTokenM62598z3 = m62598z3(i3);
                this.f69576f = jsonTokenM62598z3;
                return jsonTokenM62598z3;
        }
    }

    /* JADX INFO: renamed from: J3 */
    private static final int m62531J3(int i3, int i4) {
        return i4 == 4 ? i3 : i3 | ((-1) << (i4 << 3));
    }

    /* JADX INFO: renamed from: L3 */
    private final JsonToken m62532L3(char[] cArr, int i3, int i4, boolean z2, int i5) {
        int i6;
        boolean z3;
        int i7 = 0;
        if (i4 == 46) {
            if (i3 >= cArr.length) {
                cArr = this.f69542D.m62840p();
                i3 = 0;
            }
            cArr[i3] = (char) i4;
            i3++;
            i6 = 0;
            while (true) {
                if (this.f69559t >= this.f69560u && !m62566A3()) {
                    z3 = true;
                    break;
                }
                byte[] bArr = this.f69815c0;
                int i8 = this.f69559t;
                this.f69559t = i8 + 1;
                i4 = bArr[i8] & 255;
                if (i4 < 48 || i4 > 57) {
                    z3 = false;
                    break;
                }
                i6++;
                if (i3 >= cArr.length) {
                    cArr = this.f69542D.m62840p();
                    i3 = 0;
                }
                cArr[i3] = (char) i4;
                i3++;
            }
            if (i6 == 0) {
                m62167x2(i4, "Decimal point not followed by a digit");
            }
        } else {
            i6 = 0;
            z3 = false;
        }
        if (i4 == 101 || i4 == 69) {
            if (i3 >= cArr.length) {
                cArr = this.f69542D.m62840p();
                i3 = 0;
            }
            int i9 = i3 + 1;
            cArr[i3] = (char) i4;
            if (this.f69559t >= this.f69560u) {
                m62568B3();
            }
            byte[] bArr2 = this.f69815c0;
            int i10 = this.f69559t;
            this.f69559t = i10 + 1;
            int i11 = bArr2[i10] & 255;
            if (i11 == 45 || i11 == 43) {
                if (i9 >= cArr.length) {
                    cArr = this.f69542D.m62840p();
                    i9 = 0;
                }
                int i12 = i9 + 1;
                cArr[i9] = (char) i11;
                if (this.f69559t >= this.f69560u) {
                    m62568B3();
                }
                byte[] bArr3 = this.f69815c0;
                int i13 = this.f69559t;
                this.f69559t = i13 + 1;
                i11 = bArr3[i13] & 255;
                i9 = i12;
            }
            i4 = i11;
            int i14 = 0;
            while (true) {
                if (i4 >= 48 && i4 <= 57) {
                    i14++;
                    if (i9 >= cArr.length) {
                        cArr = this.f69542D.m62840p();
                        i9 = 0;
                    }
                    int i15 = i9 + 1;
                    cArr[i9] = (char) i4;
                    if (this.f69559t >= this.f69560u && !m62566A3()) {
                        i7 = i14;
                        i3 = i15;
                        z3 = true;
                        break;
                    }
                    byte[] bArr4 = this.f69815c0;
                    int i16 = this.f69559t;
                    this.f69559t = i16 + 1;
                    i4 = bArr4[i16] & 255;
                    i9 = i15;
                } else {
                    i7 = i14;
                    i3 = i9;
                    break;
                }
            }
            if (i7 == 0) {
                m62167x2(i4, "Exponent indicator not followed by a digit");
            }
        }
        if (!z3) {
            this.f69559t--;
            if (this.f69540B.m62063h()) {
                m62557q4(i4);
            }
        }
        this.f69542D.m62827E(i3);
        return m62138g3(z2, i5, i6, i7);
    }

    /* JADX INFO: renamed from: P3 */
    private final JsonToken m62533P3(char[] cArr, int i3, boolean z2, int i4) {
        char[] cArrM62840p = cArr;
        int i5 = i3;
        int i6 = i4;
        while (true) {
            if (this.f69559t >= this.f69560u && !m62566A3()) {
                this.f69542D.m62827E(i5);
                return m62139h3(z2, i6);
            }
            byte[] bArr = this.f69815c0;
            int i7 = this.f69559t;
            this.f69559t = i7 + 1;
            int i8 = bArr[i7] & 255;
            if (i8 > 57 || i8 < 48) {
                if (i8 == 46 || i8 == 101 || i8 == 69) {
                    return m62532L3(cArrM62840p, i5, i8, z2, i6);
                }
                this.f69559t = i7;
                this.f69542D.m62827E(i5);
                if (this.f69540B.m62063h()) {
                    m62557q4(this.f69815c0[this.f69559t] & 255);
                }
                return m62139h3(z2, i6);
            }
            if (i5 >= cArrM62840p.length) {
                i5 = 0;
                cArrM62840p = this.f69542D.m62840p();
            }
            cArrM62840p[i5] = (char) i8;
            i6++;
            i5++;
        }
    }

    /* JADX INFO: renamed from: Y3 */
    private final void m62534Y3() {
        int[] iArrM62228g = CharTypes.m62228g();
        while (true) {
            if (this.f69559t >= this.f69560u && !m62566A3()) {
                break;
            }
            byte[] bArr = this.f69815c0;
            int i3 = this.f69559t;
            int i4 = i3 + 1;
            this.f69559t = i4;
            int i5 = bArr[i3] & 255;
            int i6 = iArrM62228g[i5];
            if (i6 != 0) {
                if (i6 == 2) {
                    m62539f4();
                } else if (i6 == 3) {
                    m62540g4();
                } else if (i6 == 4) {
                    m62541h4(i5);
                } else if (i6 == 10) {
                    this.f69562w++;
                    this.f69563x = i4;
                } else if (i6 == 13) {
                    m62586Z3();
                } else if (i6 == 42) {
                    if (i4 >= this.f69560u && !m62566A3()) {
                        break;
                    }
                    byte[] bArr2 = this.f69815c0;
                    int i7 = this.f69559t;
                    if (bArr2[i7] == 47) {
                        this.f69559t = i7 + 1;
                        return;
                    }
                } else {
                    m62580S3(i5);
                }
            }
        }
        m62153j2(" in a comment", null);
    }

    /* JADX INFO: renamed from: a4 */
    private final int m62535a4() {
        int i3 = this.f69559t;
        if (i3 + 4 >= this.f69560u) {
            return m62536b4(false);
        }
        byte[] bArr = this.f69815c0;
        byte b3 = bArr[i3];
        if (b3 == 58) {
            int i4 = i3 + 1;
            this.f69559t = i4;
            byte b4 = bArr[i4];
            if (b4 > 32) {
                if (b4 == 47 || b4 == 35) {
                    return m62536b4(true);
                }
                this.f69559t = i3 + 2;
                return b4;
            }
            if (b4 == 32 || b4 == 9) {
                int i5 = i3 + 2;
                this.f69559t = i5;
                byte b5 = bArr[i5];
                if (b5 > 32) {
                    if (b5 == 47 || b5 == 35) {
                        return m62536b4(true);
                    }
                    this.f69559t = i3 + 3;
                    return b5;
                }
            }
            return m62536b4(true);
        }
        if (b3 == 32 || b3 == 9) {
            int i6 = i3 + 1;
            this.f69559t = i6;
            b3 = bArr[i6];
        }
        if (b3 != 58) {
            return m62536b4(false);
        }
        int i7 = this.f69559t;
        int i8 = i7 + 1;
        this.f69559t = i8;
        byte b6 = bArr[i8];
        if (b6 > 32) {
            if (b6 == 47 || b6 == 35) {
                return m62536b4(true);
            }
            this.f69559t = i7 + 2;
            return b6;
        }
        if (b6 == 32 || b6 == 9) {
            int i9 = i7 + 2;
            this.f69559t = i9;
            byte b7 = bArr[i9];
            if (b7 > 32) {
                if (b7 == 47 || b7 == 35) {
                    return m62536b4(true);
                }
                this.f69559t = i7 + 3;
                return b7;
            }
        }
        return m62536b4(true);
    }

    /* JADX INFO: renamed from: b4 */
    private final int m62536b4(boolean z2) {
        while (true) {
            if (this.f69559t >= this.f69560u && !m62566A3()) {
                m62153j2(" within/between " + this.f69540B.m62065j() + " entries", null);
                return -1;
            }
            byte[] bArr = this.f69815c0;
            int i3 = this.f69559t;
            int i4 = i3 + 1;
            this.f69559t = i4;
            int i5 = bArr[i3] & 255;
            if (i5 > 32) {
                if (i5 == 47) {
                    m62537c4();
                } else if (i5 != 35 || !m62550m4()) {
                    if (z2) {
                        return i5;
                    }
                    if (i5 != 58) {
                        m62156m2(i5, "was expecting a colon to separate field name and value");
                    }
                    z2 = true;
                }
            } else if (i5 != 32) {
                if (i5 == 10) {
                    this.f69562w++;
                    this.f69563x = i4;
                } else if (i5 == 13) {
                    m62586Z3();
                } else if (i5 != 9) {
                    m62158o2(i5);
                }
            }
        }
    }

    /* JADX INFO: renamed from: c4 */
    private final void m62537c4() {
        if ((this.f69429b & f69802k0) == 0) {
            m62156m2(47, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_COMMENTS' not enabled for parser)");
        }
        if (this.f69559t >= this.f69560u && !m62566A3()) {
            m62153j2(" in a comment", null);
        }
        byte[] bArr = this.f69815c0;
        int i3 = this.f69559t;
        this.f69559t = i3 + 1;
        int i4 = bArr[i3] & 255;
        if (i4 == 47) {
            m62538d4();
        } else if (i4 == 42) {
            m62534Y3();
        } else {
            m62156m2(i4, "was expecting either '*' or '/' for a comment");
        }
    }

    /* JADX INFO: renamed from: d4 */
    private final void m62538d4() {
        int[] iArrM62228g = CharTypes.m62228g();
        while (true) {
            if (this.f69559t >= this.f69560u && !m62566A3()) {
                return;
            }
            byte[] bArr = this.f69815c0;
            int i3 = this.f69559t;
            int i4 = i3 + 1;
            this.f69559t = i4;
            int i5 = bArr[i3] & 255;
            int i6 = iArrM62228g[i5];
            if (i6 != 0) {
                if (i6 == 2) {
                    m62539f4();
                } else if (i6 == 3) {
                    m62540g4();
                } else if (i6 == 4) {
                    m62541h4(i5);
                } else if (i6 == 10) {
                    this.f69562w++;
                    this.f69563x = i4;
                    return;
                } else if (i6 == 13) {
                    m62586Z3();
                    return;
                } else if (i6 != 42 && i6 < 0) {
                    m62580S3(i5);
                }
            }
        }
    }

    /* JADX INFO: renamed from: f4 */
    private final void m62539f4() {
        if (this.f69559t >= this.f69560u) {
            m62568B3();
        }
        byte[] bArr = this.f69815c0;
        int i3 = this.f69559t;
        int i4 = i3 + 1;
        this.f69559t = i4;
        byte b3 = bArr[i3];
        if ((b3 & 192) != 128) {
            m62583V3(b3 & 255, i4);
        }
    }

    /* JADX INFO: renamed from: g4 */
    private final void m62540g4() {
        if (this.f69559t >= this.f69560u) {
            m62568B3();
        }
        byte[] bArr = this.f69815c0;
        int i3 = this.f69559t;
        int i4 = i3 + 1;
        this.f69559t = i4;
        byte b3 = bArr[i3];
        if ((b3 & 192) != 128) {
            m62583V3(b3 & 255, i4);
        }
        if (this.f69559t >= this.f69560u) {
            m62568B3();
        }
        byte[] bArr2 = this.f69815c0;
        int i5 = this.f69559t;
        int i6 = i5 + 1;
        this.f69559t = i6;
        byte b4 = bArr2[i5];
        if ((b4 & 192) != 128) {
            m62583V3(b4 & 255, i6);
        }
    }

    /* JADX INFO: renamed from: h4 */
    private final void m62541h4(int i3) {
        if (this.f69559t >= this.f69560u) {
            m62568B3();
        }
        byte[] bArr = this.f69815c0;
        int i4 = this.f69559t;
        int i5 = i4 + 1;
        this.f69559t = i5;
        byte b3 = bArr[i4];
        if ((b3 & 192) != 128) {
            m62583V3(b3 & 255, i5);
        }
        if (this.f69559t >= this.f69560u) {
            m62568B3();
        }
        byte[] bArr2 = this.f69815c0;
        int i6 = this.f69559t;
        int i7 = i6 + 1;
        this.f69559t = i7;
        byte b4 = bArr2[i6];
        if ((b4 & 192) != 128) {
            m62583V3(b4 & 255, i7);
        }
        if (this.f69559t >= this.f69560u) {
            m62568B3();
        }
        byte[] bArr3 = this.f69815c0;
        int i8 = this.f69559t;
        int i9 = i8 + 1;
        this.f69559t = i9;
        byte b5 = bArr3[i8];
        if ((b5 & 192) != 128) {
            m62583V3(b5 & 255, i9);
        }
    }

    /* JADX INFO: renamed from: i3 */
    private final void m62542i3(String str, int i3, int i4) {
        if (Character.isJavaIdentifierPart((char) m62589n3(i4))) {
            m62584W3(str.substring(0, i3));
        }
    }

    /* JADX INFO: renamed from: i4 */
    private final int m62543i4() {
        while (true) {
            int i3 = this.f69559t;
            if (i3 >= this.f69560u) {
                return m62545j4();
            }
            byte[] bArr = this.f69815c0;
            int i4 = i3 + 1;
            this.f69559t = i4;
            int i5 = bArr[i3] & 255;
            if (i5 > 32) {
                if (i5 != 47 && i5 != 35) {
                    return i5;
                }
                this.f69559t = i3;
                return m62545j4();
            }
            if (i5 != 32) {
                if (i5 == 10) {
                    this.f69562w++;
                    this.f69563x = i4;
                } else if (i5 == 13) {
                    m62586Z3();
                } else if (i5 != 9) {
                    m62158o2(i5);
                }
            }
        }
    }

    /* JADX INFO: renamed from: j3 */
    private final void m62544j3() {
        m62551n4();
        if (!this.f69540B.m62061f()) {
            m62119N2(93, '}');
        }
        this.f69540B = this.f69540B.m62356l();
    }

    /* JADX INFO: renamed from: j4 */
    private final int m62545j4() throws JsonParseException {
        while (true) {
            if (this.f69559t >= this.f69560u && !m62566A3()) {
                throw m62005b("Unexpected end-of-input within/between " + this.f69540B.m62065j() + " entries");
            }
            byte[] bArr = this.f69815c0;
            int i3 = this.f69559t;
            int i4 = i3 + 1;
            this.f69559t = i4;
            int i5 = bArr[i3] & 255;
            if (i5 > 32) {
                if (i5 == 47) {
                    m62537c4();
                } else if (i5 != 35 || !m62550m4()) {
                    return i5;
                }
            } else if (i5 != 32) {
                if (i5 == 10) {
                    this.f69562w++;
                    this.f69563x = i4;
                } else if (i5 == 13) {
                    m62586Z3();
                } else if (i5 != 9) {
                    m62158o2(i5);
                }
            }
        }
    }

    /* JADX INFO: renamed from: k3 */
    private final void m62546k3() {
        m62551n4();
        if (!this.f69540B.m62062g()) {
            m62119N2(125, ']');
        }
        this.f69540B = this.f69540B.m62356l();
    }

    /* JADX INFO: renamed from: k4 */
    private final int m62547k4() {
        if (this.f69559t >= this.f69560u && !m62566A3()) {
            return m62112E2();
        }
        byte[] bArr = this.f69815c0;
        int i3 = this.f69559t;
        int i4 = i3 + 1;
        this.f69559t = i4;
        int i5 = bArr[i3] & 255;
        if (i5 > 32) {
            if (i5 != 47 && i5 != 35) {
                return i5;
            }
            this.f69559t = i3;
            return m62549l4();
        }
        if (i5 != 32) {
            if (i5 == 10) {
                this.f69562w++;
                this.f69563x = i4;
            } else if (i5 == 13) {
                m62586Z3();
            } else if (i5 != 9) {
                m62158o2(i5);
            }
        }
        while (true) {
            int i6 = this.f69559t;
            if (i6 >= this.f69560u) {
                return m62549l4();
            }
            byte[] bArr2 = this.f69815c0;
            int i7 = i6 + 1;
            this.f69559t = i7;
            int i8 = bArr2[i6] & 255;
            if (i8 > 32) {
                if (i8 != 47 && i8 != 35) {
                    return i8;
                }
                this.f69559t = i6;
                return m62549l4();
            }
            if (i8 != 32) {
                if (i8 == 10) {
                    this.f69562w++;
                    this.f69563x = i7;
                } else if (i8 == 13) {
                    m62586Z3();
                } else if (i8 != 9) {
                    m62158o2(i8);
                }
            }
        }
    }

    /* JADX INFO: renamed from: l3 */
    private final JsonToken m62548l3(int i3) {
        if (i3 == 125) {
            m62546k3();
            JsonToken jsonToken = JsonToken.END_OBJECT;
            this.f69576f = jsonToken;
            return jsonToken;
        }
        m62544j3();
        JsonToken jsonToken2 = JsonToken.END_ARRAY;
        this.f69576f = jsonToken2;
        return jsonToken2;
    }

    /* JADX INFO: renamed from: l4 */
    private final int m62549l4() {
        while (true) {
            if (this.f69559t >= this.f69560u && !m62566A3()) {
                return m62112E2();
            }
            byte[] bArr = this.f69815c0;
            int i3 = this.f69559t;
            int i4 = i3 + 1;
            this.f69559t = i4;
            int i5 = bArr[i3] & 255;
            if (i5 > 32) {
                if (i5 == 47) {
                    m62537c4();
                } else if (i5 != 35 || !m62550m4()) {
                    return i5;
                }
            } else if (i5 != 32) {
                if (i5 == 10) {
                    this.f69562w++;
                    this.f69563x = i4;
                } else if (i5 == 13) {
                    m62586Z3();
                } else if (i5 != 9) {
                    m62158o2(i5);
                }
            }
        }
    }

    /* JADX INFO: renamed from: m4 */
    private final boolean m62550m4() {
        if ((this.f69429b & f69803l0) == 0) {
            return false;
        }
        m62538d4();
        return true;
    }

    /* JADX INFO: renamed from: n4 */
    private final void m62551n4() {
        this.f69565z = this.f69562w;
        int i3 = this.f69559t;
        this.f69564y = this.f69561v + ((long) i3);
        this.f69539A = i3 - this.f69563x;
    }

    /* JADX INFO: renamed from: o3 */
    private final int m62552o3(int i3) {
        if (this.f69559t >= this.f69560u) {
            m62568B3();
        }
        byte[] bArr = this.f69815c0;
        int i4 = this.f69559t;
        int i5 = i4 + 1;
        this.f69559t = i5;
        byte b3 = bArr[i4];
        if ((b3 & 192) != 128) {
            m62583V3(b3 & 255, i5);
        }
        return ((i3 & 31) << 6) | (b3 & Utf8.REPLACEMENT_BYTE);
    }

    /* JADX INFO: renamed from: o4 */
    private final void m62553o4() {
        this.f69812Z = this.f69562w;
        int i3 = this.f69559t;
        this.f69811Y = i3;
        this.f69813a0 = i3 - this.f69563x;
    }

    /* JADX INFO: renamed from: p3 */
    private final int m62554p3(int i3) {
        if (this.f69559t >= this.f69560u) {
            m62568B3();
        }
        int i4 = i3 & 15;
        byte[] bArr = this.f69815c0;
        int i5 = this.f69559t;
        int i6 = i5 + 1;
        this.f69559t = i6;
        byte b3 = bArr[i5];
        if ((b3 & 192) != 128) {
            m62583V3(b3 & 255, i6);
        }
        int i7 = (i4 << 6) | (b3 & Utf8.REPLACEMENT_BYTE);
        if (this.f69559t >= this.f69560u) {
            m62568B3();
        }
        byte[] bArr2 = this.f69815c0;
        int i8 = this.f69559t;
        int i9 = i8 + 1;
        this.f69559t = i9;
        byte b4 = bArr2[i8];
        if ((b4 & 192) != 128) {
            m62583V3(b4 & 255, i9);
        }
        return (i7 << 6) | (b4 & Utf8.REPLACEMENT_BYTE);
    }

    /* JADX INFO: renamed from: p4 */
    private final int m62555p4() {
        int i3;
        if ((this.f69559t >= this.f69560u && !m62566A3()) || (i3 = this.f69815c0[this.f69559t] & 255) < 48 || i3 > 57) {
            return 48;
        }
        if ((this.f69429b & f69797f0) == 0) {
            m62160q2("Leading zeroes not allowed");
        }
        this.f69559t++;
        if (i3 == 48) {
            do {
                if (this.f69559t >= this.f69560u && !m62566A3()) {
                    break;
                }
                byte[] bArr = this.f69815c0;
                int i4 = this.f69559t;
                i3 = bArr[i4] & 255;
                if (i3 < 48 || i3 > 57) {
                    return 48;
                }
                this.f69559t = i4 + 1;
            } while (i3 == 48);
        }
        return i3;
    }

    /* JADX INFO: renamed from: q3 */
    private final int m62556q3(int i3) {
        int i4 = i3 & 15;
        byte[] bArr = this.f69815c0;
        int i5 = this.f69559t;
        int i6 = i5 + 1;
        this.f69559t = i6;
        byte b3 = bArr[i5];
        if ((b3 & 192) != 128) {
            m62583V3(b3 & 255, i6);
        }
        int i7 = (i4 << 6) | (b3 & Utf8.REPLACEMENT_BYTE);
        byte[] bArr2 = this.f69815c0;
        int i8 = this.f69559t;
        int i9 = i8 + 1;
        this.f69559t = i9;
        byte b4 = bArr2[i8];
        if ((b4 & 192) != 128) {
            m62583V3(b4 & 255, i9);
        }
        return (i7 << 6) | (b4 & Utf8.REPLACEMENT_BYTE);
    }

    /* JADX INFO: renamed from: q4 */
    private final void m62557q4(int i3) {
        int i4 = this.f69559t + 1;
        this.f69559t = i4;
        if (i3 != 9) {
            if (i3 == 10) {
                this.f69562w++;
                this.f69563x = i4;
            } else if (i3 == 13) {
                m62586Z3();
            } else if (i3 != 32) {
                m62155l2(i3);
            }
        }
    }

    /* JADX INFO: renamed from: r3 */
    private final int m62558r3(int i3) {
        if (this.f69559t >= this.f69560u) {
            m62568B3();
        }
        byte[] bArr = this.f69815c0;
        int i4 = this.f69559t;
        int i5 = i4 + 1;
        this.f69559t = i5;
        byte b3 = bArr[i4];
        if ((b3 & 192) != 128) {
            m62583V3(b3 & 255, i5);
        }
        int i6 = ((i3 & 7) << 6) | (b3 & Utf8.REPLACEMENT_BYTE);
        if (this.f69559t >= this.f69560u) {
            m62568B3();
        }
        byte[] bArr2 = this.f69815c0;
        int i7 = this.f69559t;
        int i8 = i7 + 1;
        this.f69559t = i8;
        byte b4 = bArr2[i7];
        if ((b4 & 192) != 128) {
            m62583V3(b4 & 255, i8);
        }
        int i9 = (i6 << 6) | (b4 & Utf8.REPLACEMENT_BYTE);
        if (this.f69559t >= this.f69560u) {
            m62568B3();
        }
        byte[] bArr3 = this.f69815c0;
        int i10 = this.f69559t;
        int i11 = i10 + 1;
        this.f69559t = i11;
        byte b5 = bArr3[i10];
        if ((b5 & 192) != 128) {
            m62583V3(b5 & 255, i11);
        }
        return ((i9 << 6) | (b5 & Utf8.REPLACEMENT_BYTE)) - 65536;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0060  */
    /* JADX WARN: Code duplicated, block: B:26:0x0079  */
    /* JADX WARN: Code duplicated, block: B:29:0x0084  */
    /* JADX WARN: Code duplicated, block: B:31:0x0094  */
    /* JADX WARN: Code duplicated, block: B:34:0x009f  */
    /* JADX WARN: Code duplicated, block: B:36:0x00af  */
    /* JADX WARN: Code duplicated, block: B:40:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c3  */
    /* JADX INFO: renamed from: r4 */
    private final String m62559r4(int[] iArr, int i3, int i4) {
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
                        m62581T3(i17);
                        i6 = 1;
                    }
                    if (i18 + i7 > i12) {
                        m62153j2(" in field name", JsonToken.FIELD_NAME);
                    }
                    i8 = iArr[i18 >> 2] >> ((3 - (i18 & 3)) << 3);
                    i18 = i14 + 2;
                    if ((i8 & PsExtractor.AUDIO_STREAM) != 128) {
                        m62582U3(i8);
                    }
                    i9 = (i6 << 6) | (i8 & 63);
                    if (i7 > 1) {
                        i10 = iArr[i18 >> 2] >> ((3 - (i18 & 3)) << 3);
                        i18 = i14 + 3;
                        if ((i10 & PsExtractor.AUDIO_STREAM) != 128) {
                            m62582U3(i10);
                        }
                        i9 = (i9 << 6) | (i10 & 63);
                        if (i7 > 2) {
                            i11 = iArr[i18 >> 2] >> ((3 - (i18 & 3)) << 3);
                            i18 = i14 + 4;
                            if ((i11 & PsExtractor.AUDIO_STREAM) != 128) {
                                m62582U3(i11 & 255);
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
                    m62582U3(i8);
                }
                i9 = (i6 << 6) | (i8 & 63);
                if (i7 > 1) {
                    i10 = iArr[i18 >> 2] >> ((3 - (i18 & 3)) << 3);
                    i18 = i14 + 3;
                    if ((i10 & PsExtractor.AUDIO_STREAM) != 128) {
                        m62582U3(i10);
                    }
                    i9 = (i9 << 6) | (i10 & 63);
                    if (i7 > 2) {
                        i11 = iArr[i18 >> 2] >> ((3 - (i18 & 3)) << 3);
                        i18 = i14 + 4;
                        if ((i11 & PsExtractor.AUDIO_STREAM) != 128) {
                            m62582U3(i11 & 255);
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
        return this.f69807U.m62741p(str, iArr, i3);
    }

    /* JADX INFO: renamed from: s4 */
    private final String m62560s4(int i3, int i4) {
        int iM62531J3 = m62531J3(i3, i4);
        String strM62746w = this.f69807U.m62746w(iM62531J3);
        if (strM62746w != null) {
            return strM62746w;
        }
        int[] iArr = this.f69808V;
        iArr[0] = iM62531J3;
        return m62559r4(iArr, 1, i4);
    }

    /* JADX INFO: renamed from: t4 */
    private final String m62561t4(int i3, int i4, int i5) {
        int iM62531J3 = m62531J3(i4, i5);
        String strM62747x = this.f69807U.m62747x(i3, iM62531J3);
        if (strM62747x != null) {
            return strM62747x;
        }
        int[] iArr = this.f69808V;
        iArr[0] = i3;
        iArr[1] = iM62531J3;
        return m62559r4(iArr, 2, i5);
    }

    /* JADX INFO: renamed from: u3 */
    private final void m62562u3(char[] cArr, int i3) {
        int[] iArr = f69804m0;
        byte[] bArr = this.f69815c0;
        while (true) {
            int i4 = this.f69559t;
            if (i4 >= this.f69560u) {
                m62568B3();
                i4 = this.f69559t;
            }
            int i5 = 0;
            if (i3 >= cArr.length) {
                cArr = this.f69542D.m62840p();
                i3 = 0;
            }
            int iMin = Math.min(this.f69560u, (cArr.length - i3) + i4);
            while (true) {
                if (i4 >= iMin) {
                    this.f69559t = i4;
                    break;
                }
                int i6 = i4 + 1;
                int iMo62111D2 = bArr[i4] & 255;
                int i7 = iArr[iMo62111D2];
                if (i7 != 0) {
                    this.f69559t = i6;
                    if (iMo62111D2 != 34) {
                        if (i7 == 1) {
                            iMo62111D2 = mo62111D2();
                        } else if (i7 == 2) {
                            iMo62111D2 = m62552o3(iMo62111D2);
                        } else if (i7 == 3) {
                            iMo62111D2 = this.f69560u - i6 >= 2 ? m62556q3(iMo62111D2) : m62554p3(iMo62111D2);
                        } else if (i7 == 4) {
                            int iM62558r3 = m62558r3(iMo62111D2);
                            int i8 = i3 + 1;
                            cArr[i3] = (char) ((iM62558r3 >> 10) | 55296);
                            if (i8 >= cArr.length) {
                                cArr = this.f69542D.m62840p();
                                i3 = 0;
                            } else {
                                i3 = i8;
                            }
                            iMo62111D2 = (iM62558r3 & 1023) | Utf8.LOG_SURROGATE_HEADER;
                        } else if (iMo62111D2 < 32) {
                            m62122P2(iMo62111D2, "string value");
                        } else {
                            m62580S3(iMo62111D2);
                        }
                        if (i3 >= cArr.length) {
                            cArr = this.f69542D.m62840p();
                        } else {
                            i5 = i3;
                        }
                        i3 = i5 + 1;
                        cArr[i5] = (char) iMo62111D2;
                        break;
                    }
                    this.f69542D.m62827E(i3);
                    return;
                }
                cArr[i3] = (char) iMo62111D2;
                i4 = i6;
                i3++;
            }
        }
    }

    /* JADX INFO: renamed from: u4 */
    private final String m62563u4(int i3, int i4, int i5, int i6) {
        int iM62531J3 = m62531J3(i5, i6);
        String strM62748y = this.f69807U.m62748y(i3, i4, iM62531J3);
        if (strM62748y != null) {
            return strM62748y;
        }
        int[] iArr = this.f69808V;
        iArr[0] = i3;
        iArr[1] = i4;
        iArr[2] = m62531J3(iM62531J3, i6);
        return m62559r4(iArr, 3, i6);
    }

    /* JADX INFO: renamed from: v4 */
    private final String m62564v4(int[] iArr, int i3, int i4, int i5) {
        if (i3 >= iArr.length) {
            iArr = ParserBase.m62107b3(iArr, iArr.length);
            this.f69808V = iArr;
        }
        int i6 = i3 + 1;
        iArr[i3] = m62531J3(i4, i5);
        String strM62749z = this.f69807U.m62749z(iArr, i6);
        return strM62749z == null ? m62559r4(iArr, i6, i5) : strM62749z;
    }

    /* JADX INFO: renamed from: w4 */
    private int m62565w4() {
        if (this.f69559t >= this.f69560u) {
            m62568B3();
        }
        byte[] bArr = this.f69815c0;
        int i3 = this.f69559t;
        this.f69559t = i3 + 1;
        return bArr[i3] & 255;
    }

    /* JADX INFO: renamed from: A3 */
    protected final boolean m62566A3() throws IOException {
        byte[] bArr;
        int length;
        InputStream inputStream = this.f69814b0;
        if (inputStream == null || (length = (bArr = this.f69815c0).length) == 0) {
            return false;
        }
        int i3 = inputStream.read(bArr, 0, length);
        if (i3 > 0) {
            int i4 = this.f69560u;
            this.f69561v += (long) i4;
            this.f69563x -= i4;
            this.f69811Y -= i4;
            this.f69559t = 0;
            this.f69560u = i3;
            return true;
        }
        mo62141z2();
        if (i3 == 0) {
            throw new IOException("InputStream.read() returned 0 characters when trying to read " + this.f69815c0.length + " bytes");
        }
        return false;
    }

    /* JADX INFO: renamed from: A4 */
    protected final String m62567A4(int i3, int i4) {
        byte[] bArr = this.f69815c0;
        int[] iArr = f69805n0;
        int i5 = this.f69559t;
        int i6 = i5 + 1;
        this.f69559t = i6;
        int i7 = bArr[i5] & 255;
        if (iArr[i7] != 0) {
            return i7 == 34 ? m62563u4(this.f69810X, i4, i3, 1) : m62527D4(this.f69810X, i4, i3, i7, 1);
        }
        int i8 = (i3 << 8) | i7;
        int i9 = i5 + 2;
        this.f69559t = i9;
        int i10 = bArr[i6] & 255;
        if (iArr[i10] != 0) {
            return i10 == 34 ? m62563u4(this.f69810X, i4, i8, 2) : m62527D4(this.f69810X, i4, i8, i10, 2);
        }
        int i11 = (i8 << 8) | i10;
        int i12 = i5 + 3;
        this.f69559t = i12;
        int i13 = bArr[i9] & 255;
        if (iArr[i13] != 0) {
            return i13 == 34 ? m62563u4(this.f69810X, i4, i11, 3) : m62527D4(this.f69810X, i4, i11, i13, 3);
        }
        int i14 = (i11 << 8) | i13;
        this.f69559t = i5 + 4;
        int i15 = bArr[i12] & 255;
        if (iArr[i15] != 0) {
            return i15 == 34 ? m62563u4(this.f69810X, i4, i14, 4) : m62527D4(this.f69810X, i4, i14, i15, 4);
        }
        return m62597y4(i15, i4, i14);
    }

    /* JADX INFO: renamed from: B3 */
    protected void m62568B3() {
        if (m62566A3()) {
            return;
        }
        m62152i2();
    }

    /* JADX INFO: renamed from: C3 */
    protected final void m62569C3() {
        int i3;
        int i4 = this.f69559t;
        if (i4 + 4 < this.f69560u) {
            byte[] bArr = this.f69815c0;
            int i5 = i4 + 1;
            if (bArr[i4] == 97) {
                int i6 = i4 + 2;
                if (bArr[i5] == 108) {
                    int i7 = i4 + 3;
                    if (bArr[i6] == 115) {
                        int i8 = i4 + 4;
                        if (bArr[i7] == 101 && ((i3 = bArr[i8] & 255) < 48 || i3 == 93 || i3 == 125)) {
                            this.f69559t = i8;
                            return;
                        }
                    }
                }
            }
        }
        m62528F3("false", 1);
    }

    @Override // com.fasterxml.jackson.core.base.ParserBase
    /* JADX INFO: renamed from: D2 */
    protected char mo62111D2() {
        if (this.f69559t >= this.f69560u && !m62566A3()) {
            m62153j2(" in character escape sequence", JsonToken.VALUE_STRING);
        }
        byte[] bArr = this.f69815c0;
        int i3 = this.f69559t;
        this.f69559t = i3 + 1;
        byte b3 = bArr[i3];
        if (b3 == 34 || b3 == 47 || b3 == 92) {
            return (char) b3;
        }
        if (b3 == 98) {
            return '\b';
        }
        if (b3 == 102) {
            return '\f';
        }
        if (b3 == 110) {
            return '\n';
        }
        if (b3 == 114) {
            return '\r';
        }
        if (b3 == 116) {
            return '\t';
        }
        if (b3 != 117) {
            return m62115H2((char) m62589n3(b3));
        }
        int i4 = 0;
        for (int i5 = 0; i5 < 4; i5++) {
            if (this.f69559t >= this.f69560u && !m62566A3()) {
                m62153j2(" in character escape sequence", JsonToken.VALUE_STRING);
            }
            byte[] bArr2 = this.f69815c0;
            int i6 = this.f69559t;
            this.f69559t = i6 + 1;
            byte b4 = bArr2[i6];
            int iM62223b = CharTypes.m62223b(b4);
            if (iM62223b < 0) {
                m62156m2(b4 & 255, "expected a hex-digit for character escape sequence");
            }
            i4 = (i4 << 4) | iM62223b;
        }
        return (char) i4;
    }

    /* JADX INFO: renamed from: D3 */
    protected final void m62570D3() {
        int i3;
        int i4 = this.f69559t;
        if (i4 + 3 < this.f69560u) {
            byte[] bArr = this.f69815c0;
            int i5 = i4 + 1;
            if (bArr[i4] == 117) {
                int i6 = i4 + 2;
                if (bArr[i5] == 108) {
                    int i7 = i4 + 3;
                    if (bArr[i6] == 108 && ((i3 = bArr[i7] & 255) < 48 || i3 == 93 || i3 == 125)) {
                        this.f69559t = i7;
                        return;
                    }
                }
            }
        }
        m62528F3("null", 1);
    }

    /* JADX INFO: renamed from: E3 */
    protected final void m62571E3(String str, int i3) {
        int i4;
        int length = str.length();
        if (this.f69559t + length >= this.f69560u) {
            m62528F3(str, i3);
            return;
        }
        do {
            if (this.f69815c0[this.f69559t] != str.charAt(i3)) {
                m62584W3(str.substring(0, i3));
            }
            i4 = this.f69559t + 1;
            this.f69559t = i4;
            i3++;
        } while (i3 < length);
        int i5 = this.f69815c0[i4] & 255;
        if (i5 < 48 || i5 == 93 || i5 == 125) {
            return;
        }
        m62542i3(str, i3, i5);
    }

    /* JADX INFO: renamed from: E4 */
    protected String m62572E4() {
        if (this.f69559t >= this.f69560u && !m62566A3()) {
            m62153j2(": was expecting closing '\"' for name", JsonToken.FIELD_NAME);
        }
        byte[] bArr = this.f69815c0;
        int i3 = this.f69559t;
        this.f69559t = i3 + 1;
        int i4 = bArr[i3] & 255;
        return i4 == 34 ? "" : m62595x4(this.f69808V, 0, 0, i4, 0);
    }

    @Override // com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: F0 */
    public String mo61987F0() {
        JsonToken jsonToken = this.f69576f;
        if (jsonToken != JsonToken.VALUE_STRING) {
            return jsonToken == JsonToken.FIELD_NAME ? mo62031r() : super.mo61988G0(null);
        }
        if (!this.f69809W) {
            return this.f69542D.m62837l();
        }
        this.f69809W = false;
        return m62590s3();
    }

    @Override // com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: G0 */
    public String mo61988G0(String str) {
        JsonToken jsonToken = this.f69576f;
        if (jsonToken != JsonToken.VALUE_STRING) {
            return jsonToken == JsonToken.FIELD_NAME ? mo62031r() : super.mo61988G0(str);
        }
        if (!this.f69809W) {
            return this.f69542D.m62837l();
        }
        this.f69809W = false;
        return m62590s3();
    }

    /* JADX INFO: renamed from: G3 */
    protected final void m62573G3() {
        int i3;
        int i4 = this.f69559t;
        if (i4 + 3 < this.f69560u) {
            byte[] bArr = this.f69815c0;
            int i5 = i4 + 1;
            if (bArr[i4] == 114) {
                int i6 = i4 + 2;
                if (bArr[i5] == 117) {
                    int i7 = i4 + 3;
                    if (bArr[i6] == 101 && ((i3 = bArr[i7] & 255) < 48 || i3 == 93 || i3 == 125)) {
                        this.f69559t = i7;
                        return;
                    }
                }
            }
        }
        m62528F3(C13781a.f101796g, 1);
    }

    /* JADX INFO: renamed from: K3 */
    protected String m62574K3() {
        if (this.f69559t >= this.f69560u && !m62566A3()) {
            m62153j2(": was expecting closing ''' for field name", JsonToken.FIELD_NAME);
        }
        byte[] bArr = this.f69815c0;
        int i3 = this.f69559t;
        this.f69559t = i3 + 1;
        int iMo62111D2 = bArr[i3] & 255;
        if (iMo62111D2 == 39) {
            return "";
        }
        int[] iArrM62107b3 = this.f69808V;
        int[] iArr = f69805n0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (iMo62111D2 != 39) {
            if (iArr[iMo62111D2] != 0 && iMo62111D2 != 34) {
                if (iMo62111D2 != 92) {
                    m62122P2(iMo62111D2, "name");
                } else {
                    iMo62111D2 = mo62111D2();
                }
                if (iMo62111D2 > 127) {
                    if (i4 >= 4) {
                        if (i5 >= iArrM62107b3.length) {
                            iArrM62107b3 = ParserBase.m62107b3(iArrM62107b3, iArrM62107b3.length);
                            this.f69808V = iArrM62107b3;
                        }
                        iArrM62107b3[i5] = i6;
                        i5++;
                        i4 = 0;
                        i6 = 0;
                    }
                    if (iMo62111D2 < 2048) {
                        i6 = (i6 << 8) | (iMo62111D2 >> 6) | PsExtractor.AUDIO_STREAM;
                        i4++;
                    } else {
                        int i7 = (i6 << 8) | (iMo62111D2 >> 12) | 224;
                        int i8 = i4 + 1;
                        if (i8 >= 4) {
                            if (i5 >= iArrM62107b3.length) {
                                iArrM62107b3 = ParserBase.m62107b3(iArrM62107b3, iArrM62107b3.length);
                                this.f69808V = iArrM62107b3;
                            }
                            iArrM62107b3[i5] = i7;
                            i5++;
                            i8 = 0;
                            i7 = 0;
                        }
                        i6 = (i7 << 8) | ((iMo62111D2 >> 6) & 63) | 128;
                        i4 = i8 + 1;
                    }
                    iMo62111D2 = (iMo62111D2 & 63) | 128;
                }
            }
            if (i4 < 4) {
                i4++;
                i6 = iMo62111D2 | (i6 << 8);
            } else {
                if (i5 >= iArrM62107b3.length) {
                    iArrM62107b3 = ParserBase.m62107b3(iArrM62107b3, iArrM62107b3.length);
                    this.f69808V = iArrM62107b3;
                }
                iArrM62107b3[i5] = i6;
                i6 = iMo62111D2;
                i5++;
                i4 = 1;
            }
            if (this.f69559t >= this.f69560u && !m62566A3()) {
                m62153j2(" in field name", JsonToken.FIELD_NAME);
            }
            byte[] bArr2 = this.f69815c0;
            int i9 = this.f69559t;
            this.f69559t = i9 + 1;
            iMo62111D2 = bArr2[i9] & 255;
        }
        if (i4 > 0) {
            if (i5 >= iArrM62107b3.length) {
                iArrM62107b3 = ParserBase.m62107b3(iArrM62107b3, iArrM62107b3.length);
                this.f69808V = iArrM62107b3;
            }
            iArrM62107b3[i5] = m62531J3(i6, i4);
            i5++;
        }
        String strM62749z = this.f69807U.m62749z(iArrM62107b3, i5);
        return strM62749z == null ? m62559r4(iArrM62107b3, i5, i4) : strM62749z;
    }

    @Override // com.fasterxml.jackson.core.base.ParserBase
    /* JADX INFO: renamed from: M2 */
    protected void mo62118M2() {
        byte[] bArr;
        byte[] bArr2;
        super.mo62118M2();
        this.f69807U.m62735G();
        if (!this.f69816d0 || (bArr = this.f69815c0) == null || bArr == (bArr2 = ParserMinimalBase.f69566h)) {
            return;
        }
        this.f69815c0 = bArr2;
        this.f69557r.m62271r(bArr);
    }

    /* JADX INFO: renamed from: M3 */
    protected final JsonToken m62575M3() {
        return !m61996U0(JsonReadFeature.ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS.m62366c()) ? m62598z3(46) : m62532L3(this.f69542D.m62838m(), 0, 46, false, 0);
    }

    /* JADX INFO: renamed from: N3 */
    protected final String m62576N3(int i3) {
        if (i3 != 34) {
            return m62596y3(i3);
        }
        int i4 = this.f69559t;
        if (i4 + 13 > this.f69560u) {
            return m62572E4();
        }
        byte[] bArr = this.f69815c0;
        int[] iArr = f69805n0;
        int i5 = i4 + 1;
        this.f69559t = i5;
        int i6 = bArr[i4] & 255;
        if (iArr[i6] != 0) {
            return i6 == 34 ? "" : m62525B4(0, i6, 0);
        }
        int i7 = i4 + 2;
        this.f69559t = i7;
        int i8 = bArr[i5] & 255;
        if (iArr[i8] != 0) {
            return i8 == 34 ? m62560s4(i6, 1) : m62525B4(i6, i8, 1);
        }
        int i9 = i8 | (i6 << 8);
        int i10 = i4 + 3;
        this.f69559t = i10;
        int i11 = bArr[i7] & 255;
        if (iArr[i11] != 0) {
            return i11 == 34 ? m62560s4(i9, 2) : m62525B4(i9, i11, 2);
        }
        int i12 = (i9 << 8) | i11;
        int i13 = i4 + 4;
        this.f69559t = i13;
        int i14 = bArr[i10] & 255;
        if (iArr[i14] != 0) {
            return i14 == 34 ? m62560s4(i12, 3) : m62525B4(i12, i14, 3);
        }
        int i15 = (i12 << 8) | i14;
        this.f69559t = i4 + 5;
        int i16 = bArr[i13] & 255;
        if (iArr[i16] != 0) {
            return i16 == 34 ? m62560s4(i15, 4) : m62525B4(i15, i16, 4);
        }
        this.f69810X = i15;
        return m62599z4(i16);
    }

    /* JADX INFO: renamed from: O3 */
    protected JsonToken m62577O3() {
        char[] cArrM62838m = this.f69542D.m62838m();
        cArrM62838m[0] = '-';
        if (this.f69559t >= this.f69560u) {
            m62568B3();
        }
        byte[] bArr = this.f69815c0;
        int i3 = this.f69559t;
        this.f69559t = i3 + 1;
        int iM62555p4 = bArr[i3] & 255;
        if (iM62555p4 <= 48) {
            if (iM62555p4 != 48) {
                return m62594x3(iM62555p4, true);
            }
            iM62555p4 = m62555p4();
        } else if (iM62555p4 > 57) {
            return m62594x3(iM62555p4, true);
        }
        cArrM62838m[1] = (char) iM62555p4;
        int i4 = 2;
        int iMin = Math.min(this.f69560u, (this.f69559t + cArrM62838m.length) - 2);
        int i5 = 1;
        while (true) {
            int i6 = this.f69559t;
            if (i6 >= iMin) {
                return m62533P3(cArrM62838m, i4, true, i5);
            }
            byte[] bArr2 = this.f69815c0;
            this.f69559t = i6 + 1;
            int i7 = bArr2[i6] & 255;
            if (i7 < 48 || i7 > 57) {
                if (i7 == 46 || i7 == 101 || i7 == 69) {
                    return m62532L3(cArrM62838m, i4, i7, true, i5);
                }
                this.f69559t = i6;
                this.f69542D.m62827E(i4);
                if (this.f69540B.m62063h()) {
                    m62557q4(i7);
                }
                return m62139h3(true, i5);
            }
            i5++;
            cArrM62838m[i4] = (char) i7;
            i4++;
        }
    }

    /* JADX INFO: renamed from: Q3 */
    protected JsonToken m62578Q3(int i3) {
        char[] cArrM62838m = this.f69542D.m62838m();
        if (i3 == 48) {
            i3 = m62555p4();
        }
        cArrM62838m[0] = (char) i3;
        int iMin = Math.min(this.f69560u, (this.f69559t + cArrM62838m.length) - 1);
        int i4 = 1;
        int i5 = 1;
        while (true) {
            int i6 = this.f69559t;
            if (i6 >= iMin) {
                return m62533P3(cArrM62838m, i4, false, i5);
            }
            byte[] bArr = this.f69815c0;
            this.f69559t = i6 + 1;
            int i7 = bArr[i6] & 255;
            if (i7 < 48 || i7 > 57) {
                if (i7 == 46 || i7 == 101 || i7 == 69) {
                    return m62532L3(cArrM62838m, i4, i7, false, i5);
                }
                this.f69559t = i6;
                this.f69542D.m62827E(i4);
                if (this.f69540B.m62063h()) {
                    m62557q4(i7);
                }
                return m62139h3(false, i5);
            }
            i5++;
            cArrM62838m[i4] = (char) i7;
            i4++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003c A[DONT_INVERT, PHI: r10
      0x003c: PHI (r10v4 int) = (r10v3 int), (r10v24 int) binds: [B:9:0x002d, B:13:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    /* JADX WARN: Code duplicated, block: B:19:0x0049  */
    /* JADX WARN: Code duplicated, block: B:22:0x005f  */
    /* JADX WARN: Code duplicated, block: B:25:0x006c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0083  */
    /* JADX WARN: Code duplicated, block: B:29:0x0085 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0094  */
    /* JADX WARN: Code duplicated, block: B:34:0x009f  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:52:0x010e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0110 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x0125 A[EDGE_INSN: B:56:0x0125->B:57:0x012d BREAK  A[LOOP:0: B:3:0x000e->B:77:0x000e]] */
    /* JADX WARN: Code duplicated, block: B:61:0x0136  */
    /* JADX WARN: Code duplicated, block: B:62:0x013c  */
    /* JADX WARN: Code duplicated, block: B:64:0x013f  */
    /* JADX WARN: Code duplicated, block: B:66:0x0150  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0087 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x00a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x0112 A[SYNTHETIC] */
    /* JADX INFO: renamed from: R3 */
    protected int m62579R3(Base64Variant base64Variant, OutputStream outputStream, byte[] bArr) throws IOException {
        int i3;
        int iM61848i;
        int i4;
        int i5;
        int iM61848i2;
        int i6;
        int i7;
        int iM61848i3;
        int i8;
        int i9 = 3;
        int length = bArr.length - 3;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (this.f69559t >= this.f69560u) {
                m62568B3();
            }
            byte[] bArr2 = this.f69815c0;
            int i12 = this.f69559t;
            this.f69559t = i12 + 1;
            int i13 = bArr2[i12] & 255;
            if (i13 > 32) {
                int iM61848i4 = base64Variant.m61848i(i13);
                if (iM61848i4 < 0) {
                    if (i13 == 34) {
                        break;
                    }
                    iM61848i4 = m62110C2(base64Variant, i13, 0);
                    if (iM61848i4 >= 0) {
                        if (i10 > length) {
                            i11 += i10;
                            outputStream.write(bArr, 0, i10);
                            i10 = 0;
                        }
                        if (this.f69559t >= this.f69560u) {
                            m62568B3();
                        }
                        byte[] bArr3 = this.f69815c0;
                        int i14 = this.f69559t;
                        this.f69559t = i14 + 1;
                        i3 = bArr3[i14] & 255;
                        iM61848i = base64Variant.m61848i(i3);
                        if (iM61848i < 0) {
                            iM61848i = m62110C2(base64Variant, i3, 1);
                        }
                        i4 = (iM61848i4 << 6) | iM61848i;
                        if (this.f69559t >= this.f69560u) {
                            m62568B3();
                        }
                        byte[] bArr4 = this.f69815c0;
                        int i15 = this.f69559t;
                        this.f69559t = i15 + 1;
                        i5 = bArr4[i15] & 255;
                        iM61848i2 = base64Variant.m61848i(i5);
                        if (iM61848i2 >= 0) {
                            if (iM61848i2 != -2) {
                                if (i5 == 34) {
                                    int i16 = i10 + 1;
                                    bArr[i10] = (byte) (i4 >> 4);
                                    if (base64Variant.m61862x()) {
                                        this.f69559t--;
                                        m62114G2(base64Variant);
                                    }
                                    i10 = i16;
                                    break;
                                }
                                iM61848i2 = m62110C2(base64Variant, i5, 2);
                            }
                            if (iM61848i2 == -2) {
                                if (this.f69559t >= this.f69560u) {
                                    m62568B3();
                                }
                                byte[] bArr5 = this.f69815c0;
                                int i17 = this.f69559t;
                                this.f69559t = i17 + 1;
                                i8 = bArr5[i17] & 255;
                                if (base64Variant.m61864z(i8)) {
                                }
                                bArr[i10] = (byte) (i4 >> 4);
                                i10++;
                            }
                        }
                        i6 = (i4 << 6) | iM61848i2;
                        if (this.f69559t >= this.f69560u) {
                            m62568B3();
                        }
                        byte[] bArr6 = this.f69815c0;
                        int i18 = this.f69559t;
                        this.f69559t = i18 + 1;
                        i7 = bArr6[i18] & 255;
                        iM61848i3 = base64Variant.m61848i(i7);
                        if (iM61848i3 >= 0) {
                            if (iM61848i3 == -2) {
                                if (i7 == 34) {
                                    int i19 = i10 + 1;
                                    bArr[i10] = (byte) (i6 >> 10);
                                    i10 += 2;
                                    bArr[i19] = (byte) (i6 >> 2);
                                    if (base64Variant.m61862x()) {
                                        break;
                                    }
                                    this.f69559t--;
                                    m62114G2(base64Variant);
                                    break;
                                }
                                iM61848i3 = m62110C2(base64Variant, i7, 3);
                            }
                            if (iM61848i3 == -2) {
                                int i20 = i10 + 1;
                                bArr[i10] = (byte) (i6 >> 10);
                                i10 += 2;
                                bArr[i20] = (byte) (i6 >> 2);
                            }
                            i9 = 3;
                        }
                        int i21 = (i6 << 6) | iM61848i3;
                        bArr[i10] = (byte) (i21 >> 16);
                        int i22 = i10 + 2;
                        bArr[i10 + 1] = (byte) (i21 >> 8);
                        i10 += 3;
                        bArr[i22] = (byte) i21;
                        i9 = 3;
                    }
                } else {
                    if (i10 > length) {
                        i11 += i10;
                        outputStream.write(bArr, 0, i10);
                        i10 = 0;
                    }
                    if (this.f69559t >= this.f69560u) {
                        m62568B3();
                    }
                    byte[] bArr7 = this.f69815c0;
                    int i110 = this.f69559t;
                    this.f69559t = i110 + 1;
                    i3 = bArr7[i110] & 255;
                    iM61848i = base64Variant.m61848i(i3);
                    if (iM61848i < 0) {
                        iM61848i = m62110C2(base64Variant, i3, 1);
                    }
                    i4 = (iM61848i4 << 6) | iM61848i;
                    if (this.f69559t >= this.f69560u) {
                        m62568B3();
                    }
                    byte[] bArr8 = this.f69815c0;
                    int i111 = this.f69559t;
                    this.f69559t = i111 + 1;
                    i5 = bArr8[i111] & 255;
                    iM61848i2 = base64Variant.m61848i(i5);
                    if (iM61848i2 >= 0) {
                        if (iM61848i2 != -2) {
                            if (i5 == 34) {
                                int i112 = i10 + 1;
                                bArr[i10] = (byte) (i4 >> 4);
                                if (base64Variant.m61862x()) {
                                    this.f69559t--;
                                    m62114G2(base64Variant);
                                }
                                i10 = i112;
                                break;
                            }
                            iM61848i2 = m62110C2(base64Variant, i5, 2);
                        }
                        if (iM61848i2 == -2) {
                            if (this.f69559t >= this.f69560u) {
                                m62568B3();
                            }
                            byte[] bArr9 = this.f69815c0;
                            int i113 = this.f69559t;
                            this.f69559t = i113 + 1;
                            i8 = bArr9[i113] & 255;
                            if (base64Variant.m61864z(i8) && m62110C2(base64Variant, i8, i9) != -2) {
                                throw m62135d3(base64Variant, i8, i9, "expected padding character '" + base64Variant.m61858t() + "'");
                            }
                            bArr[i10] = (byte) (i4 >> 4);
                            i10++;
                        }
                    }
                    i6 = (i4 << 6) | iM61848i2;
                    if (this.f69559t >= this.f69560u) {
                        m62568B3();
                    }
                    byte[] bArr10 = this.f69815c0;
                    int i114 = this.f69559t;
                    this.f69559t = i114 + 1;
                    i7 = bArr10[i114] & 255;
                    iM61848i3 = base64Variant.m61848i(i7);
                    if (iM61848i3 >= 0) {
                        if (iM61848i3 == -2) {
                            if (i7 == 34) {
                                int i115 = i10 + 1;
                                bArr[i10] = (byte) (i6 >> 10);
                                i10 += 2;
                                bArr[i115] = (byte) (i6 >> 2);
                                if (base64Variant.m61862x()) {
                                    break;
                                }
                                this.f69559t--;
                                m62114G2(base64Variant);
                                break;
                            }
                            iM61848i3 = m62110C2(base64Variant, i7, 3);
                        }
                        if (iM61848i3 == -2) {
                            int i23 = i10 + 1;
                            bArr[i10] = (byte) (i6 >> 10);
                            i10 += 2;
                            bArr[i23] = (byte) (i6 >> 2);
                        }
                        i9 = 3;
                    }
                    int i24 = (i6 << 6) | iM61848i3;
                    bArr[i10] = (byte) (i24 >> 16);
                    int i25 = i10 + 2;
                    bArr[i10 + 1] = (byte) (i24 >> 8);
                    i10 += 3;
                    bArr[i25] = (byte) i24;
                    i9 = 3;
                }
            }
            i9 = 3;
        }
        this.f69809W = false;
        if (i10 <= 0) {
            return i11;
        }
        int i26 = i11 + i10;
        outputStream.write(bArr, 0, i10);
        return i26;
    }

    /* JADX INFO: renamed from: S3 */
    protected void m62580S3(int i3) {
        if (i3 < 32) {
            m62158o2(i3);
        }
        m62581T3(i3);
    }

    /* JADX INFO: renamed from: T3 */
    protected void m62581T3(int i3) {
        m62148a2("Invalid UTF-8 start byte 0x" + Integer.toHexString(i3));
    }

    /* JADX INFO: renamed from: U3 */
    protected void m62582U3(int i3) {
        m62148a2("Invalid UTF-8 middle byte 0x" + Integer.toHexString(i3));
    }

    /* JADX INFO: renamed from: V3 */
    protected void m62583V3(int i3, int i4) {
        this.f69559t = i4;
        m62582U3(i3);
    }

    /* JADX INFO: renamed from: W3 */
    protected void m62584W3(String str) {
        m62585X3(str, m62123Q2());
    }

    /* JADX INFO: renamed from: X3 */
    protected void m62585X3(String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        do {
            if (this.f69559t < this.f69560u || m62566A3()) {
                byte[] bArr = this.f69815c0;
                int i3 = this.f69559t;
                this.f69559t = i3 + 1;
                char cM62589n3 = (char) m62589n3(bArr[i3]);
                if (Character.isJavaIdentifierPart(cM62589n3)) {
                    sb.append(cM62589n3);
                }
            }
            m62150f2("Unrecognized token '%s': was expecting %s", sb, str2);
        } while (sb.length() < 256);
        sb.append("...");
        m62150f2("Unrecognized token '%s': was expecting %s", sb, str2);
    }

    /* JADX INFO: renamed from: Z3 */
    protected final void m62586Z3() {
        if (this.f69559t < this.f69560u || m62566A3()) {
            byte[] bArr = this.f69815c0;
            int i3 = this.f69559t;
            if (bArr[i3] == 10) {
                this.f69559t = i3 + 1;
            }
        }
        this.f69562w++;
        this.f69563x = this.f69559t;
    }

    /* JADX INFO: renamed from: e4 */
    protected void m62587e4() {
        this.f69809W = false;
        int[] iArr = f69804m0;
        byte[] bArr = this.f69815c0;
        while (true) {
            int i3 = this.f69559t;
            int i4 = this.f69560u;
            if (i3 >= i4) {
                m62568B3();
                i3 = this.f69559t;
                i4 = this.f69560u;
            }
            while (true) {
                if (i3 >= i4) {
                    this.f69559t = i3;
                    break;
                }
                int i5 = i3 + 1;
                int i6 = bArr[i3] & 255;
                int i7 = iArr[i6];
                if (i7 != 0) {
                    this.f69559t = i5;
                    if (i6 != 34) {
                        if (i7 == 1) {
                            mo62111D2();
                            break;
                        }
                        if (i7 == 2) {
                            m62539f4();
                            break;
                        }
                        if (i7 == 3) {
                            m62540g4();
                            break;
                        }
                        if (i7 == 4) {
                            m62541h4(i6);
                            break;
                        } else if (i6 >= 32) {
                            m62580S3(i6);
                            break;
                        } else {
                            m62122P2(i6, "string value");
                            break;
                        }
                    }
                    return;
                }
                i3 = i5;
            }
        }
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: h0 */
    public JacksonFeatureSet mo62012h0() {
        return ParserBase.f69538S;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: h1 */
    public String mo62013h1() throws JsonParseException {
        JsonToken jsonTokenM62577O3;
        this.f69547I = 0;
        JsonToken jsonToken = this.f69576f;
        JsonToken jsonToken2 = JsonToken.FIELD_NAME;
        if (jsonToken == jsonToken2) {
            m62529H3();
            return null;
        }
        if (this.f69809W) {
            m62587e4();
        }
        int iM62547k4 = m62547k4();
        if (iM62547k4 < 0) {
            close();
            this.f69576f = null;
            return null;
        }
        this.f69546H = null;
        if (iM62547k4 == 93) {
            m62544j3();
            this.f69576f = JsonToken.END_ARRAY;
            return null;
        }
        if (iM62547k4 == 125) {
            m62546k3();
            this.f69576f = JsonToken.END_OBJECT;
            return null;
        }
        if (this.f69540B.m62359p()) {
            if (iM62547k4 != 44) {
                m62156m2(iM62547k4, "was expecting comma to separate " + this.f69540B.m62065j() + " entries");
            }
            iM62547k4 = m62543i4();
            if ((this.f69429b & f69796e0) != 0 && (iM62547k4 == 93 || iM62547k4 == 125)) {
                m62548l3(iM62547k4);
                return null;
            }
        }
        if (!this.f69540B.m62062g()) {
            m62551n4();
            m62530I3(iM62547k4);
            return null;
        }
        m62553o4();
        String strM62576N3 = m62576N3(iM62547k4);
        this.f69540B.m62363t(strM62576N3);
        this.f69576f = jsonToken2;
        int iM62535a4 = m62535a4();
        m62551n4();
        if (iM62535a4 == 34) {
            this.f69809W = true;
            this.f69541C = JsonToken.VALUE_STRING;
            return strM62576N3;
        }
        if (iM62535a4 == 45) {
            jsonTokenM62577O3 = m62577O3();
        } else if (iM62535a4 == 46) {
            jsonTokenM62577O3 = m62575M3();
        } else if (iM62535a4 == 91) {
            jsonTokenM62577O3 = JsonToken.START_ARRAY;
        } else if (iM62535a4 == 102) {
            m62569C3();
            jsonTokenM62577O3 = JsonToken.VALUE_FALSE;
        } else if (iM62535a4 == 110) {
            m62570D3();
            jsonTokenM62577O3 = JsonToken.VALUE_NULL;
        } else if (iM62535a4 == 116) {
            m62573G3();
            jsonTokenM62577O3 = JsonToken.VALUE_TRUE;
        } else if (iM62535a4 != 123) {
            switch (iM62535a4) {
                case 48:
                case 49:
                case 50:
                case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                case IronSourceConstants.SET_USER_ID /* 52 */:
                case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                    jsonTokenM62577O3 = m62578Q3(iM62535a4);
                    break;
                default:
                    jsonTokenM62577O3 = m62598z3(iM62535a4);
                    break;
            }
        } else {
            jsonTokenM62577O3 = JsonToken.START_OBJECT;
        }
        this.f69541C = jsonTokenM62577O3;
        return strM62576N3;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: i1 */
    public String mo62016i1() {
        if (this.f69576f != JsonToken.FIELD_NAME) {
            if (mo62019j1() == JsonToken.VALUE_STRING) {
                return mo62018j0();
            }
            return null;
        }
        this.f69544F = false;
        JsonToken jsonToken = this.f69541C;
        this.f69541C = null;
        this.f69576f = jsonToken;
        if (jsonToken == JsonToken.VALUE_STRING) {
            if (!this.f69809W) {
                return this.f69542D.m62837l();
            }
            this.f69809W = false;
            return m62590s3();
        }
        if (jsonToken == JsonToken.START_ARRAY) {
            this.f69540B = this.f69540B.m62357m(this.f69565z, this.f69539A);
        } else if (jsonToken == JsonToken.START_OBJECT) {
            this.f69540B = this.f69540B.m62358n(this.f69565z, this.f69539A);
        }
        return null;
    }

    @Override // com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: j0 */
    public String mo62018j0() {
        JsonToken jsonToken = this.f69576f;
        if (jsonToken != JsonToken.VALUE_STRING) {
            return m62592v3(jsonToken);
        }
        if (!this.f69809W) {
            return this.f69542D.m62837l();
        }
        this.f69809W = false;
        return m62590s3();
    }

    @Override // com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: j1 */
    public JsonToken mo62019j1() throws JsonParseException {
        JsonToken jsonTokenM62577O3;
        JsonToken jsonToken = this.f69576f;
        JsonToken jsonToken2 = JsonToken.FIELD_NAME;
        if (jsonToken == jsonToken2) {
            return m62529H3();
        }
        this.f69547I = 0;
        if (this.f69809W) {
            m62587e4();
        }
        int iM62547k4 = m62547k4();
        if (iM62547k4 < 0) {
            close();
            this.f69576f = null;
            return null;
        }
        this.f69546H = null;
        if (iM62547k4 == 93) {
            m62544j3();
            JsonToken jsonToken3 = JsonToken.END_ARRAY;
            this.f69576f = jsonToken3;
            return jsonToken3;
        }
        if (iM62547k4 == 125) {
            m62546k3();
            JsonToken jsonToken4 = JsonToken.END_OBJECT;
            this.f69576f = jsonToken4;
            return jsonToken4;
        }
        if (this.f69540B.m62359p()) {
            if (iM62547k4 != 44) {
                m62156m2(iM62547k4, "was expecting comma to separate " + this.f69540B.m62065j() + " entries");
            }
            iM62547k4 = m62543i4();
            if ((this.f69429b & f69796e0) != 0 && (iM62547k4 == 93 || iM62547k4 == 125)) {
                return m62548l3(iM62547k4);
            }
        }
        if (!this.f69540B.m62062g()) {
            m62551n4();
            return m62530I3(iM62547k4);
        }
        m62553o4();
        this.f69540B.m62363t(m62576N3(iM62547k4));
        this.f69576f = jsonToken2;
        int iM62535a4 = m62535a4();
        m62551n4();
        if (iM62535a4 == 34) {
            this.f69809W = true;
            this.f69541C = JsonToken.VALUE_STRING;
            return this.f69576f;
        }
        if (iM62535a4 == 45) {
            jsonTokenM62577O3 = m62577O3();
        } else if (iM62535a4 == 46) {
            jsonTokenM62577O3 = m62575M3();
        } else if (iM62535a4 == 91) {
            jsonTokenM62577O3 = JsonToken.START_ARRAY;
        } else if (iM62535a4 == 102) {
            m62569C3();
            jsonTokenM62577O3 = JsonToken.VALUE_FALSE;
        } else if (iM62535a4 == 110) {
            m62570D3();
            jsonTokenM62577O3 = JsonToken.VALUE_NULL;
        } else if (iM62535a4 == 116) {
            m62573G3();
            jsonTokenM62577O3 = JsonToken.VALUE_TRUE;
        } else if (iM62535a4 != 123) {
            switch (iM62535a4) {
                case 48:
                case 49:
                case 50:
                case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                case IronSourceConstants.SET_USER_ID /* 52 */:
                case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                    jsonTokenM62577O3 = m62578Q3(iM62535a4);
                    break;
                default:
                    jsonTokenM62577O3 = m62598z3(iM62535a4);
                    break;
            }
        } else {
            jsonTokenM62577O3 = JsonToken.START_OBJECT;
        }
        this.f69541C = jsonTokenM62577O3;
        return this.f69576f;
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
            if (iM62068c != 6) {
                if (iM62068c != 7 && iM62068c != 8) {
                    return this.f69576f.m62066a();
                }
            } else if (this.f69809W) {
                this.f69809W = false;
                m62591t3();
            }
            return this.f69542D.m62844u();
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

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: l0 */
    public int mo62024l0() {
        JsonToken jsonToken = this.f69576f;
        if (jsonToken == null) {
            return 0;
        }
        int iM62068c = jsonToken.m62068c();
        if (iM62068c == 5) {
            return this.f69540B.mo62057b().length();
        }
        if (iM62068c != 6) {
            if (iM62068c != 7 && iM62068c != 8) {
                return this.f69576f.m62066a().length;
            }
        } else if (this.f69809W) {
            this.f69809W = false;
            m62591t3();
        }
        return this.f69542D.m62828F();
    }

    @Override // com.fasterxml.jackson.core.base.ParserBase, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: m */
    public byte[] mo62025m(Base64Variant base64Variant) throws JsonParseException {
        JsonToken jsonToken = this.f69576f;
        if (jsonToken != JsonToken.VALUE_STRING && (jsonToken != JsonToken.VALUE_EMBEDDED_OBJECT || this.f69546H == null)) {
            m62148a2("Current token (" + this.f69576f + ") not VALUE_STRING or VALUE_EMBEDDED_OBJECT, can not access as binary");
        }
        if (this.f69809W) {
            try {
                this.f69546H = m62588m3(base64Variant);
                this.f69809W = false;
            } catch (IllegalArgumentException e3) {
                throw m62005b("Failed to decode VALUE_STRING as base64 (" + base64Variant + "): " + e3.getMessage());
            }
        } else if (this.f69546H == null) {
            ByteArrayBuilder byteArrayBuilderM62113F2 = m62113F2();
            m62144H1(mo62018j0(), byteArrayBuilderM62113F2, base64Variant);
            this.f69546H = byteArrayBuilderM62113F2.m62800n();
        }
        return this.f69546H;
    }

    /* JADX INFO: renamed from: m3 */
    protected final byte[] m62588m3(Base64Variant base64Variant) {
        ByteArrayBuilder byteArrayBuilderM62113F2 = m62113F2();
        while (true) {
            if (this.f69559t >= this.f69560u) {
                m62568B3();
            }
            byte[] bArr = this.f69815c0;
            int i3 = this.f69559t;
            this.f69559t = i3 + 1;
            int i4 = bArr[i3] & 255;
            if (i4 > 32) {
                int iM61848i = base64Variant.m61848i(i4);
                if (iM61848i < 0) {
                    if (i4 == 34) {
                        return byteArrayBuilderM62113F2.m62800n();
                    }
                    iM61848i = m62110C2(base64Variant, i4, 0);
                    if (iM61848i < 0) {
                        continue;
                    }
                }
                if (this.f69559t >= this.f69560u) {
                    m62568B3();
                }
                byte[] bArr2 = this.f69815c0;
                int i5 = this.f69559t;
                this.f69559t = i5 + 1;
                int i6 = bArr2[i5] & 255;
                int iM61848i2 = base64Variant.m61848i(i6);
                if (iM61848i2 < 0) {
                    iM61848i2 = m62110C2(base64Variant, i6, 1);
                }
                int i7 = (iM61848i << 6) | iM61848i2;
                if (this.f69559t >= this.f69560u) {
                    m62568B3();
                }
                byte[] bArr3 = this.f69815c0;
                int i8 = this.f69559t;
                this.f69559t = i8 + 1;
                int i9 = bArr3[i8] & 255;
                int iM61848i3 = base64Variant.m61848i(i9);
                if (iM61848i3 < 0) {
                    if (iM61848i3 != -2) {
                        if (i9 == 34) {
                            byteArrayBuilderM62113F2.m62790b(i7 >> 4);
                            if (base64Variant.m61862x()) {
                                this.f69559t--;
                                m62114G2(base64Variant);
                            }
                            return byteArrayBuilderM62113F2.m62800n();
                        }
                        iM61848i3 = m62110C2(base64Variant, i9, 2);
                    }
                    if (iM61848i3 == -2) {
                        if (this.f69559t >= this.f69560u) {
                            m62568B3();
                        }
                        byte[] bArr4 = this.f69815c0;
                        int i10 = this.f69559t;
                        this.f69559t = i10 + 1;
                        int i11 = bArr4[i10] & 255;
                        if (!base64Variant.m61864z(i11) && m62110C2(base64Variant, i11, 3) != -2) {
                            throw m62135d3(base64Variant, i11, 3, "expected padding character '" + base64Variant.m61858t() + "'");
                        }
                        byteArrayBuilderM62113F2.m62790b(i7 >> 4);
                    }
                }
                int i12 = (i7 << 6) | iM61848i3;
                if (this.f69559t >= this.f69560u) {
                    m62568B3();
                }
                byte[] bArr5 = this.f69815c0;
                int i13 = this.f69559t;
                this.f69559t = i13 + 1;
                int i14 = bArr5[i13] & 255;
                int iM61848i4 = base64Variant.m61848i(i14);
                if (iM61848i4 < 0) {
                    if (iM61848i4 != -2) {
                        if (i14 == 34) {
                            byteArrayBuilderM62113F2.m62792d(i12 >> 2);
                            if (base64Variant.m61862x()) {
                                this.f69559t--;
                                m62114G2(base64Variant);
                            }
                            return byteArrayBuilderM62113F2.m62800n();
                        }
                        iM61848i4 = m62110C2(base64Variant, i14, 3);
                    }
                    if (iM61848i4 == -2) {
                        byteArrayBuilderM62113F2.m62792d(i12 >> 2);
                    }
                }
                byteArrayBuilderM62113F2.m62791c((i12 << 6) | iM61848i4);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0036  */
    /* JADX WARN: Code duplicated, block: B:20:0x0042  */
    /* JADX WARN: Code duplicated, block: B:22:0x004a  */
    /* JADX WARN: Code duplicated, block: B:25:0x0056  */
    /* JADX WARN: Code duplicated, block: B:27:0x005e  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: n3 */
    protected int m62589n3(int i3) {
        char c3;
        int iM62565w4;
        int i4;
        int iM62565w5;
        int i5;
        int iM62565w6;
        int i6 = i3 & 255;
        if (i6 <= 127) {
            return i6;
        }
        if ((i3 & 224) != 192) {
            if ((i3 & PsExtractor.VIDEO_STREAM_MASK) == 224) {
                i6 = i3 & 15;
                c3 = 2;
            } else if ((i3 & 248) == 240) {
                i6 = i3 & 7;
                c3 = 3;
            } else {
                m62581T3(i3 & 255);
            }
            iM62565w4 = m62565w4();
            if ((iM62565w4 & PsExtractor.AUDIO_STREAM) != 128) {
                m62582U3(iM62565w4 & 255);
            }
            i4 = (i6 << 6) | (iM62565w4 & 63);
            if (c3 > 1) {
                return i4;
            }
            iM62565w5 = m62565w4();
            if ((iM62565w5 & PsExtractor.AUDIO_STREAM) != 128) {
                m62582U3(iM62565w5 & 255);
            }
            i5 = (i4 << 6) | (iM62565w5 & 63);
            if (c3 > 2) {
                return i5;
            }
            iM62565w6 = m62565w4();
            if ((iM62565w6 & PsExtractor.AUDIO_STREAM) != 128) {
                m62582U3(iM62565w6 & 255);
            }
            return (i5 << 6) | (iM62565w6 & 63);
        }
        i6 = i3 & 31;
        c3 = 1;
        iM62565w4 = m62565w4();
        if ((iM62565w4 & PsExtractor.AUDIO_STREAM) != 128) {
            m62582U3(iM62565w4 & 255);
        }
        i4 = (i6 << 6) | (iM62565w4 & 63);
        if (c3 > 1) {
            return i4;
        }
        iM62565w5 = m62565w4();
        if ((iM62565w5 & PsExtractor.AUDIO_STREAM) != 128) {
            m62582U3(iM62565w5 & 255);
        }
        i5 = (i4 << 6) | (iM62565w5 & 63);
        if (c3 > 2) {
            return i5;
        }
        iM62565w6 = m62565w4();
        if ((iM62565w6 & PsExtractor.AUDIO_STREAM) != 128) {
            m62582U3(iM62565w6 & 255);
        }
        return (i5 << 6) | (iM62565w6 & 63);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: p */
    public ObjectCodec mo62029p() {
        return this.f69806T;
    }

    @Override // com.fasterxml.jackson.core.base.ParserBase, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: q */
    public JsonLocation mo62030q() {
        return new JsonLocation(m62108A2(), this.f69561v + ((long) this.f69559t), -1L, this.f69562w, (this.f69559t - this.f69563x) + 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0011, code lost:
    
        if (r0 != 8) goto L16;
     */
    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: r0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int mo62032r0() {
        JsonToken jsonToken = this.f69576f;
        if (jsonToken != null) {
            int iM62068c = jsonToken.m62068c();
            if (iM62068c != 6) {
                if (iM62068c != 7) {
                }
            } else if (this.f69809W) {
                this.f69809W = false;
                m62591t3();
            }
            return this.f69542D.m62845v();
        }
        return 0;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: r1 */
    public int mo62033r1(Base64Variant base64Variant, OutputStream outputStream) throws IOException {
        if (!this.f69809W || this.f69576f != JsonToken.VALUE_STRING) {
            byte[] bArrMo62025m = mo62025m(base64Variant);
            outputStream.write(bArrMo62025m);
            return bArrMo62025m.length;
        }
        byte[] bArrM62257d = this.f69557r.m62257d();
        try {
            return m62579R3(base64Variant, outputStream, bArrM62257d);
        } finally {
            this.f69557r.m62268o(bArrM62257d);
        }
    }

    @Override // com.fasterxml.jackson.core.base.ParserBase, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: s0 */
    public JsonLocation mo62035s0() {
        if (this.f69576f != JsonToken.FIELD_NAME) {
            return new JsonLocation(m62108A2(), this.f69564y - 1, -1L, this.f69565z, this.f69539A);
        }
        return new JsonLocation(m62108A2(), this.f69561v + ((long) (this.f69811Y - 1)), -1L, this.f69812Z, this.f69813a0);
    }

    /* JADX INFO: renamed from: s3 */
    protected String m62590s3() {
        int i3 = this.f69559t;
        if (i3 >= this.f69560u) {
            m62568B3();
            i3 = this.f69559t;
        }
        char[] cArrM62838m = this.f69542D.m62838m();
        int[] iArr = f69804m0;
        int iMin = Math.min(this.f69560u, cArrM62838m.length + i3);
        byte[] bArr = this.f69815c0;
        int i4 = 0;
        while (i3 < iMin) {
            int i5 = bArr[i3] & 255;
            if (iArr[i5] != 0) {
                if (i5 != 34) {
                    break;
                }
                this.f69559t = i3 + 1;
                return this.f69542D.m62826D(i4);
            }
            i3++;
            cArrM62838m[i4] = (char) i5;
            i4++;
        }
        this.f69559t = i3;
        m62562u3(cArrM62838m, i4);
        return this.f69542D.m62837l();
    }

    /* JADX INFO: renamed from: t3 */
    protected void m62591t3() {
        int i3 = this.f69559t;
        if (i3 >= this.f69560u) {
            m62568B3();
            i3 = this.f69559t;
        }
        char[] cArrM62838m = this.f69542D.m62838m();
        int[] iArr = f69804m0;
        int iMin = Math.min(this.f69560u, cArrM62838m.length + i3);
        byte[] bArr = this.f69815c0;
        int i4 = 0;
        while (i3 < iMin) {
            int i5 = bArr[i3] & 255;
            if (iArr[i5] != 0) {
                if (i5 != 34) {
                    break;
                }
                this.f69559t = i3 + 1;
                this.f69542D.m62827E(i4);
                return;
            }
            i3++;
            cArrM62838m[i4] = (char) i5;
            i4++;
        }
        this.f69559t = i3;
        m62562u3(cArrM62838m, i4);
    }

    /* JADX INFO: renamed from: v3 */
    protected final String m62592v3(JsonToken jsonToken) {
        if (jsonToken == null) {
            return null;
        }
        int iM62068c = jsonToken.m62068c();
        if (iM62068c != 5) {
            return (iM62068c == 6 || iM62068c == 7 || iM62068c == 8) ? this.f69542D.m62837l() : jsonToken.m62067b();
        }
        return this.f69540B.mo62057b();
    }

    /* JADX INFO: renamed from: w3 */
    protected JsonToken m62593w3() {
        char[] cArrM62838m = this.f69542D.m62838m();
        int[] iArr = f69804m0;
        byte[] bArr = this.f69815c0;
        int i3 = 0;
        while (true) {
            if (this.f69559t >= this.f69560u) {
                m62568B3();
            }
            if (i3 >= cArrM62838m.length) {
                cArrM62838m = this.f69542D.m62840p();
                i3 = 0;
            }
            int i4 = this.f69560u;
            int length = this.f69559t + (cArrM62838m.length - i3);
            if (length < i4) {
                i4 = length;
            }
            while (true) {
                int i5 = this.f69559t;
                if (i5 >= i4) {
                    break;
                }
                int i6 = i5 + 1;
                this.f69559t = i6;
                int iMo62111D2 = bArr[i5] & 255;
                if (iMo62111D2 != 39) {
                    int i7 = iArr[iMo62111D2];
                    if (i7 != 0 && iMo62111D2 != 34) {
                        if (i7 == 1) {
                            iMo62111D2 = mo62111D2();
                        } else if (i7 == 2) {
                            iMo62111D2 = m62552o3(iMo62111D2);
                        } else if (i7 == 3) {
                            iMo62111D2 = this.f69560u - i6 >= 2 ? m62556q3(iMo62111D2) : m62554p3(iMo62111D2);
                        } else if (i7 != 4) {
                            if (iMo62111D2 < 32) {
                                m62122P2(iMo62111D2, "string value");
                            }
                            m62580S3(iMo62111D2);
                        } else {
                            int iM62558r3 = m62558r3(iMo62111D2);
                            int i8 = i3 + 1;
                            cArrM62838m[i3] = (char) ((iM62558r3 >> 10) | 55296);
                            if (i8 >= cArrM62838m.length) {
                                cArrM62838m = this.f69542D.m62840p();
                                i3 = 0;
                            } else {
                                i3 = i8;
                            }
                            iMo62111D2 = 56320 | (iM62558r3 & 1023);
                        }
                        if (i3 >= cArrM62838m.length) {
                            cArrM62838m = this.f69542D.m62840p();
                            i3 = 0;
                        }
                        cArrM62838m[i3] = (char) iMo62111D2;
                        i3++;
                        break;
                    }
                    cArrM62838m[i3] = (char) iMo62111D2;
                    i3++;
                } else {
                    this.f69542D.m62827E(i3);
                    return JsonToken.VALUE_STRING;
                }
            }
        }
    }

    /* JADX INFO: renamed from: x3 */
    protected JsonToken m62594x3(int i3, boolean z2) throws JsonParseException {
        String str;
        while (i3 == 73) {
            if (this.f69559t >= this.f69560u && !m62566A3()) {
                m62154k2(JsonToken.VALUE_NUMBER_FLOAT);
            }
            byte[] bArr = this.f69815c0;
            int i4 = this.f69559t;
            this.f69559t = i4 + 1;
            i3 = bArr[i4];
            if (i3 != 78) {
                if (i3 != 110) {
                    break;
                }
                str = z2 ? "-Infinity" : "+Infinity";
            } else {
                str = z2 ? "-INF" : "+INF";
            }
            m62571E3(str, 3);
            if ((this.f69429b & f69798g0) != 0) {
                return m62137f3(str, z2 ? Double.NEGATIVE_INFINITY : Double.POSITIVE_INFINITY);
            }
            m62149b2("Non-standard token '%s': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow", str);
        }
        m62167x2(i3, "expected digit (0-9) to follow minus sign, for valid numeric value");
        return null;
    }

    /* JADX INFO: renamed from: x4 */
    protected final String m62595x4(int[] iArr, int i3, int i4, int i5, int i6) {
        int[] iArr2 = f69805n0;
        while (true) {
            if (iArr2[i5] != 0) {
                if (i5 == 34) {
                    break;
                }
                if (i5 != 92) {
                    m62122P2(i5, "name");
                } else {
                    i5 = mo62111D2();
                }
                if (i5 > 127) {
                    int i7 = 0;
                    if (i6 >= 4) {
                        if (i3 >= iArr.length) {
                            iArr = ParserBase.m62107b3(iArr, iArr.length);
                            this.f69808V = iArr;
                        }
                        iArr[i3] = i4;
                        i3++;
                        i4 = 0;
                        i6 = 0;
                    }
                    if (i5 < 2048) {
                        i4 = (i4 << 8) | (i5 >> 6) | PsExtractor.AUDIO_STREAM;
                        i6++;
                    } else {
                        int i8 = (i4 << 8) | (i5 >> 12) | 224;
                        int i9 = i6 + 1;
                        if (i9 >= 4) {
                            if (i3 >= iArr.length) {
                                iArr = ParserBase.m62107b3(iArr, iArr.length);
                                this.f69808V = iArr;
                            }
                            iArr[i3] = i8;
                            i3++;
                            i9 = 0;
                        } else {
                            i7 = i8;
                        }
                        i4 = (i7 << 8) | ((i5 >> 6) & 63) | 128;
                        i6 = i9 + 1;
                    }
                    i5 = (i5 & 63) | 128;
                }
            }
            if (i6 < 4) {
                i6++;
                i4 = (i4 << 8) | i5;
            } else {
                if (i3 >= iArr.length) {
                    iArr = ParserBase.m62107b3(iArr, iArr.length);
                    this.f69808V = iArr;
                }
                iArr[i3] = i4;
                i4 = i5;
                i3++;
                i6 = 1;
            }
            if (this.f69559t >= this.f69560u && !m62566A3()) {
                m62153j2(" in field name", JsonToken.FIELD_NAME);
            }
            byte[] bArr = this.f69815c0;
            int i10 = this.f69559t;
            this.f69559t = i10 + 1;
            i5 = bArr[i10] & 255;
        }
        if (i6 > 0) {
            if (i3 >= iArr.length) {
                iArr = ParserBase.m62107b3(iArr, iArr.length);
                this.f69808V = iArr;
            }
            iArr[i3] = m62531J3(i4, i6);
            i3++;
        }
        String strM62749z = this.f69807U.m62749z(iArr, i3);
        return strM62749z == null ? m62559r4(iArr, i3, i6) : strM62749z;
    }

    @Override // com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: y0 */
    public int mo62045y0() throws InputCoercionException {
        JsonToken jsonToken = this.f69576f;
        if (jsonToken != JsonToken.VALUE_NUMBER_INT && jsonToken != JsonToken.VALUE_NUMBER_FLOAT) {
            return super.mo62047z0(0);
        }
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

    /* JADX INFO: renamed from: y3 */
    protected String m62596y3(int i3) {
        if (i3 == 39 && (this.f69429b & f69800i0) != 0) {
            return m62574K3();
        }
        if ((this.f69429b & f69801j0) == 0) {
            m62156m2((char) m62589n3(i3), "was expecting double-quote to start field name");
        }
        int[] iArrM62232k = CharTypes.m62232k();
        if (iArrM62232k[i3] != 0) {
            m62156m2(i3, "was expecting either valid name character (for unquoted name) or double-quote (for quoted) to start field name");
        }
        int[] iArrM62107b3 = this.f69808V;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            if (i4 < 4) {
                i4++;
                i6 = i3 | (i6 << 8);
            } else {
                if (i5 >= iArrM62107b3.length) {
                    iArrM62107b3 = ParserBase.m62107b3(iArrM62107b3, iArrM62107b3.length);
                    this.f69808V = iArrM62107b3;
                }
                iArrM62107b3[i5] = i6;
                i6 = i3;
                i5++;
                i4 = 1;
            }
            if (this.f69559t >= this.f69560u && !m62566A3()) {
                m62153j2(" in field name", JsonToken.FIELD_NAME);
            }
            byte[] bArr = this.f69815c0;
            int i7 = this.f69559t;
            i3 = bArr[i7] & 255;
            if (iArrM62232k[i3] != 0) {
                break;
            }
            this.f69559t = i7 + 1;
        }
        if (i4 > 0) {
            if (i5 >= iArrM62107b3.length) {
                iArrM62107b3 = ParserBase.m62107b3(iArrM62107b3, iArrM62107b3.length);
                this.f69808V = iArrM62107b3;
            }
            iArrM62107b3[i5] = i6;
            i5++;
        }
        String strM62749z = this.f69807U.m62749z(iArrM62107b3, i5);
        return strM62749z == null ? m62559r4(iArrM62107b3, i5, i4) : strM62749z;
    }

    /* JADX INFO: renamed from: y4 */
    protected final String m62597y4(int i3, int i4, int i5) {
        int[] iArr = this.f69808V;
        iArr[0] = this.f69810X;
        iArr[1] = i4;
        iArr[2] = i5;
        byte[] bArr = this.f69815c0;
        int[] iArr2 = f69805n0;
        int i6 = i3;
        int i7 = 3;
        while (true) {
            int i8 = this.f69559t;
            if (i8 + 4 > this.f69560u) {
                return m62595x4(this.f69808V, i7, 0, i6, 0);
            }
            int i9 = i8 + 1;
            this.f69559t = i9;
            int i10 = bArr[i8] & 255;
            if (iArr2[i10] != 0) {
                return i10 == 34 ? m62564v4(this.f69808V, i7, i6, 1) : m62595x4(this.f69808V, i7, i6, i10, 1);
            }
            int i11 = (i6 << 8) | i10;
            int i12 = i8 + 2;
            this.f69559t = i12;
            int i13 = bArr[i9] & 255;
            if (iArr2[i13] != 0) {
                return i13 == 34 ? m62564v4(this.f69808V, i7, i11, 2) : m62595x4(this.f69808V, i7, i11, i13, 2);
            }
            int i14 = (i11 << 8) | i13;
            int i15 = i8 + 3;
            this.f69559t = i15;
            int i16 = bArr[i12] & 255;
            if (iArr2[i16] != 0) {
                return i16 == 34 ? m62564v4(this.f69808V, i7, i14, 3) : m62595x4(this.f69808V, i7, i14, i16, 3);
            }
            int i17 = (i14 << 8) | i16;
            this.f69559t = i8 + 4;
            int i18 = bArr[i15] & 255;
            if (iArr2[i18] != 0) {
                return i18 == 34 ? m62564v4(this.f69808V, i7, i17, 4) : m62595x4(this.f69808V, i7, i17, i18, 4);
            }
            int[] iArr3 = this.f69808V;
            if (i7 >= iArr3.length) {
                this.f69808V = ParserBase.m62107b3(iArr3, i7);
            }
            this.f69808V[i7] = i17;
            i6 = i18;
            i7++;
        }
    }

    @Override // com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: z0 */
    public int mo62047z0(int i3) throws InputCoercionException {
        JsonToken jsonToken = this.f69576f;
        if (jsonToken != JsonToken.VALUE_NUMBER_INT && jsonToken != JsonToken.VALUE_NUMBER_FLOAT) {
            return super.mo62047z0(i3);
        }
        int i4 = this.f69547I;
        if ((i4 & 1) == 0) {
            if (i4 == 0) {
                return m62116I2();
            }
            if ((i4 & 1) == 0) {
                m62128V2();
            }
        }
        return this.f69548J;
    }

    @Override // com.fasterxml.jackson.core.base.ParserBase
    /* JADX INFO: renamed from: z2 */
    protected void mo62141z2() throws IOException {
        if (this.f69814b0 != null) {
            if (this.f69557r.m62267n() || m61996U0(JsonParser.Feature.AUTO_CLOSE_SOURCE)) {
                this.f69814b0.close();
            }
            this.f69814b0 = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00a1  */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x001b, code lost:
    
        if (r4 != 44) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0048, code lost:
    
        if (r3.f69540B.m62061f() == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0051, code lost:
    
        if (r3.f69540B.m62063h() != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0058, code lost:
    
        if ((r3.f69429b & com.fasterxml.jackson.core.json.UTF8StreamJsonParser.f69799h0) == 0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005a, code lost:
    
        r3.f69559t--;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0061, code lost:
    
        return com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
     */
    /* JADX INFO: renamed from: z3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected JsonToken m62598z3(int i3) {
        if (i3 == 39) {
            if ((this.f69429b & f69800i0) != 0) {
                return m62593w3();
            }
        } else if (i3 == 73) {
            m62571E3("Infinity", 1);
            if ((this.f69429b & f69798g0) != 0) {
                return m62137f3("Infinity", Double.POSITIVE_INFINITY);
            }
            m62148a2("Non-standard token 'Infinity': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow");
        } else if (i3 == 78) {
            m62571E3("NaN", 1);
            if ((this.f69429b & f69798g0) != 0) {
                return m62137f3("NaN", Double.NaN);
            }
            m62148a2("Non-standard token 'NaN': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow");
        } else if (i3 != 93) {
            if (i3 == 125) {
                m62156m2(i3, "expected a value");
                if ((this.f69429b & f69800i0) != 0) {
                    return m62593w3();
                }
            } else if (i3 == 43) {
                if (this.f69559t >= this.f69560u && !m62566A3()) {
                    m62154k2(JsonToken.VALUE_NUMBER_INT);
                }
                byte[] bArr = this.f69815c0;
                int i4 = this.f69559t;
                this.f69559t = i4 + 1;
                return m62594x3(bArr[i4] & 255, false);
            }
        }
        if (Character.isJavaIdentifierStart(i3)) {
            m62585X3("" + ((char) i3), m62123Q2());
        }
        m62156m2(i3, "expected a valid value " + m62124R2());
        return null;
    }

    /* JADX INFO: renamed from: z4 */
    protected final String m62599z4(int i3) {
        byte[] bArr = this.f69815c0;
        int[] iArr = f69805n0;
        int i4 = this.f69559t;
        int i5 = i4 + 1;
        this.f69559t = i5;
        int i6 = bArr[i4] & 255;
        if (iArr[i6] != 0) {
            return i6 == 34 ? m62561t4(this.f69810X, i3, 1) : m62526C4(this.f69810X, i3, i6, 1);
        }
        int i7 = (i3 << 8) | i6;
        int i8 = i4 + 2;
        this.f69559t = i8;
        int i9 = bArr[i5] & 255;
        if (iArr[i9] != 0) {
            return i9 == 34 ? m62561t4(this.f69810X, i7, 2) : m62526C4(this.f69810X, i7, i9, 2);
        }
        int i10 = (i7 << 8) | i9;
        int i11 = i4 + 3;
        this.f69559t = i11;
        int i12 = bArr[i8] & 255;
        if (iArr[i12] != 0) {
            return i12 == 34 ? m62561t4(this.f69810X, i10, 3) : m62526C4(this.f69810X, i10, i12, 3);
        }
        int i13 = (i10 << 8) | i12;
        this.f69559t = i4 + 4;
        int i14 = bArr[i11] & 255;
        if (iArr[i14] != 0) {
            return i14 == 34 ? m62561t4(this.f69810X, i13, 4) : m62526C4(this.f69810X, i13, i14, 4);
        }
        return m62567A4(i14, i13);
    }
}
