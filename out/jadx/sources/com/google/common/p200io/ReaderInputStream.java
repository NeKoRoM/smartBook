package com.google.common.p200io;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import com.google.common.primitives.UnsignedBytes;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
final class ReaderInputStream extends InputStream {

    /* JADX INFO: renamed from: b */
    private final Reader f87863b;

    /* JADX INFO: renamed from: c */
    private final CharsetEncoder f87864c;

    /* JADX INFO: renamed from: d */
    private final byte[] f87865d;

    /* JADX INFO: renamed from: f */
    private CharBuffer f87866f;

    /* JADX INFO: renamed from: g */
    private ByteBuffer f87867g;

    /* JADX INFO: renamed from: h */
    private boolean f87868h;

    /* JADX INFO: renamed from: i */
    private boolean f87869i;

    /* JADX INFO: renamed from: j */
    private boolean f87870j;

    /* JADX WARN: Illegal instructions before constructor call */
    ReaderInputStream(Reader reader, Charset charset, int i3) {
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        this(reader, charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction), i3);
    }

    ReaderInputStream(Reader reader, CharsetEncoder charsetEncoder, int i3) {
        this.f87865d = new byte[1];
        this.f87863b = (Reader) Preconditions.m79303q(reader);
        this.f87864c = (CharsetEncoder) Preconditions.m79303q(charsetEncoder);
        Preconditions.m79293g(i3 > 0, "bufferSize must be positive: %s", i3);
        charsetEncoder.reset();
        CharBuffer charBufferAllocate = CharBuffer.allocate(i3);
        this.f87866f = charBufferAllocate;
        Java8Compatibility.m81556b(charBufferAllocate);
        this.f87867g = ByteBuffer.allocate(i3);
    }

    /* JADX INFO: renamed from: a */
    private static int m81562a(Buffer buffer) {
        return buffer.capacity() - buffer.limit();
    }

    /* JADX INFO: renamed from: b */
    private int m81563b(byte[] bArr, int i3, int i4) {
        int iMin = Math.min(i4, this.f87867g.remaining());
        this.f87867g.get(bArr, i3, iMin);
        return iMin;
    }

    /* JADX INFO: renamed from: c */
    private static CharBuffer m81564c(CharBuffer charBuffer) {
        CharBuffer charBufferWrap = CharBuffer.wrap(Arrays.copyOf(charBuffer.array(), charBuffer.capacity() * 2));
        Java8Compatibility.m81558d(charBufferWrap, charBuffer.position());
        Java8Compatibility.m81557c(charBufferWrap, charBuffer.limit());
        return charBufferWrap;
    }

    /* JADX INFO: renamed from: d */
    private void m81565d() throws IOException {
        if (m81562a(this.f87866f) == 0) {
            if (this.f87866f.position() > 0) {
                Java8Compatibility.m81556b(this.f87866f.compact());
            } else {
                this.f87866f = m81564c(this.f87866f);
            }
        }
        int iLimit = this.f87866f.limit();
        int i3 = this.f87863b.read(this.f87866f.array(), iLimit, m81562a(this.f87866f));
        if (i3 == -1) {
            this.f87868h = true;
        } else {
            Java8Compatibility.m81557c(this.f87866f, iLimit + i3);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m81566e(boolean z2) {
        Java8Compatibility.m81556b(this.f87867g);
        if (z2 && this.f87867g.remaining() == 0) {
            this.f87867g = ByteBuffer.allocate(this.f87867g.capacity() * 2);
        } else {
            this.f87869i = true;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f87863b.close();
    }

    @Override // java.io.InputStream
    public int read() {
        if (read(this.f87865d) == 1) {
            return UnsignedBytes.m81763d(this.f87865d[0]);
        }
        return -1;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i3, int i4) throws IOException {
        CoderResult coderResultFlush;
        Preconditions.m79308v(i3, i3 + i4, bArr.length);
        if (i4 == 0) {
            return 0;
        }
        boolean z2 = this.f87868h;
        int iM81563b = 0;
        while (true) {
            if (this.f87869i) {
                iM81563b += m81563b(bArr, i3 + iM81563b, i4 - iM81563b);
                if (iM81563b == i4 || this.f87870j) {
                    break;
                }
                this.f87869i = false;
                Java8Compatibility.m81555a(this.f87867g);
            }
            while (true) {
                if (this.f87870j) {
                    coderResultFlush = CoderResult.UNDERFLOW;
                } else {
                    coderResultFlush = z2 ? this.f87864c.flush(this.f87867g) : this.f87864c.encode(this.f87866f, this.f87867g, this.f87868h);
                }
                if (coderResultFlush.isOverflow()) {
                    m81566e(true);
                    break;
                }
                if (coderResultFlush.isUnderflow()) {
                    if (z2) {
                        this.f87870j = true;
                        m81566e(false);
                        break;
                    }
                    if (this.f87868h) {
                        z2 = true;
                    } else {
                        m81565d();
                    }
                } else if (coderResultFlush.isError()) {
                    coderResultFlush.throwException();
                    return 0;
                }
            }
        }
        if (iM81563b > 0) {
            return iM81563b;
        }
        return -1;
    }
}
