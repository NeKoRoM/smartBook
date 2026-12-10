package com.fasterxml.jackson.core.json.async;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.async.ByteArrayFeeder;
import com.fasterxml.jackson.core.base.ParserBase;
import com.fasterxml.jackson.core.json.JsonReadFeature;
import com.fasterxml.jackson.core.p195io.CharTypes;
import com.fasterxml.jackson.core.util.TextBuffer;
import com.fasterxml.jackson.core.util.VersionUtil;
import com.google.protobuf.DescriptorProtos;
import com.json.mediationsdk.metadata.C13781a;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import okio.Utf8;

/* JADX INFO: loaded from: classes2.dex */
public class NonBlockingJsonParser extends NonBlockingJsonParserBase implements ByteArrayFeeder {

    /* JADX INFO: renamed from: m0 */
    private static final int f69827m0 = JsonParser.Feature.ALLOW_TRAILING_COMMA.m62051d();

    /* JADX INFO: renamed from: n0 */
    private static final int f69828n0 = JsonParser.Feature.ALLOW_NUMERIC_LEADING_ZEROS.m62051d();

    /* JADX INFO: renamed from: o0 */
    private static final int f69829o0 = JsonParser.Feature.ALLOW_MISSING_VALUES.m62051d();

    /* JADX INFO: renamed from: p0 */
    private static final int f69830p0 = JsonParser.Feature.ALLOW_SINGLE_QUOTES.m62051d();

    /* JADX INFO: renamed from: q0 */
    private static final int f69831q0 = JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES.m62051d();

    /* JADX INFO: renamed from: r0 */
    private static final int f69832r0 = JsonParser.Feature.ALLOW_COMMENTS.m62051d();

    /* JADX INFO: renamed from: s0 */
    private static final int f69833s0 = JsonParser.Feature.ALLOW_YAML_COMMENTS.m62051d();

    /* JADX INFO: renamed from: t0 */
    private static final int[] f69834t0 = CharTypes.m62231j();

    /* JADX INFO: renamed from: u0 */
    protected static final int[] f69835u0 = CharTypes.m62229h();

    /* JADX INFO: renamed from: l0 */
    protected byte[] f69836l0;

    /* JADX INFO: renamed from: C4 */
    private final JsonToken m62633C4(int i3) {
        if ((this.f69429b & f69832r0) == 0) {
            m62156m2(47, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_COMMENTS' not enabled for parser)");
        }
        int i4 = this.f69559t;
        if (i4 >= this.f69560u) {
            this.f69843X = i3;
            this.f69849d0 = 51;
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this.f69576f = jsonToken;
            return jsonToken;
        }
        byte[] bArr = this.f69836l0;
        this.f69559t = i4 + 1;
        byte b3 = bArr[i4];
        if (b3 == 42) {
            return m62651Q3(i3, false);
        }
        if (b3 == 47) {
            return m62652R3(i3);
        }
        m62156m2(b3 & 255, "was expecting either '*' or '/' for a comment");
        return null;
    }

    /* JADX INFO: renamed from: D3 */
    private final int m62634D3() {
        return this.f69560u - this.f69559t < 5 ? m62636F3(0, -1) : m62635E3();
    }

    /* JADX INFO: renamed from: E3 */
    private final int m62635E3() {
        byte[] bArr = this.f69836l0;
        int i3 = this.f69559t;
        int i4 = i3 + 1;
        this.f69559t = i4;
        byte b3 = bArr[i3];
        if (b3 == 34 || b3 == 47 || b3 == 92) {
            return (char) b3;
        }
        if (b3 == 98) {
            return 8;
        }
        if (b3 == 102) {
            return 12;
        }
        if (b3 == 110) {
            return 10;
        }
        if (b3 == 114) {
            return 13;
        }
        if (b3 == 116) {
            return 9;
        }
        if (b3 != 117) {
            return m62115H2((char) b3);
        }
        this.f69559t = i3 + 2;
        byte b4 = bArr[i4];
        int iM62223b = CharTypes.m62223b(b4);
        if (iM62223b >= 0) {
            byte[] bArr2 = this.f69836l0;
            int i5 = this.f69559t;
            this.f69559t = i5 + 1;
            b4 = bArr2[i5];
            int iM62223b2 = CharTypes.m62223b(b4);
            if (iM62223b2 >= 0) {
                int i6 = (iM62223b << 4) | iM62223b2;
                byte[] bArr3 = this.f69836l0;
                int i7 = this.f69559t;
                this.f69559t = i7 + 1;
                byte b5 = bArr3[i7];
                int iM62223b3 = CharTypes.m62223b(b5);
                if (iM62223b3 >= 0) {
                    int i8 = (i6 << 4) | iM62223b3;
                    byte[] bArr4 = this.f69836l0;
                    int i9 = this.f69559t;
                    this.f69559t = i9 + 1;
                    b5 = bArr4[i9];
                    int iM62223b4 = CharTypes.m62223b(b5);
                    if (iM62223b4 >= 0) {
                        return (i8 << 4) | iM62223b4;
                    }
                }
                b4 = b5;
            }
        }
        m62156m2(b4 & 255, "expected a hex-digit for character escape sequence");
        return -1;
    }

    /* JADX INFO: renamed from: F3 */
    private int m62636F3(int i3, int i4) {
        int i5 = this.f69559t;
        int i6 = this.f69560u;
        if (i5 >= i6) {
            this.f69845Z = i3;
            this.f69846a0 = i4;
            return -1;
        }
        byte[] bArr = this.f69836l0;
        int i7 = i5 + 1;
        this.f69559t = i7;
        byte b3 = bArr[i5];
        if (i4 == -1) {
            if (b3 == 34 || b3 == 47 || b3 == 92) {
                return b3;
            }
            if (b3 == 98) {
                return 8;
            }
            if (b3 == 102) {
                return 12;
            }
            if (b3 == 110) {
                return 10;
            }
            if (b3 == 114) {
                return 13;
            }
            if (b3 == 116) {
                return 9;
            }
            if (b3 != 117) {
                return m62115H2((char) b3);
            }
            i4 = 0;
            if (i7 >= i6) {
                this.f69846a0 = 0;
                this.f69845Z = 0;
                return -1;
            }
            this.f69559t = i5 + 2;
            b3 = bArr[i7];
        }
        int i8 = b3 & 255;
        while (true) {
            int iM62223b = CharTypes.m62223b(i8);
            if (iM62223b < 0) {
                m62156m2(i8 & 255, "expected a hex-digit for character escape sequence");
            }
            i3 = (i3 << 4) | iM62223b;
            i4++;
            if (i4 == 4) {
                return i3;
            }
            int i9 = this.f69559t;
            if (i9 >= this.f69560u) {
                this.f69846a0 = i4;
                this.f69845Z = i3;
                return -1;
            }
            byte[] bArr2 = this.f69836l0;
            this.f69559t = i9 + 1;
            i8 = bArr2[i9] & 255;
        }
    }

    /* JADX INFO: renamed from: G3 */
    private final boolean m62637G3(int i3, int i4, boolean z2) {
        if (i4 == 1) {
            int iM62636F3 = m62636F3(0, -1);
            if (iM62636F3 < 0) {
                this.f69849d0 = 41;
                return false;
            }
            this.f69542D.m62829a((char) iM62636F3);
            return true;
        }
        if (i4 == 2) {
            if (!z2) {
                this.f69849d0 = 42;
                this.f69843X = i3;
                return false;
            }
            byte[] bArr = this.f69836l0;
            int i5 = this.f69559t;
            this.f69559t = i5 + 1;
            this.f69542D.m62829a((char) m62643J3(i3, bArr[i5]));
            return true;
        }
        if (i4 == 3) {
            int i6 = i3 & 15;
            if (z2) {
                byte[] bArr2 = this.f69836l0;
                int i7 = this.f69559t;
                this.f69559t = i7 + 1;
                return m62639H3(i6, 1, bArr2[i7]);
            }
            this.f69849d0 = 43;
            this.f69843X = i6;
            this.f69844Y = 1;
            return false;
        }
        if (i4 != 4) {
            if (i3 < 32) {
                m62122P2(i3, "string value");
            } else {
                m62706t3(i3);
            }
            this.f69542D.m62829a((char) i3);
            return true;
        }
        int i8 = i3 & 7;
        if (z2) {
            byte[] bArr3 = this.f69836l0;
            int i9 = this.f69559t;
            this.f69559t = i9 + 1;
            return m62641I3(i8, 1, bArr3[i9]);
        }
        this.f69843X = i8;
        this.f69844Y = 1;
        this.f69849d0 = 44;
        return false;
    }

    /* JADX INFO: renamed from: G4 */
    private final JsonToken m62638G4(int i3) {
        if (i3 <= 32 && (i3 = m62660p4(i3)) <= 0) {
            this.f69849d0 = 12;
            return this.f69576f;
        }
        m62712z3();
        this.f69540B.m62359p();
        if (i3 == 34) {
            return m62667D4();
        }
        if (i3 == 35) {
            return m62653X3(12);
        }
        if (i3 == 91) {
            return m62710x3();
        }
        if (i3 == 93) {
            return m62697j3();
        }
        if (i3 == 102) {
            return m62687t4();
        }
        if (i3 == 110) {
            return m62691z4();
        }
        if (i3 == 116) {
            return m62668E4();
        }
        if (i3 == 123) {
            return m62711y3();
        }
        if (i3 == 125) {
            return m62698k3();
        }
        switch (i3) {
            case 45:
                return m62690y4();
            case 46:
                if (m61996U0(JsonReadFeature.ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS.m62366c())) {
                    return m62689x4();
                }
                break;
            case 47:
                return m62633C4(12);
            case 48:
                return m62665A4();
            case 49:
            case 50:
            case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
            case IronSourceConstants.SET_USER_ID /* 52 */:
            case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
            case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
            case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
            case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
            case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                return m62666B4(i3);
        }
        return m62669F4(false, i3);
    }

    /* JADX INFO: renamed from: H3 */
    private final boolean m62639H3(int i3, int i4, int i5) {
        if (i4 == 1) {
            if ((i5 & PsExtractor.AUDIO_STREAM) != 128) {
                m62709w3(i5 & 255, this.f69559t);
            }
            i3 = (i3 << 6) | (i5 & 63);
            int i6 = this.f69559t;
            if (i6 >= this.f69560u) {
                this.f69849d0 = 43;
                this.f69843X = i3;
                this.f69844Y = 2;
                return false;
            }
            byte[] bArr = this.f69836l0;
            this.f69559t = i6 + 1;
            i5 = bArr[i6];
        }
        if ((i5 & PsExtractor.AUDIO_STREAM) != 128) {
            m62709w3(i5 & 255, this.f69559t);
        }
        this.f69542D.m62829a((char) ((i3 << 6) | (i5 & 63)));
        return true;
    }

    /* JADX INFO: renamed from: H4 */
    private final JsonToken m62640H4(int i3) {
        if (i3 <= 32 && (i3 = m62660p4(i3)) <= 0) {
            this.f69849d0 = 15;
            return this.f69576f;
        }
        m62712z3();
        if (i3 == 34) {
            return m62667D4();
        }
        if (i3 == 35) {
            return m62653X3(15);
        }
        if (i3 == 45) {
            return m62690y4();
        }
        if (i3 == 91) {
            return m62710x3();
        }
        if (i3 != 93) {
            if (i3 == 102) {
                return m62687t4();
            }
            if (i3 == 110) {
                return m62691z4();
            }
            if (i3 == 116) {
                return m62668E4();
            }
            if (i3 == 123) {
                return m62711y3();
            }
            if (i3 != 125) {
                switch (i3) {
                    case 47:
                        return m62633C4(15);
                    case 48:
                        return m62665A4();
                    case 49:
                    case 50:
                    case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                    case IronSourceConstants.SET_USER_ID /* 52 */:
                    case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                    case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                    case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                    case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                        return m62666B4(i3);
                }
            }
            if ((this.f69429b & f69827m0) != 0) {
                return m62698k3();
            }
        } else if ((this.f69429b & f69827m0) != 0) {
            return m62697j3();
        }
        return m62669F4(true, i3);
    }

    /* JADX INFO: renamed from: I3 */
    private final boolean m62641I3(int i3, int i4, int i5) {
        if (i4 == 1) {
            if ((i5 & PsExtractor.AUDIO_STREAM) != 128) {
                m62709w3(i5 & 255, this.f69559t);
            }
            i3 = (i3 << 6) | (i5 & 63);
            int i6 = this.f69559t;
            if (i6 >= this.f69560u) {
                this.f69849d0 = 44;
                this.f69843X = i3;
                this.f69844Y = 2;
                return false;
            }
            byte[] bArr = this.f69836l0;
            this.f69559t = i6 + 1;
            i5 = bArr[i6];
            i4 = 2;
        }
        if (i4 == 2) {
            if ((i5 & PsExtractor.AUDIO_STREAM) != 128) {
                m62709w3(i5 & 255, this.f69559t);
            }
            i3 = (i3 << 6) | (i5 & 63);
            int i7 = this.f69559t;
            if (i7 >= this.f69560u) {
                this.f69849d0 = 44;
                this.f69843X = i3;
                this.f69844Y = 3;
                return false;
            }
            byte[] bArr2 = this.f69836l0;
            this.f69559t = i7 + 1;
            i5 = bArr2[i7];
        }
        if ((i5 & PsExtractor.AUDIO_STREAM) != 128) {
            m62709w3(i5 & 255, this.f69559t);
        }
        int i8 = ((i3 << 6) | (i5 & 63)) - 65536;
        this.f69542D.m62829a((char) ((i8 >> 10) | 55296));
        this.f69542D.m62829a((char) ((i8 & 1023) | Utf8.LOG_SURROGATE_HEADER));
        return true;
    }

    /* JADX INFO: renamed from: I4 */
    private final JsonToken m62642I4(int i3) {
        if (i3 <= 32 && (i3 = m62660p4(i3)) <= 0) {
            this.f69849d0 = 14;
            return this.f69576f;
        }
        if (i3 != 58) {
            if (i3 == 47) {
                return m62633C4(14);
            }
            if (i3 == 35) {
                return m62653X3(14);
            }
            m62156m2(i3, "was expecting a colon to separate field name and value");
        }
        int i4 = this.f69559t;
        if (i4 >= this.f69560u) {
            this.f69849d0 = 12;
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this.f69576f = jsonToken;
            return jsonToken;
        }
        int iM62660p4 = this.f69836l0[i4];
        this.f69559t = i4 + 1;
        if (iM62660p4 <= 32 && (iM62660p4 = m62660p4(iM62660p4)) <= 0) {
            this.f69849d0 = 12;
            return this.f69576f;
        }
        m62712z3();
        if (iM62660p4 == 34) {
            return m62667D4();
        }
        if (iM62660p4 == 35) {
            return m62653X3(12);
        }
        if (iM62660p4 == 45) {
            return m62690y4();
        }
        if (iM62660p4 == 91) {
            return m62710x3();
        }
        if (iM62660p4 == 102) {
            return m62687t4();
        }
        if (iM62660p4 == 110) {
            return m62691z4();
        }
        if (iM62660p4 == 116) {
            return m62668E4();
        }
        if (iM62660p4 == 123) {
            return m62711y3();
        }
        switch (iM62660p4) {
            case 47:
                return m62633C4(12);
            case 48:
                return m62665A4();
            case 49:
            case 50:
            case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
            case IronSourceConstants.SET_USER_ID /* 52 */:
            case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
            case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
            case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
            case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
            case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                return m62666B4(iM62660p4);
            default:
                return m62669F4(false, iM62660p4);
        }
    }

    /* JADX INFO: renamed from: J3 */
    private final int m62643J3(int i3, int i4) {
        if ((i4 & PsExtractor.AUDIO_STREAM) != 128) {
            m62709w3(i4 & 255, this.f69559t);
        }
        return ((i3 & 31) << 6) | (i4 & 63);
    }

    /* JADX INFO: renamed from: J4 */
    private final JsonToken m62644J4(int i3) {
        if (i3 <= 32 && (i3 = m62660p4(i3)) <= 0) {
            this.f69849d0 = 13;
            return this.f69576f;
        }
        if (i3 != 44) {
            if (i3 == 93) {
                return m62697j3();
            }
            if (i3 == 125) {
                return m62698k3();
            }
            if (i3 == 47) {
                return m62633C4(13);
            }
            if (i3 == 35) {
                return m62653X3(13);
            }
            m62156m2(i3, "was expecting comma to separate " + this.f69540B.m62065j() + " entries");
        }
        this.f69540B.m62359p();
        int i4 = this.f69559t;
        if (i4 >= this.f69560u) {
            this.f69849d0 = 15;
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this.f69576f = jsonToken;
            return jsonToken;
        }
        int iM62660p4 = this.f69836l0[i4];
        this.f69559t = i4 + 1;
        if (iM62660p4 <= 32 && (iM62660p4 = m62660p4(iM62660p4)) <= 0) {
            this.f69849d0 = 15;
            return this.f69576f;
        }
        m62712z3();
        if (iM62660p4 == 34) {
            return m62667D4();
        }
        if (iM62660p4 == 35) {
            return m62653X3(15);
        }
        if (iM62660p4 == 45) {
            return m62690y4();
        }
        if (iM62660p4 == 91) {
            return m62710x3();
        }
        if (iM62660p4 != 93) {
            if (iM62660p4 == 102) {
                return m62687t4();
            }
            if (iM62660p4 == 110) {
                return m62691z4();
            }
            if (iM62660p4 == 116) {
                return m62668E4();
            }
            if (iM62660p4 == 123) {
                return m62711y3();
            }
            if (iM62660p4 != 125) {
                switch (iM62660p4) {
                    case 47:
                        return m62633C4(15);
                    case 48:
                        return m62665A4();
                    case 49:
                    case 50:
                    case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                    case IronSourceConstants.SET_USER_ID /* 52 */:
                    case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                    case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                    case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                    case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                        return m62666B4(iM62660p4);
                }
            }
            if ((this.f69429b & f69827m0) != 0) {
                return m62698k3();
            }
        } else if ((this.f69429b & f69827m0) != 0) {
            return m62697j3();
        }
        return m62669F4(true, iM62660p4);
    }

    /* JADX INFO: renamed from: K3 */
    private final int m62645K3(int i3, int i4, int i5) {
        int i6 = i3 & 15;
        if ((i4 & PsExtractor.AUDIO_STREAM) != 128) {
            m62709w3(i4 & 255, this.f69559t);
        }
        int i7 = (i6 << 6) | (i4 & 63);
        if ((i5 & PsExtractor.AUDIO_STREAM) != 128) {
            m62709w3(i5 & 255, this.f69559t);
        }
        return (i7 << 6) | (i5 & 63);
    }

    /* JADX INFO: renamed from: L3 */
    private final int m62646L3(int i3, int i4, int i5, int i6) {
        if ((i4 & PsExtractor.AUDIO_STREAM) != 128) {
            m62709w3(i4 & 255, this.f69559t);
        }
        int i7 = ((i3 & 7) << 6) | (i4 & 63);
        if ((i5 & PsExtractor.AUDIO_STREAM) != 128) {
            m62709w3(i5 & 255, this.f69559t);
        }
        int i8 = (i7 << 6) | (i5 & 63);
        if ((i6 & PsExtractor.AUDIO_STREAM) != 128) {
            m62709w3(i6 & 255, this.f69559t);
        }
        return ((i8 << 6) | (i6 & 63)) - 65536;
    }

    /* JADX INFO: renamed from: M3 */
    private final String m62647M3() {
        byte[] bArr = this.f69836l0;
        int[] iArr = f69835u0;
        int i3 = this.f69559t;
        int i4 = i3 + 1;
        int i5 = bArr[i3] & 255;
        if (iArr[i5] != 0) {
            if (i5 != 34) {
                return null;
            }
            this.f69559t = i4;
            return "";
        }
        int i6 = i3 + 2;
        int i7 = bArr[i4] & 255;
        if (iArr[i7] != 0) {
            if (i7 != 34) {
                return null;
            }
            this.f69559t = i6;
            return m62701n3(i5, 1);
        }
        int i8 = i7 | (i5 << 8);
        int i9 = i3 + 3;
        int i10 = bArr[i6] & 255;
        if (iArr[i10] != 0) {
            if (i10 != 34) {
                return null;
            }
            this.f69559t = i9;
            return m62701n3(i8, 2);
        }
        int i11 = (i8 << 8) | i10;
        int i12 = i3 + 4;
        int i13 = bArr[i9] & 255;
        if (iArr[i13] != 0) {
            if (i13 != 34) {
                return null;
            }
            this.f69559t = i12;
            return m62701n3(i11, 3);
        }
        int i14 = (i11 << 8) | i13;
        int i15 = i3 + 5;
        int i16 = bArr[i12] & 255;
        if (iArr[i16] == 0) {
            this.f69842W = i14;
            return m62658m4(i15, i16);
        }
        if (i16 != 34) {
            return null;
        }
        this.f69559t = i15;
        return m62701n3(i14, 4);
    }

    /* JADX INFO: renamed from: N3 */
    private JsonToken m62648N3(int i3, int i4, int i5) {
        int[] iArrM62107b3 = this.f69840U;
        int[] iArr = f69835u0;
        while (true) {
            int i6 = this.f69559t;
            if (i6 >= this.f69560u) {
                this.f69841V = i3;
                this.f69843X = i4;
                this.f69844Y = i5;
                this.f69849d0 = 9;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this.f69576f = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this.f69836l0;
            this.f69559t = i6 + 1;
            int iM62634D3 = bArr[i6] & 255;
            if (iM62634D3 == 39) {
                if (i5 > 0) {
                    if (i3 >= iArrM62107b3.length) {
                        iArrM62107b3 = ParserBase.m62107b3(iArrM62107b3, iArrM62107b3.length);
                        this.f69840U = iArrM62107b3;
                    }
                    iArrM62107b3[i3] = NonBlockingJsonParserBase.m62692s3(i4, i5);
                    i3++;
                } else if (i3 == 0) {
                    return m62700m3("");
                }
                String strM62749z = this.f69839T.m62749z(iArrM62107b3, i3);
                if (strM62749z == null) {
                    strM62749z = m62696i3(iArrM62107b3, i3, i5);
                }
                return m62700m3(strM62749z);
            }
            if (iM62634D3 != 34 && iArr[iM62634D3] != 0) {
                if (iM62634D3 != 92) {
                    m62122P2(iM62634D3, "name");
                } else {
                    iM62634D3 = m62634D3();
                    if (iM62634D3 < 0) {
                        this.f69849d0 = 8;
                        this.f69850e0 = 9;
                        this.f69841V = i3;
                        this.f69843X = i4;
                        this.f69844Y = i5;
                        JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
                        this.f69576f = jsonToken2;
                        return jsonToken2;
                    }
                }
                if (iM62634D3 > 127) {
                    int i7 = 0;
                    if (i5 >= 4) {
                        if (i3 >= iArrM62107b3.length) {
                            iArrM62107b3 = ParserBase.m62107b3(iArrM62107b3, iArrM62107b3.length);
                            this.f69840U = iArrM62107b3;
                        }
                        iArrM62107b3[i3] = i4;
                        i3++;
                        i4 = 0;
                        i5 = 0;
                    }
                    if (iM62634D3 < 2048) {
                        i4 = (i4 << 8) | (iM62634D3 >> 6) | PsExtractor.AUDIO_STREAM;
                        i5++;
                    } else {
                        int i8 = (i4 << 8) | (iM62634D3 >> 12) | 224;
                        int i9 = i5 + 1;
                        if (i9 >= 4) {
                            if (i3 >= iArrM62107b3.length) {
                                iArrM62107b3 = ParserBase.m62107b3(iArrM62107b3, iArrM62107b3.length);
                                this.f69840U = iArrM62107b3;
                            }
                            iArrM62107b3[i3] = i8;
                            i3++;
                            i9 = 0;
                        } else {
                            i7 = i8;
                        }
                        i4 = (i7 << 8) | ((iM62634D3 >> 6) & 63) | 128;
                        i5 = i9 + 1;
                    }
                    iM62634D3 = (iM62634D3 & 63) | 128;
                }
            }
            if (i5 < 4) {
                i5++;
                i4 = (i4 << 8) | iM62634D3;
            } else {
                if (i3 >= iArrM62107b3.length) {
                    iArrM62107b3 = ParserBase.m62107b3(iArrM62107b3, iArrM62107b3.length);
                    this.f69840U = iArrM62107b3;
                }
                iArrM62107b3[i3] = i4;
                i3++;
                i4 = iM62634D3;
                i5 = 1;
            }
        }
    }

    /* JADX INFO: renamed from: O3 */
    private final JsonToken m62649O3() {
        int[] iArr = f69834t0;
        byte[] bArr = this.f69836l0;
        char[] cArrM62841r = this.f69542D.m62841r();
        int iM62843t = this.f69542D.m62843t();
        int i3 = this.f69559t;
        int i4 = this.f69560u - 5;
        while (i3 < this.f69560u) {
            int i5 = 0;
            if (iM62843t >= cArrM62841r.length) {
                cArrM62841r = this.f69542D.m62840p();
                iM62843t = 0;
            }
            int iMin = Math.min(this.f69560u, (cArrM62841r.length - iM62843t) + i3);
            while (i3 < iMin) {
                int i6 = i3 + 1;
                int iM62635E3 = bArr[i3] & 255;
                int i7 = iArr[iM62635E3];
                if (i7 != 0 && iM62635E3 != 34) {
                    if (i6 < i4) {
                        if (i7 == 1) {
                            this.f69559t = i6;
                            iM62635E3 = m62635E3();
                            i3 = this.f69559t;
                        } else if (i7 == 2) {
                            i3 += 2;
                            iM62635E3 = m62643J3(iM62635E3, this.f69836l0[i6]);
                        } else if (i7 == 3) {
                            byte[] bArr2 = this.f69836l0;
                            int i8 = i3 + 2;
                            i3 += 3;
                            iM62635E3 = m62645K3(iM62635E3, bArr2[i6], bArr2[i8]);
                        } else if (i7 != 4) {
                            if (iM62635E3 < 32) {
                                m62122P2(iM62635E3, "string value");
                            } else {
                                m62706t3(iM62635E3);
                            }
                            i3 = i6;
                        } else {
                            byte[] bArr3 = this.f69836l0;
                            byte b3 = bArr3[i6];
                            int i9 = i3 + 3;
                            byte b4 = bArr3[i3 + 2];
                            i3 += 4;
                            int iM62646L3 = m62646L3(iM62635E3, b3, b4, bArr3[i9]);
                            int i10 = iM62843t + 1;
                            cArrM62841r[iM62843t] = (char) ((iM62646L3 >> 10) | 55296);
                            if (i10 >= cArrM62841r.length) {
                                cArrM62841r = this.f69542D.m62840p();
                                iM62843t = 0;
                            } else {
                                iM62843t = i10;
                            }
                            iM62635E3 = (iM62646L3 & 1023) | Utf8.LOG_SURROGATE_HEADER;
                        }
                        if (iM62843t >= cArrM62841r.length) {
                            cArrM62841r = this.f69542D.m62840p();
                        } else {
                            i5 = iM62843t;
                        }
                        iM62843t = i5 + 1;
                        cArrM62841r[i5] = (char) iM62635E3;
                        break;
                    }
                    this.f69559t = i6;
                    this.f69542D.m62827E(iM62843t);
                    if (m62637G3(iM62635E3, iArr[iM62635E3], i6 < this.f69560u)) {
                        cArrM62841r = this.f69542D.m62841r();
                        iM62843t = this.f69542D.m62843t();
                        i3 = this.f69559t;
                        break;
                    }
                    this.f69850e0 = 45;
                    JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                    this.f69576f = jsonToken;
                    return jsonToken;
                }
                if (iM62635E3 == 39) {
                    this.f69559t = i6;
                    this.f69542D.m62827E(iM62843t);
                    return m62693A3(JsonToken.VALUE_STRING);
                }
                cArrM62841r[iM62843t] = (char) iM62635E3;
                iM62843t++;
                i3 = i6;
            }
        }
        this.f69559t = i3;
        this.f69849d0 = 45;
        this.f69542D.m62827E(iM62843t);
        JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
        this.f69576f = jsonToken2;
        return jsonToken2;
    }

    /* JADX INFO: renamed from: P3 */
    private final JsonToken m62650P3(int i3) throws JsonParseException {
        while (true) {
            int i4 = this.f69559t;
            if (i4 >= this.f69560u) {
                this.f69843X = i3;
                this.f69849d0 = 1;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this.f69576f = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this.f69836l0;
            this.f69559t = i4 + 1;
            int i5 = bArr[i4] & 255;
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 == 3) {
                        this.f69561v -= 3;
                        return m62662s4(i5);
                    }
                } else if (i5 != 191) {
                    m62149b2("Unexpected byte 0x%02x following 0xEF 0xBB; should get 0xBF as third byte of UTF-8 BOM", Integer.valueOf(i5));
                }
            } else if (i5 != 187) {
                m62149b2("Unexpected byte 0x%02x following 0xEF; should get 0xBB as second byte UTF-8 BOM", Integer.valueOf(i5));
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: Q3 */
    private final JsonToken m62651Q3(int i3, boolean z2) {
        while (true) {
            int i4 = this.f69559t;
            if (i4 >= this.f69560u) {
                this.f69849d0 = z2 ? 52 : 53;
                this.f69843X = i3;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this.f69576f = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this.f69836l0;
            int i5 = i4 + 1;
            this.f69559t = i5;
            int i6 = bArr[i4] & 255;
            if (i6 < 32) {
                if (i6 == 10) {
                    this.f69562w++;
                    this.f69563x = i5;
                } else if (i6 == 13) {
                    this.f69854i0++;
                    this.f69563x = i5;
                } else if (i6 != 9) {
                    m62158o2(i6);
                }
            } else if (i6 == 42) {
                z2 = true;
            } else if (i6 == 47 && z2) {
                return m62661q4(i3);
            }
            z2 = false;
        }
    }

    /* JADX INFO: renamed from: R3 */
    private final JsonToken m62652R3(int i3) {
        while (true) {
            int i4 = this.f69559t;
            if (i4 >= this.f69560u) {
                this.f69849d0 = 54;
                this.f69843X = i3;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this.f69576f = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this.f69836l0;
            int i5 = i4 + 1;
            this.f69559t = i5;
            int i6 = bArr[i4] & 255;
            if (i6 < 32) {
                if (i6 == 10) {
                    this.f69562w++;
                    this.f69563x = i5;
                } else if (i6 == 13) {
                    this.f69854i0++;
                    this.f69563x = i5;
                } else if (i6 != 9) {
                    m62158o2(i6);
                }
                return m62661q4(i3);
            }
        }
    }

    /* JADX INFO: renamed from: X3 */
    private final JsonToken m62653X3(int i3) {
        if ((this.f69429b & f69833s0) == 0) {
            m62156m2(35, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_YAML_COMMENTS' not enabled for parser)");
        }
        while (true) {
            int i4 = this.f69559t;
            if (i4 >= this.f69560u) {
                this.f69849d0 = 55;
                this.f69843X = i3;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this.f69576f = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this.f69836l0;
            int i5 = i4 + 1;
            this.f69559t = i5;
            int i6 = bArr[i4] & 255;
            if (i6 < 32) {
                if (i6 == 10) {
                    this.f69562w++;
                    this.f69563x = i5;
                } else if (i6 == 13) {
                    this.f69854i0++;
                    this.f69563x = i5;
                } else if (i6 != 9) {
                    m62158o2(i6);
                }
                return m62661q4(i3);
            }
        }
    }

    /* JADX INFO: renamed from: g4 */
    private final JsonToken m62654g4() {
        int[] iArr = f69834t0;
        byte[] bArr = this.f69836l0;
        char[] cArrM62841r = this.f69542D.m62841r();
        int iM62843t = this.f69542D.m62843t();
        int i3 = this.f69559t;
        int i4 = this.f69560u - 5;
        while (i3 < this.f69560u) {
            int i5 = 0;
            if (iM62843t >= cArrM62841r.length) {
                cArrM62841r = this.f69542D.m62840p();
                iM62843t = 0;
            }
            int iMin = Math.min(this.f69560u, (cArrM62841r.length - iM62843t) + i3);
            while (i3 < iMin) {
                int i6 = i3 + 1;
                int iM62635E3 = bArr[i3] & 255;
                int i7 = iArr[iM62635E3];
                if (i7 != 0) {
                    if (iM62635E3 != 34) {
                        if (i6 < i4) {
                            if (i7 == 1) {
                                this.f69559t = i6;
                                iM62635E3 = m62635E3();
                                i3 = this.f69559t;
                            } else if (i7 == 2) {
                                i3 += 2;
                                iM62635E3 = m62643J3(iM62635E3, this.f69836l0[i6]);
                            } else if (i7 == 3) {
                                byte[] bArr2 = this.f69836l0;
                                int i8 = i3 + 2;
                                i3 += 3;
                                iM62635E3 = m62645K3(iM62635E3, bArr2[i6], bArr2[i8]);
                            } else if (i7 != 4) {
                                if (iM62635E3 < 32) {
                                    m62122P2(iM62635E3, "string value");
                                } else {
                                    m62706t3(iM62635E3);
                                }
                                i3 = i6;
                            } else {
                                byte[] bArr3 = this.f69836l0;
                                byte b3 = bArr3[i6];
                                int i9 = i3 + 3;
                                byte b4 = bArr3[i3 + 2];
                                i3 += 4;
                                int iM62646L3 = m62646L3(iM62635E3, b3, b4, bArr3[i9]);
                                int i10 = iM62843t + 1;
                                cArrM62841r[iM62843t] = (char) ((iM62646L3 >> 10) | 55296);
                                if (i10 >= cArrM62841r.length) {
                                    cArrM62841r = this.f69542D.m62840p();
                                    iM62843t = 0;
                                } else {
                                    iM62843t = i10;
                                }
                                iM62635E3 = (iM62646L3 & 1023) | Utf8.LOG_SURROGATE_HEADER;
                            }
                            if (iM62843t >= cArrM62841r.length) {
                                cArrM62841r = this.f69542D.m62840p();
                            } else {
                                i5 = iM62843t;
                            }
                            iM62843t = i5 + 1;
                            cArrM62841r[i5] = (char) iM62635E3;
                            break;
                        }
                        this.f69559t = i6;
                        this.f69542D.m62827E(iM62843t);
                        if (m62637G3(iM62635E3, iArr[iM62635E3], i6 < this.f69560u)) {
                            cArrM62841r = this.f69542D.m62841r();
                            iM62843t = this.f69542D.m62843t();
                            i3 = this.f69559t;
                            break;
                        }
                        this.f69850e0 = 40;
                        JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                        this.f69576f = jsonToken;
                        return jsonToken;
                    }
                    this.f69559t = i6;
                    this.f69542D.m62827E(iM62843t);
                    return m62693A3(JsonToken.VALUE_STRING);
                }
                cArrM62841r[iM62843t] = (char) iM62635E3;
                iM62843t++;
                i3 = i6;
            }
        }
        this.f69559t = i3;
        this.f69849d0 = 40;
        this.f69542D.m62827E(iM62843t);
        JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
        this.f69576f = jsonToken2;
        return jsonToken2;
    }

    /* JADX INFO: renamed from: j4 */
    private JsonToken m62655j4(int i3, int i4, int i5) {
        int[] iArrM62107b3 = this.f69840U;
        int[] iArrM62232k = CharTypes.m62232k();
        while (true) {
            int i6 = this.f69559t;
            if (i6 >= this.f69560u) {
                this.f69841V = i3;
                this.f69843X = i4;
                this.f69844Y = i5;
                this.f69849d0 = 10;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this.f69576f = jsonToken;
                return jsonToken;
            }
            int i7 = this.f69836l0[i6] & 255;
            if (iArrM62232k[i7] != 0) {
                if (i5 > 0) {
                    if (i3 >= iArrM62107b3.length) {
                        iArrM62107b3 = ParserBase.m62107b3(iArrM62107b3, iArrM62107b3.length);
                        this.f69840U = iArrM62107b3;
                    }
                    iArrM62107b3[i3] = i4;
                    i3++;
                }
                String strM62749z = this.f69839T.m62749z(iArrM62107b3, i3);
                if (strM62749z == null) {
                    strM62749z = m62696i3(iArrM62107b3, i3, i5);
                }
                return m62700m3(strM62749z);
            }
            this.f69559t = i6 + 1;
            if (i5 < 4) {
                i5++;
                i4 = (i4 << 8) | i7;
            } else {
                if (i3 >= iArrM62107b3.length) {
                    iArrM62107b3 = ParserBase.m62107b3(iArrM62107b3, iArrM62107b3.length);
                    this.f69840U = iArrM62107b3;
                }
                iArrM62107b3[i3] = i4;
                i3++;
                i4 = i7;
                i5 = 1;
            }
        }
    }

    /* JADX INFO: renamed from: k4 */
    private JsonToken m62656k4(int i3) {
        if (i3 != 35) {
            if (i3 != 39) {
                if (i3 == 47) {
                    return m62633C4(4);
                }
                if (i3 == 93) {
                    return m62697j3();
                }
            } else if ((this.f69429b & f69830p0) != 0) {
                return m62648N3(0, 0, 0);
            }
        } else if ((this.f69429b & f69833s0) != 0) {
            return m62653X3(4);
        }
        if ((this.f69429b & f69831q0) == 0) {
            m62156m2((char) i3, "was expecting double-quote to start field name");
        }
        if (CharTypes.m62232k()[i3] != 0) {
            m62156m2(i3, "was expecting either valid name character (for unquoted name) or double-quote (for quoted) to start field name");
        }
        return m62655j4(0, i3, 1);
    }

    /* JADX INFO: renamed from: l4 */
    private final JsonToken m62657l4(int i3, int i4, int i5) {
        int i6;
        int[] iArrM62107b3 = this.f69840U;
        int[] iArr = f69835u0;
        while (true) {
            int i7 = this.f69559t;
            if (i7 >= this.f69560u) {
                this.f69841V = i3;
                this.f69843X = i4;
                this.f69844Y = i5;
                this.f69849d0 = 7;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this.f69576f = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this.f69836l0;
            this.f69559t = i7 + 1;
            int iM62634D3 = bArr[i7] & 255;
            if (iArr[iM62634D3] == 0) {
                if (i5 < 4) {
                    i5++;
                    i4 = (i4 << 8) | iM62634D3;
                } else {
                    if (i3 >= iArrM62107b3.length) {
                        int[] iArrM62107b4 = ParserBase.m62107b3(iArrM62107b3, iArrM62107b3.length);
                        this.f69840U = iArrM62107b4;
                        iArrM62107b3 = iArrM62107b4;
                    }
                    i6 = i3 + 1;
                    iArrM62107b3[i3] = i4;
                    i3 = i6;
                    i4 = iM62634D3;
                    i5 = 1;
                }
            } else {
                if (iM62634D3 == 34) {
                    if (i5 > 0) {
                        if (i3 >= iArrM62107b3.length) {
                            iArrM62107b3 = ParserBase.m62107b3(iArrM62107b3, iArrM62107b3.length);
                            this.f69840U = iArrM62107b3;
                        }
                        iArrM62107b3[i3] = NonBlockingJsonParserBase.m62692s3(i4, i5);
                        i3++;
                    } else if (i3 == 0) {
                        return m62700m3("");
                    }
                    String strM62749z = this.f69839T.m62749z(iArrM62107b3, i3);
                    if (strM62749z == null) {
                        strM62749z = m62696i3(iArrM62107b3, i3, i5);
                    }
                    return m62700m3(strM62749z);
                }
                if (iM62634D3 != 92) {
                    m62122P2(iM62634D3, "name");
                } else {
                    iM62634D3 = m62634D3();
                    if (iM62634D3 < 0) {
                        this.f69849d0 = 8;
                        this.f69850e0 = 7;
                        this.f69841V = i3;
                        this.f69843X = i4;
                        this.f69844Y = i5;
                        JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
                        this.f69576f = jsonToken2;
                        return jsonToken2;
                    }
                }
                if (i3 >= iArrM62107b3.length) {
                    iArrM62107b3 = ParserBase.m62107b3(iArrM62107b3, iArrM62107b3.length);
                    this.f69840U = iArrM62107b3;
                }
                if (iM62634D3 > 127) {
                    int i8 = 0;
                    if (i5 >= 4) {
                        iArrM62107b3[i3] = i4;
                        i3++;
                        i4 = 0;
                        i5 = 0;
                    }
                    if (iM62634D3 < 2048) {
                        i4 = (i4 << 8) | (iM62634D3 >> 6) | PsExtractor.AUDIO_STREAM;
                        i5++;
                    } else {
                        int i9 = (i4 << 8) | (iM62634D3 >> 12) | 224;
                        int i10 = i5 + 1;
                        if (i10 >= 4) {
                            iArrM62107b3[i3] = i9;
                            i3++;
                            i10 = 0;
                        } else {
                            i8 = i9;
                        }
                        i4 = (i8 << 8) | ((iM62634D3 >> 6) & 63) | 128;
                        i5 = i10 + 1;
                    }
                    iM62634D3 = (iM62634D3 & 63) | 128;
                }
                if (i5 < 4) {
                    i5++;
                    i4 = (i4 << 8) | iM62634D3;
                } else {
                    i6 = i3 + 1;
                    iArrM62107b3[i3] = i4;
                    i3 = i6;
                    i4 = iM62634D3;
                    i5 = 1;
                }
            }
        }
    }

    /* JADX INFO: renamed from: m4 */
    private final String m62658m4(int i3, int i4) {
        byte[] bArr = this.f69836l0;
        int[] iArr = f69835u0;
        int i5 = i3 + 1;
        int i6 = bArr[i3] & 255;
        if (iArr[i6] != 0) {
            if (i6 != 34) {
                return null;
            }
            this.f69559t = i5;
            return m62702o3(this.f69842W, i4, 1);
        }
        int i7 = (i4 << 8) | i6;
        int i8 = i3 + 2;
        int i9 = bArr[i5] & 255;
        if (iArr[i9] != 0) {
            if (i9 != 34) {
                return null;
            }
            this.f69559t = i8;
            return m62702o3(this.f69842W, i7, 2);
        }
        int i10 = (i7 << 8) | i9;
        int i11 = i3 + 3;
        int i12 = bArr[i8] & 255;
        if (iArr[i12] != 0) {
            if (i12 != 34) {
                return null;
            }
            this.f69559t = i11;
            return m62702o3(this.f69842W, i10, 3);
        }
        int i13 = (i10 << 8) | i12;
        int i14 = i3 + 4;
        int i15 = bArr[i11] & 255;
        if (iArr[i15] == 0) {
            return m62659n4(i14, i15, i13);
        }
        if (i15 != 34) {
            return null;
        }
        this.f69559t = i14;
        return m62702o3(this.f69842W, i13, 4);
    }

    /* JADX INFO: renamed from: n4 */
    private final String m62659n4(int i3, int i4, int i5) {
        byte[] bArr = this.f69836l0;
        int[] iArr = f69835u0;
        int i6 = i3 + 1;
        int i7 = bArr[i3] & 255;
        if (iArr[i7] != 0) {
            if (i7 != 34) {
                return null;
            }
            this.f69559t = i6;
            return m62703p3(this.f69842W, i5, i4, 1);
        }
        int i8 = (i4 << 8) | i7;
        int i9 = i3 + 2;
        int i10 = bArr[i6] & 255;
        if (iArr[i10] != 0) {
            if (i10 != 34) {
                return null;
            }
            this.f69559t = i9;
            return m62703p3(this.f69842W, i5, i8, 2);
        }
        int i11 = (i8 << 8) | i10;
        int i12 = i3 + 3;
        int i13 = bArr[i9] & 255;
        if (iArr[i13] != 0) {
            if (i13 != 34) {
                return null;
            }
            this.f69559t = i12;
            return m62703p3(this.f69842W, i5, i11, 3);
        }
        int i14 = (i11 << 8) | i13;
        int i15 = i3 + 4;
        if ((bArr[i12] & 255) != 34) {
            return null;
        }
        this.f69559t = i15;
        return m62703p3(this.f69842W, i5, i14, 4);
    }

    /* JADX INFO: renamed from: p4 */
    private final int m62660p4(int i3) {
        do {
            if (i3 != 32) {
                if (i3 == 10) {
                    this.f69562w++;
                    this.f69563x = this.f69559t;
                } else if (i3 == 13) {
                    this.f69854i0++;
                    this.f69563x = this.f69559t;
                } else if (i3 != 9) {
                    m62158o2(i3);
                }
            }
            int i4 = this.f69559t;
            if (i4 >= this.f69560u) {
                this.f69576f = JsonToken.NOT_AVAILABLE;
                return 0;
            }
            byte[] bArr = this.f69836l0;
            this.f69559t = i4 + 1;
            i3 = bArr[i4] & 255;
        } while (i3 <= 32);
        return i3;
    }

    /* JADX INFO: renamed from: q4 */
    private final JsonToken m62661q4(int i3) {
        int i4 = this.f69559t;
        if (i4 >= this.f69560u) {
            this.f69849d0 = i3;
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this.f69576f = jsonToken;
            return jsonToken;
        }
        byte[] bArr = this.f69836l0;
        this.f69559t = i4 + 1;
        int i5 = bArr[i4] & 255;
        if (i3 == 4) {
            return m62663u4(i5);
        }
        if (i3 == 5) {
            return m62664v4(i5);
        }
        switch (i3) {
            case 12:
                return m62638G4(i5);
            case 13:
                return m62644J4(i5);
            case 14:
                return m62642I4(i5);
            case 15:
                return m62640H4(i5);
            default:
                VersionUtil.m62855c();
                return null;
        }
    }

    /* JADX INFO: renamed from: s4 */
    private final JsonToken m62662s4(int i3) {
        int i4 = i3 & 255;
        if (i4 == 239 && this.f69849d0 != 1) {
            return m62650P3(1);
        }
        while (i4 <= 32) {
            if (i4 != 32) {
                if (i4 == 10) {
                    this.f69562w++;
                    this.f69563x = this.f69559t;
                } else if (i4 == 13) {
                    this.f69854i0++;
                    this.f69563x = this.f69559t;
                } else if (i4 != 9) {
                    m62158o2(i4);
                }
            }
            int i5 = this.f69559t;
            if (i5 >= this.f69560u) {
                this.f69849d0 = 3;
                if (this.f69558s) {
                    return null;
                }
                return this.f69851f0 ? m62699l3() : JsonToken.NOT_AVAILABLE;
            }
            byte[] bArr = this.f69836l0;
            this.f69559t = i5 + 1;
            i4 = bArr[i5] & 255;
        }
        return m62638G4(i4);
    }

    /* JADX INFO: renamed from: u4 */
    private final JsonToken m62663u4(int i3) {
        String strM62647M3;
        if (i3 <= 32 && (i3 = m62660p4(i3)) <= 0) {
            this.f69849d0 = 4;
            return this.f69576f;
        }
        m62712z3();
        if (i3 != 34) {
            return i3 == 125 ? m62698k3() : m62656k4(i3);
        }
        return (this.f69559t + 13 > this.f69560u || (strM62647M3 = m62647M3()) == null) ? m62657l4(0, 0, 0) : m62700m3(strM62647M3);
    }

    /* JADX INFO: renamed from: v4 */
    private final JsonToken m62664v4(int i3) {
        String strM62647M3;
        if (i3 <= 32 && (i3 = m62660p4(i3)) <= 0) {
            this.f69849d0 = 5;
            return this.f69576f;
        }
        if (i3 != 44) {
            if (i3 == 125) {
                return m62698k3();
            }
            if (i3 == 35) {
                return m62653X3(5);
            }
            if (i3 == 47) {
                return m62633C4(5);
            }
            m62156m2(i3, "was expecting comma to separate " + this.f69540B.m62065j() + " entries");
        }
        int i4 = this.f69559t;
        if (i4 >= this.f69560u) {
            this.f69849d0 = 4;
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this.f69576f = jsonToken;
            return jsonToken;
        }
        int iM62660p4 = this.f69836l0[i4];
        this.f69559t = i4 + 1;
        if (iM62660p4 <= 32 && (iM62660p4 = m62660p4(iM62660p4)) <= 0) {
            this.f69849d0 = 4;
            return this.f69576f;
        }
        m62712z3();
        if (iM62660p4 != 34) {
            return (iM62660p4 != 125 || (this.f69429b & f69827m0) == 0) ? m62656k4(iM62660p4) : m62698k3();
        }
        return (this.f69559t + 13 > this.f69560u || (strM62647M3 = m62647M3()) == null) ? m62657l4(0, 0, 0) : m62700m3(strM62647M3);
    }

    /* JADX INFO: renamed from: A4 */
    protected JsonToken m62665A4() {
        int i3 = this.f69559t;
        if (i3 >= this.f69560u) {
            this.f69849d0 = 24;
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this.f69576f = jsonToken;
            return jsonToken;
        }
        int i4 = i3 + 1;
        int i5 = this.f69836l0[i3] & 255;
        if (i5 < 48) {
            if (i5 == 46) {
                this.f69559t = i4;
                this.f69554P = 1;
                char[] cArrM62838m = this.f69542D.m62838m();
                cArrM62838m[0] = '0';
                return m62688w4(cArrM62838m, 1, i5);
            }
        } else {
            if (i5 <= 57) {
                return m62681e4();
            }
            if (i5 == 101 || i5 == 69) {
                this.f69559t = i4;
                this.f69554P = 1;
                char[] cArrM62838m2 = this.f69542D.m62838m();
                cArrM62838m2[0] = '0';
                return m62688w4(cArrM62838m2, 1, i5);
            }
            if (i5 != 93 && i5 != 125) {
                m62167x2(i5, "expected digit (0-9), decimal point (.) or exponent indicator (e/E) to follow '0'");
            }
        }
        return m62694B3(0, "0");
    }

    /* JADX INFO: renamed from: B4 */
    protected JsonToken m62666B4(int i3) {
        this.f69553O = false;
        char[] cArrM62838m = this.f69542D.m62838m();
        cArrM62838m[0] = (char) i3;
        int i4 = this.f69559t;
        if (i4 >= this.f69560u) {
            this.f69849d0 = 26;
            this.f69542D.m62827E(1);
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this.f69576f = jsonToken;
            return jsonToken;
        }
        int i5 = this.f69836l0[i4] & 255;
        int i6 = 1;
        while (i5 >= 48) {
            if (i5 > 57) {
                if (i5 == 101 || i5 == 69) {
                    this.f69554P = i6;
                    this.f69559t++;
                    return m62688w4(cArrM62838m, i6, i5);
                }
                this.f69554P = i6;
                this.f69542D.m62827E(i6);
                return m62693A3(JsonToken.VALUE_NUMBER_INT);
            }
            if (i6 >= cArrM62838m.length) {
                cArrM62838m = this.f69542D.m62839o();
            }
            int i7 = i6 + 1;
            cArrM62838m[i6] = (char) i5;
            int i8 = this.f69559t + 1;
            this.f69559t = i8;
            if (i8 >= this.f69560u) {
                this.f69849d0 = 26;
                this.f69542D.m62827E(i7);
                JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
                this.f69576f = jsonToken2;
                return jsonToken2;
            }
            i5 = this.f69836l0[i8] & 255;
            i6 = i7;
        }
        if (i5 == 46) {
            this.f69554P = i6;
            this.f69559t++;
            return m62688w4(cArrM62838m, i6, i5);
        }
        this.f69554P = i6;
        this.f69542D.m62827E(i6);
        return m62693A3(JsonToken.VALUE_NUMBER_INT);
    }

    @Override // com.fasterxml.jackson.core.base.ParserBase
    /* JADX INFO: renamed from: D2 */
    protected char mo62111D2() {
        VersionUtil.m62855c();
        return ' ';
    }

    /* JADX INFO: renamed from: D4 */
    protected JsonToken m62667D4() {
        int i3 = this.f69559t;
        char[] cArrM62838m = this.f69542D.m62838m();
        int[] iArr = f69834t0;
        int iMin = Math.min(this.f69560u, cArrM62838m.length + i3);
        byte[] bArr = this.f69836l0;
        int i4 = 0;
        while (i3 < iMin) {
            int i5 = bArr[i3] & 255;
            if (iArr[i5] != 0) {
                if (i5 != 34) {
                    break;
                }
                this.f69559t = i3 + 1;
                this.f69542D.m62827E(i4);
                return m62693A3(JsonToken.VALUE_STRING);
            }
            i3++;
            cArrM62838m[i4] = (char) i5;
            i4++;
        }
        this.f69542D.m62827E(i4);
        this.f69559t = i3;
        return m62654g4();
    }

    /* JADX INFO: renamed from: E4 */
    protected JsonToken m62668E4() {
        int i3;
        int i4 = this.f69559t;
        if (i4 + 3 < this.f69560u) {
            byte[] bArr = this.f69836l0;
            int i5 = i4 + 1;
            if (bArr[i4] == 114) {
                int i6 = i4 + 2;
                if (bArr[i5] == 117) {
                    int i7 = i4 + 3;
                    if (bArr[i6] == 101 && ((i3 = bArr[i7] & 255) < 48 || i3 == 93 || i3 == 125)) {
                        this.f69559t = i7;
                        return m62693A3(JsonToken.VALUE_TRUE);
                    }
                }
            }
        }
        this.f69849d0 = 17;
        return m62675Y3(C13781a.f101796g, 1, JsonToken.VALUE_TRUE);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x002d  */
    /* JADX INFO: renamed from: F4 */
    protected JsonToken m62669F4(boolean z2, int i3) {
        if (i3 != 39) {
            if (i3 == 73) {
                return m62677a4(1, 1);
            }
            if (i3 == 78) {
                return m62677a4(0, 1);
            }
            if (i3 != 93) {
                if (i3 != 125) {
                    if (i3 == 43) {
                        return m62677a4(2, 1);
                    }
                    if (i3 == 44) {
                        if (!this.f69540B.m62063h() && (this.f69429b & f69829o0) != 0) {
                            this.f69559t--;
                            return m62693A3(JsonToken.VALUE_NULL);
                        }
                    }
                }
            } else if (this.f69540B.m62061f()) {
                if (!this.f69540B.m62063h()) {
                    this.f69559t--;
                    return m62693A3(JsonToken.VALUE_NULL);
                }
            }
        } else if ((this.f69429b & f69830p0) != 0) {
            return m62686r4();
        }
        m62156m2(i3, "expected a valid value " + m62124R2());
        return null;
    }

    /* JADX INFO: renamed from: S3 */
    protected JsonToken m62670S3() {
        do {
            int i3 = this.f69559t;
            if (i3 >= this.f69560u) {
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this.f69576f = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this.f69836l0;
            this.f69559t = i3 + 1;
            char c3 = (char) bArr[i3];
            if (!Character.isJavaIdentifierPart(c3)) {
                break;
            }
            this.f69542D.m62829a(c3);
        } while (this.f69542D.m62828F() < 256);
        return m62685o4(this.f69542D.m62837l());
    }

    /* JADX INFO: renamed from: T3 */
    protected JsonToken m62671T3() {
        return m62685o4(this.f69542D.m62837l());
    }

    /* JADX INFO: renamed from: U3 */
    protected final JsonToken m62672U3() {
        int i3;
        int i4;
        int iM62636F3 = m62636F3(this.f69845Z, this.f69846a0);
        if (iM62636F3 < 0) {
            this.f69849d0 = 8;
            return JsonToken.NOT_AVAILABLE;
        }
        int i5 = this.f69841V;
        int[] iArr = this.f69840U;
        if (i5 >= iArr.length) {
            this.f69840U = ParserBase.m62107b3(iArr, 32);
        }
        int i6 = this.f69843X;
        int i7 = this.f69844Y;
        int i8 = 1;
        if (iM62636F3 > 127) {
            int i9 = 0;
            if (i7 >= 4) {
                int[] iArr2 = this.f69840U;
                int i10 = this.f69841V;
                this.f69841V = i10 + 1;
                iArr2[i10] = i6;
                i6 = 0;
                i7 = 0;
            }
            if (iM62636F3 < 2048) {
                i3 = i6 << 8;
                i4 = (iM62636F3 >> 6) | PsExtractor.AUDIO_STREAM;
            } else {
                int i11 = (i6 << 8) | (iM62636F3 >> 12) | 224;
                i7++;
                if (i7 >= 4) {
                    int[] iArr3 = this.f69840U;
                    int i12 = this.f69841V;
                    this.f69841V = i12 + 1;
                    iArr3[i12] = i11;
                    i7 = 0;
                } else {
                    i9 = i11;
                }
                i3 = i9 << 8;
                i4 = ((iM62636F3 >> 6) & 63) | 128;
            }
            i6 = i3 | i4;
            i7++;
            iM62636F3 = (iM62636F3 & 63) | 128;
        }
        if (i7 < 4) {
            i8 = 1 + i7;
            iM62636F3 |= i6 << 8;
        } else {
            int[] iArr4 = this.f69840U;
            int i13 = this.f69841V;
            this.f69841V = i13 + 1;
            iArr4[i13] = i6;
        }
        return this.f69850e0 == 9 ? m62648N3(this.f69841V, iM62636F3, i8) : m62657l4(this.f69841V, iM62636F3, i8);
    }

    /* JADX INFO: renamed from: V3 */
    protected JsonToken m62673V3(boolean z2, int i3) {
        if (z2) {
            this.f69849d0 = 32;
            if (i3 == 45 || i3 == 43) {
                this.f69542D.m62829a((char) i3);
                int i4 = this.f69559t;
                if (i4 >= this.f69560u) {
                    this.f69849d0 = 32;
                    this.f69556R = 0;
                    return JsonToken.NOT_AVAILABLE;
                }
                byte[] bArr = this.f69836l0;
                this.f69559t = i4 + 1;
                i3 = bArr[i4];
            }
        }
        char[] cArrM62841r = this.f69542D.m62841r();
        int iM62843t = this.f69542D.m62843t();
        int i5 = this.f69556R;
        while (i3 >= 48 && i3 <= 57) {
            i5++;
            if (iM62843t >= cArrM62841r.length) {
                cArrM62841r = this.f69542D.m62839o();
            }
            int i6 = iM62843t + 1;
            cArrM62841r[iM62843t] = (char) i3;
            int i7 = this.f69559t;
            if (i7 >= this.f69560u) {
                this.f69542D.m62827E(i6);
                this.f69556R = i5;
                return JsonToken.NOT_AVAILABLE;
            }
            byte[] bArr2 = this.f69836l0;
            this.f69559t = i7 + 1;
            i3 = bArr2[i7];
            iM62843t = i6;
        }
        int i8 = i3 & 255;
        if (i5 == 0) {
            m62167x2(i8, "Exponent indicator not followed by a digit");
        }
        this.f69559t--;
        this.f69542D.m62827E(iM62843t);
        this.f69556R = i5;
        return m62693A3(JsonToken.VALUE_NUMBER_FLOAT);
    }

    /* JADX INFO: renamed from: W3 */
    protected JsonToken m62674W3() {
        byte b3;
        int i3 = this.f69555Q;
        char[] cArrM62841r = this.f69542D.m62841r();
        int iM62843t = this.f69542D.m62843t();
        while (true) {
            byte[] bArr = this.f69836l0;
            int i4 = this.f69559t;
            this.f69559t = i4 + 1;
            b3 = bArr[i4];
            if (b3 < 48 || b3 > 57) {
                break;
            }
            i3++;
            if (iM62843t >= cArrM62841r.length) {
                cArrM62841r = this.f69542D.m62839o();
            }
            int i5 = iM62843t + 1;
            cArrM62841r[iM62843t] = (char) b3;
            if (this.f69559t >= this.f69560u) {
                this.f69542D.m62827E(i5);
                this.f69555Q = i3;
                return JsonToken.NOT_AVAILABLE;
            }
            iM62843t = i5;
        }
        if (i3 == 0) {
            m62167x2(b3, "Decimal point not followed by a digit");
        }
        this.f69555Q = i3;
        this.f69542D.m62827E(iM62843t);
        if (b3 != 101 && b3 != 69) {
            this.f69559t--;
            this.f69542D.m62827E(iM62843t);
            this.f69556R = 0;
            return m62693A3(JsonToken.VALUE_NUMBER_FLOAT);
        }
        this.f69542D.m62829a((char) b3);
        this.f69556R = 0;
        int i6 = this.f69559t;
        if (i6 >= this.f69560u) {
            this.f69849d0 = 31;
            return JsonToken.NOT_AVAILABLE;
        }
        this.f69849d0 = 32;
        byte[] bArr2 = this.f69836l0;
        this.f69559t = i6 + 1;
        return m62673V3(true, bArr2[i6] & 255);
    }

    /* JADX INFO: renamed from: Y3 */
    protected JsonToken m62675Y3(String str, int i3, JsonToken jsonToken) {
        int length = str.length();
        while (true) {
            int i4 = this.f69559t;
            if (i4 >= this.f69560u) {
                this.f69843X = i3;
                JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
                this.f69576f = jsonToken2;
                return jsonToken2;
            }
            byte b3 = this.f69836l0[i4];
            if (i3 == length) {
                if (b3 >= 48 && b3 != 93 && b3 != 125) {
                    break;
                }
                return m62693A3(jsonToken);
            }
            if (b3 != str.charAt(i3)) {
                break;
            }
            i3++;
            this.f69559t++;
        }
        this.f69849d0 = 50;
        this.f69542D.m62848y(str, 0, i3);
        return m62670S3();
    }

    /* JADX INFO: renamed from: Z3 */
    protected JsonToken m62676Z3(String str, int i3, JsonToken jsonToken) {
        if (i3 == str.length()) {
            this.f69576f = jsonToken;
            return jsonToken;
        }
        this.f69542D.m62848y(str, 0, i3);
        return m62671T3();
    }

    /* JADX INFO: renamed from: a4 */
    protected JsonToken m62677a4(int i3, int i4) {
        String strM62705r3 = m62705r3(i3);
        int length = strM62705r3.length();
        while (true) {
            int i5 = this.f69559t;
            if (i5 >= this.f69560u) {
                this.f69852g0 = i3;
                this.f69843X = i4;
                this.f69849d0 = 19;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this.f69576f = jsonToken;
                return jsonToken;
            }
            byte b3 = this.f69836l0[i5];
            if (i4 == length) {
                if (b3 >= 48 && b3 != 93 && b3 != 125) {
                    break;
                }
                return m62695C3(i3);
            }
            if (b3 != strM62705r3.charAt(i4)) {
                break;
            }
            i4++;
            this.f69559t++;
        }
        this.f69849d0 = 50;
        this.f69542D.m62848y(strM62705r3, 0, i4);
        return m62670S3();
    }

    /* JADX INFO: renamed from: b4 */
    protected JsonToken m62678b4(int i3, int i4) {
        String strM62705r3 = m62705r3(i3);
        if (i4 == strM62705r3.length()) {
            return m62695C3(i3);
        }
        this.f69542D.m62848y(strM62705r3, 0, i4);
        return m62671T3();
    }

    /* JADX INFO: renamed from: c4 */
    protected JsonToken m62679c4(char[] cArr, int i3) {
        int i4 = this.f69553O ? -1 : 0;
        while (true) {
            int i5 = this.f69559t;
            if (i5 >= this.f69560u) {
                this.f69849d0 = 26;
                this.f69542D.m62827E(i3);
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this.f69576f = jsonToken;
                return jsonToken;
            }
            int i6 = this.f69836l0[i5] & 255;
            if (i6 < 48) {
                if (i6 != 46) {
                    break;
                }
                this.f69554P = i4 + i3;
                this.f69559t = i5 + 1;
                return m62688w4(cArr, i3, i6);
            }
            if (i6 > 57) {
                if (i6 != 101 && i6 != 69) {
                    break;
                }
                this.f69554P = i4 + i3;
                this.f69559t = i5 + 1;
                return m62688w4(cArr, i3, i6);
            }
            this.f69559t = i5 + 1;
            if (i3 >= cArr.length) {
                cArr = this.f69542D.m62839o();
            }
            cArr[i3] = (char) i6;
            i3++;
        }
        this.f69554P = i4 + i3;
        this.f69542D.m62827E(i3);
        return m62693A3(JsonToken.VALUE_NUMBER_INT);
    }

    /* JADX INFO: renamed from: d4 */
    protected JsonToken m62680d4() {
        int i3;
        do {
            int i4 = this.f69559t;
            if (i4 >= this.f69560u) {
                this.f69849d0 = 25;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this.f69576f = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this.f69836l0;
            this.f69559t = i4 + 1;
            i3 = bArr[i4] & 255;
            if (i3 < 48) {
                if (i3 == 46) {
                    char[] cArrM62838m = this.f69542D.m62838m();
                    cArrM62838m[0] = '-';
                    cArrM62838m[1] = '0';
                    this.f69554P = 1;
                    return m62688w4(cArrM62838m, 2, i3);
                }
            } else if (i3 > 57) {
                if (i3 == 101 || i3 == 69) {
                    char[] cArrM62838m2 = this.f69542D.m62838m();
                    cArrM62838m2[0] = '-';
                    cArrM62838m2[1] = '0';
                    this.f69554P = 1;
                    return m62688w4(cArrM62838m2, 2, i3);
                }
                if (i3 != 93 && i3 != 125) {
                    m62167x2(i3, "expected digit (0-9), decimal point (.) or exponent indicator (e/E) to follow '0'");
                }
            } else if ((this.f69429b & f69828n0) == 0) {
                m62160q2("Leading zeroes not allowed");
            }
            this.f69559t--;
            return m62694B3(0, "0");
        } while (i3 == 48);
        char[] cArrM62838m3 = this.f69542D.m62838m();
        cArrM62838m3[0] = '-';
        cArrM62838m3[1] = (char) i3;
        this.f69554P = 1;
        return m62679c4(cArrM62838m3, 2);
    }

    /* JADX INFO: renamed from: e4 */
    protected JsonToken m62681e4() {
        int i3;
        do {
            int i4 = this.f69559t;
            if (i4 >= this.f69560u) {
                this.f69849d0 = 24;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this.f69576f = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this.f69836l0;
            this.f69559t = i4 + 1;
            i3 = bArr[i4] & 255;
            if (i3 < 48) {
                if (i3 == 46) {
                    char[] cArrM62838m = this.f69542D.m62838m();
                    cArrM62838m[0] = '0';
                    this.f69554P = 1;
                    return m62688w4(cArrM62838m, 1, i3);
                }
            } else if (i3 > 57) {
                if (i3 == 101 || i3 == 69) {
                    char[] cArrM62838m2 = this.f69542D.m62838m();
                    cArrM62838m2[0] = '0';
                    this.f69554P = 1;
                    return m62688w4(cArrM62838m2, 1, i3);
                }
                if (i3 != 93 && i3 != 125) {
                    m62167x2(i3, "expected digit (0-9), decimal point (.) or exponent indicator (e/E) to follow '0'");
                }
            } else if ((this.f69429b & f69828n0) == 0) {
                m62160q2("Leading zeroes not allowed");
            }
            this.f69559t--;
            return m62694B3(0, "0");
        } while (i3 == 48);
        char[] cArrM62838m3 = this.f69542D.m62838m();
        cArrM62838m3[0] = (char) i3;
        this.f69554P = 1;
        return m62679c4(cArrM62838m3, 1);
    }

    /* JADX INFO: renamed from: f4 */
    protected JsonToken m62682f4(int i3) {
        if (i3 <= 48) {
            if (i3 == 48) {
                return m62680d4();
            }
            m62167x2(i3, "expected digit (0-9) to follow minus sign, for valid numeric value");
        } else if (i3 > 57) {
            if (i3 == 73) {
                return m62677a4(3, 2);
            }
            m62167x2(i3, "expected digit (0-9) to follow minus sign, for valid numeric value");
        }
        char[] cArrM62838m = this.f69542D.m62838m();
        cArrM62838m[0] = '-';
        cArrM62838m[1] = (char) i3;
        this.f69554P = 1;
        return m62679c4(cArrM62838m, 2);
    }

    /* JADX INFO: renamed from: h4 */
    protected final JsonToken m62683h4() {
        int i3 = this.f69849d0;
        if (i3 == 1) {
            return m62650P3(this.f69843X);
        }
        if (i3 == 4) {
            byte[] bArr = this.f69836l0;
            int i4 = this.f69559t;
            this.f69559t = i4 + 1;
            return m62663u4(bArr[i4] & 255);
        }
        if (i3 == 5) {
            byte[] bArr2 = this.f69836l0;
            int i5 = this.f69559t;
            this.f69559t = i5 + 1;
            return m62664v4(bArr2[i5] & 255);
        }
        switch (i3) {
            case 7:
                return m62657l4(this.f69841V, this.f69843X, this.f69844Y);
            case 8:
                return m62672U3();
            case 9:
                return m62648N3(this.f69841V, this.f69843X, this.f69844Y);
            case 10:
                return m62655j4(this.f69841V, this.f69843X, this.f69844Y);
            default:
                switch (i3) {
                    case 12:
                        byte[] bArr3 = this.f69836l0;
                        int i6 = this.f69559t;
                        this.f69559t = i6 + 1;
                        return m62638G4(bArr3[i6] & 255);
                    case 13:
                        byte[] bArr4 = this.f69836l0;
                        int i7 = this.f69559t;
                        this.f69559t = i7 + 1;
                        return m62644J4(bArr4[i7] & 255);
                    case 14:
                        byte[] bArr5 = this.f69836l0;
                        int i8 = this.f69559t;
                        this.f69559t = i8 + 1;
                        return m62642I4(bArr5[i8] & 255);
                    case 15:
                        byte[] bArr6 = this.f69836l0;
                        int i9 = this.f69559t;
                        this.f69559t = i9 + 1;
                        return m62640H4(bArr6[i9] & 255);
                    case 16:
                        return m62675Y3("null", this.f69843X, JsonToken.VALUE_NULL);
                    case 17:
                        return m62675Y3(C13781a.f101796g, this.f69843X, JsonToken.VALUE_TRUE);
                    case 18:
                        return m62675Y3("false", this.f69843X, JsonToken.VALUE_FALSE);
                    case 19:
                        return m62677a4(this.f69852g0, this.f69843X);
                    default:
                        switch (i3) {
                            case 23:
                                byte[] bArr7 = this.f69836l0;
                                int i10 = this.f69559t;
                                this.f69559t = i10 + 1;
                                return m62682f4(bArr7[i10] & 255);
                            case 24:
                                return m62681e4();
                            case 25:
                                return m62680d4();
                            case 26:
                                return m62679c4(this.f69542D.m62841r(), this.f69542D.m62843t());
                            default:
                                switch (i3) {
                                    case 30:
                                        return m62674W3();
                                    case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                                        byte[] bArr8 = this.f69836l0;
                                        int i11 = this.f69559t;
                                        this.f69559t = i11 + 1;
                                        return m62673V3(true, bArr8[i11] & 255);
                                    case 32:
                                        byte[] bArr9 = this.f69836l0;
                                        int i12 = this.f69559t;
                                        this.f69559t = i12 + 1;
                                        return m62673V3(false, bArr9[i12] & 255);
                                    default:
                                        switch (i3) {
                                            case 40:
                                                return m62654g4();
                                            case 41:
                                                int iM62636F3 = m62636F3(this.f69845Z, this.f69846a0);
                                                if (iM62636F3 < 0) {
                                                    return JsonToken.NOT_AVAILABLE;
                                                }
                                                this.f69542D.m62829a((char) iM62636F3);
                                                return this.f69850e0 == 45 ? m62649O3() : m62654g4();
                                            case 42:
                                                TextBuffer textBuffer = this.f69542D;
                                                int i13 = this.f69843X;
                                                byte[] bArr10 = this.f69836l0;
                                                int i14 = this.f69559t;
                                                this.f69559t = i14 + 1;
                                                textBuffer.m62829a((char) m62643J3(i13, bArr10[i14]));
                                                return this.f69850e0 == 45 ? m62649O3() : m62654g4();
                                            case 43:
                                                int i15 = this.f69843X;
                                                int i16 = this.f69844Y;
                                                byte[] bArr11 = this.f69836l0;
                                                int i17 = this.f69559t;
                                                this.f69559t = i17 + 1;
                                                if (m62639H3(i15, i16, bArr11[i17])) {
                                                    return this.f69850e0 == 45 ? m62649O3() : m62654g4();
                                                }
                                                return JsonToken.NOT_AVAILABLE;
                                            case 44:
                                                int i18 = this.f69843X;
                                                int i19 = this.f69844Y;
                                                byte[] bArr12 = this.f69836l0;
                                                int i20 = this.f69559t;
                                                this.f69559t = i20 + 1;
                                                if (m62641I3(i18, i19, bArr12[i20])) {
                                                    return this.f69850e0 == 45 ? m62649O3() : m62654g4();
                                                }
                                                return JsonToken.NOT_AVAILABLE;
                                            case 45:
                                                return m62649O3();
                                            default:
                                                switch (i3) {
                                                    case 50:
                                                        return m62670S3();
                                                    case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                                                        return m62633C4(this.f69843X);
                                                    case IronSourceConstants.SET_USER_ID /* 52 */:
                                                        return m62651Q3(this.f69843X, true);
                                                    case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                                                        return m62651Q3(this.f69843X, false);
                                                    case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                                                        return m62652R3(this.f69843X);
                                                    case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                                                        return m62653X3(this.f69843X);
                                                    default:
                                                        VersionUtil.m62855c();
                                                        return null;
                                                }
                                        }
                                }
                        }
                }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: i4 */
    protected final JsonToken m62684i4() {
        JsonToken jsonToken = this.f69576f;
        int i3 = this.f69849d0;
        if (i3 != 3 && i3 != 12) {
            if (i3 == 50) {
                return m62671T3();
            }
            switch (i3) {
                case 16:
                    return m62676Z3("null", this.f69843X, JsonToken.VALUE_NULL);
                case 17:
                    return m62676Z3(C13781a.f101796g, this.f69843X, JsonToken.VALUE_TRUE);
                case 18:
                    return m62676Z3("false", this.f69843X, JsonToken.VALUE_FALSE);
                case 19:
                    return m62678b4(this.f69852g0, this.f69843X);
                default:
                    switch (i3) {
                        case 24:
                        case 25:
                            return m62694B3(0, "0");
                        case 26:
                            int iM62843t = this.f69542D.m62843t();
                            if (this.f69553O) {
                                iM62843t--;
                            }
                            this.f69554P = iM62843t;
                            return m62693A3(JsonToken.VALUE_NUMBER_INT);
                        default:
                            switch (i3) {
                                case 30:
                                    this.f69556R = 0;
                                    return m62693A3(JsonToken.VALUE_NUMBER_FLOAT);
                                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                                    m62153j2(": was expecting fraction after exponent marker", JsonToken.VALUE_NUMBER_FLOAT);
                                    m62153j2(": was expecting closing '*/' for comment", JsonToken.NOT_AVAILABLE);
                                    return m62699l3();
                                case 32:
                                    return m62693A3(JsonToken.VALUE_NUMBER_FLOAT);
                                default:
                                    switch (i3) {
                                        case IronSourceConstants.SET_USER_ID /* 52 */:
                                        case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                                            m62153j2(": was expecting closing '*/' for comment", JsonToken.NOT_AVAILABLE);
                                            break;
                                        case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                                        case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                                            break;
                                        default:
                                            m62153j2(": was expecting rest of token (internal state: " + this.f69849d0 + ")", this.f69576f);
                                            return jsonToken;
                                    }
                                    return m62699l3();
                            }
                    }
            }
        }
        return m62699l3();
    }

    @Override // com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: j1 */
    public JsonToken mo62019j1() {
        int i3 = this.f69559t;
        if (i3 >= this.f69560u) {
            if (this.f69558s) {
                return null;
            }
            if (this.f69851f0) {
                return this.f69576f == JsonToken.NOT_AVAILABLE ? m62684i4() : m62699l3();
            }
            return JsonToken.NOT_AVAILABLE;
        }
        if (this.f69576f == JsonToken.NOT_AVAILABLE) {
            return m62683h4();
        }
        this.f69547I = 0;
        this.f69564y = this.f69561v + ((long) i3);
        this.f69546H = null;
        byte[] bArr = this.f69836l0;
        this.f69559t = i3 + 1;
        int i4 = bArr[i3] & 255;
        switch (this.f69847b0) {
            case 0:
                return m62662s4(i4);
            case 1:
                return m62638G4(i4);
            case 2:
                return m62663u4(i4);
            case 3:
                return m62664v4(i4);
            case 4:
                return m62642I4(i4);
            case 5:
                return m62638G4(i4);
            case 6:
                return m62644J4(i4);
            default:
                VersionUtil.m62855c();
                return null;
        }
    }

    /* JADX INFO: renamed from: o4 */
    protected JsonToken m62685o4(String str) {
        m62150f2("Unrecognized token '%s': was expecting %s", this.f69542D.m62837l(), m62123Q2());
        return JsonToken.NOT_AVAILABLE;
    }

    /* JADX INFO: renamed from: r4 */
    protected JsonToken m62686r4() {
        int i3 = this.f69559t;
        char[] cArrM62838m = this.f69542D.m62838m();
        int[] iArr = f69834t0;
        int iMin = Math.min(this.f69560u, cArrM62838m.length + i3);
        byte[] bArr = this.f69836l0;
        int i4 = 0;
        while (i3 < iMin) {
            int i5 = bArr[i3] & 255;
            if (i5 == 39) {
                this.f69559t = i3 + 1;
                this.f69542D.m62827E(i4);
                return m62693A3(JsonToken.VALUE_STRING);
            }
            if (iArr[i5] != 0) {
                break;
            }
            i3++;
            cArrM62838m[i4] = (char) i5;
            i4++;
        }
        this.f69542D.m62827E(i4);
        this.f69559t = i3;
        return m62649O3();
    }

    /* JADX INFO: renamed from: t4 */
    protected JsonToken m62687t4() {
        int i3;
        int i4 = this.f69559t;
        if (i4 + 4 < this.f69560u) {
            byte[] bArr = this.f69836l0;
            int i5 = i4 + 1;
            if (bArr[i4] == 97) {
                int i6 = i4 + 2;
                if (bArr[i5] == 108) {
                    int i7 = i4 + 3;
                    if (bArr[i6] == 115) {
                        int i8 = i4 + 4;
                        if (bArr[i7] == 101 && ((i3 = bArr[i8] & 255) < 48 || i3 == 93 || i3 == 125)) {
                            this.f69559t = i8;
                            return m62693A3(JsonToken.VALUE_FALSE);
                        }
                    }
                }
            }
        }
        this.f69849d0 = 18;
        return m62675Y3("false", 1, JsonToken.VALUE_FALSE);
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00fb  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x00ee -> B:40:0x009a). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: w4 */
    protected JsonToken m62688w4(char[] cArr, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        byte b3;
        int i8 = 0;
        if (i4 == 46) {
            if (i3 >= cArr.length) {
                cArr = this.f69542D.m62839o();
            }
            cArr[i3] = '.';
            i3++;
            i6 = 0;
            while (true) {
                int i9 = this.f69559t;
                if (i9 >= this.f69560u) {
                    this.f69542D.m62827E(i3);
                    this.f69849d0 = 30;
                    this.f69555Q = i6;
                    JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                    this.f69576f = jsonToken;
                    return jsonToken;
                }
                byte[] bArr = this.f69836l0;
                this.f69559t = i9 + 1;
                b3 = bArr[i9];
                if (b3 < 48 || b3 > 57) {
                    break;
                }
                if (i3 >= cArr.length) {
                    cArr = this.f69542D.m62839o();
                }
                cArr[i3] = (char) b3;
                i6++;
                i3++;
            }
            i5 = b3 & 255;
            if (i6 == 0) {
                m62167x2(i5, "Decimal point not followed by a digit");
            }
        } else {
            i5 = i4;
            i6 = 0;
        }
        this.f69555Q = i6;
        if (i5 == 101 || i5 == 69) {
            if (i3 >= cArr.length) {
                cArr = this.f69542D.m62839o();
            }
            int i10 = i3 + 1;
            cArr[i3] = (char) i5;
            int i11 = this.f69559t;
            if (i11 >= this.f69560u) {
                this.f69542D.m62827E(i10);
                this.f69849d0 = 31;
                this.f69556R = 0;
                JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
                this.f69576f = jsonToken2;
                return jsonToken2;
            }
            byte[] bArr2 = this.f69836l0;
            this.f69559t = i11 + 1;
            byte b4 = bArr2[i11];
            if (b4 == 45 || b4 == 43) {
                if (i10 >= cArr.length) {
                    cArr = this.f69542D.m62839o();
                }
                i3 += 2;
                cArr[i10] = (char) b4;
                int i12 = this.f69559t;
                if (i12 >= this.f69560u) {
                    this.f69542D.m62827E(i3);
                    this.f69849d0 = 32;
                    this.f69556R = 0;
                    JsonToken jsonToken3 = JsonToken.NOT_AVAILABLE;
                    this.f69576f = jsonToken3;
                    return jsonToken3;
                }
                byte[] bArr3 = this.f69836l0;
                this.f69559t = i12 + 1;
                b4 = bArr3[i12];
            } else {
                i3 = i10;
            }
            if (b4 >= 48 || b4 > 57) {
                i7 = b4 & 255;
                if (i8 == 0) {
                    m62167x2(i7, "Exponent indicator not followed by a digit");
                }
            } else {
                i8++;
                if (i3 >= cArr.length) {
                    cArr = this.f69542D.m62839o();
                }
                i10 = i3 + 1;
                cArr[i3] = (char) b4;
                int i13 = this.f69559t;
                if (i13 >= this.f69560u) {
                    this.f69542D.m62827E(i10);
                    this.f69849d0 = 32;
                    this.f69556R = i8;
                    JsonToken jsonToken4 = JsonToken.NOT_AVAILABLE;
                    this.f69576f = jsonToken4;
                    return jsonToken4;
                }
                byte[] bArr4 = this.f69836l0;
                this.f69559t = i13 + 1;
                b4 = bArr4[i13];
                i3 = i10;
                if (b4 >= 48) {
                }
                i7 = b4 & 255;
                if (i8 == 0) {
                    m62167x2(i7, "Exponent indicator not followed by a digit");
                }
            }
        }
        this.f69559t--;
        this.f69542D.m62827E(i3);
        this.f69556R = i8;
        return m62693A3(JsonToken.VALUE_NUMBER_FLOAT);
    }

    /* JADX INFO: renamed from: x4 */
    protected JsonToken m62689x4() {
        this.f69553O = false;
        this.f69554P = 0;
        return m62688w4(this.f69542D.m62838m(), 0, 46);
    }

    /* JADX INFO: renamed from: y4 */
    protected JsonToken m62690y4() {
        this.f69553O = true;
        int i3 = this.f69559t;
        if (i3 >= this.f69560u) {
            this.f69849d0 = 23;
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this.f69576f = jsonToken;
            return jsonToken;
        }
        byte[] bArr = this.f69836l0;
        this.f69559t = i3 + 1;
        int i4 = bArr[i3] & 255;
        int i5 = 2;
        if (i4 <= 48) {
            if (i4 == 48) {
                return m62680d4();
            }
            m62167x2(i4, "expected digit (0-9) to follow minus sign, for valid numeric value");
        } else if (i4 > 57) {
            if (i4 == 73) {
                return m62677a4(3, 2);
            }
            m62167x2(i4, "expected digit (0-9) to follow minus sign, for valid numeric value");
        }
        char[] cArrM62838m = this.f69542D.m62838m();
        cArrM62838m[0] = '-';
        cArrM62838m[1] = (char) i4;
        int i6 = this.f69559t;
        if (i6 >= this.f69560u) {
            this.f69849d0 = 26;
            this.f69542D.m62827E(2);
            this.f69554P = 1;
            JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
            this.f69576f = jsonToken2;
            return jsonToken2;
        }
        int i7 = this.f69836l0[i6];
        while (i7 >= 48) {
            if (i7 > 57) {
                if (i7 == 101 || i7 == 69) {
                    this.f69554P = i5 - 1;
                    this.f69559t++;
                    return m62688w4(cArrM62838m, i5, i7);
                }
                this.f69554P = i5 - 1;
                this.f69542D.m62827E(i5);
                return m62693A3(JsonToken.VALUE_NUMBER_INT);
            }
            if (i5 >= cArrM62838m.length) {
                cArrM62838m = this.f69542D.m62839o();
            }
            int i8 = i5 + 1;
            cArrM62838m[i5] = (char) i7;
            int i9 = this.f69559t + 1;
            this.f69559t = i9;
            if (i9 >= this.f69560u) {
                this.f69849d0 = 26;
                this.f69542D.m62827E(i8);
                JsonToken jsonToken3 = JsonToken.NOT_AVAILABLE;
                this.f69576f = jsonToken3;
                return jsonToken3;
            }
            i7 = this.f69836l0[i9] & 255;
            i5 = i8;
        }
        if (i7 == 46) {
            this.f69554P = i5 - 1;
            this.f69559t++;
            return m62688w4(cArrM62838m, i5, i7);
        }
        this.f69554P = i5 - 1;
        this.f69542D.m62827E(i5);
        return m62693A3(JsonToken.VALUE_NUMBER_INT);
    }

    /* JADX INFO: renamed from: z4 */
    protected JsonToken m62691z4() {
        int i3;
        int i4 = this.f69559t;
        if (i4 + 3 < this.f69560u) {
            byte[] bArr = this.f69836l0;
            int i5 = i4 + 1;
            if (bArr[i4] == 117) {
                int i6 = i4 + 2;
                if (bArr[i5] == 108) {
                    int i7 = i4 + 3;
                    if (bArr[i6] == 108 && ((i3 = bArr[i7] & 255) < 48 || i3 == 93 || i3 == 125)) {
                        this.f69559t = i7;
                        return m62693A3(JsonToken.VALUE_NULL);
                    }
                }
            }
        }
        this.f69849d0 = 16;
        return m62675Y3("null", 1, JsonToken.VALUE_NULL);
    }
}
