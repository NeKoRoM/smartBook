package org.apache.commons.p422io.input;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Objects;
import org.apache.commons.p422io.build.AbstractStreamBuilder;

/* JADX INFO: loaded from: classes11.dex */
public final class BufferedFileChannelInputStream extends InputStream {

    /* JADX INFO: renamed from: b */
    private final ByteBuffer f184905b;

    /* JADX INFO: renamed from: c */
    private final FileChannel f184906c;

    /* JADX INFO: loaded from: classes5.dex */
    public static class Builder extends AbstractStreamBuilder<BufferedFileChannelInputStream, Builder> {
        @Override // org.apache.commons.p422io.function.IOSupplier
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public BufferedFileChannelInputStream get() {
            return new BufferedFileChannelInputStream(m162315p(), m162309j());
        }
    }

    public BufferedFileChannelInputStream(Path path, int i3) {
        Objects.requireNonNull(path, "path");
        this.f184906c = FileChannel.open(path, StandardOpenOption.READ);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i3);
        this.f184905b = byteBufferAllocateDirect;
        byteBufferAllocateDirect.flip();
    }

    /* JADX INFO: renamed from: a */
    private void m162633a(ByteBuffer byteBuffer) {
        if (byteBuffer.isDirect()) {
            m162634b(byteBuffer);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m162634b(ByteBuffer byteBuffer) {
        if (ByteBufferCleaner.m162640c()) {
            ByteBufferCleaner.m162638a(byteBuffer);
        }
    }

    /* JADX INFO: renamed from: c */
    private boolean m162635c() throws IOException {
        if (this.f184905b.hasRemaining()) {
            return true;
        }
        this.f184905b.clear();
        int i3 = 0;
        while (i3 == 0) {
            i3 = this.f184906c.read(this.f184905b);
        }
        this.f184905b.flip();
        return i3 >= 0;
    }

    /* JADX INFO: renamed from: d */
    private long m162636d(long j3) throws IOException {
        long jPosition = this.f184906c.position();
        long size = this.f184906c.size();
        long j4 = size - jPosition;
        if (j3 > j4) {
            this.f184906c.position(size);
            return j4;
        }
        this.f184906c.position(jPosition + j3);
        return j3;
    }

    @Override // java.io.InputStream
    public synchronized int available() {
        return this.f184905b.remaining();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            this.f184906c.close();
            m162633a(this.f184905b);
        } catch (Throwable th) {
            m162633a(this.f184905b);
            throw th;
        }
    }

    @Override // java.io.InputStream
    public synchronized int read() {
        if (!m162635c()) {
            return -1;
        }
        return this.f184905b.get() & 255;
    }

    @Override // java.io.InputStream
    public synchronized int read(byte[] bArr, int i3, int i4) {
        int i5;
        if (i3 >= 0 && i4 >= 0 && (i5 = i3 + i4) >= 0) {
            if (i5 <= bArr.length) {
                if (!m162635c()) {
                    return -1;
                }
                int iMin = Math.min(i4, this.f184905b.remaining());
                this.f184905b.get(bArr, i3, iMin);
                return iMin;
            }
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // java.io.InputStream
    public synchronized long skip(long j3) {
        if (j3 <= 0) {
            return 0L;
        }
        if (this.f184905b.remaining() >= j3) {
            ByteBuffer byteBuffer = this.f184905b;
            byteBuffer.position(byteBuffer.position() + ((int) j3));
            return j3;
        }
        long jRemaining = this.f184905b.remaining();
        this.f184905b.position(0);
        this.f184905b.flip();
        return jRemaining + m162636d(j3 - jRemaining);
    }
}
