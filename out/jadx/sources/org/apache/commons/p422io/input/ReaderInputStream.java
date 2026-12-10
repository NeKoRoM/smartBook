package org.apache.commons.p422io.input;

import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import java.util.Objects;
import org.apache.commons.p422io.Charsets;
import org.apache.commons.p422io.build.AbstractStreamBuilder;
import org.apache.commons.p422io.charset.CharsetEncoders;

/* JADX INFO: loaded from: classes6.dex */
public class ReaderInputStream extends InputStream {

    /* JADX INFO: renamed from: b */
    private final Reader f184987b;

    /* JADX INFO: renamed from: c */
    private final CharsetEncoder f184988c;

    /* JADX INFO: renamed from: d */
    private final CharBuffer f184989d;

    /* JADX INFO: renamed from: f */
    private final ByteBuffer f184990f;

    /* JADX INFO: renamed from: g */
    private CoderResult f184991g;

    /* JADX INFO: renamed from: h */
    private boolean f184992h;

    /* JADX INFO: loaded from: classes4.dex */
    public static class Builder extends AbstractStreamBuilder<ReaderInputStream, Builder> {

        /* JADX INFO: renamed from: k */
        private CharsetEncoder f184993k = ReaderInputStream.m162708g(m162311l());

        @Override // org.apache.commons.p422io.function.IOSupplier
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public ReaderInputStream get() {
            return new ReaderInputStream(m162301b().mo162297h(m162311l()), this.f184993k, m162309j());
        }

        /* JADX INFO: renamed from: v */
        public Builder m162710v(Charset charset) {
            super.m162317s(charset);
            this.f184993k = ReaderInputStream.m162708g(m162311l());
            return this;
        }
    }

    public ReaderInputStream(Reader reader, CharsetEncoder charsetEncoder, int i3) {
        this.f184987b = reader;
        CharsetEncoder charsetEncoderM162325c = CharsetEncoders.m162325c(charsetEncoder);
        this.f184988c = charsetEncoderM162325c;
        CharBuffer charBufferAllocate = CharBuffer.allocate(m162705c(charsetEncoderM162325c, i3));
        this.f184989d = charBufferAllocate;
        charBufferAllocate.flip();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(128);
        this.f184990f = byteBufferAllocate;
        byteBufferAllocate.flip();
    }

    /* JADX INFO: renamed from: b */
    public static Builder m162704b() {
        return new Builder();
    }

    /* JADX INFO: renamed from: c */
    static int m162705c(CharsetEncoder charsetEncoder, int i3) {
        float fM162707e = m162707e(charsetEncoder);
        if (i3 >= fM162707e) {
            return i3;
        }
        throw new IllegalArgumentException(String.format("Buffer size %,d must be at least %s for a CharsetEncoder %s.", Integer.valueOf(i3), Float.valueOf(fM162707e), charsetEncoder.charset().displayName()));
    }

    /* JADX INFO: renamed from: d */
    private void m162706d() throws IOException {
        CoderResult coderResult;
        boolean z2 = this.f184992h;
        if (z2) {
            return;
        }
        if (!z2 && ((coderResult = this.f184991g) == null || coderResult.isUnderflow())) {
            this.f184989d.compact();
            int iPosition = this.f184989d.position();
            int i3 = this.f184987b.read(this.f184989d.array(), iPosition, this.f184989d.remaining());
            if (i3 == -1) {
                this.f184992h = true;
            } else {
                this.f184989d.position(iPosition + i3);
            }
            this.f184989d.flip();
        }
        this.f184990f.compact();
        this.f184991g = this.f184988c.encode(this.f184989d, this.f184990f, this.f184992h);
        if (this.f184992h) {
            this.f184991g = this.f184988c.flush(this.f184990f);
        }
        if (this.f184991g.isError()) {
            this.f184991g.throwException();
        }
        this.f184990f.flip();
    }

    /* JADX INFO: renamed from: e */
    static float m162707e(CharsetEncoder charsetEncoder) {
        return charsetEncoder.maxBytesPerChar() * 2.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static CharsetEncoder m162708g(Charset charset) {
        CharsetEncoder charsetEncoderNewEncoder = Charsets.m162179a(charset).newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        return charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f184987b.close();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        while (!this.f184990f.hasRemaining()) {
            m162706d();
            if (this.f184992h && !this.f184990f.hasRemaining()) {
                return -1;
            }
        }
        return this.f184990f.get() & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i3, int i4) throws IOException {
        Objects.requireNonNull(bArr, "array");
        if (i4 < 0 || i3 < 0 || i3 + i4 > bArr.length) {
            throw new IndexOutOfBoundsException("Array size=" + bArr.length + ", offset=" + i3 + ", length=" + i4);
        }
        int i5 = 0;
        if (i4 == 0) {
            return 0;
        }
        while (i4 > 0) {
            if (this.f184990f.hasRemaining()) {
                int iMin = Math.min(this.f184990f.remaining(), i4);
                this.f184990f.get(bArr, i3, iMin);
                i3 += iMin;
                i4 -= iMin;
                i5 += iMin;
            } else {
                if (this.f184992h) {
                    break;
                }
                m162706d();
            }
        }
        if (i5 == 0 && this.f184992h) {
            return -1;
        }
        return i5;
    }
}
