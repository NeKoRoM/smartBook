package org.apache.commons.p422io.output;

import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import java.nio.charset.StandardCharsets;
import org.apache.commons.p422io.build.AbstractStreamBuilder;
import org.apache.commons.p422io.charset.CharsetDecoders;

/* JADX INFO: loaded from: classes6.dex */
public class WriterOutputStream extends OutputStream {

    /* JADX INFO: renamed from: b */
    private final Writer f185219b;

    /* JADX INFO: renamed from: c */
    private final CharsetDecoder f185220c;

    /* JADX INFO: renamed from: d */
    private final boolean f185221d;

    /* JADX INFO: renamed from: f */
    private final ByteBuffer f185222f = ByteBuffer.allocate(128);

    /* JADX INFO: renamed from: g */
    private final CharBuffer f185223g;

    /* JADX INFO: loaded from: classes4.dex */
    public static class Builder extends AbstractStreamBuilder<WriterOutputStream, Builder> {

        /* JADX INFO: renamed from: k */
        private CharsetDecoder f185224k = m162311l().newDecoder();

        /* JADX INFO: renamed from: l */
        private boolean f185225l;

        @Override // org.apache.commons.p422io.function.IOSupplier
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public WriterOutputStream get() {
            return new WriterOutputStream(m162316q(), this.f185224k, m162309j(), this.f185225l);
        }

        /* JADX INFO: renamed from: v */
        public Builder m162981v(Charset charset) {
            super.m162317s(charset);
            this.f185224k = m162311l().newDecoder();
            return this;
        }
    }

    public WriterOutputStream(Writer writer, CharsetDecoder charsetDecoder, int i3, boolean z2) {
        m162977b(CharsetDecoders.m162322a(charsetDecoder).charset());
        this.f185219b = writer;
        this.f185220c = CharsetDecoders.m162322a(charsetDecoder);
        this.f185221d = z2;
        this.f185223g = CharBuffer.allocate(i3);
    }

    /* JADX INFO: renamed from: a */
    public static Builder m162976a() {
        return new Builder();
    }

    /* JADX INFO: renamed from: b */
    private static void m162977b(Charset charset) {
        if (StandardCharsets.UTF_16.name().equals(charset.name())) {
            byte[] bytes = "vés".getBytes(charset);
            CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
            CharBuffer charBufferAllocate = CharBuffer.allocate(3);
            int length = bytes.length;
            int i3 = 0;
            while (i3 < length) {
                byteBufferAllocate.put(bytes[i3]);
                byteBufferAllocate.flip();
                try {
                    charsetDecoderNewDecoder.decode(byteBufferAllocate, charBufferAllocate, i3 == length + (-1));
                    byteBufferAllocate.compact();
                    i3++;
                } catch (IllegalArgumentException unused) {
                    throw new UnsupportedOperationException("UTF-16 requested when running on an IBM JDK with broken UTF-16 support. Please find a JDK that supports UTF-16 if you intend to use UF-16 with WriterOutputStream");
                }
            }
            charBufferAllocate.rewind();
            if (!"vés".equals(charBufferAllocate.toString())) {
                throw new UnsupportedOperationException("UTF-16 requested when running on an IBM JDK with broken UTF-16 support. Please find a JDK that supports UTF-16 if you intend to use UF-16 with WriterOutputStream");
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m162978c() throws IOException {
        if (this.f185223g.position() > 0) {
            this.f185219b.write(this.f185223g.array(), 0, this.f185223g.position());
            this.f185223g.rewind();
        }
    }

    /* JADX INFO: renamed from: d */
    private void m162979d(boolean z2) throws IOException {
        CoderResult coderResultDecode;
        this.f185222f.flip();
        while (true) {
            coderResultDecode = this.f185220c.decode(this.f185222f, this.f185223g, z2);
            if (!coderResultDecode.isOverflow()) {
                break;
            } else {
                m162978c();
            }
        }
        if (!coderResultDecode.isUnderflow()) {
            throw new IOException("Unexpected coder result");
        }
        this.f185222f.compact();
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        m162979d(true);
        m162978c();
        this.f185219b.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        m162978c();
        this.f185219b.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i3) throws IOException {
        write(new byte[]{(byte) i3}, 0, 1);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i3, int i4) throws IOException {
        while (i4 > 0) {
            int iMin = Math.min(i4, this.f185222f.remaining());
            this.f185222f.put(bArr, i3, iMin);
            m162979d(false);
            i4 -= iMin;
            i3 += iMin;
        }
        if (this.f185221d) {
            m162978c();
        }
    }
}
