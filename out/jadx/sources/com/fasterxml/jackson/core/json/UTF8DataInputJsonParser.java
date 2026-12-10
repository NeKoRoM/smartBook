package com.fasterxml.jackson.core.json;

import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.ObjectCodec;
import com.fasterxml.jackson.core.base.ParserBase;
import com.fasterxml.jackson.core.exc.InputCoercionException;
import com.fasterxml.jackson.core.p195io.CharTypes;
import com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer;
import com.fasterxml.jackson.core.util.ByteArrayBuilder;
import com.fasterxml.jackson.core.util.JacksonFeatureSet;
import com.json.mediationsdk.metadata.C13781a;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.io.DataInput;
import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: loaded from: classes5.dex */
public class UTF8DataInputJsonParser extends ParserBase {

    /* JADX INFO: renamed from: a0 */
    private static final int f69766a0 = JsonParser.Feature.ALLOW_TRAILING_COMMA.m62051d();

    /* JADX INFO: renamed from: b0 */
    private static final int f69767b0 = JsonParser.Feature.ALLOW_NUMERIC_LEADING_ZEROS.m62051d();

    /* JADX INFO: renamed from: c0 */
    private static final int f69768c0 = JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS.m62051d();

    /* JADX INFO: renamed from: d0 */
    private static final int f69769d0 = JsonParser.Feature.ALLOW_MISSING_VALUES.m62051d();

    /* JADX INFO: renamed from: e0 */
    private static final int f69770e0 = JsonParser.Feature.ALLOW_SINGLE_QUOTES.m62051d();

    /* JADX INFO: renamed from: f0 */
    private static final int f69771f0 = JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES.m62051d();

    /* JADX INFO: renamed from: g0 */
    private static final int f69772g0 = JsonParser.Feature.ALLOW_COMMENTS.m62051d();

    /* JADX INFO: renamed from: h0 */
    private static final int f69773h0 = JsonParser.Feature.ALLOW_YAML_COMMENTS.m62051d();

    /* JADX INFO: renamed from: i0 */
    private static final int[] f69774i0 = CharTypes.m62231j();

    /* JADX INFO: renamed from: j0 */
    protected static final int[] f69775j0 = CharTypes.m62229h();

    /* JADX INFO: renamed from: T */
    protected ObjectCodec f69776T;

    /* JADX INFO: renamed from: U */
    protected final ByteQuadsCanonicalizer f69777U;

    /* JADX INFO: renamed from: V */
    protected int[] f69778V;

    /* JADX INFO: renamed from: W */
    protected boolean f69779W;

    /* JADX INFO: renamed from: X */
    private int f69780X;

    /* JADX INFO: renamed from: Y */
    protected DataInput f69781Y;

    /* JADX INFO: renamed from: Z */
    protected int f69782Z;

    /* JADX INFO: renamed from: A3 */
    private final JsonToken m62431A3() {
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

    /* JADX INFO: renamed from: B3 */
    private final JsonToken m62432B3(int i3) throws IOException {
        if (i3 == 34) {
            this.f69779W = true;
            JsonToken jsonToken = JsonToken.VALUE_STRING;
            this.f69576f = jsonToken;
            return jsonToken;
        }
        if (i3 == 45) {
            JsonToken jsonTokenM62472J3 = m62472J3();
            this.f69576f = jsonTokenM62472J3;
            return jsonTokenM62472J3;
        }
        if (i3 == 46) {
            JsonToken jsonTokenM62470E3 = m62470E3();
            this.f69576f = jsonTokenM62470E3;
            return jsonTokenM62470E3;
        }
        if (i3 == 91) {
            this.f69540B = this.f69540B.m62357m(this.f69565z, this.f69539A);
            JsonToken jsonToken2 = JsonToken.START_ARRAY;
            this.f69576f = jsonToken2;
            return jsonToken2;
        }
        if (i3 == 102) {
            m62489z3("false", 1);
            JsonToken jsonToken3 = JsonToken.VALUE_FALSE;
            this.f69576f = jsonToken3;
            return jsonToken3;
        }
        if (i3 == 110) {
            m62489z3("null", 1);
            JsonToken jsonToken4 = JsonToken.VALUE_NULL;
            this.f69576f = jsonToken4;
            return jsonToken4;
        }
        if (i3 == 116) {
            m62489z3(C13781a.f101796g, 1);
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
                JsonToken jsonTokenM62473K3 = m62473K3(i3);
                this.f69576f = jsonTokenM62473K3;
                return jsonTokenM62473K3;
            default:
                JsonToken jsonTokenM62488y3 = m62488y3(i3);
                this.f69576f = jsonTokenM62488y3;
                return jsonTokenM62488y3;
        }
    }

    /* JADX INFO: renamed from: D3 */
    private final JsonToken m62433D3(char[] cArr, int i3, int i4, boolean z2, int i5) throws IOException {
        int i6;
        int i7;
        int unsignedByte;
        int i8 = 0;
        if (i4 == 46) {
            cArr[i3] = (char) i4;
            i3++;
            int i9 = 0;
            while (true) {
                unsignedByte = this.f69781Y.readUnsignedByte();
                if (unsignedByte < 48 || unsignedByte > 57) {
                    break;
                }
                i9++;
                if (i3 >= cArr.length) {
                    cArr = this.f69542D.m62840p();
                    i3 = 0;
                }
                cArr[i3] = (char) unsignedByte;
                i3++;
            }
            if (i9 == 0) {
                m62167x2(unsignedByte, "Decimal point not followed by a digit");
            }
            i6 = i9;
            i4 = unsignedByte;
        } else {
            i6 = 0;
        }
        if (i4 == 101 || i4 == 69) {
            if (i3 >= cArr.length) {
                cArr = this.f69542D.m62840p();
                i3 = 0;
            }
            int i10 = i3 + 1;
            cArr[i3] = (char) i4;
            int unsignedByte2 = this.f69781Y.readUnsignedByte();
            if (unsignedByte2 == 45 || unsignedByte2 == 43) {
                if (i10 >= cArr.length) {
                    cArr = this.f69542D.m62840p();
                    i10 = 0;
                }
                int i11 = i10 + 1;
                cArr[i10] = (char) unsignedByte2;
                i7 = 0;
                i4 = this.f69781Y.readUnsignedByte();
                i3 = i11;
            } else {
                i4 = unsignedByte2;
                i3 = i10;
                i7 = 0;
            }
            while (i4 <= 57 && i4 >= 48) {
                i7++;
                if (i3 >= cArr.length) {
                    cArr = this.f69542D.m62840p();
                    i3 = 0;
                }
                cArr[i3] = (char) i4;
                i4 = this.f69781Y.readUnsignedByte();
                i3++;
            }
            if (i7 == 0) {
                m62167x2(i4, "Exponent indicator not followed by a digit");
            }
            i8 = i7;
        }
        this.f69782Z = i4;
        if (this.f69540B.m62063h()) {
            m62450e4();
        }
        this.f69542D.m62827E(i3);
        return m62138g3(z2, i5, i6, i8);
    }

    /* JADX INFO: renamed from: F3 */
    private final String m62434F3(int i3, int i4, int i5) throws IOException {
        int[] iArr = this.f69778V;
        iArr[0] = this.f69780X;
        iArr[1] = i4;
        iArr[2] = i5;
        int[] iArr2 = f69775j0;
        int i6 = i3;
        int i7 = 3;
        while (true) {
            int unsignedByte = this.f69781Y.readUnsignedByte();
            if (iArr2[unsignedByte] != 0) {
                return unsignedByte == 34 ? m62457j4(this.f69778V, i7, i6, 1) : m62482l4(this.f69778V, i7, i6, unsignedByte, 1);
            }
            int i8 = (i6 << 8) | unsignedByte;
            int unsignedByte2 = this.f69781Y.readUnsignedByte();
            if (iArr2[unsignedByte2] != 0) {
                return unsignedByte2 == 34 ? m62457j4(this.f69778V, i7, i8, 2) : m62482l4(this.f69778V, i7, i8, unsignedByte2, 2);
            }
            int i9 = (i8 << 8) | unsignedByte2;
            int unsignedByte3 = this.f69781Y.readUnsignedByte();
            if (iArr2[unsignedByte3] != 0) {
                return unsignedByte3 == 34 ? m62457j4(this.f69778V, i7, i9, 3) : m62482l4(this.f69778V, i7, i9, unsignedByte3, 3);
            }
            int i10 = (i9 << 8) | unsignedByte3;
            int unsignedByte4 = this.f69781Y.readUnsignedByte();
            if (iArr2[unsignedByte4] != 0) {
                return unsignedByte4 == 34 ? m62457j4(this.f69778V, i7, i10, 4) : m62482l4(this.f69778V, i7, i10, unsignedByte4, 4);
            }
            int[] iArr3 = this.f69778V;
            if (i7 >= iArr3.length) {
                this.f69778V = m62467t3(iArr3, i7);
            }
            this.f69778V[i7] = i10;
            i7++;
            i6 = unsignedByte4;
        }
    }

    /* JADX INFO: renamed from: G3 */
    private final String m62435G3(int i3) throws IOException {
        int[] iArr = f69775j0;
        int unsignedByte = this.f69781Y.readUnsignedByte();
        if (iArr[unsignedByte] != 0) {
            return unsignedByte == 34 ? m62453h4(this.f69780X, i3, 1) : m62462n4(this.f69780X, i3, unsignedByte, 1);
        }
        int i4 = (i3 << 8) | unsignedByte;
        int unsignedByte2 = this.f69781Y.readUnsignedByte();
        if (iArr[unsignedByte2] != 0) {
            return unsignedByte2 == 34 ? m62453h4(this.f69780X, i4, 2) : m62462n4(this.f69780X, i4, unsignedByte2, 2);
        }
        int i5 = (i4 << 8) | unsignedByte2;
        int unsignedByte3 = this.f69781Y.readUnsignedByte();
        if (iArr[unsignedByte3] != 0) {
            return unsignedByte3 == 34 ? m62453h4(this.f69780X, i5, 3) : m62462n4(this.f69780X, i5, unsignedByte3, 3);
        }
        int i6 = (i5 << 8) | unsignedByte3;
        int unsignedByte4 = this.f69781Y.readUnsignedByte();
        if (iArr[unsignedByte4] != 0) {
            return unsignedByte4 == 34 ? m62453h4(this.f69780X, i6, 4) : m62462n4(this.f69780X, i6, unsignedByte4, 4);
        }
        return m62436H3(unsignedByte4, i6);
    }

    /* JADX INFO: renamed from: H3 */
    private final String m62436H3(int i3, int i4) throws IOException {
        int[] iArr = f69775j0;
        int unsignedByte = this.f69781Y.readUnsignedByte();
        if (iArr[unsignedByte] != 0) {
            return unsignedByte == 34 ? m62455i4(this.f69780X, i4, i3, 1) : m62464o4(this.f69780X, i4, i3, unsignedByte, 1);
        }
        int i5 = (i3 << 8) | unsignedByte;
        int unsignedByte2 = this.f69781Y.readUnsignedByte();
        if (iArr[unsignedByte2] != 0) {
            return unsignedByte2 == 34 ? m62455i4(this.f69780X, i4, i5, 2) : m62464o4(this.f69780X, i4, i5, unsignedByte2, 2);
        }
        int i6 = (i5 << 8) | unsignedByte2;
        int unsignedByte3 = this.f69781Y.readUnsignedByte();
        if (iArr[unsignedByte3] != 0) {
            return unsignedByte3 == 34 ? m62455i4(this.f69780X, i4, i6, 3) : m62464o4(this.f69780X, i4, i6, unsignedByte3, 3);
        }
        int i7 = (i6 << 8) | unsignedByte3;
        int unsignedByte4 = this.f69781Y.readUnsignedByte();
        if (iArr[unsignedByte4] != 0) {
            return unsignedByte4 == 34 ? m62455i4(this.f69780X, i4, i7, 4) : m62464o4(this.f69780X, i4, i7, unsignedByte4, 4);
        }
        return m62434F3(unsignedByte4, i4, i7);
    }

    /* JADX INFO: renamed from: O3 */
    private void m62437O3(int i3) {
        m62148a2("Invalid UTF-8 middle byte 0x" + Integer.toHexString(i3));
    }

    /* JADX INFO: renamed from: R3 */
    private final void m62438R3() throws IOException {
        int[] iArrM62228g = CharTypes.m62228g();
        int unsignedByte = this.f69781Y.readUnsignedByte();
        while (true) {
            int i3 = iArrM62228g[unsignedByte];
            if (i3 != 0) {
                if (i3 == 2) {
                    m62443X3();
                } else if (i3 == 3) {
                    m62444Y3();
                } else if (i3 == 4) {
                    m62445Z3();
                } else if (i3 == 10 || i3 == 13) {
                    this.f69562w++;
                } else if (i3 != 42) {
                    m62475M3(unsignedByte);
                } else {
                    unsignedByte = this.f69781Y.readUnsignedByte();
                    if (unsignedByte == 47) {
                        return;
                    }
                }
            }
            unsignedByte = this.f69781Y.readUnsignedByte();
        }
    }

    /* JADX INFO: renamed from: S3 */
    private final int m62439S3() throws IOException {
        int unsignedByte = this.f69782Z;
        if (unsignedByte < 0) {
            unsignedByte = this.f69781Y.readUnsignedByte();
        } else {
            this.f69782Z = -1;
        }
        if (unsignedByte == 58) {
            int unsignedByte2 = this.f69781Y.readUnsignedByte();
            if (unsignedByte2 > 32) {
                return (unsignedByte2 == 47 || unsignedByte2 == 35) ? m62440T3(unsignedByte2, true) : unsignedByte2;
            }
            if ((unsignedByte2 == 32 || unsignedByte2 == 9) && (unsignedByte2 = this.f69781Y.readUnsignedByte()) > 32) {
                return (unsignedByte2 == 47 || unsignedByte2 == 35) ? m62440T3(unsignedByte2, true) : unsignedByte2;
            }
            return m62440T3(unsignedByte2, true);
        }
        if (unsignedByte == 32 || unsignedByte == 9) {
            unsignedByte = this.f69781Y.readUnsignedByte();
        }
        if (unsignedByte != 58) {
            return m62440T3(unsignedByte, false);
        }
        int unsignedByte3 = this.f69781Y.readUnsignedByte();
        if (unsignedByte3 > 32) {
            return (unsignedByte3 == 47 || unsignedByte3 == 35) ? m62440T3(unsignedByte3, true) : unsignedByte3;
        }
        if ((unsignedByte3 == 32 || unsignedByte3 == 9) && (unsignedByte3 = this.f69781Y.readUnsignedByte()) > 32) {
            return (unsignedByte3 == 47 || unsignedByte3 == 35) ? m62440T3(unsignedByte3, true) : unsignedByte3;
        }
        return m62440T3(unsignedByte3, true);
    }

    /* JADX INFO: renamed from: T3 */
    private final int m62440T3(int i3, boolean z2) throws IOException {
        while (true) {
            if (i3 > 32) {
                if (i3 == 47) {
                    m62441U3();
                } else if (i3 != 35 || !m62449d4()) {
                    if (z2) {
                        return i3;
                    }
                    if (i3 != 58) {
                        m62156m2(i3, "was expecting a colon to separate field name and value");
                    }
                    z2 = true;
                }
            } else if (i3 == 13 || i3 == 10) {
                this.f69562w++;
            }
            i3 = this.f69781Y.readUnsignedByte();
        }
    }

    /* JADX INFO: renamed from: U3 */
    private final void m62441U3() throws IOException {
        if ((this.f69429b & f69772g0) == 0) {
            m62156m2(47, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_COMMENTS' not enabled for parser)");
        }
        int unsignedByte = this.f69781Y.readUnsignedByte();
        if (unsignedByte == 47) {
            m62442V3();
        } else if (unsignedByte == 42) {
            m62438R3();
        } else {
            m62156m2(unsignedByte, "was expecting either '*' or '/' for a comment");
        }
    }

    /* JADX INFO: renamed from: V3 */
    private final void m62442V3() throws IOException {
        int[] iArrM62228g = CharTypes.m62228g();
        while (true) {
            int unsignedByte = this.f69781Y.readUnsignedByte();
            int i3 = iArrM62228g[unsignedByte];
            if (i3 != 0) {
                if (i3 == 2) {
                    m62443X3();
                } else if (i3 == 3) {
                    m62444Y3();
                } else if (i3 == 4) {
                    m62445Z3();
                } else if (i3 == 10 || i3 == 13) {
                    break;
                } else if (i3 != 42 && i3 < 0) {
                    m62475M3(unsignedByte);
                }
            }
        }
        this.f69562w++;
    }

    /* JADX INFO: renamed from: X3 */
    private final void m62443X3() throws IOException {
        int unsignedByte = this.f69781Y.readUnsignedByte();
        if ((unsignedByte & PsExtractor.AUDIO_STREAM) != 128) {
            m62437O3(unsignedByte & 255);
        }
    }

    /* JADX INFO: renamed from: Y3 */
    private final void m62444Y3() throws IOException {
        int unsignedByte = this.f69781Y.readUnsignedByte();
        if ((unsignedByte & PsExtractor.AUDIO_STREAM) != 128) {
            m62437O3(unsignedByte & 255);
        }
        int unsignedByte2 = this.f69781Y.readUnsignedByte();
        if ((unsignedByte2 & PsExtractor.AUDIO_STREAM) != 128) {
            m62437O3(unsignedByte2 & 255);
        }
    }

    /* JADX INFO: renamed from: Z3 */
    private final void m62445Z3() throws IOException {
        int unsignedByte = this.f69781Y.readUnsignedByte();
        if ((unsignedByte & PsExtractor.AUDIO_STREAM) != 128) {
            m62437O3(unsignedByte & 255);
        }
        int unsignedByte2 = this.f69781Y.readUnsignedByte();
        if ((unsignedByte2 & PsExtractor.AUDIO_STREAM) != 128) {
            m62437O3(unsignedByte2 & 255);
        }
        int unsignedByte3 = this.f69781Y.readUnsignedByte();
        if ((unsignedByte3 & PsExtractor.AUDIO_STREAM) != 128) {
            m62437O3(unsignedByte3 & 255);
        }
    }

    /* JADX INFO: renamed from: a4 */
    private final int m62446a4() throws IOException {
        int unsignedByte = this.f69782Z;
        if (unsignedByte < 0) {
            unsignedByte = this.f69781Y.readUnsignedByte();
        } else {
            this.f69782Z = -1;
        }
        while (unsignedByte <= 32) {
            if (unsignedByte == 13 || unsignedByte == 10) {
                this.f69562w++;
            }
            unsignedByte = this.f69781Y.readUnsignedByte();
        }
        return (unsignedByte == 47 || unsignedByte == 35) ? m62447b4(unsignedByte) : unsignedByte;
    }

    /* JADX INFO: renamed from: b4 */
    private final int m62447b4(int i3) throws IOException {
        while (true) {
            if (i3 > 32) {
                if (i3 == 47) {
                    m62441U3();
                } else if (i3 != 35 || !m62449d4()) {
                    break;
                }
            } else if (i3 == 13 || i3 == 10) {
                this.f69562w++;
            }
            i3 = this.f69781Y.readUnsignedByte();
        }
        return i3;
    }

    /* JADX INFO: renamed from: c4 */
    private final int m62448c4() throws IOException {
        int unsignedByte = this.f69782Z;
        if (unsignedByte < 0) {
            try {
                unsignedByte = this.f69781Y.readUnsignedByte();
            } catch (EOFException unused) {
                return m62112E2();
            }
        } else {
            this.f69782Z = -1;
        }
        while (unsignedByte <= 32) {
            if (unsignedByte == 13 || unsignedByte == 10) {
                this.f69562w++;
            }
            try {
                unsignedByte = this.f69781Y.readUnsignedByte();
            } catch (EOFException unused2) {
                return m62112E2();
            }
        }
        return (unsignedByte == 47 || unsignedByte == 35) ? m62447b4(unsignedByte) : unsignedByte;
    }

    /* JADX INFO: renamed from: d4 */
    private final boolean m62449d4() throws IOException {
        if ((this.f69429b & f69773h0) == 0) {
            return false;
        }
        m62442V3();
        return true;
    }

    /* JADX INFO: renamed from: e4 */
    private final void m62450e4() {
        int i3 = this.f69782Z;
        if (i3 > 32) {
            m62155l2(i3);
            return;
        }
        this.f69782Z = -1;
        if (i3 == 13 || i3 == 10) {
            this.f69562w++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0060  */
    /* JADX WARN: Code duplicated, block: B:26:0x0079  */
    /* JADX WARN: Code duplicated, block: B:29:0x0084  */
    /* JADX WARN: Code duplicated, block: B:31:0x0094  */
    /* JADX WARN: Code duplicated, block: B:34:0x009f  */
    /* JADX WARN: Code duplicated, block: B:36:0x00af  */
    /* JADX WARN: Code duplicated, block: B:40:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c3  */
    /* JADX INFO: renamed from: f4 */
    private final String m62451f4(int[] iArr, int i3, int i4) {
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
                        m62476N3(i17);
                        i6 = 1;
                    }
                    if (i18 + i7 > i12) {
                        m62153j2(" in field name", JsonToken.FIELD_NAME);
                    }
                    i8 = iArr[i18 >> 2] >> ((3 - (i18 & 3)) << 3);
                    i18 = i14 + 2;
                    if ((i8 & PsExtractor.AUDIO_STREAM) != 128) {
                        m62437O3(i8);
                    }
                    i9 = (i6 << 6) | (i8 & 63);
                    if (i7 > 1) {
                        i10 = iArr[i18 >> 2] >> ((3 - (i18 & 3)) << 3);
                        i18 = i14 + 3;
                        if ((i10 & PsExtractor.AUDIO_STREAM) != 128) {
                            m62437O3(i10);
                        }
                        i9 = (i9 << 6) | (i10 & 63);
                        if (i7 > 2) {
                            i11 = iArr[i18 >> 2] >> ((3 - (i18 & 3)) << 3);
                            i18 = i14 + 4;
                            if ((i11 & PsExtractor.AUDIO_STREAM) != 128) {
                                m62437O3(i11 & 255);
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
                    m62437O3(i8);
                }
                i9 = (i6 << 6) | (i8 & 63);
                if (i7 > 1) {
                    i10 = iArr[i18 >> 2] >> ((3 - (i18 & 3)) << 3);
                    i18 = i14 + 3;
                    if ((i10 & PsExtractor.AUDIO_STREAM) != 128) {
                        m62437O3(i10);
                    }
                    i9 = (i9 << 6) | (i10 & 63);
                    if (i7 > 2) {
                        i11 = iArr[i18 >> 2] >> ((3 - (i18 & 3)) << 3);
                        i18 = i14 + 4;
                        if ((i11 & PsExtractor.AUDIO_STREAM) != 128) {
                            m62437O3(i11 & 255);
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
        return this.f69777U.m62741p(str, iArr, i3);
    }

    /* JADX INFO: renamed from: g4 */
    private final String m62452g4(int i3, int i4) {
        int iM62458k4 = m62458k4(i3, i4);
        String strM62746w = this.f69777U.m62746w(iM62458k4);
        if (strM62746w != null) {
            return strM62746w;
        }
        int[] iArr = this.f69778V;
        iArr[0] = iM62458k4;
        return m62451f4(iArr, 1, i4);
    }

    /* JADX INFO: renamed from: h4 */
    private final String m62453h4(int i3, int i4, int i5) {
        int iM62458k4 = m62458k4(i4, i5);
        String strM62747x = this.f69777U.m62747x(i3, iM62458k4);
        if (strM62747x != null) {
            return strM62747x;
        }
        int[] iArr = this.f69778V;
        iArr[0] = i3;
        iArr[1] = iM62458k4;
        return m62451f4(iArr, 2, i5);
    }

    /* JADX INFO: renamed from: i3 */
    private final void m62454i3(String str, int i3, int i4) throws IOException {
        char cM62481l3 = (char) m62481l3(i4);
        if (Character.isJavaIdentifierPart(cM62481l3)) {
            m62477P3(cM62481l3, str.substring(0, i3));
        }
    }

    /* JADX INFO: renamed from: i4 */
    private final String m62455i4(int i3, int i4, int i5, int i6) {
        int iM62458k4 = m62458k4(i5, i6);
        String strM62748y = this.f69777U.m62748y(i3, i4, iM62458k4);
        if (strM62748y != null) {
            return strM62748y;
        }
        int[] iArr = this.f69778V;
        iArr[0] = i3;
        iArr[1] = i4;
        iArr[2] = m62458k4(iM62458k4, i6);
        return m62451f4(iArr, 3, i6);
    }

    /* JADX INFO: renamed from: j3 */
    private void m62456j3(int i3) {
        if (i3 == 93) {
            if (!this.f69540B.m62061f()) {
                m62119N2(i3, '}');
            }
            this.f69540B = this.f69540B.m62356l();
            this.f69576f = JsonToken.END_ARRAY;
        }
        if (i3 == 125) {
            if (!this.f69540B.m62062g()) {
                m62119N2(i3, ']');
            }
            this.f69540B = this.f69540B.m62356l();
            this.f69576f = JsonToken.END_OBJECT;
        }
    }

    /* JADX INFO: renamed from: j4 */
    private final String m62457j4(int[] iArr, int i3, int i4, int i5) {
        if (i3 >= iArr.length) {
            iArr = m62467t3(iArr, iArr.length);
            this.f69778V = iArr;
        }
        int i6 = i3 + 1;
        iArr[i3] = m62458k4(i4, i5);
        String strM62749z = this.f69777U.m62749z(iArr, i6);
        return strM62749z == null ? m62451f4(iArr, i6, i5) : strM62749z;
    }

    /* JADX INFO: renamed from: k4 */
    private static final int m62458k4(int i3, int i4) {
        return i4 == 4 ? i3 : i3 | ((-1) << (i4 << 3));
    }

    /* JADX INFO: renamed from: m3 */
    private final int m62459m3(int i3) throws IOException {
        int unsignedByte = this.f69781Y.readUnsignedByte();
        if ((unsignedByte & PsExtractor.AUDIO_STREAM) != 128) {
            m62437O3(unsignedByte & 255);
        }
        return ((i3 & 31) << 6) | (unsignedByte & 63);
    }

    /* JADX INFO: renamed from: m4 */
    private final String m62460m4(int i3, int i4, int i5) {
        return m62482l4(this.f69778V, 0, i3, i4, i5);
    }

    /* JADX INFO: renamed from: n3 */
    private final int m62461n3(int i3) throws IOException {
        int i4 = i3 & 15;
        int unsignedByte = this.f69781Y.readUnsignedByte();
        if ((unsignedByte & PsExtractor.AUDIO_STREAM) != 128) {
            m62437O3(unsignedByte & 255);
        }
        int i5 = (i4 << 6) | (unsignedByte & 63);
        int unsignedByte2 = this.f69781Y.readUnsignedByte();
        if ((unsignedByte2 & PsExtractor.AUDIO_STREAM) != 128) {
            m62437O3(unsignedByte2 & 255);
        }
        return (i5 << 6) | (unsignedByte2 & 63);
    }

    /* JADX INFO: renamed from: n4 */
    private final String m62462n4(int i3, int i4, int i5, int i6) {
        int[] iArr = this.f69778V;
        iArr[0] = i3;
        return m62482l4(iArr, 1, i4, i5, i6);
    }

    /* JADX INFO: renamed from: o3 */
    private final int m62463o3(int i3) throws IOException {
        int unsignedByte = this.f69781Y.readUnsignedByte();
        if ((unsignedByte & PsExtractor.AUDIO_STREAM) != 128) {
            m62437O3(unsignedByte & 255);
        }
        int i4 = ((i3 & 7) << 6) | (unsignedByte & 63);
        int unsignedByte2 = this.f69781Y.readUnsignedByte();
        if ((unsignedByte2 & PsExtractor.AUDIO_STREAM) != 128) {
            m62437O3(unsignedByte2 & 255);
        }
        int i5 = (i4 << 6) | (unsignedByte2 & 63);
        int unsignedByte3 = this.f69781Y.readUnsignedByte();
        if ((unsignedByte3 & PsExtractor.AUDIO_STREAM) != 128) {
            m62437O3(unsignedByte3 & 255);
        }
        return ((i5 << 6) | (unsignedByte3 & 63)) - 65536;
    }

    /* JADX INFO: renamed from: o4 */
    private final String m62464o4(int i3, int i4, int i5, int i6, int i7) {
        int[] iArr = this.f69778V;
        iArr[0] = i3;
        iArr[1] = i4;
        return m62482l4(iArr, 2, i5, i6, i7);
    }

    /* JADX INFO: renamed from: p3 */
    private String m62465p3() throws IOException {
        char[] cArrM62838m = this.f69542D.m62838m();
        int[] iArr = f69774i0;
        int length = cArrM62838m.length;
        int i3 = 0;
        while (true) {
            int unsignedByte = this.f69781Y.readUnsignedByte();
            if (iArr[unsignedByte] != 0) {
                if (unsignedByte == 34) {
                    return this.f69542D.m62826D(i3);
                }
                m62466r3(cArrM62838m, i3, unsignedByte);
                return this.f69542D.m62837l();
            }
            int i4 = i3 + 1;
            cArrM62838m[i3] = (char) unsignedByte;
            if (i4 >= length) {
                m62466r3(cArrM62838m, i4, this.f69781Y.readUnsignedByte());
                return this.f69542D.m62837l();
            }
            i3 = i4;
        }
    }

    /* JADX INFO: renamed from: r3 */
    private final void m62466r3(char[] cArr, int i3, int i4) throws IOException {
        int[] iArr = f69774i0;
        int length = cArr.length;
        while (true) {
            int i5 = iArr[i4];
            int i6 = 0;
            if (i5 == 0) {
                if (i3 >= length) {
                    cArr = this.f69542D.m62840p();
                    length = cArr.length;
                    i3 = 0;
                }
                cArr[i3] = (char) i4;
                i4 = this.f69781Y.readUnsignedByte();
                i3++;
            } else {
                if (i4 == 34) {
                    this.f69542D.m62827E(i3);
                    return;
                }
                if (i5 == 1) {
                    i4 = mo62111D2();
                } else if (i5 == 2) {
                    i4 = m62459m3(i4);
                } else if (i5 == 3) {
                    i4 = m62461n3(i4);
                } else if (i5 == 4) {
                    int iM62463o3 = m62463o3(i4);
                    if (i3 >= cArr.length) {
                        cArr = this.f69542D.m62840p();
                        length = cArr.length;
                        i3 = 0;
                    }
                    cArr[i3] = (char) ((iM62463o3 >> 10) | 55296);
                    i4 = 56320 | (iM62463o3 & 1023);
                    i3++;
                } else if (i4 < 32) {
                    m62122P2(i4, "string value");
                } else {
                    m62475M3(i4);
                }
                if (i3 >= cArr.length) {
                    cArr = this.f69542D.m62840p();
                    length = cArr.length;
                } else {
                    i6 = i3;
                }
                i3 = i6 + 1;
                cArr[i6] = (char) i4;
                i4 = this.f69781Y.readUnsignedByte();
            }
        }
    }

    /* JADX INFO: renamed from: t3 */
    private static int[] m62467t3(int[] iArr, int i3) {
        return iArr == null ? new int[i3] : Arrays.copyOf(iArr, iArr.length + i3);
    }

    /* JADX INFO: renamed from: w3 */
    private final int m62468w3() throws IOException {
        int unsignedByte = this.f69781Y.readUnsignedByte();
        if (unsignedByte >= 48 && unsignedByte <= 57) {
            if ((this.f69429b & f69767b0) == 0) {
                m62160q2("Leading zeroes not allowed");
            }
            while (unsignedByte == 48) {
                unsignedByte = this.f69781Y.readUnsignedByte();
            }
        }
        return unsignedByte;
    }

    /* JADX INFO: renamed from: C3 */
    protected String m62469C3() throws IOException {
        int unsignedByte = this.f69781Y.readUnsignedByte();
        if (unsignedByte == 39) {
            return "";
        }
        int[] iArrM62467t3 = this.f69778V;
        int[] iArr = f69775j0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (unsignedByte != 39) {
            if (unsignedByte != 34 && iArr[unsignedByte] != 0) {
                if (unsignedByte != 92) {
                    m62122P2(unsignedByte, "name");
                } else {
                    unsignedByte = mo62111D2();
                }
                if (unsignedByte > 127) {
                    if (i3 >= 4) {
                        if (i4 >= iArrM62467t3.length) {
                            iArrM62467t3 = m62467t3(iArrM62467t3, iArrM62467t3.length);
                            this.f69778V = iArrM62467t3;
                        }
                        iArrM62467t3[i4] = i5;
                        i4++;
                        i3 = 0;
                        i5 = 0;
                    }
                    if (unsignedByte < 2048) {
                        i5 = (i5 << 8) | (unsignedByte >> 6) | PsExtractor.AUDIO_STREAM;
                        i3++;
                    } else {
                        int i6 = (i5 << 8) | (unsignedByte >> 12) | 224;
                        int i7 = i3 + 1;
                        if (i7 >= 4) {
                            if (i4 >= iArrM62467t3.length) {
                                iArrM62467t3 = m62467t3(iArrM62467t3, iArrM62467t3.length);
                                this.f69778V = iArrM62467t3;
                            }
                            iArrM62467t3[i4] = i6;
                            i4++;
                            i7 = 0;
                            i6 = 0;
                        }
                        i5 = (i6 << 8) | ((unsignedByte >> 6) & 63) | 128;
                        i3 = i7 + 1;
                    }
                    unsignedByte = (unsignedByte & 63) | 128;
                }
            }
            if (i3 < 4) {
                i3++;
                i5 = unsignedByte | (i5 << 8);
            } else {
                if (i4 >= iArrM62467t3.length) {
                    iArrM62467t3 = m62467t3(iArrM62467t3, iArrM62467t3.length);
                    this.f69778V = iArrM62467t3;
                }
                iArrM62467t3[i4] = i5;
                i5 = unsignedByte;
                i4++;
                i3 = 1;
            }
            unsignedByte = this.f69781Y.readUnsignedByte();
        }
        if (i3 > 0) {
            if (i4 >= iArrM62467t3.length) {
                iArrM62467t3 = m62467t3(iArrM62467t3, iArrM62467t3.length);
                this.f69778V = iArrM62467t3;
            }
            iArrM62467t3[i4] = m62458k4(i5, i3);
            i4++;
        }
        String strM62749z = this.f69777U.m62749z(iArrM62467t3, i4);
        return strM62749z == null ? m62451f4(iArrM62467t3, i4, i3) : strM62749z;
    }

    @Override // com.fasterxml.jackson.core.base.ParserBase
    /* JADX INFO: renamed from: D2 */
    protected char mo62111D2() throws IOException {
        int unsignedByte = this.f69781Y.readUnsignedByte();
        if (unsignedByte == 34 || unsignedByte == 47 || unsignedByte == 92) {
            return (char) unsignedByte;
        }
        if (unsignedByte == 98) {
            return '\b';
        }
        if (unsignedByte == 102) {
            return '\f';
        }
        if (unsignedByte == 110) {
            return '\n';
        }
        if (unsignedByte == 114) {
            return '\r';
        }
        if (unsignedByte == 116) {
            return '\t';
        }
        if (unsignedByte != 117) {
            return m62115H2((char) m62481l3(unsignedByte));
        }
        int i3 = 0;
        for (int i4 = 0; i4 < 4; i4++) {
            int unsignedByte2 = this.f69781Y.readUnsignedByte();
            int iM62223b = CharTypes.m62223b(unsignedByte2);
            if (iM62223b < 0) {
                m62156m2(unsignedByte2, "expected a hex-digit for character escape sequence");
            }
            i3 = (i3 << 4) | iM62223b;
        }
        return (char) i3;
    }

    /* JADX INFO: renamed from: E3 */
    protected final JsonToken m62470E3() {
        return !m61996U0(JsonReadFeature.ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS.m62366c()) ? m62488y3(46) : m62433D3(this.f69542D.m62838m(), 0, 46, false, 0);
    }

    @Override // com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: F0 */
    public String mo61987F0() {
        JsonToken jsonToken = this.f69576f;
        if (jsonToken != JsonToken.VALUE_STRING) {
            return jsonToken == JsonToken.FIELD_NAME ? mo62031r() : super.mo61988G0(null);
        }
        if (!this.f69779W) {
            return this.f69542D.m62837l();
        }
        this.f69779W = false;
        return m62465p3();
    }

    @Override // com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: G0 */
    public String mo61988G0(String str) {
        JsonToken jsonToken = this.f69576f;
        if (jsonToken != JsonToken.VALUE_STRING) {
            return jsonToken == JsonToken.FIELD_NAME ? mo62031r() : super.mo61988G0(str);
        }
        if (!this.f69779W) {
            return this.f69542D.m62837l();
        }
        this.f69779W = false;
        return m62465p3();
    }

    /* JADX INFO: renamed from: I3 */
    protected final String m62471I3(int i3) throws IOException {
        if (i3 != 34) {
            return m62487x3(i3);
        }
        int[] iArr = f69775j0;
        int unsignedByte = this.f69781Y.readUnsignedByte();
        if (iArr[unsignedByte] != 0) {
            return unsignedByte == 34 ? "" : m62460m4(0, unsignedByte, 0);
        }
        int unsignedByte2 = this.f69781Y.readUnsignedByte();
        if (iArr[unsignedByte2] != 0) {
            return unsignedByte2 == 34 ? m62452g4(unsignedByte, 1) : m62460m4(unsignedByte, unsignedByte2, 1);
        }
        int i4 = (unsignedByte << 8) | unsignedByte2;
        int unsignedByte3 = this.f69781Y.readUnsignedByte();
        if (iArr[unsignedByte3] != 0) {
            return unsignedByte3 == 34 ? m62452g4(i4, 2) : m62460m4(i4, unsignedByte3, 2);
        }
        int i5 = (i4 << 8) | unsignedByte3;
        int unsignedByte4 = this.f69781Y.readUnsignedByte();
        if (iArr[unsignedByte4] != 0) {
            return unsignedByte4 == 34 ? m62452g4(i5, 3) : m62460m4(i5, unsignedByte4, 3);
        }
        int i6 = (i5 << 8) | unsignedByte4;
        int unsignedByte5 = this.f69781Y.readUnsignedByte();
        if (iArr[unsignedByte5] != 0) {
            return unsignedByte5 == 34 ? m62452g4(i6, 4) : m62460m4(i6, unsignedByte5, 4);
        }
        this.f69780X = i6;
        return m62435G3(unsignedByte5);
    }

    /* JADX INFO: renamed from: J3 */
    protected JsonToken m62472J3() throws IOException {
        int unsignedByte;
        char[] cArrM62838m = this.f69542D.m62838m();
        cArrM62838m[0] = '-';
        int unsignedByte2 = this.f69781Y.readUnsignedByte();
        cArrM62838m[1] = (char) unsignedByte2;
        if (unsignedByte2 <= 48) {
            if (unsignedByte2 != 48) {
                return m62486v3(unsignedByte2, true);
            }
            unsignedByte = m62468w3();
        } else {
            if (unsignedByte2 > 57) {
                return m62486v3(unsignedByte2, true);
            }
            unsignedByte = this.f69781Y.readUnsignedByte();
        }
        int i3 = 2;
        int i4 = 1;
        while (unsignedByte <= 57 && unsignedByte >= 48) {
            i4++;
            cArrM62838m[i3] = (char) unsignedByte;
            unsignedByte = this.f69781Y.readUnsignedByte();
            i3++;
        }
        if (unsignedByte == 46 || unsignedByte == 101 || unsignedByte == 69) {
            return m62433D3(cArrM62838m, i3, unsignedByte, true, i4);
        }
        this.f69542D.m62827E(i3);
        this.f69782Z = unsignedByte;
        if (this.f69540B.m62063h()) {
            m62450e4();
        }
        return m62139h3(true, i4);
    }

    /* JADX INFO: renamed from: K3 */
    protected JsonToken m62473K3(int i3) throws IOException {
        int unsignedByte;
        char[] cArrM62838m = this.f69542D.m62838m();
        int i4 = 1;
        if (i3 == 48) {
            unsignedByte = m62468w3();
            if (unsignedByte > 57 || unsignedByte < 48) {
                cArrM62838m[0] = '0';
            } else {
                i4 = 0;
            }
        } else {
            cArrM62838m[0] = (char) i3;
            unsignedByte = this.f69781Y.readUnsignedByte();
        }
        int unsignedByte2 = unsignedByte;
        char[] cArrM62840p = cArrM62838m;
        int i5 = i4;
        int i6 = i5;
        while (unsignedByte2 <= 57 && unsignedByte2 >= 48) {
            i6++;
            if (i5 >= cArrM62840p.length) {
                cArrM62840p = this.f69542D.m62840p();
                i5 = 0;
            }
            cArrM62840p[i5] = (char) unsignedByte2;
            unsignedByte2 = this.f69781Y.readUnsignedByte();
            i5++;
        }
        if (unsignedByte2 == 46 || unsignedByte2 == 101 || unsignedByte2 == 69) {
            return m62433D3(cArrM62840p, i5, unsignedByte2, false, i6);
        }
        this.f69542D.m62827E(i5);
        if (this.f69540B.m62063h()) {
            m62450e4();
        } else {
            this.f69782Z = unsignedByte2;
        }
        return m62139h3(false, i6);
    }

    /* JADX INFO: renamed from: L3 */
    protected int m62474L3(Base64Variant base64Variant, OutputStream outputStream, byte[] bArr) throws IOException {
        int length = bArr.length - 3;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int unsignedByte = this.f69781Y.readUnsignedByte();
            if (unsignedByte > 32) {
                int iM61848i = base64Variant.m61848i(unsignedByte);
                if (iM61848i < 0) {
                    if (unsignedByte == 34) {
                        break;
                    }
                    iM61848i = m62110C2(base64Variant, unsignedByte, 0);
                    if (iM61848i < 0) {
                        continue;
                    }
                }
                if (i3 > length) {
                    i4 += i3;
                    outputStream.write(bArr, 0, i3);
                    i3 = 0;
                }
                int unsignedByte2 = this.f69781Y.readUnsignedByte();
                int iM61848i2 = base64Variant.m61848i(unsignedByte2);
                if (iM61848i2 < 0) {
                    iM61848i2 = m62110C2(base64Variant, unsignedByte2, 1);
                }
                int i5 = (iM61848i << 6) | iM61848i2;
                int unsignedByte3 = this.f69781Y.readUnsignedByte();
                int iM61848i3 = base64Variant.m61848i(unsignedByte3);
                if (iM61848i3 < 0) {
                    if (iM61848i3 != -2) {
                        if (unsignedByte3 == 34) {
                            int i6 = i3 + 1;
                            bArr[i3] = (byte) (i5 >> 4);
                            if (base64Variant.m61862x()) {
                                m62114G2(base64Variant);
                            }
                            i3 = i6;
                            break;
                        }
                        iM61848i3 = m62110C2(base64Variant, unsignedByte3, 2);
                    }
                    if (iM61848i3 == -2) {
                        int unsignedByte4 = this.f69781Y.readUnsignedByte();
                        if (!base64Variant.m61864z(unsignedByte4) && (unsignedByte4 != 92 || m62110C2(base64Variant, unsignedByte4, 3) != -2)) {
                            throw m62135d3(base64Variant, unsignedByte4, 3, "expected padding character '" + base64Variant.m61858t() + "'");
                        }
                        bArr[i3] = (byte) (i5 >> 4);
                        i3++;
                    }
                }
                int i7 = (i5 << 6) | iM61848i3;
                int unsignedByte5 = this.f69781Y.readUnsignedByte();
                int iM61848i4 = base64Variant.m61848i(unsignedByte5);
                if (iM61848i4 < 0) {
                    if (iM61848i4 != -2) {
                        if (unsignedByte5 == 34) {
                            int i8 = i3 + 1;
                            bArr[i3] = (byte) (i7 >> 10);
                            i3 += 2;
                            bArr[i8] = (byte) (i7 >> 2);
                            if (!base64Variant.m61862x()) {
                                break;
                            }
                            m62114G2(base64Variant);
                            break;
                        }
                        iM61848i4 = m62110C2(base64Variant, unsignedByte5, 3);
                    }
                    if (iM61848i4 == -2) {
                        int i9 = i3 + 1;
                        bArr[i3] = (byte) (i7 >> 10);
                        i3 += 2;
                        bArr[i9] = (byte) (i7 >> 2);
                    }
                }
                int i10 = (i7 << 6) | iM61848i4;
                bArr[i3] = (byte) (i10 >> 16);
                int i11 = i3 + 2;
                bArr[i3 + 1] = (byte) (i10 >> 8);
                i3 += 3;
                bArr[i11] = (byte) i10;
            }
        }
        this.f69779W = false;
        if (i3 <= 0) {
            return i4;
        }
        int i12 = i4 + i3;
        outputStream.write(bArr, 0, i3);
        return i12;
    }

    @Override // com.fasterxml.jackson.core.base.ParserBase
    /* JADX INFO: renamed from: M2 */
    protected void mo62118M2() {
        super.mo62118M2();
        this.f69777U.m62735G();
    }

    /* JADX INFO: renamed from: M3 */
    protected void m62475M3(int i3) {
        if (i3 < 32) {
            m62158o2(i3);
        }
        m62476N3(i3);
    }

    /* JADX INFO: renamed from: N3 */
    protected void m62476N3(int i3) {
        m62148a2("Invalid UTF-8 start byte 0x" + Integer.toHexString(i3));
    }

    /* JADX INFO: renamed from: P3 */
    protected void m62477P3(int i3, String str) throws IOException {
        m62478Q3(i3, str, m62123Q2());
    }

    /* JADX INFO: renamed from: Q3 */
    protected void m62478Q3(int i3, String str, String str2) throws IOException {
        StringBuilder sb = new StringBuilder(str);
        while (true) {
            char cM62481l3 = (char) m62481l3(i3);
            if (!Character.isJavaIdentifierPart(cM62481l3)) {
                m62148a2("Unrecognized token '" + sb.toString() + "': was expecting " + str2);
                return;
            }
            sb.append(cM62481l3);
            i3 = this.f69781Y.readUnsignedByte();
        }
    }

    /* JADX INFO: renamed from: W3 */
    protected void m62479W3() throws IOException {
        this.f69779W = false;
        int[] iArr = f69774i0;
        while (true) {
            int unsignedByte = this.f69781Y.readUnsignedByte();
            int i3 = iArr[unsignedByte];
            if (i3 != 0) {
                if (unsignedByte == 34) {
                    return;
                }
                if (i3 == 1) {
                    mo62111D2();
                } else if (i3 == 2) {
                    m62443X3();
                } else if (i3 == 3) {
                    m62444Y3();
                } else if (i3 == 4) {
                    m62445Z3();
                } else if (unsignedByte < 32) {
                    m62122P2(unsignedByte, "string value");
                } else {
                    m62475M3(unsignedByte);
                }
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
    public String mo62013h1() throws IOException {
        JsonToken jsonTokenM62472J3;
        this.f69547I = 0;
        JsonToken jsonToken = this.f69576f;
        JsonToken jsonToken2 = JsonToken.FIELD_NAME;
        if (jsonToken == jsonToken2) {
            m62431A3();
            return null;
        }
        if (this.f69779W) {
            m62479W3();
        }
        int iM62446a4 = m62446a4();
        this.f69546H = null;
        this.f69565z = this.f69562w;
        if (iM62446a4 == 93 || iM62446a4 == 125) {
            m62456j3(iM62446a4);
            return null;
        }
        if (this.f69540B.m62359p()) {
            if (iM62446a4 != 44) {
                m62156m2(iM62446a4, "was expecting comma to separate " + this.f69540B.m62065j() + " entries");
            }
            iM62446a4 = m62446a4();
            if ((this.f69429b & f69766a0) != 0 && (iM62446a4 == 93 || iM62446a4 == 125)) {
                m62456j3(iM62446a4);
                return null;
            }
        }
        if (!this.f69540B.m62062g()) {
            m62432B3(iM62446a4);
            return null;
        }
        String strM62471I3 = m62471I3(iM62446a4);
        this.f69540B.m62363t(strM62471I3);
        this.f69576f = jsonToken2;
        int iM62439S3 = m62439S3();
        if (iM62439S3 == 34) {
            this.f69779W = true;
            this.f69541C = JsonToken.VALUE_STRING;
            return strM62471I3;
        }
        if (iM62439S3 != 45) {
            if (iM62439S3 == 46) {
                m62470E3();
            } else if (iM62439S3 == 91) {
                jsonTokenM62472J3 = JsonToken.START_ARRAY;
            } else if (iM62439S3 == 102) {
                m62489z3("false", 1);
                jsonTokenM62472J3 = JsonToken.VALUE_FALSE;
            } else if (iM62439S3 == 110) {
                m62489z3("null", 1);
                jsonTokenM62472J3 = JsonToken.VALUE_NULL;
            } else if (iM62439S3 == 116) {
                m62489z3(C13781a.f101796g, 1);
                jsonTokenM62472J3 = JsonToken.VALUE_TRUE;
            } else if (iM62439S3 != 123) {
                switch (iM62439S3) {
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
                        break;
                    default:
                        jsonTokenM62472J3 = m62488y3(iM62439S3);
                        break;
                }
            } else {
                jsonTokenM62472J3 = JsonToken.START_OBJECT;
            }
            jsonTokenM62472J3 = m62473K3(iM62439S3);
        } else {
            jsonTokenM62472J3 = m62472J3();
        }
        this.f69541C = jsonTokenM62472J3;
        return strM62471I3;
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
            if (!this.f69779W) {
                return this.f69542D.m62837l();
            }
            this.f69779W = false;
            return m62465p3();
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
            return m62484s3(jsonToken);
        }
        if (!this.f69779W) {
            return this.f69542D.m62837l();
        }
        this.f69779W = false;
        return m62465p3();
    }

    @Override // com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: j1 */
    public JsonToken mo62019j1() throws IOException {
        JsonToken jsonTokenM62472J3;
        if (this.f69558s) {
            return null;
        }
        JsonToken jsonToken = this.f69576f;
        JsonToken jsonToken2 = JsonToken.FIELD_NAME;
        if (jsonToken == jsonToken2) {
            return m62431A3();
        }
        this.f69547I = 0;
        if (this.f69779W) {
            m62479W3();
        }
        int iM62448c4 = m62448c4();
        if (iM62448c4 < 0) {
            close();
            this.f69576f = null;
            return null;
        }
        this.f69546H = null;
        this.f69565z = this.f69562w;
        if (iM62448c4 == 93 || iM62448c4 == 125) {
            m62456j3(iM62448c4);
            return this.f69576f;
        }
        if (this.f69540B.m62359p()) {
            if (iM62448c4 != 44) {
                m62156m2(iM62448c4, "was expecting comma to separate " + this.f69540B.m62065j() + " entries");
            }
            iM62448c4 = m62446a4();
            if ((this.f69429b & f69766a0) != 0 && (iM62448c4 == 93 || iM62448c4 == 125)) {
                m62456j3(iM62448c4);
                return this.f69576f;
            }
        }
        if (!this.f69540B.m62062g()) {
            return m62432B3(iM62448c4);
        }
        this.f69540B.m62363t(m62471I3(iM62448c4));
        this.f69576f = jsonToken2;
        int iM62439S3 = m62439S3();
        if (iM62439S3 == 34) {
            this.f69779W = true;
            this.f69541C = JsonToken.VALUE_STRING;
            return this.f69576f;
        }
        if (iM62439S3 == 45) {
            jsonTokenM62472J3 = m62472J3();
        } else if (iM62439S3 == 46) {
            jsonTokenM62472J3 = m62470E3();
        } else if (iM62439S3 == 91) {
            jsonTokenM62472J3 = JsonToken.START_ARRAY;
        } else if (iM62439S3 == 102) {
            m62489z3("false", 1);
            jsonTokenM62472J3 = JsonToken.VALUE_FALSE;
        } else if (iM62439S3 == 110) {
            m62489z3("null", 1);
            jsonTokenM62472J3 = JsonToken.VALUE_NULL;
        } else if (iM62439S3 == 116) {
            m62489z3(C13781a.f101796g, 1);
            jsonTokenM62472J3 = JsonToken.VALUE_TRUE;
        } else if (iM62439S3 != 123) {
            switch (iM62439S3) {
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
                    jsonTokenM62472J3 = m62473K3(iM62439S3);
                    break;
                default:
                    jsonTokenM62472J3 = m62488y3(iM62439S3);
                    break;
            }
        } else {
            jsonTokenM62472J3 = JsonToken.START_OBJECT;
        }
        this.f69541C = jsonTokenM62472J3;
        return this.f69576f;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: k0 */
    public char[] mo62021k0() throws IOException {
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
            } else if (this.f69779W) {
                this.f69779W = false;
                m62483q3();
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

    /* JADX INFO: renamed from: k3 */
    protected final byte[] m62480k3(Base64Variant base64Variant) throws IOException {
        ByteArrayBuilder byteArrayBuilderM62113F2 = m62113F2();
        while (true) {
            int unsignedByte = this.f69781Y.readUnsignedByte();
            if (unsignedByte > 32) {
                int iM61848i = base64Variant.m61848i(unsignedByte);
                if (iM61848i < 0) {
                    if (unsignedByte == 34) {
                        return byteArrayBuilderM62113F2.m62800n();
                    }
                    iM61848i = m62110C2(base64Variant, unsignedByte, 0);
                    if (iM61848i < 0) {
                        continue;
                    }
                }
                int unsignedByte2 = this.f69781Y.readUnsignedByte();
                int iM61848i2 = base64Variant.m61848i(unsignedByte2);
                if (iM61848i2 < 0) {
                    iM61848i2 = m62110C2(base64Variant, unsignedByte2, 1);
                }
                int i3 = (iM61848i << 6) | iM61848i2;
                int unsignedByte3 = this.f69781Y.readUnsignedByte();
                int iM61848i3 = base64Variant.m61848i(unsignedByte3);
                if (iM61848i3 < 0) {
                    if (iM61848i3 != -2) {
                        if (unsignedByte3 == 34) {
                            byteArrayBuilderM62113F2.m62790b(i3 >> 4);
                            if (base64Variant.m61862x()) {
                                m62114G2(base64Variant);
                            }
                            return byteArrayBuilderM62113F2.m62800n();
                        }
                        iM61848i3 = m62110C2(base64Variant, unsignedByte3, 2);
                    }
                    if (iM61848i3 == -2) {
                        int unsignedByte4 = this.f69781Y.readUnsignedByte();
                        if (!base64Variant.m61864z(unsignedByte4) && (unsignedByte4 != 92 || m62110C2(base64Variant, unsignedByte4, 3) != -2)) {
                            throw m62135d3(base64Variant, unsignedByte4, 3, "expected padding character '" + base64Variant.m61858t() + "'");
                        }
                        byteArrayBuilderM62113F2.m62790b(i3 >> 4);
                    }
                }
                int i4 = (i3 << 6) | iM61848i3;
                int unsignedByte5 = this.f69781Y.readUnsignedByte();
                int iM61848i4 = base64Variant.m61848i(unsignedByte5);
                if (iM61848i4 < 0) {
                    if (iM61848i4 != -2) {
                        if (unsignedByte5 == 34) {
                            byteArrayBuilderM62113F2.m62792d(i4 >> 2);
                            if (base64Variant.m61862x()) {
                                m62114G2(base64Variant);
                            }
                            return byteArrayBuilderM62113F2.m62800n();
                        }
                        iM61848i4 = m62110C2(base64Variant, unsignedByte5, 3);
                    }
                    if (iM61848i4 == -2) {
                        byteArrayBuilderM62113F2.m62792d(i4 >> 2);
                    }
                }
                byteArrayBuilderM62113F2.m62791c((i4 << 6) | iM61848i4);
            }
        }
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: l0 */
    public int mo62024l0() throws IOException {
        JsonToken jsonToken = this.f69576f;
        if (jsonToken == JsonToken.VALUE_STRING) {
            if (this.f69779W) {
                this.f69779W = false;
                m62483q3();
            }
            return this.f69542D.m62828F();
        }
        if (jsonToken == JsonToken.FIELD_NAME) {
            return this.f69540B.mo62057b().length();
        }
        if (jsonToken != null) {
            return jsonToken.m62069d() ? this.f69542D.m62828F() : this.f69576f.m62066a().length;
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    /* JADX WARN: Code duplicated, block: B:20:0x0044  */
    /* JADX WARN: Code duplicated, block: B:22:0x004e  */
    /* JADX WARN: Code duplicated, block: B:25:0x005a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0064  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: l3 */
    protected int m62481l3(int i3) throws IOException {
        char c3;
        int unsignedByte;
        int i4;
        int unsignedByte2;
        int i5;
        int unsignedByte3;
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
                m62476N3(i3 & 255);
            }
            unsignedByte = this.f69781Y.readUnsignedByte();
            if ((unsignedByte & PsExtractor.AUDIO_STREAM) != 128) {
                m62437O3(unsignedByte & 255);
            }
            i4 = (i6 << 6) | (unsignedByte & 63);
            if (c3 > 1) {
                return i4;
            }
            unsignedByte2 = this.f69781Y.readUnsignedByte();
            if ((unsignedByte2 & PsExtractor.AUDIO_STREAM) != 128) {
                m62437O3(unsignedByte2 & 255);
            }
            i5 = (i4 << 6) | (unsignedByte2 & 63);
            if (c3 > 2) {
                return i5;
            }
            unsignedByte3 = this.f69781Y.readUnsignedByte();
            if ((unsignedByte3 & PsExtractor.AUDIO_STREAM) != 128) {
                m62437O3(unsignedByte3 & 255);
            }
            return (i5 << 6) | (unsignedByte3 & 63);
        }
        i6 = i3 & 31;
        c3 = 1;
        unsignedByte = this.f69781Y.readUnsignedByte();
        if ((unsignedByte & PsExtractor.AUDIO_STREAM) != 128) {
            m62437O3(unsignedByte & 255);
        }
        i4 = (i6 << 6) | (unsignedByte & 63);
        if (c3 > 1) {
            return i4;
        }
        unsignedByte2 = this.f69781Y.readUnsignedByte();
        if ((unsignedByte2 & PsExtractor.AUDIO_STREAM) != 128) {
            m62437O3(unsignedByte2 & 255);
        }
        i5 = (i4 << 6) | (unsignedByte2 & 63);
        if (c3 > 2) {
            return i5;
        }
        unsignedByte3 = this.f69781Y.readUnsignedByte();
        if ((unsignedByte3 & PsExtractor.AUDIO_STREAM) != 128) {
            m62437O3(unsignedByte3 & 255);
        }
        return (i5 << 6) | (unsignedByte3 & 63);
    }

    /* JADX INFO: renamed from: l4 */
    protected final String m62482l4(int[] iArr, int i3, int i4, int i5, int i6) throws IOException {
        int[] iArr2 = f69775j0;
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
                            iArr = m62467t3(iArr, iArr.length);
                            this.f69778V = iArr;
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
                                iArr = m62467t3(iArr, iArr.length);
                                this.f69778V = iArr;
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
                    iArr = m62467t3(iArr, iArr.length);
                    this.f69778V = iArr;
                }
                iArr[i3] = i4;
                i4 = i5;
                i3++;
                i6 = 1;
            }
            i5 = this.f69781Y.readUnsignedByte();
        }
        if (i6 > 0) {
            if (i3 >= iArr.length) {
                iArr = m62467t3(iArr, iArr.length);
                this.f69778V = iArr;
            }
            iArr[i3] = m62458k4(i4, i6);
            i3++;
        }
        String strM62749z = this.f69777U.m62749z(iArr, i3);
        return strM62749z == null ? m62451f4(iArr, i3, i6) : strM62749z;
    }

    @Override // com.fasterxml.jackson.core.base.ParserBase, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: m */
    public byte[] mo62025m(Base64Variant base64Variant) throws JsonParseException {
        JsonToken jsonToken = this.f69576f;
        if (jsonToken != JsonToken.VALUE_STRING && (jsonToken != JsonToken.VALUE_EMBEDDED_OBJECT || this.f69546H == null)) {
            m62148a2("Current token (" + this.f69576f + ") not VALUE_STRING or VALUE_EMBEDDED_OBJECT, can not access as binary");
        }
        if (this.f69779W) {
            try {
                this.f69546H = m62480k3(base64Variant);
                this.f69779W = false;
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

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: p */
    public ObjectCodec mo62029p() {
        return this.f69776T;
    }

    @Override // com.fasterxml.jackson.core.base.ParserBase, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: q */
    public JsonLocation mo62030q() {
        return new JsonLocation(m62108A2(), -1L, -1L, this.f69562w, -1);
    }

    /* JADX INFO: renamed from: q3 */
    protected void m62483q3() throws IOException {
        char[] cArrM62838m = this.f69542D.m62838m();
        int[] iArr = f69774i0;
        int length = cArrM62838m.length;
        int i3 = 0;
        while (true) {
            int unsignedByte = this.f69781Y.readUnsignedByte();
            if (iArr[unsignedByte] != 0) {
                if (unsignedByte == 34) {
                    this.f69542D.m62827E(i3);
                    return;
                } else {
                    m62466r3(cArrM62838m, i3, unsignedByte);
                    return;
                }
            }
            int i4 = i3 + 1;
            cArrM62838m[i3] = (char) unsignedByte;
            if (i4 >= length) {
                m62466r3(cArrM62838m, i4, this.f69781Y.readUnsignedByte());
                return;
            }
            i3 = i4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0011, code lost:
    
        if (r0 != 8) goto L16;
     */
    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: r0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int mo62032r0() throws IOException {
        JsonToken jsonToken = this.f69576f;
        if (jsonToken != null) {
            int iM62068c = jsonToken.m62068c();
            if (iM62068c != 6) {
                if (iM62068c != 7) {
                }
            } else if (this.f69779W) {
                this.f69779W = false;
                m62483q3();
            }
            return this.f69542D.m62845v();
        }
        return 0;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: r1 */
    public int mo62033r1(Base64Variant base64Variant, OutputStream outputStream) throws IOException {
        if (!this.f69779W || this.f69576f != JsonToken.VALUE_STRING) {
            byte[] bArrMo62025m = mo62025m(base64Variant);
            outputStream.write(bArrMo62025m);
            return bArrMo62025m.length;
        }
        byte[] bArrM62257d = this.f69557r.m62257d();
        try {
            return m62474L3(base64Variant, outputStream, bArrM62257d);
        } finally {
            this.f69557r.m62268o(bArrM62257d);
        }
    }

    @Override // com.fasterxml.jackson.core.base.ParserBase, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: s0 */
    public JsonLocation mo62035s0() {
        return new JsonLocation(m62108A2(), -1L, -1L, this.f69565z, -1);
    }

    /* JADX INFO: renamed from: s3 */
    protected final String m62484s3(JsonToken jsonToken) {
        if (jsonToken == null) {
            return null;
        }
        int iM62068c = jsonToken.m62068c();
        if (iM62068c != 5) {
            return (iM62068c == 6 || iM62068c == 7 || iM62068c == 8) ? this.f69542D.m62837l() : jsonToken.m62067b();
        }
        return this.f69540B.mo62057b();
    }

    /* JADX INFO: renamed from: u3 */
    protected JsonToken m62485u3() throws IOException {
        int i3;
        char[] cArrM62838m = this.f69542D.m62838m();
        int[] iArr = f69774i0;
        int i4 = 0;
        while (true) {
            int length = cArrM62838m.length;
            if (i4 >= cArrM62838m.length) {
                cArrM62838m = this.f69542D.m62840p();
                length = cArrM62838m.length;
                i4 = 0;
            }
            do {
                int unsignedByte = this.f69781Y.readUnsignedByte();
                if (unsignedByte != 39) {
                    int i5 = iArr[unsignedByte];
                    if (i5 != 0 && unsignedByte != 34) {
                        if (i5 == 1) {
                            unsignedByte = mo62111D2();
                        } else if (i5 == 2) {
                            unsignedByte = m62459m3(unsignedByte);
                        } else if (i5 == 3) {
                            unsignedByte = m62461n3(unsignedByte);
                        } else if (i5 != 4) {
                            if (unsignedByte < 32) {
                                m62122P2(unsignedByte, "string value");
                            }
                            m62475M3(unsignedByte);
                        } else {
                            int iM62463o3 = m62463o3(unsignedByte);
                            int i6 = i4 + 1;
                            cArrM62838m[i4] = (char) ((iM62463o3 >> 10) | 55296);
                            if (i6 >= cArrM62838m.length) {
                                cArrM62838m = this.f69542D.m62840p();
                                i4 = 0;
                            } else {
                                i4 = i6;
                            }
                            unsignedByte = 56320 | (iM62463o3 & 1023);
                        }
                        if (i4 >= cArrM62838m.length) {
                            cArrM62838m = this.f69542D.m62840p();
                            i4 = 0;
                        }
                        cArrM62838m[i4] = (char) unsignedByte;
                        i4++;
                        break;
                    }
                    i3 = i4 + 1;
                    cArrM62838m[i4] = (char) unsignedByte;
                    i4 = i3;
                } else {
                    this.f69542D.m62827E(i4);
                    return JsonToken.VALUE_STRING;
                }
            } while (i3 < length);
        }
    }

    /* JADX INFO: renamed from: v3 */
    protected JsonToken m62486v3(int i3, boolean z2) throws IOException {
        String str;
        while (i3 == 73) {
            i3 = this.f69781Y.readUnsignedByte();
            if (i3 != 78) {
                if (i3 != 110) {
                    break;
                }
                str = z2 ? "-Infinity" : "+Infinity";
            } else {
                str = z2 ? "-INF" : "+INF";
            }
            m62489z3(str, 3);
            if ((this.f69429b & f69768c0) != 0) {
                return m62137f3(str, z2 ? Double.NEGATIVE_INFINITY : Double.POSITIVE_INFINITY);
            }
            m62148a2("Non-standard token '" + str + "': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow");
        }
        m62167x2(i3, "expected digit (0-9) to follow minus sign, for valid numeric value");
        return null;
    }

    /* JADX INFO: renamed from: x3 */
    protected String m62487x3(int i3) throws IOException {
        if (i3 == 39 && (this.f69429b & f69770e0) != 0) {
            return m62469C3();
        }
        if ((this.f69429b & f69771f0) == 0) {
            m62156m2((char) m62481l3(i3), "was expecting double-quote to start field name");
        }
        int[] iArrM62232k = CharTypes.m62232k();
        if (iArrM62232k[i3] != 0) {
            m62156m2(i3, "was expecting either valid name character (for unquoted name) or double-quote (for quoted) to start field name");
        }
        int[] iArrM62467t3 = this.f69778V;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        do {
            if (i4 < 4) {
                i4++;
                i6 = i3 | (i6 << 8);
            } else {
                if (i5 >= iArrM62467t3.length) {
                    iArrM62467t3 = m62467t3(iArrM62467t3, iArrM62467t3.length);
                    this.f69778V = iArrM62467t3;
                }
                iArrM62467t3[i5] = i6;
                i6 = i3;
                i5++;
                i4 = 1;
            }
            i3 = this.f69781Y.readUnsignedByte();
        } while (iArrM62232k[i3] == 0);
        this.f69782Z = i3;
        if (i4 > 0) {
            if (i5 >= iArrM62467t3.length) {
                iArrM62467t3 = m62467t3(iArrM62467t3, iArrM62467t3.length);
                this.f69778V = iArrM62467t3;
            }
            iArrM62467t3[i5] = i6;
            i5++;
        }
        String strM62749z = this.f69777U.m62749z(iArrM62467t3, i5);
        return strM62749z == null ? m62451f4(iArrM62467t3, i5, i4) : strM62749z;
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

    /* JADX WARN: Code duplicated, block: B:41:0x0086  */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x001b, code lost:
    
        if (r4 != 44) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0030, code lost:
    
        if (r3.f69540B.m62061f() == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0039, code lost:
    
        if (r3.f69540B.m62063h() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0040, code lost:
    
        if ((r3.f69429b & com.fasterxml.jackson.core.json.UTF8DataInputJsonParser.f69769d0) == 0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0042, code lost:
    
        r3.f69782Z = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0046, code lost:
    
        return com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
     */
    /* JADX INFO: renamed from: y3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected JsonToken m62488y3(int i3) throws IOException {
        if (i3 == 39) {
            if ((this.f69429b & f69770e0) != 0) {
                return m62485u3();
            }
        } else if (i3 == 73) {
            m62489z3("Infinity", 1);
            if ((this.f69429b & f69768c0) != 0) {
                return m62137f3("Infinity", Double.POSITIVE_INFINITY);
            }
            m62148a2("Non-standard token 'Infinity': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow");
        } else if (i3 == 78) {
            m62489z3("NaN", 1);
            if ((this.f69429b & f69768c0) != 0) {
                return m62137f3("NaN", Double.NaN);
            }
            m62148a2("Non-standard token 'NaN': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow");
        } else if (i3 != 93) {
            if (i3 == 125) {
                m62156m2(i3, "expected a value");
                if ((this.f69429b & f69770e0) != 0) {
                    return m62485u3();
                }
            } else if (i3 == 43) {
                return m62486v3(this.f69781Y.readUnsignedByte(), false);
            }
        }
        if (Character.isJavaIdentifierStart(i3)) {
            m62478Q3(i3, "" + ((char) i3), m62123Q2());
        }
        m62156m2(i3, "expected a valid value " + m62124R2());
        return null;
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
    protected void mo62141z2() {
    }

    /* JADX INFO: renamed from: z3 */
    protected final void m62489z3(String str, int i3) throws IOException {
        int length = str.length();
        do {
            int unsignedByte = this.f69781Y.readUnsignedByte();
            if (unsignedByte != str.charAt(i3)) {
                m62477P3(unsignedByte, str.substring(0, i3));
            }
            i3++;
        } while (i3 < length);
        int unsignedByte2 = this.f69781Y.readUnsignedByte();
        if (unsignedByte2 >= 48 && unsignedByte2 != 93 && unsignedByte2 != 125) {
            m62454i3(str, i3, unsignedByte2);
        }
        this.f69782Z = unsignedByte2;
    }
}
