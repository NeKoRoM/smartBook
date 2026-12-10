package com.bykv.p040vk.openvk.preload.p054a.p061d;

import com.bykv.p040vk.openvk.preload.p054a.C5562p;
import com.bykv.p040vk.openvk.preload.p054a.p056b.AbstractC5537f;
import com.bykv.p040vk.openvk.preload.p054a.p056b.p057a.C5520e;
import com.json.mediationsdk.metadata.C13781a;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import okio.internal.Buffer;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.d.a */
/* JADX INFO: loaded from: classes6.dex */
public class C5547a implements Closeable {

    /* JADX INFO: renamed from: c */
    private final Reader f62558c;

    /* JADX INFO: renamed from: i */
    private long f62564i;

    /* JADX INFO: renamed from: j */
    private int f62565j;

    /* JADX INFO: renamed from: k */
    private String f62566k;

    /* JADX INFO: renamed from: l */
    private int[] f62567l;

    /* JADX INFO: renamed from: n */
    private String[] f62569n;

    /* JADX INFO: renamed from: o */
    private int[] f62570o;

    /* JADX INFO: renamed from: a */
    public boolean f62556a = false;

    /* JADX INFO: renamed from: d */
    private final char[] f62559d = new char[1024];

    /* JADX INFO: renamed from: e */
    private int f62560e = 0;

    /* JADX INFO: renamed from: f */
    private int f62561f = 0;

    /* JADX INFO: renamed from: g */
    private int f62562g = 0;

    /* JADX INFO: renamed from: h */
    private int f62563h = 0;

    /* JADX INFO: renamed from: b */
    int f62557b = 0;

    /* JADX INFO: renamed from: m */
    private int f62568m = 1;

    static {
        AbstractC5537f.f62510a = new AbstractC5537f() { // from class: com.bykv.vk.openvk.preload.a.d.a.1
            @Override // com.bykv.p040vk.openvk.preload.p054a.p056b.AbstractC5537f
            /* JADX INFO: renamed from: a */
            public final void mo55888a(C5547a c5547a) throws IOException {
                if (c5547a instanceof C5520e) {
                    C5520e c5520e = (C5520e) c5547a;
                    c5520e.m55798a(EnumC5548b.NAME);
                    Map.Entry entry = (Map.Entry) ((Iterator) c5520e.m55805g()).next();
                    c5520e.m55799a(entry.getValue());
                    c5520e.m55799a(new C5562p((String) entry.getKey()));
                    return;
                }
                int iM55928q = c5547a.f62557b;
                if (iM55928q == 0) {
                    iM55928q = c5547a.m55928q();
                }
                if (iM55928q == 13) {
                    c5547a.f62557b = 9;
                    return;
                }
                if (iM55928q == 12) {
                    c5547a.f62557b = 8;
                } else {
                    if (iM55928q == 14) {
                        c5547a.f62557b = 10;
                        return;
                    }
                    throw new IllegalStateException("Expected a name but was " + c5547a.mo55804f() + c5547a.m55929r());
                }
            }
        };
    }

    public C5547a(Reader reader) {
        int[] iArr = new int[32];
        this.f62567l = iArr;
        iArr[0] = 6;
        this.f62569n = new String[32];
        this.f62570o = new int[32];
        this.f62558c = reader;
    }

    /* JADX INFO: renamed from: a */
    private int m55913a(boolean z2) throws IOException {
        char[] cArr = this.f62559d;
        int i3 = this.f62560e;
        int i4 = this.f62561f;
        while (true) {
            if (i3 == i4) {
                this.f62560e = i3;
                if (!m55919b(1)) {
                    if (!z2) {
                        return -1;
                    }
                    throw new EOFException("End of input" + m55929r());
                }
                i3 = this.f62560e;
                i4 = this.f62561f;
            }
            int i5 = i3 + 1;
            char c3 = cArr[i3];
            if (c3 == '\n') {
                this.f62562g++;
                this.f62563h = i5;
            } else if (c3 != ' ' && c3 != '\r' && c3 != '\t') {
                if (c3 == '/') {
                    this.f62560e = i5;
                    if (i5 == i4) {
                        this.f62560e = i3;
                        boolean zM55919b = m55919b(2);
                        this.f62560e++;
                        if (!zM55919b) {
                            return c3;
                        }
                    }
                    m55924u();
                    int i6 = this.f62560e;
                    char c4 = cArr[i6];
                    if (c4 == '*') {
                        this.f62560e = i6 + 1;
                        if (!m55916a("*/")) {
                            throw m55917b("Unterminated comment");
                        }
                        i3 = this.f62560e + 2;
                        i4 = this.f62561f;
                    } else {
                        if (c4 != '/') {
                            return c3;
                        }
                        this.f62560e = i6 + 1;
                        m55925v();
                        i3 = this.f62560e;
                        i4 = this.f62561f;
                    }
                } else {
                    if (c3 != '#') {
                        this.f62560e = i5;
                        return c3;
                    }
                    this.f62560e = i5;
                    m55924u();
                    m55925v();
                    i3 = this.f62560e;
                    i4 = this.f62561f;
                }
            }
            i3 = i5;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m55914a(int i3) {
        int i4 = this.f62568m;
        int[] iArr = this.f62567l;
        if (i4 == iArr.length) {
            int i5 = i4 * 2;
            this.f62567l = Arrays.copyOf(iArr, i5);
            this.f62570o = Arrays.copyOf(this.f62570o, i5);
            this.f62569n = (String[]) Arrays.copyOf(this.f62569n, i5);
        }
        int[] iArr2 = this.f62567l;
        int i6 = this.f62568m;
        this.f62568m = i6 + 1;
        iArr2[i6] = i3;
    }

    /* JADX INFO: renamed from: a */
    private boolean m55915a(char c3) throws IOException {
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
        m55924u();
        return false;
    }

    /* JADX INFO: renamed from: a */
    private boolean m55916a(String str) throws IOException {
        int length = str.length();
        while (true) {
            if (this.f62560e + length > this.f62561f && !m55919b(length)) {
                return false;
            }
            char[] cArr = this.f62559d;
            int i3 = this.f62560e;
            if (cArr[i3] != '\n') {
                for (int i4 = 0; i4 < length; i4++) {
                    if (this.f62559d[this.f62560e + i4] == str.charAt(i4)) {
                    }
                }
                return true;
            }
            this.f62562g++;
            this.f62563h = i3 + 1;
            this.f62560e++;
        }
    }

    /* JADX INFO: renamed from: b */
    private IOException m55917b(String str) throws IOException {
        throw new C5550d(str + m55929r());
    }

    /* JADX INFO: renamed from: b */
    private String m55918b(char c3) throws IOException {
        char[] cArr = this.f62559d;
        StringBuilder sb = null;
        while (true) {
            int i3 = this.f62560e;
            int i4 = this.f62561f;
            int i5 = i3;
            while (true) {
                if (i5 >= i4) {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max((i5 - i3) * 2, 16));
                    }
                    sb.append(cArr, i3, i5 - i3);
                    this.f62560e = i5;
                    if (m55919b(1)) {
                        break;
                    }
                    throw m55917b("Unterminated string");
                }
                int i6 = i5 + 1;
                char c4 = cArr[i5];
                if (c4 == c3) {
                    this.f62560e = i6;
                    int i7 = (i6 - i3) - 1;
                    if (sb == null) {
                        return new String(cArr, i3, i7);
                    }
                    sb.append(cArr, i3, i7);
                    return sb.toString();
                }
                if (c4 == '\\') {
                    this.f62560e = i6;
                    int i8 = i6 - i3;
                    int i9 = i8 - 1;
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i8 * 2, 16));
                    }
                    sb.append(cArr, i3, i9);
                    sb.append(m55926w());
                    break;
                }
                if (c4 == '\n') {
                    this.f62562g++;
                    this.f62563h = i6;
                }
                i5 = i6;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m55919b(int i3) throws IOException {
        int i4;
        int i5;
        char[] cArr = this.f62559d;
        int i6 = this.f62563h;
        int i7 = this.f62560e;
        this.f62563h = i6 - i7;
        int i8 = this.f62561f;
        if (i8 != i7) {
            int i9 = i8 - i7;
            this.f62561f = i9;
            System.arraycopy(cArr, i7, cArr, 0, i9);
        } else {
            this.f62561f = 0;
        }
        this.f62560e = 0;
        do {
            Reader reader = this.f62558c;
            int i10 = this.f62561f;
            int i11 = reader.read(cArr, i10, cArr.length - i10);
            if (i11 == -1) {
                return false;
            }
            i4 = this.f62561f + i11;
            this.f62561f = i4;
            if (this.f62562g == 0 && (i5 = this.f62563h) == 0 && i4 > 0 && cArr[0] == 65279) {
                this.f62560e++;
                this.f62563h = i5 + 1;
                i3++;
            }
        } while (i4 < i3);
        return true;
    }

    /* JADX INFO: renamed from: c */
    private void m55920c(char c3) throws IOException {
        char[] cArr = this.f62559d;
        while (true) {
            int i3 = this.f62560e;
            int i4 = this.f62561f;
            while (true) {
                if (i3 >= i4) {
                    this.f62560e = i3;
                    if (!m55919b(1)) {
                        throw m55917b("Unterminated string");
                    }
                    break;
                }
                int i5 = i3 + 1;
                char c4 = cArr[i3];
                if (c4 == c3) {
                    this.f62560e = i5;
                    return;
                }
                if (c4 == '\\') {
                    this.f62560e = i5;
                    m55926w();
                    break;
                } else {
                    if (c4 == '\n') {
                        this.f62562g++;
                        this.f62563h = i5;
                    }
                    i3 = i5;
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private int m55921g() throws IOException {
        String str;
        String str2;
        int i3;
        char c3 = this.f62559d[this.f62560e];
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
        int length = str.length();
        for (int i4 = 1; i4 < length; i4++) {
            if (this.f62560e + i4 >= this.f62561f && !m55919b(i4 + 1)) {
                return 0;
            }
            char c4 = this.f62559d[this.f62560e + i4];
            if (c4 != str.charAt(i4) && c4 != str2.charAt(i4)) {
                return 0;
            }
        }
        if ((this.f62560e + length < this.f62561f || m55919b(length + 1)) && m55915a(this.f62559d[this.f62560e + length])) {
            return 0;
        }
        this.f62560e += length;
        this.f62557b = i3;
        return i3;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x00f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:13:0x002e  */
    /* JADX WARN: Code duplicated, block: B:89:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:91:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:96:0x00ed  */
    /* JADX INFO: renamed from: s */
    private int m55922s() throws IOException {
        char c3;
        char[] cArr = this.f62559d;
        int i3 = this.f62560e;
        int i4 = this.f62561f;
        int i5 = 0;
        int i6 = 0;
        char c4 = 0;
        boolean z2 = true;
        long j3 = 0;
        boolean z3 = false;
        while (true) {
            if (i3 + i6 == i4) {
                if (i6 != cArr.length) {
                    if (!m55919b(i6 + 1)) {
                        break;
                    }
                    i3 = this.f62560e;
                    i4 = this.f62561f;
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
                } else {
                    return i5;
                }
            } else {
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
                            if (!m55915a(c3)) {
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
            }
        }
        if (c4 == 2 && z2 && ((j3 != Long.MIN_VALUE || z3) && (j3 != 0 || !z3))) {
            if (!z3) {
                j3 = -j3;
            }
            this.f62564i = j3;
            this.f62560e += i6;
            this.f62557b = 15;
            return 15;
        }
        if (c4 != 2 && c4 != 4 && c4 != 7) {
            return 0;
        }
        this.f62565j = i6;
        this.f62557b = 16;
        return 16;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    /* JADX INFO: renamed from: t */
    private String m55923t() throws IOException {
        String string;
        StringBuilder sb = null;
        int i3 = 0;
        while (true) {
            int i4 = 0;
            while (true) {
                int i5 = this.f62560e;
                if (i5 + i4 < this.f62561f) {
                    char c3 = this.f62559d[i5 + i4];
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
                        m55924u();
                    }
                    i3 = i4;
                } else if (i4 >= this.f62559d.length) {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i4, 16));
                    }
                    sb.append(this.f62559d, this.f62560e, i4);
                    this.f62560e += i4;
                    if (!m55919b(1)) {
                    }
                } else if (!m55919b(i4 + 1)) {
                    i3 = i4;
                }
                if (sb == null) {
                    string = new String(this.f62559d, this.f62560e, i3);
                } else {
                    sb.append(this.f62559d, this.f62560e, i3);
                    string = sb.toString();
                }
                this.f62560e += i3;
                return string;
            }
        }
    }

    /* JADX INFO: renamed from: u */
    private void m55924u() throws IOException {
        if (!this.f62556a) {
            throw m55917b("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    /* JADX INFO: renamed from: v */
    private void m55925v() throws IOException {
        char c3;
        do {
            if (this.f62560e >= this.f62561f && !m55919b(1)) {
                return;
            }
            char[] cArr = this.f62559d;
            int i3 = this.f62560e;
            int i4 = i3 + 1;
            this.f62560e = i4;
            c3 = cArr[i3];
            if (c3 == '\n') {
                this.f62562g++;
                this.f62563h = i4;
                return;
            }
        } while (c3 != '\r');
    }

    /* JADX INFO: renamed from: w */
    private char m55926w() throws IOException {
        int i3;
        if (this.f62560e == this.f62561f && !m55919b(1)) {
            throw m55917b("Unterminated escape sequence");
        }
        char[] cArr = this.f62559d;
        int i4 = this.f62560e;
        int i5 = i4 + 1;
        this.f62560e = i5;
        char c3 = cArr[i4];
        if (c3 == '\n') {
            this.f62562g++;
            this.f62563h = i5;
        } else if (c3 != '\"' && c3 != '\'' && c3 != '/' && c3 != '\\') {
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
                throw m55917b("Invalid escape sequence");
            }
            if (i4 + 5 > this.f62561f && !m55919b(4)) {
                throw m55917b("Unterminated escape sequence");
            }
            int i6 = this.f62560e;
            int i7 = i6 + 4;
            char c4 = 0;
            while (i6 < i7) {
                char c5 = this.f62559d[i6];
                char c6 = (char) (c4 << 4);
                if (c5 >= '0' && c5 <= '9') {
                    i3 = c5 - '0';
                } else if (c5 >= 'a' && c5 <= 'f') {
                    i3 = c5 - 'W';
                } else {
                    if (c5 < 'A' || c5 > 'F') {
                        throw new NumberFormatException("\\u" + new String(this.f62559d, this.f62560e, 4));
                    }
                    i3 = c5 - '7';
                }
                c4 = (char) (c6 + i3);
                i6++;
            }
            this.f62560e += 4;
            return c4;
        }
        return c3;
    }

    /* JADX INFO: renamed from: x */
    private void m55927x() throws IOException {
        m55913a(true);
        int i3 = this.f62560e;
        int i4 = i3 - 1;
        this.f62560e = i4;
        if (i3 + 4 <= this.f62561f || m55919b(5)) {
            char[] cArr = this.f62559d;
            if (cArr[i4] == ')' && cArr[i3] == ']' && cArr[i3 + 1] == '}' && cArr[i3 + 2] == '\'' && cArr[i3 + 3] == '\n') {
                this.f62560e += 5;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo55797a() throws IOException {
        int iM55928q = this.f62557b;
        if (iM55928q == 0) {
            iM55928q = m55928q();
        }
        if (iM55928q == 3) {
            m55914a(1);
            this.f62570o[this.f62568m - 1] = 0;
            this.f62557b = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + mo55804f() + m55929r());
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo55800b() throws IOException {
        int iM55928q = this.f62557b;
        if (iM55928q == 0) {
            iM55928q = m55928q();
        }
        if (iM55928q != 4) {
            throw new IllegalStateException("Expected END_ARRAY but was " + mo55804f() + m55929r());
        }
        int i3 = this.f62568m;
        this.f62568m = i3 - 1;
        int[] iArr = this.f62570o;
        int i4 = i3 - 2;
        iArr[i4] = iArr[i4] + 1;
        this.f62557b = 0;
    }

    /* JADX INFO: renamed from: c */
    public void mo55801c() throws IOException {
        int iM55928q = this.f62557b;
        if (iM55928q == 0) {
            iM55928q = m55928q();
        }
        if (iM55928q == 1) {
            m55914a(3);
            this.f62557b = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + mo55804f() + m55929r());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f62557b = 0;
        this.f62567l[0] = 8;
        this.f62568m = 1;
        this.f62558c.close();
    }

    /* JADX INFO: renamed from: d */
    public void mo55802d() throws IOException {
        int iM55928q = this.f62557b;
        if (iM55928q == 0) {
            iM55928q = m55928q();
        }
        if (iM55928q != 2) {
            throw new IllegalStateException("Expected END_OBJECT but was " + mo55804f() + m55929r());
        }
        int i3 = this.f62568m;
        int i4 = i3 - 1;
        this.f62568m = i4;
        this.f62569n[i4] = null;
        int[] iArr = this.f62570o;
        int i5 = i3 - 2;
        iArr[i5] = iArr[i5] + 1;
        this.f62557b = 0;
    }

    /* JADX INFO: renamed from: e */
    public boolean mo55803e() throws IOException {
        int iM55928q = this.f62557b;
        if (iM55928q == 0) {
            iM55928q = m55928q();
        }
        return (iM55928q == 2 || iM55928q == 4) ? false : true;
    }

    /* JADX INFO: renamed from: f */
    public EnumC5548b mo55804f() throws IOException {
        int iM55928q = this.f62557b;
        if (iM55928q == 0) {
            iM55928q = m55928q();
        }
        switch (iM55928q) {
            case 1:
                return EnumC5548b.BEGIN_OBJECT;
            case 2:
                return EnumC5548b.END_OBJECT;
            case 3:
                return EnumC5548b.BEGIN_ARRAY;
            case 4:
                return EnumC5548b.END_ARRAY;
            case 5:
            case 6:
                return EnumC5548b.BOOLEAN;
            case 7:
                return EnumC5548b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return EnumC5548b.STRING;
            case 12:
            case 13:
            case 14:
                return EnumC5548b.NAME;
            case 15:
            case 16:
                return EnumC5548b.NUMBER;
            case 17:
                return EnumC5548b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    /* JADX INFO: renamed from: h */
    public String mo55806h() throws IOException {
        String strM55918b;
        int iM55928q = this.f62557b;
        if (iM55928q == 0) {
            iM55928q = m55928q();
        }
        if (iM55928q == 14) {
            strM55918b = m55923t();
        } else if (iM55928q == 12) {
            strM55918b = m55918b('\'');
        } else {
            if (iM55928q != 13) {
                throw new IllegalStateException("Expected a name but was " + mo55804f() + m55929r());
            }
            strM55918b = m55918b('\"');
        }
        this.f62557b = 0;
        this.f62569n[this.f62568m - 1] = strM55918b;
        return strM55918b;
    }

    /* JADX INFO: renamed from: i */
    public String mo55807i() throws IOException {
        String str;
        int iM55928q = this.f62557b;
        if (iM55928q == 0) {
            iM55928q = m55928q();
        }
        if (iM55928q == 10) {
            str = m55923t();
        } else if (iM55928q == 8) {
            str = m55918b('\'');
        } else if (iM55928q == 9) {
            str = m55918b('\"');
        } else if (iM55928q == 11) {
            str = this.f62566k;
            this.f62566k = null;
        } else if (iM55928q == 15) {
            str = Long.toString(this.f62564i);
        } else {
            if (iM55928q != 16) {
                throw new IllegalStateException("Expected a string but was " + mo55804f() + m55929r());
            }
            str = new String(this.f62559d, this.f62560e, this.f62565j);
            this.f62560e += this.f62565j;
        }
        this.f62557b = 0;
        int[] iArr = this.f62570o;
        int i3 = this.f62568m - 1;
        iArr[i3] = iArr[i3] + 1;
        return str;
    }

    /* JADX INFO: renamed from: j */
    public boolean mo55808j() throws IOException {
        int iM55928q = this.f62557b;
        if (iM55928q == 0) {
            iM55928q = m55928q();
        }
        if (iM55928q == 5) {
            this.f62557b = 0;
            int[] iArr = this.f62570o;
            int i3 = this.f62568m - 1;
            iArr[i3] = iArr[i3] + 1;
            return true;
        }
        if (iM55928q != 6) {
            throw new IllegalStateException("Expected a boolean but was " + mo55804f() + m55929r());
        }
        this.f62557b = 0;
        int[] iArr2 = this.f62570o;
        int i4 = this.f62568m - 1;
        iArr2[i4] = iArr2[i4] + 1;
        return false;
    }

    /* JADX INFO: renamed from: k */
    public void mo55809k() throws IOException {
        int iM55928q = this.f62557b;
        if (iM55928q == 0) {
            iM55928q = m55928q();
        }
        if (iM55928q != 7) {
            throw new IllegalStateException("Expected null but was " + mo55804f() + m55929r());
        }
        this.f62557b = 0;
        int[] iArr = this.f62570o;
        int i3 = this.f62568m - 1;
        iArr[i3] = iArr[i3] + 1;
    }

    /* JADX INFO: renamed from: l */
    public double mo55810l() throws IOException {
        int iM55928q = this.f62557b;
        if (iM55928q == 0) {
            iM55928q = m55928q();
        }
        if (iM55928q == 15) {
            this.f62557b = 0;
            int[] iArr = this.f62570o;
            int i3 = this.f62568m - 1;
            iArr[i3] = iArr[i3] + 1;
            return this.f62564i;
        }
        if (iM55928q == 16) {
            this.f62566k = new String(this.f62559d, this.f62560e, this.f62565j);
            this.f62560e += this.f62565j;
        } else if (iM55928q == 8 || iM55928q == 9) {
            this.f62566k = m55918b(iM55928q == 8 ? '\'' : '\"');
        } else if (iM55928q == 10) {
            this.f62566k = m55923t();
        } else if (iM55928q != 11) {
            throw new IllegalStateException("Expected a double but was " + mo55804f() + m55929r());
        }
        this.f62557b = 11;
        double d3 = Double.parseDouble(this.f62566k);
        if (!this.f62556a && (Double.isNaN(d3) || Double.isInfinite(d3))) {
            throw new C5550d("JSON forbids NaN and infinities: " + d3 + m55929r());
        }
        this.f62566k = null;
        this.f62557b = 0;
        int[] iArr2 = this.f62570o;
        int i4 = this.f62568m - 1;
        iArr2[i4] = iArr2[i4] + 1;
        return d3;
    }

    /* JADX INFO: renamed from: m */
    public long mo55811m() throws IOException {
        int iM55928q = this.f62557b;
        if (iM55928q == 0) {
            iM55928q = m55928q();
        }
        if (iM55928q == 15) {
            this.f62557b = 0;
            int[] iArr = this.f62570o;
            int i3 = this.f62568m - 1;
            iArr[i3] = iArr[i3] + 1;
            return this.f62564i;
        }
        if (iM55928q == 16) {
            this.f62566k = new String(this.f62559d, this.f62560e, this.f62565j);
            this.f62560e += this.f62565j;
        } else {
            if (iM55928q != 8 && iM55928q != 9 && iM55928q != 10) {
                throw new IllegalStateException("Expected a long but was " + mo55804f() + m55929r());
            }
            if (iM55928q == 10) {
                this.f62566k = m55923t();
            } else {
                this.f62566k = m55918b(iM55928q == 8 ? '\'' : '\"');
            }
            try {
                long j3 = Long.parseLong(this.f62566k);
                this.f62557b = 0;
                int[] iArr2 = this.f62570o;
                int i4 = this.f62568m - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return j3;
            } catch (NumberFormatException unused) {
            }
        }
        this.f62557b = 11;
        double d3 = Double.parseDouble(this.f62566k);
        long j4 = (long) d3;
        if (j4 != d3) {
            throw new NumberFormatException("Expected a long but was " + this.f62566k + m55929r());
        }
        this.f62566k = null;
        this.f62557b = 0;
        int[] iArr3 = this.f62570o;
        int i5 = this.f62568m - 1;
        iArr3[i5] = iArr3[i5] + 1;
        return j4;
    }

    /* JADX INFO: renamed from: n */
    public int mo55812n() throws IOException {
        int iM55928q = this.f62557b;
        if (iM55928q == 0) {
            iM55928q = m55928q();
        }
        if (iM55928q == 15) {
            long j3 = this.f62564i;
            int i3 = (int) j3;
            if (j3 != i3) {
                throw new NumberFormatException("Expected an int but was " + this.f62564i + m55929r());
            }
            this.f62557b = 0;
            int[] iArr = this.f62570o;
            int i4 = this.f62568m - 1;
            iArr[i4] = iArr[i4] + 1;
            return i3;
        }
        if (iM55928q == 16) {
            this.f62566k = new String(this.f62559d, this.f62560e, this.f62565j);
            this.f62560e += this.f62565j;
        } else {
            if (iM55928q != 8 && iM55928q != 9 && iM55928q != 10) {
                throw new IllegalStateException("Expected an int but was " + mo55804f() + m55929r());
            }
            if (iM55928q == 10) {
                this.f62566k = m55923t();
            } else {
                this.f62566k = m55918b(iM55928q == 8 ? '\'' : '\"');
            }
            try {
                int i5 = Integer.parseInt(this.f62566k);
                this.f62557b = 0;
                int[] iArr2 = this.f62570o;
                int i6 = this.f62568m - 1;
                iArr2[i6] = iArr2[i6] + 1;
                return i5;
            } catch (NumberFormatException unused) {
            }
        }
        this.f62557b = 11;
        double d3 = Double.parseDouble(this.f62566k);
        int i7 = (int) d3;
        if (i7 != d3) {
            throw new NumberFormatException("Expected an int but was " + this.f62566k + m55929r());
        }
        this.f62566k = null;
        this.f62557b = 0;
        int[] iArr3 = this.f62570o;
        int i8 = this.f62568m - 1;
        iArr3[i8] = iArr3[i8] + 1;
        return i7;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:61:0x009d. Please report as an issue. */
    /* JADX INFO: renamed from: o */
    public void mo55813o() throws IOException {
        int i3 = 0;
        do {
            int iM55928q = this.f62557b;
            if (iM55928q == 0) {
                iM55928q = m55928q();
            }
            if (iM55928q == 3) {
                m55914a(1);
            } else {
                if (iM55928q == 1) {
                    m55914a(3);
                } else if (iM55928q == 4 || iM55928q == 2) {
                    this.f62568m--;
                    i3--;
                } else if (iM55928q == 14 || iM55928q == 10) {
                    while (true) {
                        int i4 = 0;
                        while (true) {
                            int i5 = this.f62560e;
                            if (i5 + i4 < this.f62561f) {
                                char c3 = this.f62559d[i5 + i4];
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
                                    m55924u();
                                }
                                this.f62560e += i4;
                            } else {
                                this.f62560e = i5 + i4;
                                if (!m55919b(1)) {
                                }
                            }
                        }
                    }
                } else if (iM55928q == 8 || iM55928q == 12) {
                    m55920c('\'');
                } else if (iM55928q == 9 || iM55928q == 13) {
                    m55920c('\"');
                } else if (iM55928q == 16) {
                    this.f62560e += this.f62565j;
                }
                this.f62557b = 0;
            }
            i3++;
            this.f62557b = 0;
        } while (i3 != 0);
        int[] iArr = this.f62570o;
        int i6 = this.f62568m;
        int i7 = i6 - 1;
        iArr[i7] = iArr[i7] + 1;
        this.f62569n[i6 - 1] = "null";
    }

    /* JADX INFO: renamed from: p */
    public String mo55814p() {
        StringBuilder sb = new StringBuilder("$");
        int i3 = this.f62568m;
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = this.f62567l[i4];
            if (i5 == 1 || i5 == 2) {
                sb.append('[');
                sb.append(this.f62570o[i4]);
                sb.append(']');
            } else if (i5 == 3 || i5 == 4 || i5 == 5) {
                sb.append('.');
                String str = this.f62569n[i4];
                if (str != null) {
                    sb.append(str);
                }
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: q */
    final int m55928q() throws IOException {
        int iM55913a;
        int[] iArr = this.f62567l;
        int i3 = this.f62568m;
        int i4 = iArr[i3 - 1];
        if (i4 == 1) {
            iArr[i3 - 1] = 2;
        } else if (i4 == 2) {
            int iM55913a2 = m55913a(true);
            if (iM55913a2 != 44) {
                if (iM55913a2 != 59) {
                    if (iM55913a2 != 93) {
                        throw m55917b("Unterminated array");
                    }
                    this.f62557b = 4;
                    return 4;
                }
                m55924u();
            }
        } else {
            if (i4 == 3 || i4 == 5) {
                iArr[i3 - 1] = 4;
                if (i4 == 5 && (iM55913a = m55913a(true)) != 44) {
                    if (iM55913a != 59) {
                        if (iM55913a != 125) {
                            throw m55917b("Unterminated object");
                        }
                        this.f62557b = 2;
                        return 2;
                    }
                    m55924u();
                }
                int iM55913a3 = m55913a(true);
                if (iM55913a3 == 34) {
                    this.f62557b = 13;
                    return 13;
                }
                if (iM55913a3 == 39) {
                    m55924u();
                    this.f62557b = 12;
                    return 12;
                }
                if (iM55913a3 == 125) {
                    if (i4 == 5) {
                        throw m55917b("Expected name");
                    }
                    this.f62557b = 2;
                    return 2;
                }
                m55924u();
                this.f62560e--;
                if (!m55915a((char) iM55913a3)) {
                    throw m55917b("Expected name");
                }
                this.f62557b = 14;
                return 14;
            }
            if (i4 == 4) {
                iArr[i3 - 1] = 5;
                int iM55913a4 = m55913a(true);
                if (iM55913a4 != 58) {
                    if (iM55913a4 != 61) {
                        throw m55917b("Expected ':'");
                    }
                    m55924u();
                    if (this.f62560e < this.f62561f || m55919b(1)) {
                        char[] cArr = this.f62559d;
                        int i5 = this.f62560e;
                        if (cArr[i5] == '>') {
                            this.f62560e = i5 + 1;
                        }
                    }
                }
            } else if (i4 == 6) {
                if (this.f62556a) {
                    m55927x();
                }
                this.f62567l[this.f62568m - 1] = 7;
            } else if (i4 == 7) {
                if (m55913a(false) == -1) {
                    this.f62557b = 17;
                    return 17;
                }
                m55924u();
                this.f62560e--;
            } else if (i4 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iM55913a5 = m55913a(true);
        if (iM55913a5 == 34) {
            this.f62557b = 9;
            return 9;
        }
        if (iM55913a5 == 39) {
            m55924u();
            this.f62557b = 8;
            return 8;
        }
        if (iM55913a5 != 44 && iM55913a5 != 59) {
            if (iM55913a5 == 91) {
                this.f62557b = 3;
                return 3;
            }
            if (iM55913a5 != 93) {
                if (iM55913a5 == 123) {
                    this.f62557b = 1;
                    return 1;
                }
                this.f62560e--;
                int iM55921g = m55921g();
                if (iM55921g != 0) {
                    return iM55921g;
                }
                int iM55922s = m55922s();
                if (iM55922s != 0) {
                    return iM55922s;
                }
                if (!m55915a(this.f62559d[this.f62560e])) {
                    throw m55917b("Expected value");
                }
                m55924u();
                this.f62557b = 10;
                return 10;
            }
            if (i4 == 1) {
                this.f62557b = 4;
                return 4;
            }
        }
        if (i4 != 1 && i4 != 2) {
            throw m55917b("Unexpected value");
        }
        m55924u();
        this.f62560e--;
        this.f62557b = 7;
        return 7;
    }

    /* JADX INFO: renamed from: r */
    final String m55929r() {
        return " at line " + (this.f62562g + 1) + " column " + ((this.f62560e - this.f62563h) + 1) + " path " + mo55814p();
    }

    public String toString() {
        return getClass().getSimpleName() + m55929r();
    }
}
