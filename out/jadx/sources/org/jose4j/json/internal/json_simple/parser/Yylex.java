package org.jose4j.json.internal.json_simple.parser;

import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import io.appmetrica.analytics.impl.C24020c9;
import java.io.IOException;
import java.io.Reader;
import java.math.BigInteger;
import okhttp3.internal.http2.Http2;

/* JADX INFO: loaded from: classes11.dex */
class Yylex {

    /* JADX INFO: renamed from: o */
    private static final int[] f186307o = {0, 0, 1, 1};

    /* JADX INFO: renamed from: p */
    private static final char[] f186308p = m163884m("\t\u0000\u0001\u0007\u0001\u0007\u0002\u0000\u0001\u0007\u0012\u0000\u0001\u0007\u0001\u0000\u0001\t\b\u0000\u0001\u0006\u0001\u0019\u0001\u0002\u0001\u0004\u0001\n\n\u0003\u0001\u001a\u0006\u0000\u0004\u0001\u0001\u0005\u0001\u0001\u0014\u0000\u0001\u0017\u0001\b\u0001\u0018\u0003\u0000\u0001\u0012\u0001\u000b\u0002\u0001\u0001\u0011\u0001\f\u0005\u0000\u0001\u0013\u0001\u0000\u0001\r\u0003\u0000\u0001\u000e\u0001\u0014\u0001\u000f\u0001\u0010\u0005\u0000\u0001\u0015\u0001\u0000\u0001\u0016ﾂ\u0000");

    /* JADX INFO: renamed from: q */
    private static final int[] f186309q = m163881j();

    /* JADX INFO: renamed from: r */
    private static final int[] f186310r = m163886o();

    /* JADX INFO: renamed from: s */
    private static final int[] f186311s = {2, 2, 3, 4, 2, 2, 2, 5, 2, 6, 2, 2, 7, 8, 2, 9, 2, 2, 2, 2, 2, 10, 11, 12, 13, 14, 15, 16, 16, 16, 16, 16, 16, 16, 16, 17, 18, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 4, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 4, 19, 20, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 20, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 5, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 21, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 22, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 23, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 16, 16, 16, 16, 16, 16, 16, 16, -1, -1, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, -1, -1, -1, -1, -1, -1, -1, -1, 24, 25, 26, 27, 28, 29, 30, 31, 32, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 33, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 34, 35, -1, -1, 34, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 37, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 38, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 39, -1, 39, -1, 39, -1, -1, -1, -1, -1, 39, 39, -1, -1, -1, -1, 39, 39, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 33, -1, 20, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 20, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 35, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 38, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 40, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 41, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 42, -1, 42, -1, 42, -1, -1, -1, -1, -1, 42, 42, -1, -1, -1, -1, 42, 42, -1, -1, -1, -1, -1, -1, -1, -1, -1, 43, -1, 43, -1, 43, -1, -1, -1, -1, -1, 43, 43, -1, -1, -1, -1, 43, 43, -1, -1, -1, -1, -1, -1, -1, -1, -1, 44, -1, 44, -1, 44, -1, -1, -1, -1, -1, 44, 44, -1, -1, -1, -1, 44, 44, -1, -1, -1, -1, -1, -1, -1, -1};

    /* JADX INFO: renamed from: t */
    private static final String[] f186312t = {"Unkown internal scanner error", "Error: could not match input", "Error: pushback value was too large"};

    /* JADX INFO: renamed from: u */
    private static final int[] f186313u = m163883l();

    /* JADX INFO: renamed from: a */
    private Reader f186314a;

    /* JADX INFO: renamed from: b */
    private int f186315b;

    /* JADX INFO: renamed from: e */
    private int f186318e;

    /* JADX INFO: renamed from: f */
    private int f186319f;

    /* JADX INFO: renamed from: g */
    private int f186320g;

    /* JADX INFO: renamed from: h */
    private int f186321h;

    /* JADX INFO: renamed from: i */
    private int f186322i;

    /* JADX INFO: renamed from: j */
    private int f186323j;

    /* JADX INFO: renamed from: k */
    private int f186324k;

    /* JADX INFO: renamed from: m */
    private boolean f186326m;

    /* JADX INFO: renamed from: c */
    private int f186316c = 0;

    /* JADX INFO: renamed from: d */
    private char[] f186317d = new char[Http2.INITIAL_MAX_FRAME_SIZE];

    /* JADX INFO: renamed from: l */
    private boolean f186325l = true;

    /* JADX INFO: renamed from: n */
    private StringBuilder f186327n = new StringBuilder();

    Yylex(Reader reader) {
        this.f186314a = reader;
    }

    /* JADX INFO: renamed from: g */
    private boolean m163878g() throws IOException {
        int i3;
        int i4 = this.f186320g;
        if (i4 > 0) {
            char[] cArr = this.f186317d;
            System.arraycopy(cArr, i4, cArr, 0, this.f186321h - i4);
            int i5 = this.f186321h;
            int i6 = this.f186320g;
            this.f186321h = i5 - i6;
            this.f186319f -= i6;
            this.f186318e -= i6;
            this.f186320g = 0;
        }
        int i7 = this.f186319f;
        char[] cArr2 = this.f186317d;
        if (i7 >= cArr2.length) {
            char[] cArr3 = new char[i7 * 2];
            System.arraycopy(cArr2, 0, cArr3, 0, cArr2.length);
            this.f186317d = cArr3;
        }
        Reader reader = this.f186314a;
        char[] cArr4 = this.f186317d;
        int i8 = this.f186321h;
        int i9 = reader.read(cArr4, i8, cArr4.length - i8);
        if (i9 > 0) {
            this.f186321h += i9;
            return false;
        }
        if (i9 != 0 || (i3 = this.f186314a.read()) == -1) {
            return true;
        }
        char[] cArr5 = this.f186317d;
        int i10 = this.f186321h;
        this.f186321h = i10 + 1;
        cArr5[i10] = (char) i3;
        return false;
    }

    /* JADX INFO: renamed from: h */
    private void m163879h(int i3) {
        String str;
        try {
            str = f186312t[i3];
        } catch (ArrayIndexOutOfBoundsException unused) {
            str = f186312t[0];
        }
        throw new Error(str);
    }

    /* JADX INFO: renamed from: i */
    private static int m163880i(String str, int i3, int[] iArr) {
        int length = str.length();
        int i4 = 0;
        while (i4 < length) {
            int i5 = i4 + 1;
            int iCharAt = str.charAt(i4);
            i4 += 2;
            char cCharAt = str.charAt(i5);
            do {
                iArr[i3] = cCharAt;
                iCharAt--;
                i3++;
            } while (iCharAt > 0);
        }
        return i3;
    }

    /* JADX INFO: renamed from: j */
    private static int[] m163881j() {
        int[] iArr = new int[45];
        m163880i("\u0002\u0000\u0002\u0001\u0001\u0002\u0001\u0003\u0001\u0004\u0003\u0001\u0001\u0005\u0001\u0006\u0001\u0007\u0001\b\u0001\t\u0001\n\u0001\u000b\u0001\f\u0001\r\u0005\u0000\u0001\f\u0001\u000e\u0001\u000f\u0001\u0010\u0001\u0011\u0001\u0012\u0001\u0013\u0001\u0014\u0001\u0000\u0001\u0015\u0001\u0000\u0001\u0015\u0004\u0000\u0001\u0016\u0001\u0017\u0002\u0000\u0001\u0018", 0, iArr);
        return iArr;
    }

    /* JADX INFO: renamed from: k */
    private static int m163882k(String str, int i3, int[] iArr) {
        int length = str.length();
        int i4 = 0;
        while (i4 < length) {
            int i5 = i4 + 1;
            int iCharAt = str.charAt(i4);
            i4 += 2;
            char cCharAt = str.charAt(i5);
            do {
                iArr[i3] = cCharAt;
                iCharAt--;
                i3++;
            } while (iCharAt > 0);
        }
        return i3;
    }

    /* JADX INFO: renamed from: l */
    private static int[] m163883l() {
        int[] iArr = new int[45];
        m163882k("\u0002\u0000\u0001\t\u0003\u0001\u0001\t\u0003\u0001\u0006\t\u0002\u0001\u0001\t\u0005\u0000\b\t\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0004\u0000\u0002\t\u0002\u0000\u0001\t", 0, iArr);
        return iArr;
    }

    /* JADX INFO: renamed from: m */
    private static char[] m163884m(String str) {
        char[] cArr = new char[65536];
        int i3 = 0;
        int i4 = 0;
        while (i3 < 90) {
            int i5 = i3 + 1;
            int iCharAt = str.charAt(i3);
            i3 += 2;
            char cCharAt = str.charAt(i5);
            do {
                cArr[i4] = cCharAt;
                iCharAt--;
                i4++;
            } while (iCharAt > 0);
        }
        return cArr;
    }

    /* JADX INFO: renamed from: n */
    private static int m163885n(String str, int i3, int[] iArr) {
        int length = str.length();
        int i4 = 0;
        while (i4 < length) {
            int i5 = i4 + 1;
            int iCharAt = str.charAt(i4) << 16;
            i4 += 2;
            iArr[i3] = str.charAt(i5) | iCharAt;
            i3++;
        }
        return i3;
    }

    /* JADX INFO: renamed from: o */
    private static int[] m163886o() {
        int[] iArr = new int[45];
        m163885n("\u0000\u0000\u0000\u001b\u00006\u0000Q\u0000l\u0000\u0087\u00006\u0000¢\u0000½\u0000Ø\u00006\u00006\u00006\u00006\u00006\u00006\u0000ó\u0000Ď\u00006\u0000ĩ\u0000ń\u0000ş\u0000ź\u0000ƕ\u00006\u00006\u00006\u00006\u00006\u00006\u00006\u00006\u0000ư\u0000ǋ\u0000Ǧ\u0000Ǧ\u0000ȁ\u0000Ȝ\u0000ȷ\u0000ɒ\u00006\u00006\u0000ɭ\u0000ʈ\u00006", 0, iArr);
        return iArr;
    }

    /* JADX INFO: renamed from: a */
    int m163887a() {
        return this.f186323j;
    }

    /* JADX INFO: renamed from: b */
    public final void m163888b(int i3) {
        this.f186316c = i3;
    }

    /* JADX INFO: renamed from: c */
    public final char m163889c(int i3) {
        return this.f186317d[this.f186320g + i3];
    }

    /* JADX INFO: renamed from: d */
    public Yytoken m163890d() throws ParseException, IOException {
        byte b3;
        int i3;
        int i4 = this.f186321h;
        char[] cArr = this.f186317d;
        char[] cArr2 = f186308p;
        int[] iArr = f186311s;
        int[] iArr2 = f186310r;
        int[] iArr3 = f186313u;
        while (true) {
            int i5 = this.f186318e;
            this.f186323j += i5 - this.f186320g;
            this.f186320g = i5;
            this.f186319f = i5;
            this.f186315b = f186307o[this.f186316c];
            int i6 = -1;
            int i7 = i5;
            int i8 = -1;
            while (true) {
                if (i5 < i4) {
                    i3 = i5 + 1;
                    b3 = cArr[i5];
                } else {
                    if (!this.f186326m) {
                        this.f186319f = i5;
                        this.f186318e = i7;
                        boolean zM163878g = m163878g();
                        int i9 = this.f186319f;
                        i7 = this.f186318e;
                        char[] cArr3 = this.f186317d;
                        int i10 = this.f186321h;
                        if (zM163878g) {
                            cArr = cArr3;
                            i4 = i10;
                        } else {
                            i3 = i9 + 1;
                            i4 = i10;
                            b3 = cArr3[i9];
                            cArr = cArr3;
                        }
                    }
                    b3 = -1;
                }
                int i11 = iArr[iArr2[this.f186315b] + cArr2[b3]];
                if (i11 != i6) {
                    this.f186315b = i11;
                    int i12 = iArr3[i11];
                    if ((i12 & 1) == 1) {
                        if ((i12 & 8) == 8) {
                            i7 = i3;
                            i8 = i11;
                        } else {
                            i7 = i3;
                            i8 = i11;
                        }
                    }
                    i5 = i3;
                    i6 = -1;
                }
            }
            this.f186318e = i7;
            if (i8 >= 0) {
                i8 = f186309q[i8];
            }
            switch (i8) {
                case 1:
                    throw new ParseException(this.f186323j, 0, new Character(m163889c(0)));
                case 2:
                    String strM163892f = m163892f();
                    try {
                        return new Yytoken(0, Long.valueOf(strM163892f));
                    } catch (NumberFormatException unused) {
                        return new Yytoken(0, new BigInteger(strM163892f));
                    }
                case 3:
                case 25:
                case 26:
                case 27:
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                case 29:
                case 30:
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                case 32:
                case 33:
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                case C24020c9.f164483J /* 35 */:
                case 36:
                case 37:
                case C24020c9.f164484K /* 38 */:
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                    break;
                case 4:
                    this.f186327n = null;
                    this.f186327n = new StringBuilder();
                    m163888b(2);
                    break;
                case 5:
                    return new Yytoken(1, null);
                case 6:
                    return new Yytoken(2, null);
                case 7:
                    return new Yytoken(3, null);
                case 8:
                    return new Yytoken(4, null);
                case 9:
                    return new Yytoken(5, null);
                case 10:
                    return new Yytoken(6, null);
                case 11:
                    this.f186327n.append(m163892f());
                    break;
                case 12:
                    this.f186327n.append('\\');
                    break;
                case 13:
                    m163888b(0);
                    return new Yytoken(0, this.f186327n.toString());
                case 14:
                    this.f186327n.append('\"');
                    break;
                case 15:
                    this.f186327n.append('/');
                    break;
                case 16:
                    this.f186327n.append('\b');
                    break;
                case 17:
                    this.f186327n.append('\f');
                    break;
                case 18:
                    this.f186327n.append('\n');
                    break;
                case 19:
                    this.f186327n.append('\r');
                    break;
                case 20:
                    this.f186327n.append('\t');
                    break;
                case 21:
                    return new Yytoken(0, Double.valueOf(m163892f()));
                case 22:
                    return new Yytoken(0, null);
                case 23:
                    return new Yytoken(0, Boolean.valueOf(m163892f()));
                case 24:
                    try {
                        this.f186327n.append((char) Integer.parseInt(m163892f().substring(2), 16));
                    } catch (Exception e3) {
                        throw new ParseException(this.f186323j, 2, e3);
                    }
                    break;
                default:
                    if (b3 == -1 && this.f186320g == this.f186319f) {
                        this.f186326m = true;
                        return null;
                    }
                    m163879h(1);
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m163891e(Reader reader) {
        this.f186314a = reader;
        this.f186325l = true;
        this.f186326m = false;
        this.f186320g = 0;
        this.f186321h = 0;
        this.f186318e = 0;
        this.f186319f = 0;
        this.f186324k = 0;
        this.f186323j = 0;
        this.f186322i = 0;
        this.f186316c = 0;
    }

    /* JADX INFO: renamed from: f */
    public final String m163892f() {
        char[] cArr = this.f186317d;
        int i3 = this.f186320g;
        return new String(cArr, i3, this.f186318e - i3);
    }
}
