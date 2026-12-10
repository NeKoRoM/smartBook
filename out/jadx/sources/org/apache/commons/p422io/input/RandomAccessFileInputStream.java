package org.apache.commons.p422io.input;

import com.json.C14170v8;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.Objects;
import org.apache.commons.p422io.RandomAccessFileMode;
import org.apache.commons.p422io.build.AbstractStreamBuilder;

/* JADX INFO: loaded from: classes9.dex */
public class RandomAccessFileInputStream extends InputStream {

    /* JADX INFO: renamed from: b */
    private final boolean f184967b;

    /* JADX INFO: renamed from: c */
    private final RandomAccessFile f184968c;

    /* JADX INFO: loaded from: classes12.dex */
    public static class Builder extends AbstractStreamBuilder<RandomAccessFileInputStream, Builder> {

        /* JADX INFO: renamed from: k */
        private RandomAccessFile f184969k;

        /* JADX INFO: renamed from: l */
        private boolean f184970l;

        @Override // org.apache.commons.p422io.function.IOSupplier
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public RandomAccessFileInputStream get() {
            if (this.f184969k == null) {
                return new RandomAccessFileInputStream(RandomAccessFileMode.READ_ONLY.m162281b(m162302c().mo162293d()), this.f184970l);
            }
            if (m162302c() == null) {
                return new RandomAccessFileInputStream(this.f184969k, this.f184970l);
            }
            throw new IllegalStateException(String.format("Only set one of RandomAccessFile (%s) or origin (%s)", this.f184969k, m162302c()));
        }
    }

    public RandomAccessFileInputStream(RandomAccessFile randomAccessFile, boolean z2) {
        Objects.requireNonNull(randomAccessFile, C14170v8.h.f104164b);
        this.f184968c = randomAccessFile;
        this.f184967b = z2;
    }

    /* JADX INFO: renamed from: a */
    public long m162684a() {
        return this.f184968c.length() - this.f184968c.getFilePointer();
    }

    @Override // java.io.InputStream
    public int available() {
        long jM162684a = m162684a();
        if (jM162684a > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) jM162684a;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        if (this.f184967b) {
            this.f184968c.close();
        }
    }

    @Override // java.io.InputStream
    public int read() {
        return this.f184968c.read();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return this.f184968c.read(bArr);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i3, int i4) {
        return this.f184968c.read(bArr, i3, i4);
    }

    @Override // java.io.InputStream
    public long skip(long j3) throws IOException {
        if (j3 <= 0) {
            return 0L;
        }
        long filePointer = this.f184968c.getFilePointer();
        long length = this.f184968c.length();
        if (filePointer >= length) {
            return 0L;
        }
        long j4 = j3 + filePointer;
        if (j4 > length) {
            j4 = length - 1;
        }
        if (j4 > 0) {
            this.f184968c.seek(j4);
        }
        return this.f184968c.getFilePointer() - filePointer;
    }
}
