package com.bykv.p040vk.openvk.preload.p054a.p061d;

import com.json.mediationsdk.metadata.C13781a;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.d.c */
/* JADX INFO: loaded from: classes14.dex */
public class C5549c implements Closeable, Flushable {

    /* JADX INFO: renamed from: a */
    private static final String[] f62582a = new String[128];

    /* JADX INFO: renamed from: b */
    private static final String[] f62583b;

    /* JADX INFO: renamed from: c */
    public boolean f62584c;

    /* JADX INFO: renamed from: d */
    public boolean f62585d;

    /* JADX INFO: renamed from: e */
    public boolean f62586e;

    /* JADX INFO: renamed from: f */
    private final Writer f62587f;

    /* JADX INFO: renamed from: g */
    private int[] f62588g = new int[32];

    /* JADX INFO: renamed from: h */
    private int f62589h = 0;

    /* JADX INFO: renamed from: i */
    private String f62590i;

    /* JADX INFO: renamed from: j */
    private String f62591j;

    /* JADX INFO: renamed from: k */
    private String f62592k;

    static {
        for (int i3 = 0; i3 <= 31; i3++) {
            f62582a[i3] = String.format("\\u%04x", Integer.valueOf(i3));
        }
        String[] strArr = f62582a;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f62583b = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public C5549c(Writer writer) {
        m55932a(6);
        this.f62591j = StringUtils.PROCESS_POSTFIX_DELIMITER;
        this.f62586e = true;
        if (writer == null) {
            throw new NullPointerException("out == null");
        }
        this.f62587f = writer;
    }

    /* JADX INFO: renamed from: a */
    private C5549c m55930a(int i3, char c3) throws IOException {
        m55939j();
        m55932a(i3);
        this.f62587f.write(c3);
        return this;
    }

    /* JADX INFO: renamed from: a */
    private C5549c m55931a(int i3, int i4, char c3) throws IOException {
        int iM55935f = m55935f();
        if (iM55935f != i4 && iM55935f != i3) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f62592k != null) {
            throw new IllegalStateException("Dangling name: " + this.f62592k);
        }
        this.f62589h--;
        if (iM55935f == i4) {
            m55937h();
        }
        this.f62587f.write(c3);
        return this;
    }

    /* JADX INFO: renamed from: a */
    private void m55932a(int i3) {
        int i4 = this.f62589h;
        int[] iArr = this.f62588g;
        if (i4 == iArr.length) {
            this.f62588g = Arrays.copyOf(iArr, i4 * 2);
        }
        int[] iArr2 = this.f62588g;
        int i5 = this.f62589h;
        this.f62589h = i5 + 1;
        iArr2[i5] = i3;
    }

    /* JADX INFO: renamed from: b */
    private void m55933b(int i3) {
        this.f62588g[this.f62589h - 1] = i3;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0034  */
    /* JADX INFO: renamed from: d */
    private void m55934d(String str) throws IOException {
        String str2;
        String[] strArr = this.f62585d ? f62583b : f62582a;
        this.f62587f.write(34);
        int length = str.length();
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            char cCharAt = str.charAt(i4);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i3 < i4) {
                        this.f62587f.write(str, i3, i4 - i3);
                    }
                    this.f62587f.write(str2);
                    i3 = i4 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i3 < i4) {
                    this.f62587f.write(str, i3, i4 - i3);
                }
                this.f62587f.write(str2);
                i3 = i4 + 1;
            }
        }
        if (i3 < length) {
            this.f62587f.write(str, i3, length - i3);
        }
        this.f62587f.write(34);
    }

    /* JADX INFO: renamed from: f */
    private int m55935f() {
        int i3 = this.f62589h;
        if (i3 != 0) {
            return this.f62588g[i3 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* JADX INFO: renamed from: g */
    private void m55936g() throws IOException {
        if (this.f62592k != null) {
            m55938i();
            m55934d(this.f62592k);
            this.f62592k = null;
        }
    }

    /* JADX INFO: renamed from: h */
    private void m55937h() throws IOException {
        if (this.f62590i == null) {
            return;
        }
        this.f62587f.write(10);
        int i3 = this.f62589h;
        for (int i4 = 1; i4 < i3; i4++) {
            this.f62587f.write(this.f62590i);
        }
    }

    /* JADX INFO: renamed from: i */
    private void m55938i() throws IOException {
        int iM55935f = m55935f();
        if (iM55935f == 5) {
            this.f62587f.write(44);
        } else if (iM55935f != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        m55937h();
        m55933b(4);
    }

    /* JADX INFO: renamed from: j */
    private void m55939j() throws IOException {
        int iM55935f = m55935f();
        if (iM55935f == 1) {
            m55933b(2);
            m55937h();
            return;
        }
        if (iM55935f == 2) {
            this.f62587f.append(',');
            m55937h();
        } else {
            if (iM55935f == 4) {
                this.f62587f.append((CharSequence) this.f62591j);
                m55933b(5);
                return;
            }
            if (iM55935f != 6) {
                if (iM55935f != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (!this.f62584c) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            m55933b(7);
        }
    }

    /* JADX INFO: renamed from: a */
    public C5549c mo55817a() throws IOException {
        m55936g();
        return m55930a(1, '[');
    }

    /* JADX INFO: renamed from: a */
    public C5549c mo55818a(long j3) throws IOException {
        m55936g();
        m55939j();
        this.f62587f.write(Long.toString(j3));
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C5549c mo55819a(Boolean bool) throws IOException {
        if (bool == null) {
            return mo55827e();
        }
        m55936g();
        m55939j();
        this.f62587f.write(bool.booleanValue() ? C13781a.f101796g : "false");
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C5549c mo55820a(Number number) throws IOException {
        if (number == null) {
            return mo55827e();
        }
        m55936g();
        String string = number.toString();
        if (!this.f62584c && (string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN"))) {
            throw new IllegalArgumentException("Numeric values must be finite, but was ".concat(String.valueOf(number)));
        }
        m55939j();
        this.f62587f.append((CharSequence) string);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C5549c mo55821a(String str) throws IOException {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.f62592k != null) {
            throw new IllegalStateException();
        }
        if (this.f62589h == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f62592k = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C5549c mo55822a(boolean z2) throws IOException {
        m55936g();
        m55939j();
        this.f62587f.write(z2 ? C13781a.f101796g : "false");
        return this;
    }

    /* JADX INFO: renamed from: b */
    public C5549c mo55823b() throws IOException {
        return m55931a(1, 2, ']');
    }

    /* JADX INFO: renamed from: b */
    public C5549c mo55824b(String str) throws IOException {
        if (str == null) {
            return mo55827e();
        }
        m55936g();
        m55939j();
        m55934d(str);
        return this;
    }

    /* JADX INFO: renamed from: c */
    public C5549c mo55825c() throws IOException {
        m55936g();
        return m55930a(3, '{');
    }

    /* JADX INFO: renamed from: c */
    public final void m55940c(String str) {
        if (str.length() == 0) {
            this.f62590i = null;
            this.f62591j = StringUtils.PROCESS_POSTFIX_DELIMITER;
        } else {
            this.f62590i = str;
            this.f62591j = ": ";
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f62587f.close();
        int i3 = this.f62589h;
        if (i3 > 1 || (i3 == 1 && this.f62588g[i3 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f62589h = 0;
    }

    /* JADX INFO: renamed from: d */
    public C5549c mo55826d() throws IOException {
        return m55931a(3, 5, '}');
    }

    /* JADX INFO: renamed from: e */
    public C5549c mo55827e() throws IOException {
        if (this.f62592k != null) {
            if (!this.f62586e) {
                this.f62592k = null;
                return this;
            }
            m55936g();
        }
        m55939j();
        this.f62587f.write("null");
        return this;
    }

    public void flush() throws IOException {
        if (this.f62589h == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f62587f.flush();
    }
}
