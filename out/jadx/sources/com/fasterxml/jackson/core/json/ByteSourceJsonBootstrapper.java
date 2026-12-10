package com.fasterxml.jackson.core.json;

import com.applovin.exoplayer2.common.base.Ascii;
import com.fasterxml.jackson.core.JsonEncoding;
import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.ObjectCodec;
import com.fasterxml.jackson.core.p195io.IOContext;
import com.fasterxml.jackson.core.p195io.MergedStream;
import com.fasterxml.jackson.core.p195io.UTF32Reader;
import com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer;
import com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer;
import com.unity3d.services.UnityAdsConstants;
import java.io.ByteArrayInputStream;
import java.io.CharConversionException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;

/* JADX INFO: loaded from: classes13.dex */
public final class ByteSourceJsonBootstrapper {

    /* JADX INFO: renamed from: a */
    private final IOContext f69690a;

    /* JADX INFO: renamed from: b */
    private final InputStream f69691b;

    /* JADX INFO: renamed from: c */
    private final byte[] f69692c;

    /* JADX INFO: renamed from: h */
    private int f69697h;

    /* JADX INFO: renamed from: g */
    private boolean f69696g = true;

    /* JADX INFO: renamed from: d */
    private int f69693d = 0;

    /* JADX INFO: renamed from: e */
    private int f69694e = 0;

    /* JADX INFO: renamed from: f */
    private final boolean f69695f = true;

    public ByteSourceJsonBootstrapper(IOContext iOContext, InputStream inputStream) {
        this.f69690a = iOContext;
        this.f69691b = inputStream;
        this.f69692c = iOContext.m62260g();
    }

    /* JADX INFO: renamed from: a */
    private boolean m62338a(int i3) {
        if ((65280 & i3) == 0) {
            this.f69696g = true;
        } else {
            if ((i3 & 255) != 0) {
                return false;
            }
            this.f69696g = false;
        }
        this.f69697h = 2;
        return true;
    }

    /* JADX INFO: renamed from: b */
    private boolean m62339b(int i3) throws CharConversionException {
        if ((i3 >> 8) == 0) {
            this.f69696g = true;
        } else if ((16777215 & i3) == 0) {
            this.f69696g = false;
        } else if (((-16711681) & i3) == 0) {
            m62341h("3412");
        } else {
            if ((i3 & (-65281)) != 0) {
                return false;
            }
            m62341h("2143");
        }
        this.f69697h = 4;
        return true;
    }

    /* JADX INFO: renamed from: g */
    private boolean m62340g(int i3) throws CharConversionException {
        if (i3 == -16842752) {
            m62341h("3412");
        } else {
            if (i3 == -131072) {
                this.f69693d += 4;
                this.f69697h = 4;
                this.f69696g = false;
                return true;
            }
            if (i3 == 65279) {
                this.f69696g = true;
                this.f69693d += 4;
                this.f69697h = 4;
                return true;
            }
            if (i3 == 65534) {
                m62341h("2143");
            }
        }
        int i4 = i3 >>> 16;
        if (i4 == 65279) {
            this.f69693d += 2;
            this.f69697h = 2;
            this.f69696g = true;
            return true;
        }
        if (i4 == 65534) {
            this.f69693d += 2;
            this.f69697h = 2;
            this.f69696g = false;
            return true;
        }
        if ((i3 >>> 8) != 15711167) {
            return false;
        }
        this.f69693d += 3;
        this.f69697h = 1;
        this.f69696g = true;
        return true;
    }

    /* JADX INFO: renamed from: h */
    private void m62341h(String str) throws CharConversionException {
        throw new CharConversionException("Unsupported UCS-4 endianness (" + str + ") detected");
    }

    /* JADX INFO: renamed from: c */
    public JsonParser m62342c(int i3, ObjectCodec objectCodec, ByteQuadsCanonicalizer byteQuadsCanonicalizer, CharsToNameCanonicalizer charsToNameCanonicalizer, int i4) {
        int i5 = this.f69693d;
        JsonEncoding jsonEncodingM62344e = m62344e();
        int i6 = this.f69693d - i5;
        if (jsonEncodingM62344e != JsonEncoding.UTF8 || !JsonFactory.Feature.CANONICALIZE_FIELD_NAMES.m61900d(i4)) {
            return new ReaderBasedJsonParser(this.f69690a, i3, m62343d(), objectCodec, charsToNameCanonicalizer.m62766n(i4));
        }
        return new UTF8StreamJsonParser(this.f69690a, i3, this.f69691b, objectCodec, byteQuadsCanonicalizer.m62732A(i4), this.f69692c, this.f69693d, this.f69694e, i6, this.f69695f);
    }

    /* JADX INFO: renamed from: d */
    public Reader m62343d() {
        JsonEncoding jsonEncodingM62266m = this.f69690a.m62266m();
        int iM61870a = jsonEncodingM62266m.m61870a();
        if (iM61870a != 8 && iM61870a != 16) {
            if (iM61870a != 32) {
                throw new RuntimeException(UnityAdsConstants.Messages.MSG_INTERNAL_ERROR);
            }
            IOContext iOContext = this.f69690a;
            return new UTF32Reader(iOContext, this.f69691b, this.f69692c, this.f69693d, this.f69694e, iOContext.m62266m().m61872c());
        }
        InputStream mergedStream = this.f69691b;
        if (mergedStream == null) {
            mergedStream = new ByteArrayInputStream(this.f69692c, this.f69693d, this.f69694e);
        } else if (this.f69693d < this.f69694e) {
            mergedStream = new MergedStream(this.f69690a, mergedStream, this.f69692c, this.f69693d, this.f69694e);
        }
        return new InputStreamReader(mergedStream, jsonEncodingM62266m.m61871b());
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005d  */
    /* JADX WARN: Code duplicated, block: B:19:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0063 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0065  */
    /* JADX WARN: Code duplicated, block: B:23:0x0069  */
    /* JADX WARN: Code duplicated, block: B:24:0x006c  */
    /* JADX WARN: Code duplicated, block: B:25:0x006f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0077  */
    /* JADX WARN: Code duplicated, block: B:29:0x007b  */
    /* JADX WARN: Code duplicated, block: B:30:0x007e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0081  */
    /* JADX INFO: renamed from: e */
    public JsonEncoding m62344e() {
        int i3;
        JsonEncoding jsonEncoding;
        if (m62345f(4)) {
            byte[] bArr = this.f69692c;
            int i4 = this.f69693d;
            int i5 = (bArr[i4 + 3] & 255) | (bArr[i4] << Ascii.CAN) | ((bArr[i4 + 1] & 255) << 16) | ((bArr[i4 + 2] & 255) << 8);
            if (m62340g(i5) || m62339b(i5) || m62338a(i5 >>> 16)) {
                i3 = this.f69697h;
                if (i3 != 1) {
                    jsonEncoding = JsonEncoding.UTF8;
                } else if (i3 != 2) {
                    if (i3 == 4) {
                        throw new RuntimeException(UnityAdsConstants.Messages.MSG_INTERNAL_ERROR);
                    }
                    if (this.f69696g) {
                        jsonEncoding = JsonEncoding.UTF32_BE;
                    } else {
                        jsonEncoding = JsonEncoding.UTF32_LE;
                    }
                } else if (this.f69696g) {
                    jsonEncoding = JsonEncoding.UTF16_BE;
                } else {
                    jsonEncoding = JsonEncoding.UTF16_LE;
                }
            } else {
                jsonEncoding = JsonEncoding.UTF8;
            }
        } else {
            if (m62345f(2)) {
                byte[] bArr2 = this.f69692c;
                int i6 = this.f69693d;
                if (m62338a((bArr2[i6 + 1] & 255) | ((bArr2[i6] & 255) << 8))) {
                    i3 = this.f69697h;
                    if (i3 != 1) {
                        jsonEncoding = JsonEncoding.UTF8;
                    } else if (i3 != 2) {
                        if (i3 == 4) {
                            throw new RuntimeException(UnityAdsConstants.Messages.MSG_INTERNAL_ERROR);
                        }
                        if (this.f69696g) {
                            jsonEncoding = JsonEncoding.UTF32_BE;
                        } else {
                            jsonEncoding = JsonEncoding.UTF32_LE;
                        }
                    } else if (this.f69696g) {
                        jsonEncoding = JsonEncoding.UTF16_BE;
                    } else {
                        jsonEncoding = JsonEncoding.UTF16_LE;
                    }
                }
            }
            jsonEncoding = JsonEncoding.UTF8;
        }
        this.f69690a.m62274u(jsonEncoding);
        return jsonEncoding;
    }

    /* JADX INFO: renamed from: f */
    protected boolean m62345f(int i3) throws IOException {
        int i4;
        int i5 = this.f69694e - this.f69693d;
        while (i5 < i3) {
            InputStream inputStream = this.f69691b;
            if (inputStream == null) {
                i4 = -1;
            } else {
                byte[] bArr = this.f69692c;
                int i6 = this.f69694e;
                i4 = inputStream.read(bArr, i6, bArr.length - i6);
            }
            if (i4 < 1) {
                return false;
            }
            this.f69694e += i4;
            i5 += i4;
        }
        return true;
    }
}
