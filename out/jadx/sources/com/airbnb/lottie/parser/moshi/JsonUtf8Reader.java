package com.airbnb.lottie.parser.moshi;

import com.json.mediationsdk.metadata.C13781a;
import java.io.EOFException;
import java.io.IOException;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;

/* JADX INFO: loaded from: classes7.dex */
final class JsonUtf8Reader extends JsonReader {

    /* JADX INFO: renamed from: p */
    private static final ByteString f51753p = ByteString.encodeUtf8("'\\");

    /* JADX INFO: renamed from: q */
    private static final ByteString f51754q = ByteString.encodeUtf8("\"\\");

    /* JADX INFO: renamed from: r */
    private static final ByteString f51755r = ByteString.encodeUtf8("{}[]:, \n\t\r\f/\\;#=");

    /* JADX INFO: renamed from: s */
    private static final ByteString f51756s = ByteString.encodeUtf8("\n\r");

    /* JADX INFO: renamed from: t */
    private static final ByteString f51757t = ByteString.encodeUtf8("*/");

    /* JADX INFO: renamed from: j */
    private final BufferedSource f51758j;

    /* JADX INFO: renamed from: k */
    private final Buffer f51759k;

    /* JADX INFO: renamed from: l */
    private int f51760l = 0;

    /* JADX INFO: renamed from: m */
    private long f51761m;

    /* JADX INFO: renamed from: n */
    private int f51762n;

    /* JADX INFO: renamed from: o */
    private String f51763o;

    JsonUtf8Reader(BufferedSource bufferedSource) {
        if (bufferedSource == null) {
            throw new NullPointerException("source == null");
        }
        this.f51758j = bufferedSource;
        this.f51759k = bufferedSource.getBufferField();
        m44254p(6);
    }

    /* JADX INFO: renamed from: J */
    private boolean m44261J(int i3) throws JsonEncodingException {
        if (i3 == 9 || i3 == 10 || i3 == 12 || i3 == 13 || i3 == 32) {
            return false;
        }
        if (i3 != 35) {
            if (i3 == 44) {
                return false;
            }
            if (i3 != 47 && i3 != 61) {
                if (i3 == 123 || i3 == 125 || i3 == 58) {
                    return false;
                }
                if (i3 != 59) {
                    switch (i3) {
                        case 91:
                        case 93:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        m44272v();
        return false;
    }

    /* JADX INFO: renamed from: K */
    private int m44262K(boolean z2) throws IOException {
        int i3;
        byte b3;
        while (true) {
            while (true) {
                int i4 = i3 + 1;
                if (!this.f51758j.request(i4)) {
                    if (z2) {
                        throw new EOFException("End of input");
                    }
                    return -1;
                }
                b3 = this.f51759k.getByte(i3);
                i3 = (b3 == 10 || b3 == 32 || b3 == 13 || b3 == 9) ? i4 : 0;
            }
            this.f51759k.skip(i3);
            if (b3 == 47) {
                if (!this.f51758j.request(2L)) {
                    return b3;
                }
                m44272v();
                byte b4 = this.f51759k.getByte(1L);
                if (b4 == 42) {
                    this.f51759k.readByte();
                    this.f51759k.readByte();
                    if (!m44269i0()) {
                        throw m44258u("Unterminated comment");
                    }
                } else {
                    if (b4 != 47) {
                        return b3;
                    }
                    this.f51759k.readByte();
                    this.f51759k.readByte();
                    m44270j0();
                }
            } else {
                if (b3 != 35) {
                    return b3;
                }
                m44272v();
                m44270j0();
            }
        }
    }

    /* JADX INFO: renamed from: Q */
    private String m44263Q(ByteString byteString) throws IOException {
        StringBuilder sb = null;
        while (true) {
            long jIndexOfElement = this.f51758j.indexOfElement(byteString);
            if (jIndexOfElement == -1) {
                throw m44258u("Unterminated string");
            }
            if (this.f51759k.getByte(jIndexOfElement) != 92) {
                if (sb == null) {
                    String utf8 = this.f51759k.readUtf8(jIndexOfElement);
                    this.f51759k.readByte();
                    return utf8;
                }
                sb.append(this.f51759k.readUtf8(jIndexOfElement));
                this.f51759k.readByte();
                return sb.toString();
            }
            if (sb == null) {
                sb = new StringBuilder();
            }
            sb.append(this.f51759k.readUtf8(jIndexOfElement));
            this.f51759k.readByte();
            sb.append(m44267b0());
        }
    }

    /* JADX INFO: renamed from: W */
    private String m44264W() throws IOException {
        long jIndexOfElement = this.f51758j.indexOfElement(f51755r);
        return jIndexOfElement != -1 ? this.f51759k.readUtf8(jIndexOfElement) : this.f51759k.readUtf8();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: Y */
    private int m44265Y() throws EOFException {
        String str;
        String str2;
        int i3;
        byte b3 = this.f51759k.getByte(0L);
        if (b3 == 116 || b3 == 84) {
            str = C13781a.f101796g;
            str2 = "TRUE";
            i3 = 5;
        } else if (b3 == 102 || b3 == 70) {
            str = "false";
            str2 = "FALSE";
            i3 = 6;
        } else {
            if (b3 != 110 && b3 != 78) {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i3 = 7;
        }
        int length = str.length();
        int i4 = 1;
        while (i4 < length) {
            int i5 = i4 + 1;
            if (!this.f51758j.request(i5)) {
                return 0;
            }
            byte b4 = this.f51759k.getByte(i4);
            if (b4 != str.charAt(i4) && b4 != str2.charAt(i4)) {
                return 0;
            }
            i4 = i5;
        }
        if (this.f51758j.request(length + 1) && m44261J(this.f51759k.getByte(length))) {
            return 0;
        }
        this.f51759k.skip(length);
        this.f51760l = i3;
        return i3;
    }

    /* JADX INFO: renamed from: Z */
    private int m44266Z() throws EOFException {
        boolean z2 = true;
        long j3 = 0;
        int i3 = 0;
        char c3 = 0;
        boolean z3 = true;
        boolean z4 = false;
        while (true) {
            int i4 = i3 + 1;
            if (!this.f51758j.request(i4)) {
                break;
            }
            byte b3 = this.f51759k.getByte(i3);
            if (b3 != 43) {
                if (b3 == 69 || b3 == 101) {
                    if (c3 != 2 && c3 != 4) {
                        return 0;
                    }
                    c3 = 5;
                } else if (b3 != 45) {
                    if (b3 != 46) {
                        if (b3 < 48 || b3 > 57) {
                            if (!m44261J(b3)) {
                                break;
                            }
                            return 0;
                        }
                        if (c3 == z2 || c3 == 0) {
                            j3 = -(b3 - 48);
                            c3 = 2;
                        } else if (c3 == 2) {
                            if (j3 == 0) {
                                return 0;
                            }
                            long j4 = (10 * j3) - ((long) (b3 - 48));
                            z3 &= j3 > okio.internal.Buffer.OVERFLOW_ZONE || (j3 == okio.internal.Buffer.OVERFLOW_ZONE && j4 < j3);
                            j3 = j4;
                        } else if (c3 == 3) {
                            c3 = 4;
                        } else if (c3 == 5 || c3 == 6) {
                            c3 = 7;
                        }
                    } else {
                        if (c3 != 2) {
                            return 0;
                        }
                        c3 = 3;
                    }
                } else if (c3 == 0) {
                    c3 = 1;
                    z4 = true;
                } else if (c3 != 5) {
                    return 0;
                }
                i3 = i4;
                z2 = true;
            } else if (c3 != 5) {
                return 0;
            }
            c3 = 6;
            i3 = i4;
            z2 = true;
        }
        if (c3 == 2 && z3 && ((j3 != Long.MIN_VALUE || z4) && (j3 != 0 || !z4))) {
            if (!z4) {
                j3 = -j3;
            }
            this.f51761m = j3;
            this.f51759k.skip(i3);
            this.f51760l = 16;
            return 16;
        }
        if (c3 != 2 && c3 != 4 && c3 != 7) {
            return 0;
        }
        this.f51762n = i3;
        this.f51760l = 17;
        return 17;
    }

    /* JADX INFO: renamed from: b0 */
    private char m44267b0() throws JsonEncodingException, EOFException {
        int i3;
        if (!this.f51758j.request(1L)) {
            throw m44258u("Unterminated escape sequence");
        }
        byte b3 = this.f51759k.readByte();
        if (b3 == 10 || b3 == 34 || b3 == 39 || b3 == 47 || b3 == 92) {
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
            if (this.f51738g) {
                return (char) b3;
            }
            throw m44258u("Invalid escape sequence: \\" + ((char) b3));
        }
        if (!this.f51758j.request(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + m44242F());
        }
        char c3 = 0;
        for (int i4 = 0; i4 < 4; i4++) {
            byte b4 = this.f51759k.getByte(i4);
            char c4 = (char) (c3 << 4);
            if (b4 >= 48 && b4 <= 57) {
                i3 = b4 - 48;
            } else if (b4 >= 97 && b4 <= 102) {
                i3 = b4 - 87;
            } else {
                if (b4 < 65 || b4 > 70) {
                    throw m44258u("\\u" + this.f51759k.readUtf8(4L));
                }
                i3 = b4 - 55;
            }
            c3 = (char) (c4 + i3);
        }
        this.f51759k.skip(4L);
        return c3;
    }

    /* JADX INFO: renamed from: h0 */
    private void m44268h0(ByteString byteString) throws IOException {
        while (true) {
            long jIndexOfElement = this.f51758j.indexOfElement(byteString);
            if (jIndexOfElement == -1) {
                throw m44258u("Unterminated string");
            }
            if (this.f51759k.getByte(jIndexOfElement) != 92) {
                this.f51759k.skip(jIndexOfElement + 1);
                return;
            } else {
                this.f51759k.skip(jIndexOfElement + 1);
                m44267b0();
            }
        }
    }

    /* JADX INFO: renamed from: i0 */
    private boolean m44269i0() throws IOException {
        BufferedSource bufferedSource = this.f51758j;
        ByteString byteString = f51757t;
        long jIndexOf = bufferedSource.indexOf(byteString);
        boolean z2 = jIndexOf != -1;
        Buffer buffer = this.f51759k;
        buffer.skip(z2 ? jIndexOf + ((long) byteString.size()) : buffer.size());
        return z2;
    }

    /* JADX INFO: renamed from: j0 */
    private void m44270j0() throws IOException {
        long jIndexOfElement = this.f51758j.indexOfElement(f51756s);
        Buffer buffer = this.f51759k;
        buffer.skip(jIndexOfElement != -1 ? jIndexOfElement + 1 : buffer.size());
    }

    /* JADX INFO: renamed from: k0 */
    private void m44271k0() throws IOException {
        long jIndexOfElement = this.f51758j.indexOfElement(f51755r);
        Buffer buffer = this.f51759k;
        if (jIndexOfElement == -1) {
            jIndexOfElement = buffer.size();
        }
        buffer.skip(jIndexOfElement);
    }

    /* JADX INFO: renamed from: v */
    private void m44272v() throws JsonEncodingException {
        if (!this.f51738g) {
            throw m44258u("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    /* JADX INFO: renamed from: w */
    private int m44273w() throws IOException {
        int[] iArr = this.f51735c;
        int i3 = this.f51734b;
        int i4 = iArr[i3 - 1];
        if (i4 == 1) {
            iArr[i3 - 1] = 2;
        } else if (i4 == 2) {
            int iM44262K = m44262K(true);
            this.f51759k.readByte();
            if (iM44262K != 44) {
                if (iM44262K != 59) {
                    if (iM44262K != 93) {
                        throw m44258u("Unterminated array");
                    }
                    this.f51760l = 4;
                    return 4;
                }
                m44272v();
            }
        } else {
            if (i4 == 3 || i4 == 5) {
                iArr[i3 - 1] = 4;
                if (i4 == 5) {
                    int iM44262K2 = m44262K(true);
                    this.f51759k.readByte();
                    if (iM44262K2 != 44) {
                        if (iM44262K2 != 59) {
                            if (iM44262K2 != 125) {
                                throw m44258u("Unterminated object");
                            }
                            this.f51760l = 2;
                            return 2;
                        }
                        m44272v();
                    }
                }
                int iM44262K3 = m44262K(true);
                if (iM44262K3 == 34) {
                    this.f51759k.readByte();
                    this.f51760l = 13;
                    return 13;
                }
                if (iM44262K3 == 39) {
                    this.f51759k.readByte();
                    m44272v();
                    this.f51760l = 12;
                    return 12;
                }
                if (iM44262K3 != 125) {
                    m44272v();
                    if (!m44261J((char) iM44262K3)) {
                        throw m44258u("Expected name");
                    }
                    this.f51760l = 14;
                    return 14;
                }
                if (i4 == 5) {
                    throw m44258u("Expected name");
                }
                this.f51759k.readByte();
                this.f51760l = 2;
                return 2;
            }
            if (i4 == 4) {
                iArr[i3 - 1] = 5;
                int iM44262K4 = m44262K(true);
                this.f51759k.readByte();
                if (iM44262K4 != 58) {
                    if (iM44262K4 != 61) {
                        throw m44258u("Expected ':'");
                    }
                    m44272v();
                    if (this.f51758j.request(1L) && this.f51759k.getByte(0L) == 62) {
                        this.f51759k.readByte();
                    }
                }
            } else if (i4 == 6) {
                iArr[i3 - 1] = 7;
            } else if (i4 == 7) {
                if (m44262K(false) == -1) {
                    this.f51760l = 18;
                    return 18;
                }
                m44272v();
            } else if (i4 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iM44262K5 = m44262K(true);
        if (iM44262K5 == 34) {
            this.f51759k.readByte();
            this.f51760l = 9;
            return 9;
        }
        if (iM44262K5 == 39) {
            m44272v();
            this.f51759k.readByte();
            this.f51760l = 8;
            return 8;
        }
        if (iM44262K5 != 44 && iM44262K5 != 59) {
            if (iM44262K5 == 91) {
                this.f51759k.readByte();
                this.f51760l = 3;
                return 3;
            }
            if (iM44262K5 != 93) {
                if (iM44262K5 == 123) {
                    this.f51759k.readByte();
                    this.f51760l = 1;
                    return 1;
                }
                int iM44265Y = m44265Y();
                if (iM44265Y != 0) {
                    return iM44265Y;
                }
                int iM44266Z = m44266Z();
                if (iM44266Z != 0) {
                    return iM44266Z;
                }
                if (!m44261J(this.f51759k.getByte(0L))) {
                    throw m44258u("Expected value");
                }
                m44272v();
                this.f51760l = 10;
                return 10;
            }
            if (i4 == 1) {
                this.f51759k.readByte();
                this.f51760l = 4;
                return 4;
            }
        }
        if (i4 != 1 && i4 != 2) {
            throw m44258u("Unexpected value");
        }
        m44272v();
        this.f51760l = 7;
        return 7;
    }

    /* JADX INFO: renamed from: x */
    private int m44274x(String str, JsonReader.Options options) {
        int length = options.f51740a.length;
        for (int i3 = 0; i3 < length; i3++) {
            if (str.equals(options.f51740a[i3])) {
                this.f51760l = 0;
                this.f51736d[this.f51734b - 1] = str;
                return i3;
            }
        }
        return -1;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* JADX INFO: renamed from: b */
    public void mo44243b() throws IOException {
        int iM44273w = this.f51760l;
        if (iM44273w == 0) {
            iM44273w = m44273w();
        }
        if (iM44273w == 3) {
            m44254p(1);
            this.f51737f[this.f51734b - 1] = 0;
            this.f51760l = 0;
        } else {
            throw new JsonDataException("Expected BEGIN_ARRAY but was " + mo44253n() + " at path " + m44242F());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* JADX INFO: renamed from: c */
    public void mo44244c() throws IOException {
        int iM44273w = this.f51760l;
        if (iM44273w == 0) {
            iM44273w = m44273w();
        }
        if (iM44273w == 1) {
            m44254p(3);
            this.f51760l = 0;
            return;
        }
        throw new JsonDataException("Expected BEGIN_OBJECT but was " + mo44253n() + " at path " + m44242F());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f51760l = 0;
        this.f51735c[0] = 8;
        this.f51734b = 1;
        this.f51759k.clear();
        this.f51758j.close();
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* JADX INFO: renamed from: d */
    public void mo44245d() throws IOException {
        int iM44273w = this.f51760l;
        if (iM44273w == 0) {
            iM44273w = m44273w();
        }
        if (iM44273w != 4) {
            throw new JsonDataException("Expected END_ARRAY but was " + mo44253n() + " at path " + m44242F());
        }
        int i3 = this.f51734b;
        this.f51734b = i3 - 1;
        int[] iArr = this.f51737f;
        int i4 = i3 - 2;
        iArr[i4] = iArr[i4] + 1;
        this.f51760l = 0;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* JADX INFO: renamed from: e */
    public void mo44246e() throws IOException {
        int iM44273w = this.f51760l;
        if (iM44273w == 0) {
            iM44273w = m44273w();
        }
        if (iM44273w != 2) {
            throw new JsonDataException("Expected END_OBJECT but was " + mo44253n() + " at path " + m44242F());
        }
        int i3 = this.f51734b;
        int i4 = i3 - 1;
        this.f51734b = i4;
        this.f51736d[i4] = null;
        int[] iArr = this.f51737f;
        int i5 = i3 - 2;
        iArr[i5] = iArr[i5] + 1;
        this.f51760l = 0;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* JADX INFO: renamed from: g */
    public boolean mo44247g() throws IOException {
        int iM44273w = this.f51760l;
        if (iM44273w == 0) {
            iM44273w = m44273w();
        }
        return (iM44273w == 2 || iM44273w == 4 || iM44273w == 18) ? false : true;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* JADX INFO: renamed from: h */
    public boolean mo44248h() throws IOException {
        int iM44273w = this.f51760l;
        if (iM44273w == 0) {
            iM44273w = m44273w();
        }
        if (iM44273w == 5) {
            this.f51760l = 0;
            int[] iArr = this.f51737f;
            int i3 = this.f51734b - 1;
            iArr[i3] = iArr[i3] + 1;
            return true;
        }
        if (iM44273w == 6) {
            this.f51760l = 0;
            int[] iArr2 = this.f51737f;
            int i4 = this.f51734b - 1;
            iArr2[i4] = iArr2[i4] + 1;
            return false;
        }
        throw new JsonDataException("Expected a boolean but was " + mo44253n() + " at path " + m44242F());
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* JADX INFO: renamed from: i */
    public double mo44249i() throws IOException {
        int iM44273w = this.f51760l;
        if (iM44273w == 0) {
            iM44273w = m44273w();
        }
        if (iM44273w == 16) {
            this.f51760l = 0;
            int[] iArr = this.f51737f;
            int i3 = this.f51734b - 1;
            iArr[i3] = iArr[i3] + 1;
            return this.f51761m;
        }
        if (iM44273w == 17) {
            this.f51763o = this.f51759k.readUtf8(this.f51762n);
        } else if (iM44273w == 9) {
            this.f51763o = m44263Q(f51754q);
        } else if (iM44273w == 8) {
            this.f51763o = m44263Q(f51753p);
        } else if (iM44273w == 10) {
            this.f51763o = m44264W();
        } else if (iM44273w != 11) {
            throw new JsonDataException("Expected a double but was " + mo44253n() + " at path " + m44242F());
        }
        this.f51760l = 11;
        try {
            double d3 = Double.parseDouble(this.f51763o);
            if (this.f51738g || !(Double.isNaN(d3) || Double.isInfinite(d3))) {
                this.f51763o = null;
                this.f51760l = 0;
                int[] iArr2 = this.f51737f;
                int i4 = this.f51734b - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return d3;
            }
            throw new JsonEncodingException("JSON forbids NaN and infinities: " + d3 + " at path " + m44242F());
        } catch (NumberFormatException unused) {
            throw new JsonDataException("Expected a double but was " + this.f51763o + " at path " + m44242F());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* JADX INFO: renamed from: j */
    public int mo44250j() throws IOException {
        int iM44273w = this.f51760l;
        if (iM44273w == 0) {
            iM44273w = m44273w();
        }
        if (iM44273w == 16) {
            long j3 = this.f51761m;
            int i3 = (int) j3;
            if (j3 == i3) {
                this.f51760l = 0;
                int[] iArr = this.f51737f;
                int i4 = this.f51734b - 1;
                iArr[i4] = iArr[i4] + 1;
                return i3;
            }
            throw new JsonDataException("Expected an int but was " + this.f51761m + " at path " + m44242F());
        }
        if (iM44273w == 17) {
            this.f51763o = this.f51759k.readUtf8(this.f51762n);
        } else if (iM44273w == 9 || iM44273w == 8) {
            String strM44263Q = iM44273w == 9 ? m44263Q(f51754q) : m44263Q(f51753p);
            this.f51763o = strM44263Q;
            try {
                int i5 = Integer.parseInt(strM44263Q);
                this.f51760l = 0;
                int[] iArr2 = this.f51737f;
                int i6 = this.f51734b - 1;
                iArr2[i6] = iArr2[i6] + 1;
                return i5;
            } catch (NumberFormatException unused) {
            }
        } else if (iM44273w != 11) {
            throw new JsonDataException("Expected an int but was " + mo44253n() + " at path " + m44242F());
        }
        this.f51760l = 11;
        try {
            double d3 = Double.parseDouble(this.f51763o);
            int i7 = (int) d3;
            if (i7 == d3) {
                this.f51763o = null;
                this.f51760l = 0;
                int[] iArr3 = this.f51737f;
                int i8 = this.f51734b - 1;
                iArr3[i8] = iArr3[i8] + 1;
                return i7;
            }
            throw new JsonDataException("Expected an int but was " + this.f51763o + " at path " + m44242F());
        } catch (NumberFormatException unused2) {
            throw new JsonDataException("Expected an int but was " + this.f51763o + " at path " + m44242F());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* JADX INFO: renamed from: k */
    public String mo44251k() throws IOException {
        String strM44263Q;
        int iM44273w = this.f51760l;
        if (iM44273w == 0) {
            iM44273w = m44273w();
        }
        if (iM44273w == 14) {
            strM44263Q = m44264W();
        } else if (iM44273w == 13) {
            strM44263Q = m44263Q(f51754q);
        } else if (iM44273w == 12) {
            strM44263Q = m44263Q(f51753p);
        } else {
            if (iM44273w != 15) {
                throw new JsonDataException("Expected a name but was " + mo44253n() + " at path " + m44242F());
            }
            strM44263Q = this.f51763o;
        }
        this.f51760l = 0;
        this.f51736d[this.f51734b - 1] = strM44263Q;
        return strM44263Q;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* JADX INFO: renamed from: l */
    public String mo44252l() throws IOException {
        String utf8;
        int iM44273w = this.f51760l;
        if (iM44273w == 0) {
            iM44273w = m44273w();
        }
        if (iM44273w == 10) {
            utf8 = m44264W();
        } else if (iM44273w == 9) {
            utf8 = m44263Q(f51754q);
        } else if (iM44273w == 8) {
            utf8 = m44263Q(f51753p);
        } else if (iM44273w == 11) {
            utf8 = this.f51763o;
            this.f51763o = null;
        } else if (iM44273w == 16) {
            utf8 = Long.toString(this.f51761m);
        } else {
            if (iM44273w != 17) {
                throw new JsonDataException("Expected a string but was " + mo44253n() + " at path " + m44242F());
            }
            utf8 = this.f51759k.readUtf8(this.f51762n);
        }
        this.f51760l = 0;
        int[] iArr = this.f51737f;
        int i3 = this.f51734b - 1;
        iArr[i3] = iArr[i3] + 1;
        return utf8;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* JADX INFO: renamed from: n */
    public JsonReader.Token mo44253n() throws IOException {
        int iM44273w = this.f51760l;
        if (iM44273w == 0) {
            iM44273w = m44273w();
        }
        switch (iM44273w) {
            case 1:
                return JsonReader.Token.BEGIN_OBJECT;
            case 2:
                return JsonReader.Token.END_OBJECT;
            case 3:
                return JsonReader.Token.BEGIN_ARRAY;
            case 4:
                return JsonReader.Token.END_ARRAY;
            case 5:
            case 6:
                return JsonReader.Token.BOOLEAN;
            case 7:
                return JsonReader.Token.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return JsonReader.Token.STRING;
            case 12:
            case 13:
            case 14:
            case 15:
                return JsonReader.Token.NAME;
            case 16:
            case 17:
                return JsonReader.Token.NUMBER;
            case 18:
                return JsonReader.Token.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* JADX INFO: renamed from: q */
    public int mo44255q(JsonReader.Options options) throws IOException {
        int iM44273w = this.f51760l;
        if (iM44273w == 0) {
            iM44273w = m44273w();
        }
        if (iM44273w < 12 || iM44273w > 15) {
            return -1;
        }
        if (iM44273w == 15) {
            return m44274x(this.f51763o, options);
        }
        int iSelect = this.f51758j.select(options.f51741b);
        if (iSelect != -1) {
            this.f51760l = 0;
            this.f51736d[this.f51734b - 1] = options.f51740a[iSelect];
            return iSelect;
        }
        String str = this.f51736d[this.f51734b - 1];
        String strMo44251k = mo44251k();
        int iM44274x = m44274x(strMo44251k, options);
        if (iM44274x == -1) {
            this.f51760l = 15;
            this.f51763o = strMo44251k;
            this.f51736d[this.f51734b - 1] = str;
        }
        return iM44274x;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* JADX INFO: renamed from: r */
    public void mo44256r() throws IOException {
        if (this.f51739h) {
            throw new JsonDataException("Cannot skip unexpected " + mo44253n() + " at " + m44242F());
        }
        int iM44273w = this.f51760l;
        if (iM44273w == 0) {
            iM44273w = m44273w();
        }
        if (iM44273w == 14) {
            m44271k0();
        } else if (iM44273w == 13) {
            m44268h0(f51754q);
        } else if (iM44273w == 12) {
            m44268h0(f51753p);
        } else if (iM44273w != 15) {
            throw new JsonDataException("Expected a name but was " + mo44253n() + " at path " + m44242F());
        }
        this.f51760l = 0;
        this.f51736d[this.f51734b - 1] = "null";
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* JADX INFO: renamed from: s */
    public void mo44257s() throws IOException {
        if (this.f51739h) {
            throw new JsonDataException("Cannot skip unexpected " + mo44253n() + " at " + m44242F());
        }
        int i3 = 0;
        do {
            int iM44273w = this.f51760l;
            if (iM44273w == 0) {
                iM44273w = m44273w();
            }
            if (iM44273w == 3) {
                m44254p(1);
            } else {
                if (iM44273w == 1) {
                    m44254p(3);
                } else if (iM44273w == 4) {
                    i3--;
                    if (i3 < 0) {
                        throw new JsonDataException("Expected a value but was " + mo44253n() + " at path " + m44242F());
                    }
                    this.f51734b--;
                } else if (iM44273w == 2) {
                    i3--;
                    if (i3 < 0) {
                        throw new JsonDataException("Expected a value but was " + mo44253n() + " at path " + m44242F());
                    }
                    this.f51734b--;
                } else if (iM44273w == 14 || iM44273w == 10) {
                    m44271k0();
                } else if (iM44273w == 9 || iM44273w == 13) {
                    m44268h0(f51754q);
                } else if (iM44273w == 8 || iM44273w == 12) {
                    m44268h0(f51753p);
                } else if (iM44273w == 17) {
                    this.f51759k.skip(this.f51762n);
                } else if (iM44273w == 18) {
                    throw new JsonDataException("Expected a value but was " + mo44253n() + " at path " + m44242F());
                }
                this.f51760l = 0;
            }
            i3++;
            this.f51760l = 0;
        } while (i3 != 0);
        int[] iArr = this.f51737f;
        int i4 = this.f51734b;
        int i5 = i4 - 1;
        iArr[i5] = iArr[i5] + 1;
        this.f51736d[i4 - 1] = "null";
    }

    public String toString() {
        return "JsonReader(" + this.f51758j + ")";
    }
}
