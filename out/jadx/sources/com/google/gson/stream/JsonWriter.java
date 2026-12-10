package com.google.gson.stream;

import com.google.gson.FormattingStyle;
import com.google.gson.Strictness;
import com.json.mediationsdk.metadata.C13781a;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes13.dex */
public class JsonWriter implements Closeable, Flushable {

    /* JADX INFO: renamed from: n */
    private static final Pattern f92973n = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");

    /* JADX INFO: renamed from: o */
    private static final String[] f92974o = new String[128];

    /* JADX INFO: renamed from: p */
    private static final String[] f92975p;

    /* JADX INFO: renamed from: b */
    private final Writer f92976b;

    /* JADX INFO: renamed from: c */
    private int[] f92977c = new int[32];

    /* JADX INFO: renamed from: d */
    private int f92978d = 0;

    /* JADX INFO: renamed from: f */
    private FormattingStyle f92979f;

    /* JADX INFO: renamed from: g */
    private String f92980g;

    /* JADX INFO: renamed from: h */
    private String f92981h;

    /* JADX INFO: renamed from: i */
    private boolean f92982i;

    /* JADX INFO: renamed from: j */
    private Strictness f92983j;

    /* JADX INFO: renamed from: k */
    private boolean f92984k;

    /* JADX INFO: renamed from: l */
    private String f92985l;

    /* JADX INFO: renamed from: m */
    private boolean f92986m;

    static {
        for (int i3 = 0; i3 <= 31; i3++) {
            f92974o[i3] = String.format("\\u%04x", Integer.valueOf(i3));
        }
        String[] strArr = f92974o;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f92975p = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public JsonWriter(Writer writer) {
        m87466t(6);
        this.f92983j = Strictness.LEGACY_STRICT;
        this.f92986m = true;
        Objects.requireNonNull(writer, "out == null");
        this.f92976b = writer;
        m87473v(FormattingStyle.f92603d);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0034  */
    /* JADX INFO: renamed from: K */
    private void m87457K(String str) throws IOException {
        String str2;
        String[] strArr = this.f92984k ? f92975p : f92974o;
        this.f92976b.write(34);
        int length = str.length();
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            char cCharAt = str.charAt(i4);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i3 < i4) {
                        this.f92976b.write(str, i3, i4 - i3);
                    }
                    this.f92976b.write(str2);
                    i3 = i4 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i3 < i4) {
                    this.f92976b.write(str, i3, i4 - i3);
                }
                this.f92976b.write(str2);
                i3 = i4 + 1;
            }
        }
        if (i3 < length) {
            this.f92976b.write(str, i3, length - i3);
        }
        this.f92976b.write(34);
    }

    /* JADX INFO: renamed from: a */
    private void m87458a() throws IOException {
        int iM87465s = m87465s();
        if (iM87465s == 5) {
            this.f92976b.write(this.f92981h);
        } else if (iM87465s != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        m87463p();
        m87467u(4);
    }

    /* JADX INFO: renamed from: b */
    private void m87459b() throws IOException {
        int iM87465s = m87465s();
        if (iM87465s == 1) {
            m87467u(2);
            m87463p();
            return;
        }
        if (iM87465s == 2) {
            this.f92976b.append((CharSequence) this.f92981h);
            m87463p();
        } else {
            if (iM87465s == 4) {
                this.f92976b.append((CharSequence) this.f92980g);
                m87467u(5);
                return;
            }
            if (iM87465s != 6) {
                if (iM87465s != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (this.f92983j != Strictness.LENIENT) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            m87467u(7);
        }
    }

    /* JADX INFO: renamed from: e */
    private JsonWriter m87460e(int i3, int i4, char c3) throws IOException {
        int iM87465s = m87465s();
        if (iM87465s != i4 && iM87465s != i3) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f92985l != null) {
            throw new IllegalStateException("Dangling name: " + this.f92985l);
        }
        this.f92978d--;
        if (iM87465s == i4) {
            m87463p();
        }
        this.f92976b.write(c3);
        return this;
    }

    /* JADX INFO: renamed from: i0 */
    private void m87461i0() throws IOException {
        if (this.f92985l != null) {
            m87458a();
            m87457K(this.f92985l);
            this.f92985l = null;
        }
    }

    /* JADX INFO: renamed from: m */
    private static boolean m87462m(Class cls) {
        return cls == Integer.class || cls == Long.class || cls == Double.class || cls == Float.class || cls == Byte.class || cls == Short.class || cls == BigDecimal.class || cls == BigInteger.class || cls == AtomicInteger.class || cls == AtomicLong.class;
    }

    /* JADX INFO: renamed from: p */
    private void m87463p() throws IOException {
        if (this.f92982i) {
            return;
        }
        this.f92976b.write(this.f92979f.m87064b());
        int i3 = this.f92978d;
        for (int i4 = 1; i4 < i3; i4++) {
            this.f92976b.write(this.f92979f.m87063a());
        }
    }

    /* JADX INFO: renamed from: r */
    private JsonWriter m87464r(int i3, char c3) throws IOException {
        m87459b();
        m87466t(i3);
        this.f92976b.write(c3);
        return this;
    }

    /* JADX INFO: renamed from: s */
    private int m87465s() {
        int i3 = this.f92978d;
        if (i3 != 0) {
            return this.f92977c[i3 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* JADX INFO: renamed from: t */
    private void m87466t(int i3) {
        int i4 = this.f92978d;
        int[] iArr = this.f92977c;
        if (i4 == iArr.length) {
            this.f92977c = Arrays.copyOf(iArr, i4 * 2);
        }
        int[] iArr2 = this.f92977c;
        int i5 = this.f92978d;
        this.f92978d = i5 + 1;
        iArr2[i5] = i3;
    }

    /* JADX INFO: renamed from: u */
    private void m87467u(int i3) {
        this.f92977c[this.f92978d - 1] = i3;
    }

    /* JADX INFO: renamed from: J */
    public final void m87468J(Strictness strictness) {
        Objects.requireNonNull(strictness);
        this.f92983j = strictness;
    }

    /* JADX INFO: renamed from: Q */
    public JsonWriter mo87282Q(double d3) throws IOException {
        m87461i0();
        if (this.f92983j == Strictness.LENIENT || !(Double.isNaN(d3) || Double.isInfinite(d3))) {
            m87459b();
            this.f92976b.append((CharSequence) Double.toString(d3));
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + d3);
    }

    /* JADX INFO: renamed from: W */
    public JsonWriter mo87283W(long j3) throws IOException {
        m87461i0();
        m87459b();
        this.f92976b.write(Long.toString(j3));
        return this;
    }

    /* JADX INFO: renamed from: Y */
    public JsonWriter mo87284Y(Boolean bool) throws IOException {
        if (bool == null) {
            return mo87294q();
        }
        m87461i0();
        m87459b();
        this.f92976b.write(bool.booleanValue() ? C13781a.f101796g : "false");
        return this;
    }

    /* JADX INFO: renamed from: Z */
    public JsonWriter mo87285Z(Number number) throws IOException {
        if (number == null) {
            return mo87294q();
        }
        m87461i0();
        String string = number.toString();
        if (!string.equals("-Infinity") && !string.equals("Infinity") && !string.equals("NaN")) {
            Class<?> cls = number.getClass();
            if (!m87462m(cls) && !f92973n.matcher(string).matches()) {
                throw new IllegalArgumentException("String created by " + cls + " is not a valid JSON number: " + string);
            }
        } else if (this.f92983j != Strictness.LENIENT) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + string);
        }
        m87459b();
        this.f92976b.append((CharSequence) string);
        return this;
    }

    /* JADX INFO: renamed from: b0 */
    public JsonWriter mo87286b0(String str) throws IOException {
        if (str == null) {
            return mo87294q();
        }
        m87461i0();
        m87459b();
        m87457K(str);
        return this;
    }

    /* JADX INFO: renamed from: c */
    public JsonWriter mo87287c() throws IOException {
        m87461i0();
        return m87464r(1, '[');
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f92976b.close();
        int i3 = this.f92978d;
        if (i3 > 1 || (i3 == 1 && this.f92977c[i3 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f92978d = 0;
    }

    /* JADX INFO: renamed from: d */
    public JsonWriter mo87288d() throws IOException {
        m87461i0();
        return m87464r(3, '{');
    }

    public void flush() throws IOException {
        if (this.f92978d == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f92976b.flush();
    }

    /* JADX INFO: renamed from: g */
    public JsonWriter mo87289g() {
        return m87460e(1, 2, ']');
    }

    /* JADX INFO: renamed from: h */
    public JsonWriter mo87290h() {
        return m87460e(3, 5, '}');
    }

    /* JADX INFO: renamed from: h0 */
    public JsonWriter mo87291h0(boolean z2) throws IOException {
        m87461i0();
        m87459b();
        this.f92976b.write(z2 ? C13781a.f101796g : "false");
        return this;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m87469i() {
        return this.f92986m;
    }

    /* JADX INFO: renamed from: j */
    public final Strictness m87470j() {
        return this.f92983j;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m87471k() {
        return this.f92984k;
    }

    /* JADX INFO: renamed from: l */
    public boolean m87472l() {
        return this.f92983j == Strictness.LENIENT;
    }

    /* JADX INFO: renamed from: n */
    public JsonWriter mo87293n(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f92985l != null) {
            throw new IllegalStateException("Already wrote a name, expecting a value.");
        }
        int iM87465s = m87465s();
        if (iM87465s != 3 && iM87465s != 5) {
            throw new IllegalStateException("Please begin an object before writing a name.");
        }
        this.f92985l = str;
        return this;
    }

    /* JADX INFO: renamed from: q */
    public JsonWriter mo87294q() throws IOException {
        if (this.f92985l != null) {
            if (!this.f92986m) {
                this.f92985l = null;
                return this;
            }
            m87461i0();
        }
        m87459b();
        this.f92976b.write("null");
        return this;
    }

    /* JADX INFO: renamed from: v */
    public final void m87473v(FormattingStyle formattingStyle) {
        Objects.requireNonNull(formattingStyle);
        this.f92979f = formattingStyle;
        this.f92981h = StringUtils.COMMA;
        if (formattingStyle.m87065c()) {
            this.f92980g = ": ";
            if (this.f92979f.m87064b().isEmpty()) {
                this.f92981h = ", ";
            }
        } else {
            this.f92980g = StringUtils.PROCESS_POSTFIX_DELIMITER;
        }
        this.f92982i = this.f92979f.m87064b().isEmpty() && this.f92979f.m87063a().isEmpty();
    }

    /* JADX INFO: renamed from: w */
    public final void m87474w(boolean z2) {
        this.f92984k = z2;
    }

    /* JADX INFO: renamed from: x */
    public final void m87475x(boolean z2) {
        this.f92986m = z2;
    }
}
