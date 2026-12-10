package org.apache.commons.p422io.input;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import org.apache.commons.p422io.build.AbstractStreamBuilder;

/* JADX INFO: loaded from: classes10.dex */
public final class MemoryMappedFileInputStream extends InputStream {

    /* JADX INFO: renamed from: h */
    private static final ByteBuffer f184934h = ByteBuffer.wrap(new byte[0]).asReadOnlyBuffer();

    /* JADX INFO: renamed from: b */
    private final int f184935b;

    /* JADX INFO: renamed from: c */
    private final FileChannel f184936c;

    /* JADX INFO: renamed from: d */
    private ByteBuffer f184937d;

    /* JADX INFO: renamed from: f */
    private boolean f184938f;

    /* JADX INFO: renamed from: g */
    private long f184939g;

    /* JADX INFO: loaded from: classes4.dex */
    public static class Builder extends AbstractStreamBuilder<MemoryMappedFileInputStream, Builder> {
        @Override // org.apache.commons.p422io.function.IOSupplier
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public MemoryMappedFileInputStream get() {
            return new MemoryMappedFileInputStream(m162315p(), m162309j());
        }
    }

    private MemoryMappedFileInputStream(Path path, int i3) {
        this.f184937d = f184934h;
        this.f184935b = i3;
        this.f184936c = FileChannel.open(path, StandardOpenOption.READ);
    }

    /* JADX INFO: renamed from: a */
    private void m162648a() {
        if (ByteBufferCleaner.m162640c() && this.f184937d.isDirect()) {
            ByteBufferCleaner.m162638a(this.f184937d);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m162649b() throws IOException {
        if (this.f184938f) {
            throw new IOException("Stream closed");
        }
    }

    /* JADX INFO: renamed from: c */
    private void m162650c() {
        long size = this.f184936c.size() - this.f184939g;
        if (size <= 0) {
            this.f184937d = f184934h;
            return;
        }
        long jMin = Math.min(size, this.f184935b);
        m162648a();
        this.f184937d = this.f184936c.map(FileChannel.MapMode.READ_ONLY, this.f184939g, jMin);
        this.f184939g += jMin;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f184937d.remaining();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f184938f) {
            return;
        }
        m162648a();
        this.f184937d = null;
        this.f184936c.close();
        this.f184938f = true;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        m162649b();
        if (!this.f184937d.hasRemaining()) {
            m162650c();
            if (!this.f184937d.hasRemaining()) {
                return -1;
            }
        }
        return AbstractC25613k.m162834a(this.f184937d.get());
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i3, int i4) throws IOException {
        m162649b();
        if (!this.f184937d.hasRemaining()) {
            m162650c();
            if (!this.f184937d.hasRemaining()) {
                return -1;
            }
        }
        int iMin = Math.min(this.f184937d.remaining(), i4);
        this.f184937d.get(bArr, i3, iMin);
        return iMin;
    }

    @Override // java.io.InputStream
    public long skip(long j3) throws IOException {
        m162649b();
        if (j3 <= 0) {
            return 0L;
        }
        if (j3 <= this.f184937d.remaining()) {
            ByteBuffer byteBuffer = this.f184937d;
            byteBuffer.position((int) (((long) byteBuffer.position()) + j3));
            return j3;
        }
        long jRemaining = ((long) this.f184937d.remaining()) + Math.min(this.f184936c.size() - this.f184939g, j3 - ((long) this.f184937d.remaining()));
        this.f184939g += jRemaining - ((long) this.f184937d.remaining());
        m162650c();
        return jRemaining;
    }
}
