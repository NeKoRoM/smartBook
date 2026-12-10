package com.google.common.p200io;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.math.IntMath;
import com.json.C13832nb;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.math.RoundingMode;
import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public abstract class BaseEncoding {

    /* JADX INFO: renamed from: a */
    private static final BaseEncoding f87762a;

    /* JADX INFO: renamed from: b */
    private static final BaseEncoding f87763b;

    /* JADX INFO: renamed from: c */
    private static final BaseEncoding f87764c;

    /* JADX INFO: renamed from: d */
    private static final BaseEncoding f87765d;

    /* JADX INFO: renamed from: e */
    private static final BaseEncoding f87766e;

    /* JADX INFO: renamed from: com.google.common.io.BaseEncoding$1 */
    /* JADX INFO: loaded from: classes4.dex */
    class C113441 extends ByteSink {
    }

    /* JADX INFO: renamed from: com.google.common.io.BaseEncoding$2 */
    /* JADX INFO: loaded from: classes11.dex */
    class C113452 extends ByteSource {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CharSource f87767a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ BaseEncoding f87768b;

        @Override // com.google.common.p200io.ByteSource
        /* JADX INFO: renamed from: a */
        public InputStream mo81520a() {
            return this.f87768b.mo81516b(this.f87767a.mo81527a());
        }
    }

    /* JADX INFO: renamed from: com.google.common.io.BaseEncoding$5 */
    /* JADX INFO: loaded from: classes4.dex */
    class C113485 extends Writer {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Appendable f87775b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Writer f87776c;

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f87776c.close();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() throws IOException {
            this.f87776c.flush();
        }

        @Override // java.io.Writer
        public void write(int i3) throws IOException {
            this.f87775b.append((char) i3);
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i3, int i4) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static final class Alphabet {

        /* JADX INFO: renamed from: a */
        private final String f87777a;

        /* JADX INFO: renamed from: b */
        private final char[] f87778b;

        /* JADX INFO: renamed from: c */
        final int f87779c;

        /* JADX INFO: renamed from: d */
        final int f87780d;

        /* JADX INFO: renamed from: e */
        final int f87781e;

        /* JADX INFO: renamed from: f */
        final int f87782f;

        /* JADX INFO: renamed from: g */
        private final byte[] f87783g;

        /* JADX INFO: renamed from: h */
        private final boolean[] f87784h;

        Alphabet(String str, char[] cArr) {
            this.f87777a = (String) Preconditions.m79303q(str);
            this.f87778b = (char[]) Preconditions.m79303q(cArr);
            try {
                int iM81581h = IntMath.m81581h(cArr.length, RoundingMode.UNNECESSARY);
                this.f87780d = iM81581h;
                int iMin = Math.min(8, Integer.lowestOneBit(iM81581h));
                try {
                    this.f87781e = 8 / iMin;
                    this.f87782f = iM81581h / iMin;
                    this.f87779c = cArr.length - 1;
                    byte[] bArr = new byte[128];
                    Arrays.fill(bArr, (byte) -1);
                    for (int i3 = 0; i3 < cArr.length; i3++) {
                        char c3 = cArr[i3];
                        Preconditions.m79292f(c3 < 128, "Non-ASCII character: %s", c3);
                        Preconditions.m79292f(bArr[c3] == -1, "Duplicate character: %s", c3);
                        bArr[c3] = (byte) i3;
                    }
                    this.f87783g = bArr;
                    boolean[] zArr = new boolean[this.f87781e];
                    for (int i4 = 0; i4 < this.f87782f; i4++) {
                        zArr[IntMath.m81577d(i4 * 8, this.f87780d, RoundingMode.CEILING)] = true;
                    }
                    this.f87784h = zArr;
                } catch (ArithmeticException e3) {
                    String str2 = new String(cArr);
                    throw new IllegalArgumentException(str2.length() != 0 ? "Illegal alphabet ".concat(str2) : new String("Illegal alphabet "), e3);
                }
            } catch (ArithmeticException e4) {
                int length = cArr.length;
                StringBuilder sb = new StringBuilder(35);
                sb.append("Illegal alphabet length ");
                sb.append(length);
                throw new IllegalArgumentException(sb.toString(), e4);
            }
        }

        /* JADX INFO: renamed from: b */
        int m81522b(char c3) throws DecodingException {
            if (c3 > 127) {
                String strValueOf = String.valueOf(Integer.toHexString(c3));
                throw new DecodingException(strValueOf.length() != 0 ? "Unrecognized character: 0x".concat(strValueOf) : new String("Unrecognized character: 0x"));
            }
            byte b3 = this.f87783g[c3];
            if (b3 != -1) {
                return b3;
            }
            if (c3 <= ' ' || c3 == 127) {
                String strValueOf2 = String.valueOf(Integer.toHexString(c3));
                throw new DecodingException(strValueOf2.length() != 0 ? "Unrecognized character: 0x".concat(strValueOf2) : new String("Unrecognized character: 0x"));
            }
            StringBuilder sb = new StringBuilder(25);
            sb.append("Unrecognized character: ");
            sb.append(c3);
            throw new DecodingException(sb.toString());
        }

        /* JADX INFO: renamed from: c */
        char m81523c(int i3) {
            return this.f87778b[i3];
        }

        /* JADX INFO: renamed from: d */
        boolean m81524d(int i3) {
            return this.f87784h[i3 % this.f87781e];
        }

        /* JADX INFO: renamed from: e */
        public boolean m81525e(char c3) {
            byte[] bArr = this.f87783g;
            return c3 < bArr.length && bArr[c3] != -1;
        }

        public boolean equals(Object obj) {
            if (obj instanceof Alphabet) {
                return Arrays.equals(this.f87778b, ((Alphabet) obj).f87778b);
            }
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(this.f87778b);
        }

        public String toString() {
            return this.f87777a;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static final class Base16Encoding extends StandardBaseEncoding {

        /* JADX INFO: renamed from: h */
        final char[] f87785h;

        private Base16Encoding(Alphabet alphabet) {
            super(alphabet, null);
            this.f87785h = new char[512];
            Preconditions.m79290d(alphabet.f87778b.length == 16);
            for (int i3 = 0; i3 < 256; i3++) {
                this.f87785h[i3] = alphabet.m81523c(i3 >>> 4);
                this.f87785h[i3 | 256] = alphabet.m81523c(i3 & 15);
            }
        }

        Base16Encoding(String str, String str2) {
            this(new Alphabet(str, str2.toCharArray()));
        }

        @Override // com.google.common.io.BaseEncoding.StandardBaseEncoding, com.google.common.p200io.BaseEncoding
        /* JADX INFO: renamed from: d */
        void mo81518d(Appendable appendable, byte[] bArr, int i3, int i4) throws IOException {
            Preconditions.m79303q(appendable);
            Preconditions.m79308v(i3, i3 + i4, bArr.length);
            for (int i5 = 0; i5 < i4; i5++) {
                int i6 = bArr[i3 + i5] & 255;
                appendable.append(this.f87785h[i6]);
                appendable.append(this.f87785h[i6 | 256]);
            }
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class Base64Encoding extends StandardBaseEncoding {
        private Base64Encoding(Alphabet alphabet, Character ch) {
            super(alphabet, ch);
            Preconditions.m79290d(alphabet.f87778b.length == 64);
        }

        Base64Encoding(String str, String str2, Character ch) {
            this(new Alphabet(str, str2.toCharArray()), ch);
        }

        @Override // com.google.common.io.BaseEncoding.StandardBaseEncoding, com.google.common.p200io.BaseEncoding
        /* JADX INFO: renamed from: d */
        void mo81518d(Appendable appendable, byte[] bArr, int i3, int i4) throws IOException {
            Preconditions.m79303q(appendable);
            int i5 = i3 + i4;
            Preconditions.m79308v(i3, i5, bArr.length);
            while (i4 >= 3) {
                int i6 = i3 + 2;
                int i7 = ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3] & 255) << 16);
                i3 += 3;
                int i8 = i7 | (bArr[i6] & 255);
                appendable.append(this.f87789f.m81523c(i8 >>> 18));
                appendable.append(this.f87789f.m81523c((i8 >>> 12) & 63));
                appendable.append(this.f87789f.m81523c((i8 >>> 6) & 63));
                appendable.append(this.f87789f.m81523c(i8 & 63));
                i4 -= 3;
            }
            if (i3 < i5) {
                m81526h(appendable, bArr, i3, i5 - i3);
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class DecodingException extends IOException {
        DecodingException(String str) {
            super(str);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    static final class SeparatedBaseEncoding extends BaseEncoding {

        /* JADX INFO: renamed from: f */
        private final BaseEncoding f87786f;

        /* JADX INFO: renamed from: g */
        private final String f87787g;

        /* JADX INFO: renamed from: h */
        private final int f87788h;

        @Override // com.google.common.p200io.BaseEncoding
        /* JADX INFO: renamed from: b */
        public InputStream mo81516b(Reader reader) {
            return this.f87786f.mo81516b(BaseEncoding.m81514e(reader, this.f87787g));
        }

        @Override // com.google.common.p200io.BaseEncoding
        /* JADX INFO: renamed from: d */
        void mo81518d(Appendable appendable, byte[] bArr, int i3, int i4) {
            this.f87786f.mo81518d(BaseEncoding.m81515g(appendable, this.f87787g, this.f87788h), bArr, i3, i4);
        }

        @Override // com.google.common.p200io.BaseEncoding
        /* JADX INFO: renamed from: f */
        int mo81519f(int i3) {
            int iMo81519f = this.f87786f.mo81519f(i3);
            return iMo81519f + (this.f87787g.length() * IntMath.m81577d(Math.max(0, iMo81519f - 1), this.f87788h, RoundingMode.FLOOR));
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f87786f);
            String str = this.f87787g;
            int i3 = this.f87788h;
            StringBuilder sb = new StringBuilder(strValueOf.length() + 31 + String.valueOf(str).length());
            sb.append(strValueOf);
            sb.append(".withSeparator(\"");
            sb.append(str);
            sb.append("\", ");
            sb.append(i3);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static class StandardBaseEncoding extends BaseEncoding {

        /* JADX INFO: renamed from: f */
        final Alphabet f87789f;

        /* JADX INFO: renamed from: g */
        final Character f87790g;

        /* JADX INFO: renamed from: com.google.common.io.BaseEncoding$StandardBaseEncoding$1 */
        /* JADX INFO: loaded from: classes13.dex */
        class C113491 extends OutputStream {

            /* JADX INFO: renamed from: b */
            int f87791b;

            /* JADX INFO: renamed from: c */
            int f87792c;

            /* JADX INFO: renamed from: d */
            int f87793d;

            /* JADX INFO: renamed from: f */
            final /* synthetic */ Writer f87794f;

            /* JADX INFO: renamed from: g */
            final /* synthetic */ StandardBaseEncoding f87795g;

            @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                int i3 = this.f87792c;
                if (i3 > 0) {
                    int i4 = this.f87791b;
                    Alphabet alphabet = this.f87795g.f87789f;
                    this.f87794f.write(alphabet.m81523c((i4 << (alphabet.f87780d - i3)) & alphabet.f87779c));
                    this.f87793d++;
                    if (this.f87795g.f87790g != null) {
                        while (true) {
                            int i5 = this.f87793d;
                            StandardBaseEncoding standardBaseEncoding = this.f87795g;
                            if (i5 % standardBaseEncoding.f87789f.f87781e == 0) {
                                break;
                            }
                            this.f87794f.write(standardBaseEncoding.f87790g.charValue());
                            this.f87793d++;
                        }
                    }
                }
                this.f87794f.close();
            }

            @Override // java.io.OutputStream, java.io.Flushable
            public void flush() throws IOException {
                this.f87794f.flush();
            }

            @Override // java.io.OutputStream
            public void write(int i3) throws IOException {
                this.f87791b = (i3 & 255) | (this.f87791b << 8);
                this.f87792c += 8;
                while (true) {
                    int i4 = this.f87792c;
                    Alphabet alphabet = this.f87795g.f87789f;
                    int i5 = alphabet.f87780d;
                    if (i4 < i5) {
                        return;
                    }
                    this.f87794f.write(alphabet.m81523c((this.f87791b >> (i4 - i5)) & alphabet.f87779c));
                    this.f87793d++;
                    this.f87792c -= this.f87795g.f87789f.f87780d;
                }
            }
        }

        StandardBaseEncoding(Alphabet alphabet, Character ch) {
            this.f87789f = (Alphabet) Preconditions.m79303q(alphabet);
            Preconditions.m79296j(ch == null || !alphabet.m81525e(ch.charValue()), "Padding character %s was already in alphabet", ch);
            this.f87790g = ch;
        }

        StandardBaseEncoding(String str, String str2, Character ch) {
            this(new Alphabet(str, str2.toCharArray()), ch);
        }

        @Override // com.google.common.p200io.BaseEncoding
        /* JADX INFO: renamed from: b */
        public InputStream mo81516b(final Reader reader) {
            Preconditions.m79303q(reader);
            return new InputStream() { // from class: com.google.common.io.BaseEncoding.StandardBaseEncoding.2

                /* JADX INFO: renamed from: b */
                int f87796b = 0;

                /* JADX INFO: renamed from: c */
                int f87797c = 0;

                /* JADX INFO: renamed from: d */
                int f87798d = 0;

                /* JADX INFO: renamed from: f */
                boolean f87799f = false;

                @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    reader.close();
                }

                @Override // java.io.InputStream
                public int read() throws IOException {
                    int i3;
                    while (true) {
                        int i4 = reader.read();
                        if (i4 == -1) {
                            if (this.f87799f || StandardBaseEncoding.this.f87789f.m81524d(this.f87798d)) {
                                return -1;
                            }
                            int i5 = this.f87798d;
                            StringBuilder sb = new StringBuilder(32);
                            sb.append("Invalid input length ");
                            sb.append(i5);
                            throw new DecodingException(sb.toString());
                        }
                        this.f87798d++;
                        char c3 = (char) i4;
                        Character ch = StandardBaseEncoding.this.f87790g;
                        if (ch == null || ch.charValue() != c3) {
                            if (this.f87799f) {
                                int i6 = this.f87798d;
                                StringBuilder sb2 = new StringBuilder(61);
                                sb2.append("Expected padding character but found '");
                                sb2.append(c3);
                                sb2.append("' at index ");
                                sb2.append(i6);
                                throw new DecodingException(sb2.toString());
                            }
                            int i7 = this.f87796b;
                            Alphabet alphabet = StandardBaseEncoding.this.f87789f;
                            int i8 = i7 << alphabet.f87780d;
                            this.f87796b = i8;
                            int iM81522b = alphabet.m81522b(c3) | i8;
                            this.f87796b = iM81522b;
                            int i9 = this.f87797c + StandardBaseEncoding.this.f87789f.f87780d;
                            this.f87797c = i9;
                            if (i9 >= 8) {
                                int i10 = i9 - 8;
                                this.f87797c = i10;
                                return (iM81522b >> i10) & 255;
                            }
                        } else {
                            if (!this.f87799f && ((i3 = this.f87798d) == 1 || !StandardBaseEncoding.this.f87789f.m81524d(i3 - 1))) {
                                int i11 = this.f87798d;
                                StringBuilder sb3 = new StringBuilder(41);
                                sb3.append("Padding cannot start at index ");
                                sb3.append(i11);
                                throw new DecodingException(sb3.toString());
                            }
                            this.f87799f = true;
                        }
                    }
                }

                @Override // java.io.InputStream
                public int read(byte[] bArr, int i3, int i4) throws IOException {
                    int i5 = i4 + i3;
                    Preconditions.m79308v(i3, i5, bArr.length);
                    int i6 = i3;
                    while (i6 < i5) {
                        int i7 = read();
                        if (i7 == -1) {
                            int i8 = i6 - i3;
                            if (i8 == 0) {
                                return -1;
                            }
                            return i8;
                        }
                        bArr[i6] = (byte) i7;
                        i6++;
                    }
                    return i6 - i3;
                }
            };
        }

        @Override // com.google.common.p200io.BaseEncoding
        /* JADX INFO: renamed from: d */
        void mo81518d(Appendable appendable, byte[] bArr, int i3, int i4) throws IOException {
            Preconditions.m79303q(appendable);
            Preconditions.m79308v(i3, i3 + i4, bArr.length);
            int i5 = 0;
            while (i5 < i4) {
                m81526h(appendable, bArr, i3 + i5, Math.min(this.f87789f.f87782f, i4 - i5));
                i5 += this.f87789f.f87782f;
            }
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof StandardBaseEncoding)) {
                return false;
            }
            StandardBaseEncoding standardBaseEncoding = (StandardBaseEncoding) obj;
            return this.f87789f.equals(standardBaseEncoding.f87789f) && Objects.m79272a(this.f87790g, standardBaseEncoding.f87790g);
        }

        @Override // com.google.common.p200io.BaseEncoding
        /* JADX INFO: renamed from: f */
        int mo81519f(int i3) {
            Alphabet alphabet = this.f87789f;
            return alphabet.f87781e * IntMath.m81577d(i3, alphabet.f87782f, RoundingMode.CEILING);
        }

        /* JADX INFO: renamed from: h */
        void m81526h(Appendable appendable, byte[] bArr, int i3, int i4) throws IOException {
            Preconditions.m79303q(appendable);
            Preconditions.m79308v(i3, i3 + i4, bArr.length);
            int i5 = 0;
            Preconditions.m79290d(i4 <= this.f87789f.f87782f);
            long j3 = 0;
            for (int i6 = 0; i6 < i4; i6++) {
                j3 = (j3 | ((long) (bArr[i3 + i6] & 255))) << 8;
            }
            int i7 = ((i4 + 1) * 8) - this.f87789f.f87780d;
            while (i5 < i4 * 8) {
                Alphabet alphabet = this.f87789f;
                appendable.append(alphabet.m81523c(((int) (j3 >>> (i7 - i5))) & alphabet.f87779c));
                i5 += this.f87789f.f87780d;
            }
            if (this.f87790g != null) {
                while (i5 < this.f87789f.f87782f * 8) {
                    appendable.append(this.f87790g.charValue());
                    i5 += this.f87789f.f87780d;
                }
            }
        }

        public int hashCode() {
            return this.f87789f.hashCode() ^ Objects.m79273b(this.f87790g);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("BaseEncoding.");
            sb.append(this.f87789f.toString());
            if (8 % this.f87789f.f87780d != 0) {
                if (this.f87790g == null) {
                    sb.append(".omitPadding()");
                } else {
                    sb.append(".withPadChar('");
                    sb.append(this.f87790g);
                    sb.append("')");
                }
            }
            return sb.toString();
        }
    }

    static {
        Character chValueOf = Character.valueOf(C13832nb.f102278T);
        f87762a = new Base64Encoding("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", chValueOf);
        f87763b = new Base64Encoding("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", chValueOf);
        f87764c = new StandardBaseEncoding("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", chValueOf);
        f87765d = new StandardBaseEncoding("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", chValueOf);
        f87766e = new Base16Encoding("base16()", "0123456789ABCDEF");
    }

    BaseEncoding() {
    }

    /* JADX INFO: renamed from: a */
    public static BaseEncoding m81513a() {
        return f87766e;
    }

    /* JADX INFO: renamed from: e */
    static Reader m81514e(final Reader reader, final String str) {
        Preconditions.m79303q(reader);
        Preconditions.m79303q(str);
        return new Reader() { // from class: com.google.common.io.BaseEncoding.3
            @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                reader.close();
            }

            @Override // java.io.Reader
            public int read() throws IOException {
                int i3;
                do {
                    i3 = reader.read();
                    if (i3 == -1) {
                        break;
                    }
                } while (str.indexOf((char) i3) >= 0);
                return i3;
            }

            @Override // java.io.Reader
            public int read(char[] cArr, int i3, int i4) {
                throw new UnsupportedOperationException();
            }
        };
    }

    /* JADX INFO: renamed from: g */
    static Appendable m81515g(Appendable appendable, String str, int i3) {
        Preconditions.m79303q(appendable);
        Preconditions.m79303q(str);
        Preconditions.m79290d(i3 > 0);
        return new Appendable(i3, appendable, str) { // from class: com.google.common.io.BaseEncoding.4

            /* JADX INFO: renamed from: b */
            int f87771b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ int f87772c;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ Appendable f87773d;

            /* JADX INFO: renamed from: f */
            final /* synthetic */ String f87774f;

            {
                this.f87772c = i3;
                this.f87773d = appendable;
                this.f87774f = str;
                this.f87771b = i3;
            }

            @Override // java.lang.Appendable
            public Appendable append(char c3) throws IOException {
                if (this.f87771b == 0) {
                    this.f87773d.append(this.f87774f);
                    this.f87771b = this.f87772c;
                }
                this.f87773d.append(c3);
                this.f87771b--;
                return this;
            }

            @Override // java.lang.Appendable
            public Appendable append(CharSequence charSequence) {
                throw new UnsupportedOperationException();
            }

            @Override // java.lang.Appendable
            public Appendable append(CharSequence charSequence, int i4, int i5) {
                throw new UnsupportedOperationException();
            }
        };
    }

    /* JADX INFO: renamed from: b */
    public abstract InputStream mo81516b(Reader reader);

    /* JADX INFO: renamed from: c */
    public final String m81517c(byte[] bArr, int i3, int i4) {
        Preconditions.m79308v(i3, i3 + i4, bArr.length);
        StringBuilder sb = new StringBuilder(mo81519f(i4));
        try {
            mo81518d(sb, bArr, i3, i4);
            return sb.toString();
        } catch (IOException e3) {
            throw new AssertionError(e3);
        }
    }

    /* JADX INFO: renamed from: d */
    abstract void mo81518d(Appendable appendable, byte[] bArr, int i3, int i4);

    /* JADX INFO: renamed from: f */
    abstract int mo81519f(int i3);
}
