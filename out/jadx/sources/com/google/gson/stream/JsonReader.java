package com.google.gson.stream;

import com.google.gson.Strictness;
import com.google.gson.internal.JsonReaderInternalAccess;
import com.google.gson.internal.TroubleshootingGuide;
import com.google.gson.internal.bind.JsonTreeReader;
import com.json.mediationsdk.metadata.C13781a;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Objects;
import okio.internal.Buffer;

/* JADX INFO: loaded from: classes6.dex */
public class JsonReader implements Closeable {

    /* JADX INFO: renamed from: b */
    private final Reader f92947b;

    /* JADX INFO: renamed from: k */
    private long f92955k;

    /* JADX INFO: renamed from: l */
    private int f92956l;

    /* JADX INFO: renamed from: m */
    private String f92957m;

    /* JADX INFO: renamed from: n */
    private int[] f92958n;

    /* JADX INFO: renamed from: p */
    private String[] f92960p;

    /* JADX INFO: renamed from: q */
    private int[] f92961q;

    /* JADX INFO: renamed from: c */
    private Strictness f92948c = Strictness.LEGACY_STRICT;

    /* JADX INFO: renamed from: d */
    private final char[] f92949d = new char[1024];

    /* JADX INFO: renamed from: f */
    private int f92950f = 0;

    /* JADX INFO: renamed from: g */
    private int f92951g = 0;

    /* JADX INFO: renamed from: h */
    private int f92952h = 0;

    /* JADX INFO: renamed from: i */
    private int f92953i = 0;

    /* JADX INFO: renamed from: j */
    int f92954j = 0;

    /* JADX INFO: renamed from: o */
    private int f92959o = 1;

    static {
        JsonReaderInternalAccess.f92731a = new JsonReaderInternalAccess() { // from class: com.google.gson.stream.JsonReader.1
            @Override // com.google.gson.internal.JsonReaderInternalAccess
            /* JADX INFO: renamed from: a */
            public void mo87198a(JsonReader jsonReader) throws IOException {
                if (jsonReader instanceof JsonTreeReader) {
                    ((JsonTreeReader) jsonReader).m87265K0();
                    return;
                }
                int iM87452g = jsonReader.f92954j;
                if (iM87452g == 0) {
                    iM87452g = jsonReader.m87452g();
                }
                if (iM87452g == 13) {
                    jsonReader.f92954j = 9;
                } else if (iM87452g == 12) {
                    jsonReader.f92954j = 8;
                } else {
                    if (iM87452g != 14) {
                        throw jsonReader.m87451z0("a name");
                    }
                    jsonReader.f92954j = 10;
                }
            }
        };
    }

    public JsonReader(Reader reader) {
        int[] iArr = new int[32];
        this.f92958n = iArr;
        iArr[0] = 6;
        this.f92960p = new String[32];
        this.f92961q = new int[32];
        Objects.requireNonNull(reader, "in == null");
        this.f92947b = reader;
    }

    /* JADX INFO: renamed from: K */
    private String m87433K(char c3) throws MalformedJsonException {
        int i3;
        char[] cArr = this.f92949d;
        StringBuilder sb = null;
        do {
            int i4 = this.f92950f;
            int i5 = this.f92951g;
            while (true) {
                int i6 = i5;
                i3 = i4;
                while (true) {
                    if (i4 < i6) {
                        int i7 = i4 + 1;
                        char c4 = cArr[i4];
                        if (this.f92948c == Strictness.STRICT && c4 < ' ') {
                            throw m87450y0("Unescaped control characters (\\u0000-\\u001F) are not allowed in strict mode");
                        }
                        if (c4 == c3) {
                            this.f92950f = i7;
                            int i8 = (i7 - i3) - 1;
                            if (sb == null) {
                                return new String(cArr, i3, i8);
                            }
                            sb.append(cArr, i3, i8);
                            return sb.toString();
                        }
                        if (c4 == '\\') {
                            this.f92950f = i7;
                            int i9 = i7 - i3;
                            int i10 = i9 - 1;
                            if (sb == null) {
                                sb = new StringBuilder(Math.max(i9 * 2, 16));
                            }
                            sb.append(cArr, i3, i10);
                            sb.append(m87441i0());
                            i4 = this.f92950f;
                            i5 = this.f92951g;
                        } else {
                            if (c4 == '\n') {
                                this.f92952h++;
                                this.f92953i = i7;
                            }
                            i4 = i7;
                        }
                    }
                }
            }
            if (sb == null) {
                sb = new StringBuilder(Math.max((i4 - i3) * 2, 16));
            }
            sb.append(cArr, i3, i4 - i3);
            this.f92950f = i4;
        } while (m87442j(1));
        throw m87450y0("Unterminated string");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    /* JADX INFO: renamed from: W */
    private String m87434W() throws MalformedJsonException {
        String string;
        StringBuilder sb = null;
        int i3 = 0;
        while (true) {
            int i4 = 0;
            while (true) {
                int i5 = this.f92950f;
                if (i5 + i4 < this.f92951g) {
                    char c3 = this.f92949d[i5 + i4];
                    if (c3 != '\t' && c3 != '\n' && c3 != '\f' && c3 != '\r' && c3 != ' ') {
                        if (c3 != '#') {
                            if (c3 != ',') {
                                if (c3 != '/' && c3 != '=') {
                                    if (c3 != '{' && c3 != '}' && c3 != ':') {
                                        if (c3 != ';') {
                                            switch (c3) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i4++;
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        m87438d();
                    }
                    i3 = i4;
                } else if (i4 >= this.f92949d.length) {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i4, 16));
                    }
                    sb.append(this.f92949d, this.f92950f, i4);
                    this.f92950f += i4;
                    if (!m87442j(1)) {
                    }
                } else if (!m87442j(i4 + 1)) {
                    i3 = i4;
                }
                if (sb == null) {
                    string = new String(this.f92949d, this.f92950f, i3);
                } else {
                    sb.append(this.f92949d, this.f92950f, i3);
                    string = sb.toString();
                }
                this.f92950f += i3;
                return string;
            }
        }
    }

    /* JADX INFO: renamed from: Z */
    private int m87435Z() {
        String str;
        String str2;
        int i3;
        char c3 = this.f92949d[this.f92950f];
        if (c3 == 't' || c3 == 'T') {
            str = C13781a.f101796g;
            str2 = "TRUE";
            i3 = 5;
        } else if (c3 == 'f' || c3 == 'F') {
            str = "false";
            str2 = "FALSE";
            i3 = 6;
        } else {
            if (c3 != 'n' && c3 != 'N') {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i3 = 7;
        }
        boolean z2 = this.f92948c != Strictness.STRICT;
        int length = str.length();
        for (int i4 = 0; i4 < length; i4++) {
            if (this.f92950f + i4 >= this.f92951g && !m87442j(i4 + 1)) {
                return 0;
            }
            char c4 = this.f92949d[this.f92950f + i4];
            if (c4 != str.charAt(i4) && (!z2 || c4 != str2.charAt(i4))) {
                return 0;
            }
        }
        if ((this.f92950f + length < this.f92951g || m87442j(length + 1)) && m87446q(this.f92949d[this.f92950f + length])) {
            return 0;
        }
        this.f92950f += length;
        this.f92954j = i3;
        return i3;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x00fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x0030  */
    /* JADX WARN: Code duplicated, block: B:90:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:92:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:97:0x00ef  */
    /* JADX INFO: renamed from: b0 */
    private int m87437b0() {
        char c3;
        char[] cArr = this.f92949d;
        int i3 = this.f92950f;
        int i4 = this.f92951g;
        int i5 = 0;
        int i6 = 0;
        char c4 = 0;
        boolean z2 = true;
        long j3 = 0;
        boolean z3 = false;
        while (true) {
            if (i3 + i6 != i4) {
                c3 = cArr[i3 + i6];
                if (c3 != '+') {
                    if (c3 != 'E' || c3 == 'e') {
                        i5 = 0;
                        if (c4 == 2 && c4 != 4) {
                            return 0;
                        }
                        c4 = 5;
                    } else if (c3 == '-') {
                        i5 = 0;
                        if (c4 == 0) {
                            c4 = 1;
                            z3 = true;
                        } else if (c4 != 5) {
                            return 0;
                        }
                    } else if (c3 == '.') {
                        i5 = 0;
                        if (c4 != 2) {
                            return 0;
                        }
                        c4 = 3;
                    } else {
                        if (c3 < '0' || c3 > '9') {
                            if (!m87446q(c3)) {
                                break;
                            }
                            return 0;
                        }
                        if (c4 == 1 || c4 == 0) {
                            j3 = -(c3 - '0');
                            i5 = 0;
                            c4 = 2;
                        } else {
                            if (c4 == 2) {
                                if (j3 == 0) {
                                    return 0;
                                }
                                long j4 = (10 * j3) - ((long) (c3 - '0'));
                                z2 &= j3 > Buffer.OVERFLOW_ZONE || (j3 == Buffer.OVERFLOW_ZONE && j4 < j3);
                                j3 = j4;
                            } else if (c4 == 3) {
                                i5 = 0;
                                c4 = 4;
                            } else if (c4 == 5 || c4 == 6) {
                                i5 = 0;
                                c4 = 7;
                            }
                            i5 = 0;
                        }
                    }
                    i6++;
                } else {
                    i5 = 0;
                    if (c4 != 5) {
                        return 0;
                    }
                }
                c4 = 6;
                i6++;
            } else {
                if (i6 == cArr.length) {
                    return i5;
                }
                if (!m87442j(i6 + 1)) {
                    break;
                }
                i3 = this.f92950f;
                i4 = this.f92951g;
                c3 = cArr[i3 + i6];
                if (c3 != '+') {
                    if (c3 != 'E') {
                        i5 = 0;
                        if (c4 == 2) {
                        }
                        c4 = 5;
                    } else {
                        i5 = 0;
                        if (c4 == 2) {
                        }
                        c4 = 5;
                    }
                    i6++;
                } else {
                    i5 = 0;
                    if (c4 != 5) {
                        return 0;
                    }
                }
                c4 = 6;
                i6++;
            }
        }
        if (c4 == 2 && z2 && ((j3 != Long.MIN_VALUE || z3) && (j3 != 0 || !z3))) {
            if (!z3) {
                j3 = -j3;
            }
            this.f92955k = j3;
            this.f92950f += i6;
            this.f92954j = 15;
            return 15;
        }
        if (c4 != 2 && c4 != 4 && c4 != 7) {
            return 0;
        }
        this.f92956l = i6;
        this.f92954j = 16;
        return 16;
    }

    /* JADX INFO: renamed from: d */
    private void m87438d() throws MalformedJsonException {
        if (this.f92948c != Strictness.LENIENT) {
            throw m87450y0("Use JsonReader.setStrictness(Strictness.LENIENT) to accept malformed JSON");
        }
    }

    /* JADX INFO: renamed from: e */
    private void m87439e() throws IOException {
        m87449x(true);
        int i3 = this.f92950f;
        this.f92950f = i3 - 1;
        if (i3 + 4 <= this.f92951g || m87442j(5)) {
            int i4 = this.f92950f;
            char[] cArr = this.f92949d;
            if (cArr[i4] == ')' && cArr[i4 + 1] == ']' && cArr[i4 + 2] == '}' && cArr[i4 + 3] == '\'' && cArr[i4 + 4] == '\n') {
                this.f92950f = i4 + 5;
            }
        }
    }

    /* JADX INFO: renamed from: h0 */
    private void m87440h0(int i3) {
        int i4 = this.f92959o;
        int[] iArr = this.f92958n;
        if (i4 == iArr.length) {
            int i5 = i4 * 2;
            this.f92958n = Arrays.copyOf(iArr, i5);
            this.f92961q = Arrays.copyOf(this.f92961q, i5);
            this.f92960p = (String[]) Arrays.copyOf(this.f92960p, i5);
        }
        int[] iArr2 = this.f92958n;
        int i6 = this.f92959o;
        this.f92959o = i6 + 1;
        iArr2[i6] = i3;
    }

    /* JADX INFO: renamed from: i0 */
    private char m87441i0() throws MalformedJsonException {
        int i3;
        if (this.f92950f == this.f92951g && !m87442j(1)) {
            throw m87450y0("Unterminated escape sequence");
        }
        char[] cArr = this.f92949d;
        int i4 = this.f92950f;
        int i5 = i4 + 1;
        this.f92950f = i5;
        char c3 = cArr[i4];
        if (c3 != '\n') {
            if (c3 != '\"') {
                if (c3 != '\'') {
                    if (c3 != '/' && c3 != '\\') {
                        if (c3 == 'b') {
                            return '\b';
                        }
                        if (c3 == 'f') {
                            return '\f';
                        }
                        if (c3 == 'n') {
                            return '\n';
                        }
                        if (c3 == 'r') {
                            return '\r';
                        }
                        if (c3 == 't') {
                            return '\t';
                        }
                        if (c3 != 'u') {
                            throw m87450y0("Invalid escape sequence");
                        }
                        if (i4 + 5 > this.f92951g && !m87442j(4)) {
                            throw m87450y0("Unterminated escape sequence");
                        }
                        int i6 = this.f92950f;
                        int i7 = i6 + 4;
                        int i8 = 0;
                        while (i6 < i7) {
                            char c4 = this.f92949d[i6];
                            int i9 = i8 << 4;
                            if (c4 >= '0' && c4 <= '9') {
                                i3 = c4 - '0';
                            } else if (c4 >= 'a' && c4 <= 'f') {
                                i3 = c4 - 'W';
                            } else {
                                if (c4 < 'A' || c4 > 'F') {
                                    throw m87450y0("Malformed Unicode escape \\u" + new String(this.f92949d, this.f92950f, 4));
                                }
                                i3 = c4 - '7';
                            }
                            i8 = i9 + i3;
                            i6++;
                        }
                        this.f92950f += 4;
                        return (char) i8;
                    }
                }
            }
            return c3;
        }
        if (this.f92948c == Strictness.STRICT) {
            throw m87450y0("Cannot escape a newline character in strict mode");
        }
        this.f92952h++;
        this.f92953i = i5;
        if (this.f92948c == Strictness.STRICT) {
            throw m87450y0("Invalid escaped character \"'\" in strict mode");
        }
        return c3;
    }

    /* JADX INFO: renamed from: j */
    private boolean m87442j(int i3) throws IOException {
        int i4;
        int i5;
        char[] cArr = this.f92949d;
        int i6 = this.f92953i;
        int i7 = this.f92950f;
        this.f92953i = i6 - i7;
        int i8 = this.f92951g;
        if (i8 != i7) {
            int i9 = i8 - i7;
            this.f92951g = i9;
            System.arraycopy(cArr, i7, cArr, 0, i9);
        } else {
            this.f92951g = 0;
        }
        this.f92950f = 0;
        do {
            Reader reader = this.f92947b;
            int i10 = this.f92951g;
            int i11 = reader.read(cArr, i10, cArr.length - i10);
            if (i11 == -1) {
                return false;
            }
            i4 = this.f92951g + i11;
            this.f92951g = i4;
            if (this.f92952h == 0 && (i5 = this.f92953i) == 0 && i4 > 0 && cArr[0] == 65279) {
                this.f92950f++;
                this.f92953i = i5 + 1;
                i3++;
            }
        } while (i4 < i3);
        return true;
    }

    /* JADX INFO: renamed from: k */
    private String m87443k(boolean z2) {
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        int i3 = 0;
        while (true) {
            int i4 = this.f92959o;
            if (i3 >= i4) {
                return sb.toString();
            }
            int i5 = this.f92958n[i3];
            switch (i5) {
                case 1:
                case 2:
                    int i6 = this.f92961q[i3];
                    if (z2 && i6 > 0 && i3 == i4 - 1) {
                        i6--;
                    }
                    sb.append('[');
                    sb.append(i6);
                    sb.append(']');
                    break;
                case 3:
                case 4:
                case 5:
                    sb.append('.');
                    String str = this.f92960p[i3];
                    if (str != null) {
                        sb.append(str);
                    }
                    break;
                case 6:
                case 7:
                case 8:
                    break;
                default:
                    throw new AssertionError("Unknown scope value: " + i5);
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: k0 */
    private void m87444k0(char c3) throws MalformedJsonException {
        char[] cArr = this.f92949d;
        do {
            int i3 = this.f92950f;
            int i4 = this.f92951g;
            while (i3 < i4) {
                int i5 = i3 + 1;
                char c4 = cArr[i3];
                if (c4 == c3) {
                    this.f92950f = i5;
                    return;
                }
                if (c4 == '\\') {
                    this.f92950f = i5;
                    m87441i0();
                    i3 = this.f92950f;
                    i4 = this.f92951g;
                } else {
                    if (c4 == '\n') {
                        this.f92952h++;
                        this.f92953i = i5;
                    }
                    i3 = i5;
                }
            }
            this.f92950f = i3;
        } while (m87442j(1));
        throw m87450y0("Unterminated string");
    }

    /* JADX INFO: renamed from: l0 */
    private boolean m87445l0(String str) {
        int length = str.length();
        while (true) {
            if (this.f92950f + length > this.f92951g && !m87442j(length)) {
                return false;
            }
            char[] cArr = this.f92949d;
            int i3 = this.f92950f;
            if (cArr[i3] != '\n') {
                for (int i4 = 0; i4 < length; i4++) {
                    if (this.f92949d[this.f92950f + i4] == str.charAt(i4)) {
                    }
                }
                return true;
            }
            this.f92952h++;
            this.f92953i = i3 + 1;
            this.f92950f++;
        }
    }

    /* JADX INFO: renamed from: q */
    private boolean m87446q(char c3) throws MalformedJsonException {
        if (c3 == '\t' || c3 == '\n' || c3 == '\f' || c3 == '\r' || c3 == ' ') {
            return false;
        }
        if (c3 != '#') {
            if (c3 == ',') {
                return false;
            }
            if (c3 != '/' && c3 != '=') {
                if (c3 == '{' || c3 == '}' || c3 == ':') {
                    return false;
                }
                if (c3 != ';') {
                    switch (c3) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        m87438d();
        return false;
    }

    /* JADX INFO: renamed from: r0 */
    private void m87447r0() {
        char c3;
        do {
            if (this.f92950f >= this.f92951g && !m87442j(1)) {
                return;
            }
            char[] cArr = this.f92949d;
            int i3 = this.f92950f;
            int i4 = i3 + 1;
            this.f92950f = i4;
            c3 = cArr[i3];
            if (c3 == '\n') {
                this.f92952h++;
                this.f92953i = i4;
                return;
            }
        } while (c3 != '\r');
    }

    /* JADX INFO: renamed from: s0 */
    private void m87448s0() throws MalformedJsonException {
        do {
            int i3 = 0;
            while (true) {
                int i4 = this.f92950f;
                if (i4 + i3 < this.f92951g) {
                    char c3 = this.f92949d[i4 + i3];
                    if (c3 != '\t' && c3 != '\n' && c3 != '\f' && c3 != '\r' && c3 != ' ') {
                        if (c3 != '#') {
                            if (c3 != ',') {
                                if (c3 != '/' && c3 != '=') {
                                    if (c3 != '{' && c3 != '}' && c3 != ':') {
                                        if (c3 != ';') {
                                            switch (c3) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i3++;
                                                    break;
                                            }
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        m87438d();
                    }
                    this.f92950f += i3;
                    return;
                }
                this.f92950f = i4 + i3;
            }
        } while (m87442j(1));
    }

    /* JADX INFO: renamed from: x */
    private int m87449x(boolean z2) throws IOException {
        char[] cArr = this.f92949d;
        int i3 = this.f92950f;
        int i4 = this.f92951g;
        while (true) {
            if (i3 == i4) {
                this.f92950f = i3;
                if (!m87442j(1)) {
                    if (!z2) {
                        return -1;
                    }
                    throw new EOFException("End of input" + m87456r());
                }
                i3 = this.f92950f;
                i4 = this.f92951g;
            }
            int i5 = i3 + 1;
            char c3 = cArr[i3];
            if (c3 == '\n') {
                this.f92952h++;
                this.f92953i = i5;
            } else if (c3 != ' ' && c3 != '\r' && c3 != '\t') {
                if (c3 == '/') {
                    this.f92950f = i5;
                    if (i5 == i4) {
                        this.f92950f = i3;
                        boolean zM87442j = m87442j(2);
                        this.f92950f++;
                        if (!zM87442j) {
                            return c3;
                        }
                    }
                    m87438d();
                    int i6 = this.f92950f;
                    char c4 = cArr[i6];
                    if (c4 == '*') {
                        this.f92950f = i6 + 1;
                        if (!m87445l0("*/")) {
                            throw m87450y0("Unterminated comment");
                        }
                        i3 = this.f92950f + 2;
                        i4 = this.f92951g;
                    } else {
                        if (c4 != '/') {
                            return c3;
                        }
                        this.f92950f = i6 + 1;
                        m87447r0();
                        i3 = this.f92950f;
                        i4 = this.f92951g;
                    }
                } else {
                    if (c3 != '#') {
                        this.f92950f = i5;
                        return c3;
                    }
                    this.f92950f = i5;
                    m87438d();
                    m87447r0();
                    i3 = this.f92950f;
                    i4 = this.f92951g;
                }
            }
            i3 = i5;
        }
    }

    /* JADX INFO: renamed from: y0 */
    private MalformedJsonException m87450y0(String str) throws MalformedJsonException {
        throw new MalformedJsonException(str + m87456r() + "\nSee " + TroubleshootingGuide.m87236a("malformed-json"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z0 */
    public IllegalStateException m87451z0(String str) {
        return new IllegalStateException("Expected " + str + " but was " + mo87267Y() + m87456r() + "\nSee " + TroubleshootingGuide.m87236a(mo87267Y() == JsonToken.NULL ? "adapter-not-null-safe" : "unexpected-json-structure"));
    }

    /* JADX INFO: renamed from: F */
    public String mo87263F() {
        return m87443k(false);
    }

    /* JADX INFO: renamed from: J */
    public void mo87264J() throws IOException {
        int iM87452g = this.f92954j;
        if (iM87452g == 0) {
            iM87452g = m87452g();
        }
        if (iM87452g != 7) {
            throw m87451z0("null");
        }
        this.f92954j = 0;
        int[] iArr = this.f92961q;
        int i3 = this.f92959o - 1;
        iArr[i3] = iArr[i3] + 1;
    }

    /* JADX INFO: renamed from: Q */
    public String mo87266Q() throws IOException {
        String str;
        int iM87452g = this.f92954j;
        if (iM87452g == 0) {
            iM87452g = m87452g();
        }
        if (iM87452g == 10) {
            str = m87434W();
        } else if (iM87452g == 8) {
            str = m87433K('\'');
        } else if (iM87452g == 9) {
            str = m87433K('\"');
        } else if (iM87452g == 11) {
            str = this.f92957m;
            this.f92957m = null;
        } else if (iM87452g == 15) {
            str = Long.toString(this.f92955k);
        } else {
            if (iM87452g != 16) {
                throw m87451z0("a string");
            }
            str = new String(this.f92949d, this.f92950f, this.f92956l);
            this.f92950f += this.f92956l;
        }
        this.f92954j = 0;
        int[] iArr = this.f92961q;
        int i3 = this.f92959o - 1;
        iArr[i3] = iArr[i3] + 1;
        return str;
    }

    /* JADX INFO: renamed from: Y */
    public JsonToken mo87267Y() throws IOException {
        int iM87452g = this.f92954j;
        if (iM87452g == 0) {
            iM87452g = m87452g();
        }
        switch (iM87452g) {
            case 1:
                return JsonToken.BEGIN_OBJECT;
            case 2:
                return JsonToken.END_OBJECT;
            case 3:
                return JsonToken.BEGIN_ARRAY;
            case 4:
                return JsonToken.END_ARRAY;
            case 5:
            case 6:
                return JsonToken.BOOLEAN;
            case 7:
                return JsonToken.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return JsonToken.STRING;
            case 12:
            case 13:
            case 14:
                return JsonToken.NAME;
            case 15:
            case 16:
                return JsonToken.NUMBER;
            case 17:
                return JsonToken.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo87268b() throws IOException {
        int iM87452g = this.f92954j;
        if (iM87452g == 0) {
            iM87452g = m87452g();
        }
        if (iM87452g != 3) {
            throw m87451z0("BEGIN_ARRAY");
        }
        m87440h0(1);
        this.f92961q[this.f92959o - 1] = 0;
        this.f92954j = 0;
    }

    /* JADX INFO: renamed from: c */
    public void mo87269c() throws IOException {
        int iM87452g = this.f92954j;
        if (iM87452g == 0) {
            iM87452g = m87452g();
        }
        if (iM87452g != 1) {
            throw m87451z0("BEGIN_OBJECT");
        }
        m87440h0(3);
        this.f92954j = 0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f92954j = 0;
        this.f92958n[0] = 8;
        this.f92959o = 1;
        this.f92947b.close();
    }

    /* JADX INFO: renamed from: g */
    int m87452g() throws IOException {
        int iM87449x;
        int[] iArr = this.f92958n;
        int i3 = this.f92959o;
        int i4 = iArr[i3 - 1];
        if (i4 == 1) {
            iArr[i3 - 1] = 2;
        } else if (i4 == 2) {
            int iM87449x2 = m87449x(true);
            if (iM87449x2 != 44) {
                if (iM87449x2 != 59) {
                    if (iM87449x2 != 93) {
                        throw m87450y0("Unterminated array");
                    }
                    this.f92954j = 4;
                    return 4;
                }
                m87438d();
            }
        } else {
            if (i4 == 3 || i4 == 5) {
                iArr[i3 - 1] = 4;
                if (i4 == 5 && (iM87449x = m87449x(true)) != 44) {
                    if (iM87449x != 59) {
                        if (iM87449x != 125) {
                            throw m87450y0("Unterminated object");
                        }
                        this.f92954j = 2;
                        return 2;
                    }
                    m87438d();
                }
                int iM87449x3 = m87449x(true);
                if (iM87449x3 == 34) {
                    this.f92954j = 13;
                    return 13;
                }
                if (iM87449x3 == 39) {
                    m87438d();
                    this.f92954j = 12;
                    return 12;
                }
                if (iM87449x3 == 125) {
                    if (i4 == 5) {
                        throw m87450y0("Expected name");
                    }
                    this.f92954j = 2;
                    return 2;
                }
                m87438d();
                this.f92950f--;
                if (!m87446q((char) iM87449x3)) {
                    throw m87450y0("Expected name");
                }
                this.f92954j = 14;
                return 14;
            }
            if (i4 == 4) {
                iArr[i3 - 1] = 5;
                int iM87449x4 = m87449x(true);
                if (iM87449x4 != 58) {
                    if (iM87449x4 != 61) {
                        throw m87450y0("Expected ':'");
                    }
                    m87438d();
                    if (this.f92950f < this.f92951g || m87442j(1)) {
                        char[] cArr = this.f92949d;
                        int i5 = this.f92950f;
                        if (cArr[i5] == '>') {
                            this.f92950f = i5 + 1;
                        }
                    }
                }
            } else if (i4 == 6) {
                if (this.f92948c == Strictness.LENIENT) {
                    m87439e();
                }
                this.f92958n[this.f92959o - 1] = 7;
            } else if (i4 == 7) {
                if (m87449x(false) == -1) {
                    this.f92954j = 17;
                    return 17;
                }
                m87438d();
                this.f92950f--;
            } else if (i4 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iM87449x5 = m87449x(true);
        if (iM87449x5 == 34) {
            this.f92954j = 9;
            return 9;
        }
        if (iM87449x5 == 39) {
            m87438d();
            this.f92954j = 8;
            return 8;
        }
        if (iM87449x5 != 44 && iM87449x5 != 59) {
            if (iM87449x5 == 91) {
                this.f92954j = 3;
                return 3;
            }
            if (iM87449x5 != 93) {
                if (iM87449x5 == 123) {
                    this.f92954j = 1;
                    return 1;
                }
                this.f92950f--;
                int iM87435Z = m87435Z();
                if (iM87435Z != 0) {
                    return iM87435Z;
                }
                int iM87437b0 = m87437b0();
                if (iM87437b0 != 0) {
                    return iM87437b0;
                }
                if (!m87446q(this.f92949d[this.f92950f])) {
                    throw m87450y0("Expected value");
                }
                m87438d();
                this.f92954j = 10;
                return 10;
            }
            if (i4 == 1) {
                this.f92954j = 4;
                return 4;
            }
        }
        if (i4 != 1 && i4 != 2) {
            throw m87450y0("Unexpected value");
        }
        m87438d();
        this.f92950f--;
        this.f92954j = 7;
        return 7;
    }

    /* JADX INFO: renamed from: h */
    public void mo87270h() throws IOException {
        int iM87452g = this.f92954j;
        if (iM87452g == 0) {
            iM87452g = m87452g();
        }
        if (iM87452g != 4) {
            throw m87451z0("END_ARRAY");
        }
        int i3 = this.f92959o;
        this.f92959o = i3 - 1;
        int[] iArr = this.f92961q;
        int i4 = i3 - 2;
        iArr[i4] = iArr[i4] + 1;
        this.f92954j = 0;
    }

    /* JADX INFO: renamed from: i */
    public void mo87271i() throws IOException {
        int iM87452g = this.f92954j;
        if (iM87452g == 0) {
            iM87452g = m87452g();
        }
        if (iM87452g != 2) {
            throw m87451z0("END_OBJECT");
        }
        int i3 = this.f92959o;
        int i4 = i3 - 1;
        this.f92959o = i4;
        this.f92960p[i4] = null;
        int[] iArr = this.f92961q;
        int i5 = i3 - 2;
        iArr[i5] = iArr[i5] + 1;
        this.f92954j = 0;
    }

    /* JADX INFO: renamed from: j0 */
    public final void m87453j0(Strictness strictness) {
        Objects.requireNonNull(strictness);
        this.f92948c = strictness;
    }

    /* JADX INFO: renamed from: l */
    public String mo87272l() {
        return m87443k(true);
    }

    /* JADX INFO: renamed from: m */
    public final Strictness m87454m() {
        return this.f92948c;
    }

    /* JADX INFO: renamed from: n */
    public boolean mo87273n() throws IOException {
        int iM87452g = this.f92954j;
        if (iM87452g == 0) {
            iM87452g = m87452g();
        }
        return (iM87452g == 2 || iM87452g == 4 || iM87452g == 17) ? false : true;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m87455p() {
        return this.f92948c == Strictness.LENIENT;
    }

    /* JADX INFO: renamed from: r */
    String m87456r() {
        return " at line " + (this.f92952h + 1) + " column " + ((this.f92950f - this.f92953i) + 1) + " path " + mo87263F();
    }

    /* JADX INFO: renamed from: s */
    public boolean mo87274s() throws IOException {
        int iM87452g = this.f92954j;
        if (iM87452g == 0) {
            iM87452g = m87452g();
        }
        if (iM87452g == 5) {
            this.f92954j = 0;
            int[] iArr = this.f92961q;
            int i3 = this.f92959o - 1;
            iArr[i3] = iArr[i3] + 1;
            return true;
        }
        if (iM87452g != 6) {
            throw m87451z0("a boolean");
        }
        this.f92954j = 0;
        int[] iArr2 = this.f92961q;
        int i4 = this.f92959o - 1;
        iArr2[i4] = iArr2[i4] + 1;
        return false;
    }

    /* JADX INFO: renamed from: t */
    public double mo87275t() throws IOException {
        int iM87452g = this.f92954j;
        if (iM87452g == 0) {
            iM87452g = m87452g();
        }
        if (iM87452g == 15) {
            this.f92954j = 0;
            int[] iArr = this.f92961q;
            int i3 = this.f92959o - 1;
            iArr[i3] = iArr[i3] + 1;
            return this.f92955k;
        }
        if (iM87452g == 16) {
            this.f92957m = new String(this.f92949d, this.f92950f, this.f92956l);
            this.f92950f += this.f92956l;
        } else if (iM87452g == 8 || iM87452g == 9) {
            this.f92957m = m87433K(iM87452g == 8 ? '\'' : '\"');
        } else if (iM87452g == 10) {
            this.f92957m = m87434W();
        } else if (iM87452g != 11) {
            throw m87451z0("a double");
        }
        this.f92954j = 11;
        double d3 = Double.parseDouble(this.f92957m);
        if (this.f92948c != Strictness.LENIENT && (Double.isNaN(d3) || Double.isInfinite(d3))) {
            throw m87450y0("JSON forbids NaN and infinities: " + d3);
        }
        this.f92957m = null;
        this.f92954j = 0;
        int[] iArr2 = this.f92961q;
        int i4 = this.f92959o - 1;
        iArr2[i4] = iArr2[i4] + 1;
        return d3;
    }

    public String toString() {
        return getClass().getSimpleName() + m87456r();
    }

    /* JADX INFO: renamed from: u */
    public int mo87276u() throws IOException {
        int iM87452g = this.f92954j;
        if (iM87452g == 0) {
            iM87452g = m87452g();
        }
        if (iM87452g == 15) {
            long j3 = this.f92955k;
            int i3 = (int) j3;
            if (j3 == i3) {
                this.f92954j = 0;
                int[] iArr = this.f92961q;
                int i4 = this.f92959o - 1;
                iArr[i4] = iArr[i4] + 1;
                return i3;
            }
            throw new NumberFormatException("Expected an int but was " + this.f92955k + m87456r());
        }
        if (iM87452g == 16) {
            this.f92957m = new String(this.f92949d, this.f92950f, this.f92956l);
            this.f92950f += this.f92956l;
        } else {
            if (iM87452g != 8 && iM87452g != 9 && iM87452g != 10) {
                throw m87451z0("an int");
            }
            if (iM87452g == 10) {
                this.f92957m = m87434W();
            } else {
                this.f92957m = m87433K(iM87452g == 8 ? '\'' : '\"');
            }
            try {
                int i5 = Integer.parseInt(this.f92957m);
                this.f92954j = 0;
                int[] iArr2 = this.f92961q;
                int i6 = this.f92959o - 1;
                iArr2[i6] = iArr2[i6] + 1;
                return i5;
            } catch (NumberFormatException unused) {
            }
        }
        this.f92954j = 11;
        double d3 = Double.parseDouble(this.f92957m);
        int i7 = (int) d3;
        if (i7 != d3) {
            throw new NumberFormatException("Expected an int but was " + this.f92957m + m87456r());
        }
        this.f92957m = null;
        this.f92954j = 0;
        int[] iArr3 = this.f92961q;
        int i8 = this.f92959o - 1;
        iArr3[i8] = iArr3[i8] + 1;
        return i7;
    }

    /* JADX INFO: renamed from: v */
    public long mo87277v() throws IOException {
        int iM87452g = this.f92954j;
        if (iM87452g == 0) {
            iM87452g = m87452g();
        }
        if (iM87452g == 15) {
            this.f92954j = 0;
            int[] iArr = this.f92961q;
            int i3 = this.f92959o - 1;
            iArr[i3] = iArr[i3] + 1;
            return this.f92955k;
        }
        if (iM87452g == 16) {
            this.f92957m = new String(this.f92949d, this.f92950f, this.f92956l);
            this.f92950f += this.f92956l;
        } else {
            if (iM87452g != 8 && iM87452g != 9 && iM87452g != 10) {
                throw m87451z0("a long");
            }
            if (iM87452g == 10) {
                this.f92957m = m87434W();
            } else {
                this.f92957m = m87433K(iM87452g == 8 ? '\'' : '\"');
            }
            try {
                long j3 = Long.parseLong(this.f92957m);
                this.f92954j = 0;
                int[] iArr2 = this.f92961q;
                int i4 = this.f92959o - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return j3;
            } catch (NumberFormatException unused) {
            }
        }
        this.f92954j = 11;
        double d3 = Double.parseDouble(this.f92957m);
        long j4 = (long) d3;
        if (j4 != d3) {
            throw new NumberFormatException("Expected a long but was " + this.f92957m + m87456r());
        }
        this.f92957m = null;
        this.f92954j = 0;
        int[] iArr3 = this.f92961q;
        int i5 = this.f92959o - 1;
        iArr3[i5] = iArr3[i5] + 1;
        return j4;
    }

    /* JADX INFO: renamed from: w */
    public String mo87278w() throws IOException {
        String strM87433K;
        int iM87452g = this.f92954j;
        if (iM87452g == 0) {
            iM87452g = m87452g();
        }
        if (iM87452g == 14) {
            strM87433K = m87434W();
        } else if (iM87452g == 12) {
            strM87433K = m87433K('\'');
        } else {
            if (iM87452g != 13) {
                throw m87451z0("a name");
            }
            strM87433K = m87433K('\"');
        }
        this.f92954j = 0;
        this.f92960p[this.f92959o - 1] = strM87433K;
        return strM87433K;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: w0 */
    public void mo87279w0() throws IOException {
        int i3 = 0;
        do {
            int iM87452g = this.f92954j;
            if (iM87452g == 0) {
                iM87452g = m87452g();
            }
            switch (iM87452g) {
                case 1:
                    m87440h0(3);
                    i3++;
                    this.f92954j = 0;
                    break;
                case 2:
                    if (i3 == 0) {
                        this.f92960p[this.f92959o - 1] = null;
                    }
                    this.f92959o--;
                    i3--;
                    this.f92954j = 0;
                    break;
                case 3:
                    m87440h0(1);
                    i3++;
                    this.f92954j = 0;
                    break;
                case 4:
                    this.f92959o--;
                    i3--;
                    this.f92954j = 0;
                    break;
                case 5:
                case 6:
                case 7:
                case 11:
                case 15:
                default:
                    this.f92954j = 0;
                    break;
                case 8:
                    m87444k0('\'');
                    this.f92954j = 0;
                    break;
                case 9:
                    m87444k0('\"');
                    this.f92954j = 0;
                    break;
                case 10:
                    m87448s0();
                    this.f92954j = 0;
                    break;
                case 12:
                    m87444k0('\'');
                    if (i3 == 0) {
                        this.f92960p[this.f92959o - 1] = "<skipped>";
                    }
                    this.f92954j = 0;
                    break;
                case 13:
                    m87444k0('\"');
                    if (i3 == 0) {
                        this.f92960p[this.f92959o - 1] = "<skipped>";
                    }
                    this.f92954j = 0;
                    break;
                case 14:
                    m87448s0();
                    if (i3 == 0) {
                        this.f92960p[this.f92959o - 1] = "<skipped>";
                    }
                    this.f92954j = 0;
                    break;
                case 16:
                    this.f92950f += this.f92956l;
                    this.f92954j = 0;
                    break;
                case 17:
                    break;
            }
            return;
        } while (i3 > 0);
        int[] iArr = this.f92961q;
        int i4 = this.f92959o - 1;
        iArr[i4] = iArr[i4] + 1;
    }
}
