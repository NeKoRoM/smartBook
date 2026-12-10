package org.apache.commons.lang3.text;

import java.io.Reader;
import java.io.Serializable;
import java.io.Writer;
import java.nio.CharBuffer;
import java.util.List;
import org.apache.commons.lang3.builder.Builder;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class StrBuilder implements CharSequence, Appendable, Serializable, Builder<String> {

    /* JADX INFO: renamed from: b */
    protected char[] f185722b;

    /* JADX INFO: renamed from: c */
    protected int f185723c;

    /* JADX INFO: renamed from: d */
    private String f185724d;

    /* JADX INFO: loaded from: classes8.dex */
    class StrBuilderReader extends Reader {

        /* JADX INFO: renamed from: b */
        private int f185725b;

        /* JADX INFO: renamed from: c */
        private int f185726c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ StrBuilder f185727d;

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Reader
        public void mark(int i3) {
            this.f185726c = this.f185725b;
        }

        @Override // java.io.Reader
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.Reader
        public int read() {
            if (!ready()) {
                return -1;
            }
            StrBuilder strBuilder = this.f185727d;
            int i3 = this.f185725b;
            this.f185725b = i3 + 1;
            return strBuilder.charAt(i3);
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i3, int i4) {
            int i5;
            if (i3 < 0 || i4 < 0 || i3 > cArr.length || (i5 = i3 + i4) > cArr.length || i5 < 0) {
                throw new IndexOutOfBoundsException();
            }
            if (i4 == 0) {
                return 0;
            }
            if (this.f185725b >= this.f185727d.m163449r()) {
                return -1;
            }
            if (this.f185725b + i4 > this.f185727d.m163449r()) {
                i4 = this.f185727d.m163449r() - this.f185725b;
            }
            StrBuilder strBuilder = this.f185727d;
            int i6 = this.f185725b;
            strBuilder.getChars(i6, i6 + i4, cArr, i3);
            this.f185725b += i4;
            return i4;
        }

        @Override // java.io.Reader
        public boolean ready() {
            return this.f185725b < this.f185727d.m163449r();
        }

        @Override // java.io.Reader
        public void reset() {
            this.f185725b = this.f185726c;
        }

        @Override // java.io.Reader
        public long skip(long j3) {
            if (((long) this.f185725b) + j3 > this.f185727d.m163449r()) {
                j3 = this.f185727d.m163449r() - this.f185725b;
            }
            if (j3 < 0) {
                return 0L;
            }
            this.f185725b = (int) (((long) this.f185725b) + j3);
            return j3;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    class StrBuilderTokenizer extends StrTokenizer {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ StrBuilder f185728n;

        @Override // org.apache.commons.lang3.text.StrTokenizer
        /* JADX INFO: renamed from: B */
        protected List mo163452B(char[] cArr, int i3, int i4) {
            if (cArr != null) {
                return super.mo163452B(cArr, i3, i4);
            }
            StrBuilder strBuilder = this.f185728n;
            return super.mo163452B(strBuilder.f185722b, 0, strBuilder.m163449r());
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    class StrBuilderWriter extends Writer {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ StrBuilder f185729b;

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        @Override // java.io.Writer
        public void write(int i3) {
            this.f185729b.append((char) i3);
        }

        @Override // java.io.Writer
        public void write(String str) {
            this.f185729b.m163437d(str);
        }

        @Override // java.io.Writer
        public void write(String str, int i3, int i4) {
            this.f185729b.m163438e(str, i3, i4);
        }

        @Override // java.io.Writer
        public void write(char[] cArr) {
            this.f185729b.m163443k(cArr);
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i3, int i4) {
            this.f185729b.m163444m(cArr, i3, i4);
        }
    }

    public StrBuilder() {
        this(32);
    }

    public StrBuilder(int i3) {
        this.f185722b = new char[i3 <= 0 ? 32 : i3];
    }

    @Override // java.lang.Appendable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public StrBuilder append(char c3) {
        m163447p(length() + 1);
        char[] cArr = this.f185722b;
        int i3 = this.f185723c;
        this.f185723c = i3 + 1;
        cArr[i3] = c3;
        return this;
    }

    @Override // java.lang.Appendable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public StrBuilder append(CharSequence charSequence) {
        if (charSequence == null) {
            return m163445n();
        }
        if (charSequence instanceof StrBuilder) {
            return m163442j((StrBuilder) charSequence);
        }
        if (charSequence instanceof StringBuilder) {
            return m163440g((StringBuilder) charSequence);
        }
        if (charSequence instanceof StringBuffer) {
            return m163439f((StringBuffer) charSequence);
        }
        return charSequence instanceof CharBuffer ? m163441i((CharBuffer) charSequence) : m163437d(charSequence.toString());
    }

    @Override // java.lang.Appendable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public StrBuilder append(CharSequence charSequence, int i3, int i4) {
        return charSequence == null ? m163445n() : m163438e(charSequence.toString(), i3, i4);
    }

    @Override // java.lang.CharSequence
    public char charAt(int i3) {
        if (i3 < 0 || i3 >= length()) {
            throw new StringIndexOutOfBoundsException(i3);
        }
        return this.f185722b[i3];
    }

    /* JADX INFO: renamed from: d */
    public StrBuilder m163437d(String str) {
        if (str == null) {
            return m163445n();
        }
        int length = str.length();
        if (length > 0) {
            int length2 = length();
            m163447p(length2 + length);
            str.getChars(0, length, this.f185722b, length2);
            this.f185723c += length;
        }
        return this;
    }

    /* JADX INFO: renamed from: e */
    public StrBuilder m163438e(String str, int i3, int i4) {
        int i5;
        if (str == null) {
            return m163445n();
        }
        if (i3 < 0 || i3 > str.length()) {
            throw new StringIndexOutOfBoundsException("startIndex must be valid");
        }
        if (i4 < 0 || (i5 = i3 + i4) > str.length()) {
            throw new StringIndexOutOfBoundsException("length must be valid");
        }
        if (i4 > 0) {
            int length = length();
            m163447p(length + i4);
            str.getChars(i3, i5, this.f185722b, length);
            this.f185723c += i4;
        }
        return this;
    }

    public boolean equals(Object obj) {
        return (obj instanceof StrBuilder) && m163448q((StrBuilder) obj);
    }

    /* JADX INFO: renamed from: f */
    public StrBuilder m163439f(StringBuffer stringBuffer) {
        if (stringBuffer == null) {
            return m163445n();
        }
        int length = stringBuffer.length();
        if (length > 0) {
            int length2 = length();
            m163447p(length2 + length);
            stringBuffer.getChars(0, length, this.f185722b, length2);
            this.f185723c += length;
        }
        return this;
    }

    /* JADX INFO: renamed from: g */
    public StrBuilder m163440g(StringBuilder sb) {
        if (sb == null) {
            return m163445n();
        }
        int length = sb.length();
        if (length > 0) {
            int length2 = length();
            m163447p(length2 + length);
            sb.getChars(0, length, this.f185722b, length2);
            this.f185723c += length;
        }
        return this;
    }

    public void getChars(int i3, int i4, char[] cArr, int i5) {
        if (i3 < 0) {
            throw new StringIndexOutOfBoundsException(i3);
        }
        if (i4 < 0 || i4 > length()) {
            throw new StringIndexOutOfBoundsException(i4);
        }
        if (i3 > i4) {
            throw new StringIndexOutOfBoundsException("end < start");
        }
        System.arraycopy(this.f185722b, i3, cArr, i5, i4 - i3);
    }

    public int hashCode() {
        char[] cArr = this.f185722b;
        int i3 = 0;
        for (int i4 = this.f185723c - 1; i4 >= 0; i4--) {
            i3 = (i3 * 31) + cArr[i4];
        }
        return i3;
    }

    /* JADX INFO: renamed from: i */
    public StrBuilder m163441i(CharBuffer charBuffer) {
        if (charBuffer == null) {
            return m163445n();
        }
        if (charBuffer.hasArray()) {
            int iRemaining = charBuffer.remaining();
            int length = length();
            m163447p(length + iRemaining);
            System.arraycopy(charBuffer.array(), charBuffer.arrayOffset() + charBuffer.position(), this.f185722b, length, iRemaining);
            this.f185723c += iRemaining;
        } else {
            m163437d(charBuffer.toString());
        }
        return this;
    }

    /* JADX INFO: renamed from: j */
    public StrBuilder m163442j(StrBuilder strBuilder) {
        if (strBuilder == null) {
            return m163445n();
        }
        int length = strBuilder.length();
        if (length > 0) {
            int length2 = length();
            m163447p(length2 + length);
            System.arraycopy(strBuilder.f185722b, 0, this.f185722b, length2, length);
            this.f185723c += length;
        }
        return this;
    }

    /* JADX INFO: renamed from: k */
    public StrBuilder m163443k(char[] cArr) {
        if (cArr == null) {
            return m163445n();
        }
        int length = cArr.length;
        if (length > 0) {
            int length2 = length();
            m163447p(length2 + length);
            System.arraycopy(cArr, 0, this.f185722b, length2, length);
            this.f185723c += length;
        }
        return this;
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f185723c;
    }

    /* JADX INFO: renamed from: m */
    public StrBuilder m163444m(char[] cArr, int i3, int i4) {
        if (cArr == null) {
            return m163445n();
        }
        if (i3 < 0 || i3 > cArr.length) {
            throw new StringIndexOutOfBoundsException("Invalid startIndex: " + i4);
        }
        if (i4 < 0 || i3 + i4 > cArr.length) {
            throw new StringIndexOutOfBoundsException("Invalid length: " + i4);
        }
        if (i4 > 0) {
            int length = length();
            m163447p(length + i4);
            System.arraycopy(cArr, i3, this.f185722b, length, i4);
            this.f185723c += i4;
        }
        return this;
    }

    /* JADX INFO: renamed from: n */
    public StrBuilder m163445n() {
        String str = this.f185724d;
        return str == null ? this : m163437d(str);
    }

    /* JADX INFO: renamed from: o */
    public StrBuilder m163446o() {
        this.f185723c = 0;
        return this;
    }

    /* JADX INFO: renamed from: p */
    public StrBuilder m163447p(int i3) {
        char[] cArr = this.f185722b;
        if (i3 > cArr.length) {
            char[] cArr2 = new char[i3 * 2];
            this.f185722b = cArr2;
            System.arraycopy(cArr, 0, cArr2, 0, this.f185723c);
        }
        return this;
    }

    /* JADX INFO: renamed from: q */
    public boolean m163448q(StrBuilder strBuilder) {
        int i3;
        if (this == strBuilder) {
            return true;
        }
        if (strBuilder == null || (i3 = this.f185723c) != strBuilder.f185723c) {
            return false;
        }
        char[] cArr = this.f185722b;
        char[] cArr2 = strBuilder.f185722b;
        for (int i4 = i3 - 1; i4 >= 0; i4--) {
            if (cArr[i4] != cArr2[i4]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: r */
    public int m163449r() {
        return this.f185723c;
    }

    /* JADX INFO: renamed from: s */
    public String m163450s(int i3, int i4) {
        return new String(this.f185722b, i3, m163451t(i3, i4) - i3);
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i3, int i4) {
        if (i3 < 0) {
            throw new StringIndexOutOfBoundsException(i3);
        }
        if (i4 > this.f185723c) {
            throw new StringIndexOutOfBoundsException(i4);
        }
        if (i3 <= i4) {
            return m163450s(i3, i4);
        }
        throw new StringIndexOutOfBoundsException(i4 - i3);
    }

    /* JADX INFO: renamed from: t */
    protected int m163451t(int i3, int i4) {
        if (i3 < 0) {
            throw new StringIndexOutOfBoundsException(i3);
        }
        int i5 = this.f185723c;
        if (i4 > i5) {
            i4 = i5;
        }
        if (i3 <= i4) {
            return i4;
        }
        throw new StringIndexOutOfBoundsException("end < start");
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return new String(this.f185722b, 0, this.f185723c);
    }
}
