package androidx.media3.common.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes9.dex */
@UnstableApi
public final class AtomicFile {

    /* JADX INFO: renamed from: a */
    private final File f39834a;

    /* JADX INFO: renamed from: b */
    private final File f39835b;

    /* JADX INFO: loaded from: classes.dex */
    private static final class AtomicFileOutputStream extends OutputStream {

        /* JADX INFO: renamed from: b */
        private final FileOutputStream f39836b;

        /* JADX INFO: renamed from: c */
        private boolean f39837c = false;

        public AtomicFileOutputStream(File file) {
            this.f39836b = new FileOutputStream(file);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f39837c) {
                return;
            }
            this.f39837c = true;
            flush();
            try {
                this.f39836b.getFD().sync();
            } catch (IOException e3) {
                Log.m32768j("AtomicFile", "Failed to sync file descriptor:", e3);
            }
            this.f39836b.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            this.f39836b.flush();
        }

        @Override // java.io.OutputStream
        public void write(int i3) throws IOException {
            this.f39836b.write(i3);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            this.f39836b.write(bArr);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i3, int i4) throws IOException {
            this.f39836b.write(bArr, i3, i4);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m32650e() {
        if (this.f39835b.exists()) {
            this.f39834a.delete();
            this.f39835b.renameTo(this.f39834a);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m32651a() {
        this.f39834a.delete();
        this.f39835b.delete();
    }

    /* JADX INFO: renamed from: b */
    public void m32652b(OutputStream outputStream) throws IOException {
        outputStream.close();
        this.f39835b.delete();
    }

    /* JADX INFO: renamed from: c */
    public boolean m32653c() {
        return this.f39834a.exists() || this.f39835b.exists();
    }

    /* JADX INFO: renamed from: d */
    public InputStream m32654d() {
        m32650e();
        return new FileInputStream(this.f39834a);
    }

    /* JADX INFO: renamed from: f */
    public OutputStream m32655f() throws IOException {
        if (this.f39834a.exists()) {
            if (this.f39835b.exists()) {
                this.f39834a.delete();
            } else if (!this.f39834a.renameTo(this.f39835b)) {
                Log.m32767i("AtomicFile", "Couldn't rename file " + this.f39834a + " to backup file " + this.f39835b);
            }
        }
        try {
            return new AtomicFileOutputStream(this.f39834a);
        } catch (FileNotFoundException e3) {
            File parentFile = this.f39834a.getParentFile();
            if (parentFile == null || !parentFile.mkdirs()) {
                throw new IOException("Couldn't create " + this.f39834a, e3);
            }
            try {
                return new AtomicFileOutputStream(this.f39834a);
            } catch (FileNotFoundException e4) {
                throw new IOException("Couldn't create " + this.f39834a, e4);
            }
        }
    }
}
