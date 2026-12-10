package org.jsoup.parser;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Locale;
import org.jsoup.UncheckedIOException;
import org.jsoup.helper.Validate;

/* JADX INFO: loaded from: classes5.dex */
public final class CharacterReader {

    /* JADX INFO: renamed from: a */
    private char[] f186637a;

    /* JADX INFO: renamed from: b */
    private Reader f186638b;

    /* JADX INFO: renamed from: c */
    private int f186639c;

    /* JADX INFO: renamed from: d */
    private int f186640d;

    /* JADX INFO: renamed from: e */
    private int f186641e;

    /* JADX INFO: renamed from: f */
    private int f186642f;

    /* JADX INFO: renamed from: g */
    private int f186643g;

    /* JADX INFO: renamed from: h */
    private String[] f186644h;

    /* JADX INFO: renamed from: i */
    private ArrayList f186645i;

    /* JADX INFO: renamed from: j */
    private int f186646j;

    /* JADX INFO: renamed from: k */
    private boolean f186647k;

    /* JADX INFO: renamed from: l */
    private String f186648l;

    /* JADX INFO: renamed from: m */
    private int f186649m;

    public CharacterReader(Reader reader) {
        this(reader, 32768);
    }

    public CharacterReader(Reader reader, int i3) {
        this.f186643g = -1;
        this.f186644h = new String[512];
        this.f186645i = null;
        this.f186646j = 1;
        Validate.m164101i(reader);
        Validate.m164095c(reader.markSupported());
        this.f186638b = reader;
        this.f186637a = new char[Math.min(i3, 32768)];
        m164384b();
    }

    public CharacterReader(String str) {
        this(new StringReader(str), str.length());
    }

    /* JADX INFO: renamed from: R */
    static boolean m164382R(char[] cArr, int i3, int i4, String str) {
        if (i4 != str.length()) {
            return false;
        }
        int i5 = 0;
        while (true) {
            int i6 = i4 - 1;
            if (i4 == 0) {
                return true;
            }
            int i7 = i3 + 1;
            int i8 = i5 + 1;
            if (cArr[i3] != str.charAt(i5)) {
                return false;
            }
            i3 = i7;
            i4 = i6;
            i5 = i8;
        }
    }

    /* JADX INFO: renamed from: U */
    private void m164383U() {
        if (m164431y()) {
            if (this.f186645i.size() > 0) {
                int iM164387z = m164387z(this.f186642f);
                if (iM164387z == -1) {
                    iM164387z = 0;
                }
                Integer num = (Integer) this.f186645i.get(iM164387z);
                num.intValue();
                this.f186646j += iM164387z;
                this.f186645i.clear();
                this.f186645i.add(num);
            }
            for (int i3 = this.f186641e; i3 < this.f186639c; i3++) {
                if (this.f186637a[i3] == '\n') {
                    this.f186645i.add(Integer.valueOf(this.f186642f + 1 + i3));
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m164384b() {
        int i3;
        int i4;
        boolean z2;
        if (this.f186647k || (i3 = this.f186641e) < this.f186640d) {
            return;
        }
        int i5 = this.f186643g;
        if (i5 != -1) {
            i4 = i3 - i5;
            i3 = i5;
        } else {
            i4 = 0;
        }
        try {
            long j3 = i3;
            long jSkip = this.f186638b.skip(j3);
            this.f186638b.mark(32768);
            int i6 = 0;
            while (true) {
                z2 = true;
                if (i6 > 1024) {
                    break;
                }
                Reader reader = this.f186638b;
                char[] cArr = this.f186637a;
                int i7 = reader.read(cArr, i6, cArr.length - i6);
                if (i7 == -1) {
                    this.f186647k = true;
                }
                if (i7 <= 0) {
                    break;
                } else {
                    i6 += i7;
                }
            }
            this.f186638b.reset();
            if (i6 > 0) {
                if (jSkip != j3) {
                    z2 = false;
                }
                Validate.m164095c(z2);
                this.f186639c = i6;
                this.f186642f += i3;
                this.f186641e = i4;
                if (this.f186643g != -1) {
                    this.f186643g = 0;
                }
                this.f186640d = Math.min(i6, 24576);
            }
            m164383U();
            this.f186648l = null;
        } catch (IOException e3) {
            throw new UncheckedIOException(e3);
        }
    }

    /* JADX INFO: renamed from: c */
    private static String m164385c(char[] cArr, String[] strArr, int i3, int i4) {
        if (i4 > 12) {
            return new String(cArr, i3, i4);
        }
        if (i4 < 1) {
            return "";
        }
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            i5 = (i5 * 31) + cArr[i3 + i6];
        }
        int i7 = i5 & 511;
        String str = strArr[i7];
        if (str != null && m164382R(cArr, i3, i4, str)) {
            return str;
        }
        String str2 = new String(cArr, i3, i4);
        strArr[i7] = str2;
        return str2;
    }

    /* JADX INFO: renamed from: x */
    private boolean m164386x() {
        return this.f186641e >= this.f186639c;
    }

    /* JADX INFO: renamed from: z */
    private int m164387z(int i3) {
        if (!m164431y()) {
            return 0;
        }
        int iBinarySearch = Collections.binarySearch(this.f186645i, Integer.valueOf(i3));
        return iBinarySearch < -1 ? Math.abs(iBinarySearch) - 2 : iBinarySearch;
    }

    /* JADX INFO: renamed from: A */
    public int m164388A() {
        return m164389B(m164403P());
    }

    /* JADX INFO: renamed from: B */
    int m164389B(int i3) {
        if (!m164431y()) {
            return 1;
        }
        int iM164387z = m164387z(i3);
        return iM164387z == -1 ? this.f186646j : iM164387z + this.f186646j + 1;
    }

    /* JADX INFO: renamed from: C */
    void m164390C() {
        if (this.f186639c - this.f186641e < 1024) {
            this.f186640d = 0;
        }
        m164384b();
        this.f186643g = this.f186641e;
    }

    /* JADX INFO: renamed from: D */
    boolean m164391D(String str) {
        m164384b();
        if (!m164394G(str)) {
            return false;
        }
        this.f186641e += str.length();
        return true;
    }

    /* JADX INFO: renamed from: E */
    boolean m164392E(String str) {
        if (!m164399L(str)) {
            return false;
        }
        this.f186641e += str.length();
        return true;
    }

    /* JADX INFO: renamed from: F */
    boolean m164393F(char c3) {
        return !m164430w() && this.f186637a[this.f186641e] == c3;
    }

    /* JADX INFO: renamed from: G */
    boolean m164394G(String str) {
        m164384b();
        int length = str.length();
        if (length > this.f186639c - this.f186641e) {
            return false;
        }
        for (int i3 = 0; i3 < length; i3++) {
            if (str.charAt(i3) != this.f186637a[this.f186641e + i3]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: H */
    boolean m164395H(char... cArr) {
        if (m164430w()) {
            return false;
        }
        m164384b();
        char c3 = this.f186637a[this.f186641e];
        for (char c4 : cArr) {
            if (c4 == c3) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: I */
    boolean m164396I(char[] cArr) {
        m164384b();
        return !m164430w() && Arrays.binarySearch(cArr, this.f186637a[this.f186641e]) >= 0;
    }

    /* JADX INFO: renamed from: J */
    boolean m164397J() {
        if (m164430w()) {
            return false;
        }
        char c3 = this.f186637a[this.f186641e];
        return (c3 >= 'A' && c3 <= 'Z') || (c3 >= 'a' && c3 <= 'z');
    }

    /* JADX INFO: renamed from: K */
    boolean m164398K() {
        char c3;
        return !m164430w() && (c3 = this.f186637a[this.f186641e]) >= '0' && c3 <= '9';
    }

    /* JADX INFO: renamed from: L */
    boolean m164399L(String str) {
        m164384b();
        int length = str.length();
        if (length > this.f186639c - this.f186641e) {
            return false;
        }
        for (int i3 = 0; i3 < length; i3++) {
            if (Character.toUpperCase(str.charAt(i3)) != Character.toUpperCase(this.f186637a[this.f186641e + i3])) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: M */
    boolean m164400M() {
        if (m164430w()) {
            return false;
        }
        char c3 = this.f186637a[this.f186641e];
        return (c3 >= 'A' && c3 <= 'Z') || (c3 >= 'a' && c3 <= 'z') || Character.isLetter(c3);
    }

    /* JADX INFO: renamed from: N */
    int m164401N(char c3) {
        m164384b();
        for (int i3 = this.f186641e; i3 < this.f186639c; i3++) {
            if (c3 == this.f186637a[i3]) {
                return i3 - this.f186641e;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: O */
    int m164402O(CharSequence charSequence) {
        m164384b();
        char cCharAt = charSequence.charAt(0);
        int i3 = this.f186641e;
        while (i3 < this.f186639c) {
            if (cCharAt != this.f186637a[i3]) {
                do {
                    i3++;
                    if (i3 >= this.f186639c) {
                        break;
                    }
                } while (cCharAt != this.f186637a[i3]);
            }
            int i4 = i3 + 1;
            int length = (charSequence.length() + i4) - 1;
            int i5 = this.f186639c;
            if (i3 < i5 && length <= i5) {
                int i6 = i4;
                for (int i7 = 1; i6 < length && charSequence.charAt(i7) == this.f186637a[i6]; i7++) {
                    i6++;
                }
                if (i6 == length) {
                    return i3 - this.f186641e;
                }
            }
            i3 = i4;
        }
        return -1;
    }

    /* JADX INFO: renamed from: P */
    public int m164403P() {
        return this.f186642f + this.f186641e;
    }

    /* JADX INFO: renamed from: Q */
    String m164404Q() {
        return m164388A() + StringUtils.PROCESS_POSTFIX_DELIMITER + m164412e();
    }

    /* JADX INFO: renamed from: S */
    boolean m164405S() {
        return this.f186647k;
    }

    /* JADX INFO: renamed from: T */
    void m164406T() {
        int i3 = this.f186643g;
        if (i3 == -1) {
            throw new UncheckedIOException(new IOException("Mark invalid"));
        }
        this.f186641e = i3;
        m164409X();
    }

    /* JADX INFO: renamed from: V */
    public void m164407V(boolean z2) {
        if (z2 && this.f186645i == null) {
            this.f186645i = new ArrayList(409);
            m164383U();
        } else {
            if (z2) {
                return;
            }
            this.f186645i = null;
        }
    }

    /* JADX INFO: renamed from: W */
    void m164408W() {
        int i3 = this.f186641e;
        if (i3 < 1) {
            throw new UncheckedIOException(new IOException("WTF: No buffer left to unconsume."));
        }
        this.f186641e = i3 - 1;
    }

    /* JADX INFO: renamed from: X */
    void m164409X() {
        this.f186643g = -1;
    }

    /* JADX INFO: renamed from: a */
    public void m164410a() {
        this.f186641e++;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public void m164411d() {
        Reader reader = this.f186638b;
        if (reader == null) {
            return;
        }
        try {
            reader.close();
        } catch (IOException unused) {
        } finally {
            this.f186638b = null;
            this.f186637a = null;
            this.f186644h = null;
        }
    }

    /* JADX INFO: renamed from: e */
    public int m164412e() {
        return m164413f(m164403P());
    }

    /* JADX INFO: renamed from: f */
    int m164413f(int i3) {
        int iM164387z;
        if (m164431y() && (iM164387z = m164387z(i3)) != -1) {
            return (i3 - ((Integer) this.f186645i.get(iM164387z)).intValue()) + 1;
        }
        return i3 + 1;
    }

    /* JADX INFO: renamed from: g */
    char m164414g() {
        m164384b();
        char c3 = m164386x() ? (char) 65535 : this.f186637a[this.f186641e];
        this.f186641e++;
        return c3;
    }

    /* JADX INFO: renamed from: h */
    String m164415h(boolean z2) {
        int i3 = this.f186641e;
        int i4 = this.f186639c;
        char[] cArr = this.f186637a;
        int i5 = i3;
        while (i5 < i4) {
            char c3 = cArr[i5];
            if (c3 == 0) {
                break;
            }
            if (c3 != '\"') {
                if (c3 == '&' || (c3 == '\'' && z2)) {
                    break;
                }
                i5++;
            } else {
                if (!z2) {
                    break;
                }
                i5++;
            }
        }
        this.f186641e = i5;
        return i5 > i3 ? m164385c(this.f186637a, this.f186644h, i3, i5 - i3) : "";
    }

    /* JADX INFO: renamed from: i */
    String m164416i() {
        int i3 = this.f186641e;
        int i4 = this.f186639c;
        char[] cArr = this.f186637a;
        int i5 = i3;
        while (i5 < i4) {
            char c3 = cArr[i5];
            if (c3 == 0 || c3 == '&' || c3 == '<') {
                break;
            }
            i5++;
        }
        this.f186641e = i5;
        return i5 > i3 ? m164385c(this.f186637a, this.f186644h, i3, i5 - i3) : "";
    }

    /* JADX INFO: renamed from: j */
    String m164417j() {
        int i3;
        char c3;
        m164384b();
        int i4 = this.f186641e;
        while (true) {
            i3 = this.f186641e;
            if (i3 >= this.f186639c || (c3 = this.f186637a[i3]) < '0' || c3 > '9') {
                break;
            }
            this.f186641e = i3 + 1;
        }
        return m164385c(this.f186637a, this.f186644h, i4, i3 - i4);
    }

    /* JADX INFO: renamed from: k */
    String m164418k() {
        int i3;
        char c3;
        m164384b();
        int i4 = this.f186641e;
        while (true) {
            i3 = this.f186641e;
            if (i3 >= this.f186639c || (((c3 = this.f186637a[i3]) < '0' || c3 > '9') && ((c3 < 'A' || c3 > 'F') && (c3 < 'a' || c3 > 'f')))) {
                break;
            }
            this.f186641e = i3 + 1;
        }
        return m164385c(this.f186637a, this.f186644h, i4, i3 - i4);
    }

    /* JADX INFO: renamed from: l */
    String m164419l() {
        char c3;
        m164384b();
        int i3 = this.f186641e;
        while (true) {
            int i4 = this.f186641e;
            if (i4 >= this.f186639c || (((c3 = this.f186637a[i4]) < 'A' || c3 > 'Z') && ((c3 < 'a' || c3 > 'z') && !Character.isLetter(c3)))) {
                break;
            }
            this.f186641e++;
        }
        return m164385c(this.f186637a, this.f186644h, i3, this.f186641e - i3);
    }

    /* JADX INFO: renamed from: m */
    String m164420m() {
        char c3;
        m164384b();
        int i3 = this.f186641e;
        while (true) {
            int i4 = this.f186641e;
            if (i4 >= this.f186639c || (((c3 = this.f186637a[i4]) < 'A' || c3 > 'Z') && ((c3 < 'a' || c3 > 'z') && !Character.isLetter(c3)))) {
                break;
            }
            this.f186641e++;
        }
        while (!m164386x()) {
            char[] cArr = this.f186637a;
            int i5 = this.f186641e;
            char c4 = cArr[i5];
            if (c4 < '0' || c4 > '9') {
                break;
            }
            this.f186641e = i5 + 1;
        }
        return m164385c(this.f186637a, this.f186644h, i3, this.f186641e - i3);
    }

    /* JADX INFO: renamed from: n */
    String m164421n() {
        int i3 = this.f186641e;
        int i4 = this.f186639c;
        char[] cArr = this.f186637a;
        int i5 = i3;
        while (i5 < i4) {
            char c3 = cArr[i5];
            if (c3 == 0 || c3 == '<') {
                break;
            }
            i5++;
        }
        this.f186641e = i5;
        return i5 > i3 ? m164385c(this.f186637a, this.f186644h, i3, i5 - i3) : "";
    }

    /* JADX INFO: renamed from: o */
    String m164422o() {
        m164384b();
        int i3 = this.f186641e;
        int i4 = this.f186639c;
        char[] cArr = this.f186637a;
        int i5 = i3;
        while (i5 < i4) {
            char c3 = cArr[i5];
            if (c3 == '\t' || c3 == '\n' || c3 == '\f' || c3 == '\r' || c3 == ' ' || c3 == '/' || c3 == '<' || c3 == '>') {
                break;
            }
            i5++;
        }
        this.f186641e = i5;
        return i5 > i3 ? m164385c(this.f186637a, this.f186644h, i3, i5 - i3) : "";
    }

    /* JADX INFO: renamed from: p */
    public String m164423p(char c3) {
        int iM164401N = m164401N(c3);
        if (iM164401N == -1) {
            return m164427t();
        }
        String strM164385c = m164385c(this.f186637a, this.f186644h, this.f186641e, iM164401N);
        this.f186641e += iM164401N;
        return strM164385c;
    }

    /* JADX INFO: renamed from: q */
    String m164424q(String str) {
        int iM164402O = m164402O(str);
        if (iM164402O != -1) {
            String strM164385c = m164385c(this.f186637a, this.f186644h, this.f186641e, iM164402O);
            this.f186641e += iM164402O;
            return strM164385c;
        }
        if (this.f186639c - this.f186641e < str.length()) {
            return m164427t();
        }
        int length = (this.f186639c - str.length()) + 1;
        char[] cArr = this.f186637a;
        String[] strArr = this.f186644h;
        int i3 = this.f186641e;
        String strM164385c2 = m164385c(cArr, strArr, i3, length - i3);
        this.f186641e = length;
        return strM164385c2;
    }

    /* JADX INFO: renamed from: r */
    public String m164425r(char... cArr) {
        m164384b();
        int i3 = this.f186641e;
        int i4 = this.f186639c;
        char[] cArr2 = this.f186637a;
        int i5 = i3;
        loop0: while (i5 < i4) {
            for (char c3 : cArr) {
                if (cArr2[i5] == c3) {
                    break loop0;
                }
            }
            i5++;
        }
        this.f186641e = i5;
        return i5 > i3 ? m164385c(this.f186637a, this.f186644h, i3, i5 - i3) : "";
    }

    /* JADX INFO: renamed from: s */
    String m164426s(char... cArr) {
        m164384b();
        int i3 = this.f186641e;
        int i4 = this.f186639c;
        char[] cArr2 = this.f186637a;
        int i5 = i3;
        while (i5 < i4 && Arrays.binarySearch(cArr, cArr2[i5]) < 0) {
            i5++;
        }
        this.f186641e = i5;
        return i5 > i3 ? m164385c(this.f186637a, this.f186644h, i3, i5 - i3) : "";
    }

    /* JADX INFO: renamed from: t */
    String m164427t() {
        m164384b();
        char[] cArr = this.f186637a;
        String[] strArr = this.f186644h;
        int i3 = this.f186641e;
        String strM164385c = m164385c(cArr, strArr, i3, this.f186639c - i3);
        this.f186641e = this.f186639c;
        return strM164385c;
    }

    public String toString() {
        int i3 = this.f186639c;
        int i4 = this.f186641e;
        return i3 - i4 < 0 ? "" : new String(this.f186637a, i4, i3 - i4);
    }

    /* JADX INFO: renamed from: u */
    boolean m164428u(String str) {
        if (str.equals(this.f186648l)) {
            int i3 = this.f186649m;
            if (i3 == -1) {
                return false;
            }
            if (i3 >= this.f186641e) {
                return true;
            }
        }
        this.f186648l = str;
        Locale locale = Locale.ENGLISH;
        int iM164402O = m164402O(str.toLowerCase(locale));
        if (iM164402O > -1) {
            this.f186649m = this.f186641e + iM164402O;
            return true;
        }
        int iM164402O2 = m164402O(str.toUpperCase(locale));
        boolean z2 = iM164402O2 > -1;
        this.f186649m = z2 ? this.f186641e + iM164402O2 : -1;
        return z2;
    }

    /* JADX INFO: renamed from: v */
    public char m164429v() {
        m164384b();
        if (m164386x()) {
            return (char) 65535;
        }
        return this.f186637a[this.f186641e];
    }

    /* JADX INFO: renamed from: w */
    public boolean m164430w() {
        m164384b();
        return this.f186641e >= this.f186639c;
    }

    /* JADX INFO: renamed from: y */
    public boolean m164431y() {
        return this.f186645i != null;
    }
}
