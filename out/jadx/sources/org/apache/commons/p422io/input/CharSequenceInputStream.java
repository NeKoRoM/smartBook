package org.apache.commons.p422io.input;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.util.Objects;
import org.apache.commons.p422io.build.AbstractStreamBuilder;
import org.apache.commons.p422io.function.IOSupplier;
import org.apache.commons.p422io.function.Uncheck;

/* JADX INFO: loaded from: classes6.dex */
public class CharSequenceInputStream extends InputStream {

    /* JADX INFO: renamed from: b */
    private final ByteBuffer f184912b;

    /* JADX INFO: renamed from: c */
    private int f184913c;

    /* JADX INFO: renamed from: d */
    private final CharBuffer f184914d;

    /* JADX INFO: renamed from: f */
    private int f184915f;

    /* JADX INFO: renamed from: g */
    private final CharsetEncoder f184916g;

    /* JADX INFO: loaded from: classes4.dex */
    public static class Builder extends AbstractStreamBuilder<CharSequenceInputStream, Builder> {

        /* JADX INFO: renamed from: k */
        private CharsetEncoder f184917k;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: w */
        public /* synthetic */ CharSequenceInputStream m162644w() {
            return new CharSequenceInputStream(m162310k(), m162309j(), this.f184917k);
        }

        @Override // org.apache.commons.p422io.function.IOSupplier
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public CharSequenceInputStream get() {
            return (CharSequenceInputStream) Uncheck.m162554e(new IOSupplier() { // from class: org.apache.commons.io.input.j
                @Override // org.apache.commons.p422io.function.IOSupplier
                public final Object get() {
                    return this.f185100a.m162644w();
                }
            });
        }
    }

    private CharSequenceInputStream(CharSequence charSequence, int i3, CharsetEncoder charsetEncoder) {
        this.f184916g = charsetEncoder;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(ReaderInputStream.m162705c(charsetEncoder, i3));
        this.f184912b = byteBufferAllocate;
        byteBufferAllocate.flip();
        this.f184914d = CharBuffer.wrap(charSequence);
        this.f184915f = -1;
        this.f184913c = -1;
    }

    /* JADX INFO: renamed from: a */
    private void m162642a() throws CharacterCodingException {
        this.f184912b.compact();
        CoderResult coderResultEncode = this.f184916g.encode(this.f184914d, this.f184912b, true);
        if (coderResultEncode.isError()) {
            coderResultEncode.throwException();
        }
        this.f184912b.flip();
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f184912b.remaining() + this.f184914d.remaining();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i3) {
        this.f184915f = this.f184914d.position();
        this.f184913c = this.f184912b.position();
        this.f184914d.mark();
        this.f184912b.mark();
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public int read() throws CharacterCodingException {
        while (!this.f184912b.hasRemaining()) {
            m162642a();
            if (!this.f184912b.hasRemaining() && !this.f184914d.hasRemaining()) {
                return -1;
            }
        }
        return this.f184912b.get() & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i3, int i4) throws CharacterCodingException {
        Objects.requireNonNull(bArr, "array");
        if (i4 < 0 || i3 + i4 > bArr.length) {
            throw new IndexOutOfBoundsException("Array Size=" + bArr.length + ", offset=" + i3 + ", length=" + i4);
        }
        int i5 = 0;
        if (i4 == 0) {
            return 0;
        }
        if (!this.f184912b.hasRemaining() && !this.f184914d.hasRemaining()) {
            return -1;
        }
        while (i4 > 0) {
            if (!this.f184912b.hasRemaining()) {
                m162642a();
                if (!this.f184912b.hasRemaining() && !this.f184914d.hasRemaining()) {
                    break;
                }
            } else {
                int iMin = Math.min(this.f184912b.remaining(), i4);
                this.f184912b.get(bArr, i3, iMin);
                i3 += iMin;
                i4 -= iMin;
                i5 += iMin;
            }
        }
        if (i5 != 0 || this.f184914d.hasRemaining()) {
            return i5;
        }
        return -1;
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        try {
            if (this.f184915f != -1) {
                if (this.f184914d.position() != 0) {
                    this.f184916g.reset();
                    this.f184914d.rewind();
                    this.f184912b.rewind();
                    this.f184912b.limit(0);
                    while (this.f184914d.position() < this.f184915f) {
                        this.f184912b.rewind();
                        this.f184912b.limit(0);
                        m162642a();
                    }
                }
                if (this.f184914d.position() != this.f184915f) {
                    throw new IllegalStateException("Unexpected CharBuffer position: actual=" + this.f184914d.position() + " expected=" + this.f184915f);
                }
                this.f184912b.position(this.f184913c);
                this.f184915f = -1;
                this.f184913c = -1;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.InputStream
    public long skip(long j3) throws CharacterCodingException {
        long j4 = 0;
        while (j3 > 0 && available() > 0) {
            read();
            j3--;
            j4++;
        }
        return j4;
    }
}
